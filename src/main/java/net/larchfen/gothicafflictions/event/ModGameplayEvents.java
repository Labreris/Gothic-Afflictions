package net.larchfen.gothicafflictions.event;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import net.larchfen.gothicafflictions.GothicAfflictions;
import net.larchfen.gothicafflictions.config.ModServerConfig;
import net.larchfen.gothicafflictions.item.ModItems;
import net.larchfen.gothicafflictions.item.custom.HammerItem;
import net.larchfen.gothicafflictions.sound.ModSounds;
import net.larchfen.gothicafflictions.util.ModLogger;
import net.larchfen.gothicafflictions.util.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.level.BlockEvent;

/** Game-bus handlers for item and armor effects. Balance values come from {@link ModServerConfig}. */
@EventBusSubscriber(modid = GothicAfflictions.MOD_ID)
public final class ModGameplayEvents {
    /** Prevents secondary break events from recursively starting another mining operation. */
    private static final Set<UUID> ACTIVE_HAMMER_PLAYERS = new HashSet<>();

    private ModGameplayEvents() {
    }

    /**
     * Mines eligible surrounding blocks through the normal server player game mode.
     * The original break event handles the center block; the guard is always released.
     *
     * @param event the initial or recursively emitted block break event
     */
    // Based on https://github.com/CoFH/CoFHCore/blob/1.19.x/src/main/java/cofh/core/event/AreaEffectEvents.java
    // Don't be a jerk License
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onHammerBreak(BlockEvent.BreakEvent event) {
        if (event.isCanceled() || !(event.getPlayer() instanceof ServerPlayer player)) {
            return;
        }
        ItemStack stack = player.getMainHandItem();
        if (!(stack.getItem() instanceof HammerItem hammer)) {
            return;
        }
        int radius = ModServerConfig.HAMMER_RADIUS.getAsInt();
        if (radius <= 0) {
            return;
        }
        UUID playerId = player.getUUID();
        if (!ACTIVE_HAMMER_PLAYERS.add(playerId)) {
            return;
        }
        try {
            BlockPos origin = event.getPos();
            int harvested = 0;
            for (BlockPos pos : HammerItem.getBlocksToBeDestroyed(radius, origin, player)) {
                if (stack.isEmpty() || player.getMainHandItem() != stack) {
                    break;
                }
                // Reserve one durability point for the original block when possible.
                if (!player.isCreative() && stack.isDamageableItem() && stack.getDamageValue() >= stack.getMaxDamage() - 1) {
                    break;
                }
                if (pos.equals(origin)) {
                    continue;
                }
                BlockState state = event.getLevel().getBlockState(pos);
                if (state.isAir() || !hammer.isCorrectToolForDrops(stack, state) || state.getDestroySpeed(event.getLevel(), pos) < 0) {
                    continue;
                }
                if (player.gameMode.destroyBlock(pos)) {
                    harvested++;
                }
            }
            ModLogger.EVENT.debug("Hammer harvested {} secondary blocks around {}", harvested, origin);
        } finally {
            ACTIVE_HAMMER_PLAYERS.remove(playerId);
        }
    }

    /** Applies silver and ritual dagger effects to direct melee damage. */
    @SubscribeEvent
    public static void onLivingDamagePre(LivingDamageEvent.Pre event) {
        if (!(event.getSource().getDirectEntity() instanceof Player player)) {
            return;
        }
        LivingEntity target = event.getEntity();
        ItemStack weapon = player.getMainHandItem();
        if (target.getType().is(EntityTypeTags.UNDEAD) && weapon.is(ModTags.Items.SILVER_HELD_ITEMS)) {
            float bonus = (float) ModServerConfig.SILVER_UNDEAD_DAMAGE_BONUS.getAsDouble();
            event.setNewDamage(event.getNewDamage() + bonus);
            ModLogger.EVENT.trace("Applied silver damage bonus {} to {}", bonus, target.getType());
        }
        int witherTicks = ModServerConfig.RITUAL_DAGGER_WITHER_TICKS.getAsInt();
        if (witherTicks > 0 && weapon.is(ModItems.RITUAL_DAGGER)) {
            target.addEffect(new MobEffectInstance(MobEffects.WITHER, witherTicks, ModServerConfig.RITUAL_DAGGER_WITHER_AMPLIFIER.getAsInt()));
            ModLogger.EVENT.trace("Applied ritual dagger wither to {}", target.getType());
        }
    }

    /** Each equipped silver armor piece adds its configured chance to rebuke an undead attacker. */
    @SubscribeEvent
    public static void onLivingDamagePost(LivingDamageEvent.Post event) {
        if (!(event.getEntity() instanceof Player player) || !(event.getSource().getDirectEntity() instanceof LivingEntity attacker) || !attacker.getType().is(EntityTypeTags.UNDEAD)) {
            return;
        }
        int silverPieces = 0;
        for (ItemStack armor : player.getArmorSlots()) {
            if (armor.is(ModTags.Items.SILVER_ARMOR)) {
                silverPieces++;
            }
        }
        double chance = silverPieces * ModServerConfig.SILVER_REBUKE_CHANCE_PER_PIECE.getAsDouble();
        if (chance <= 0.0D || player.getRandom().nextDouble() >= chance) {
            return;
        }
        int weaknessTicks = ModServerConfig.SILVER_REBUKE_WEAKNESS_TICKS.getAsInt();
        if (weaknessTicks > 0) {
            attacker.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, weaknessTicks, 0));
        }
        attacker.playSound(ModSounds.SILVER_ARMOR_REBUKE.get(), 0.7F, 3.5F);
        ModLogger.EVENT.trace("Silver armor rebuked {} (chance {})", attacker.getType(), chance);
    }
}

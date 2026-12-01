package net.larchfen.gothicafflictions.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.larchfen.gothicafflictions.GothicAfflictions;
import net.larchfen.gothicafflictions.entity.custom.WerewolfEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class WerewolfRenderer extends MobRenderer<WerewolfEntity, WerewolfModel<WerewolfEntity>> {

    public WerewolfRenderer(EntityRendererProvider.Context context) {
        super(context, new WerewolfModel<>(context.bakeLayer(WerewolfModel.LAYER_LOCATION)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(WerewolfEntity werewolfEntity) {
        return ResourceLocation.fromNamespaceAndPath(GothicAfflictions.MOD_ID, "textures/entity/werewolf/werewolf_var_1.png");
    }

    @Override
    public void render(WerewolfEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        poseStack.scale(1.3f,1.3f,1.3f);

        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }
}

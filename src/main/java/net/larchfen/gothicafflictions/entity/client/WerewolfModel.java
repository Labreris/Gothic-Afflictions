package net.larchfen.gothicafflictions.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.larchfen.gothicafflictions.GothicAfflictions;
import net.larchfen.gothicafflictions.entity.custom.WerewolfEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class WerewolfModel<T extends WerewolfEntity> extends HierarchicalModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(GothicAfflictions.MOD_ID   , "werewolf"), "main");
    private final ModelPart Body;
    private final ModelPart Head;

    public WerewolfModel(ModelPart root) {
        this.Body = root.getChild("Body");
        this.Head = this.Body.getChild("Head");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition Body = partdefinition.addOrReplaceChild("Body", CubeListBuilder.create(), PartPose.offset(0.0F, 5.8F, 0.0F));

        PartDefinition Torso = Body.addOrReplaceChild("Torso", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition Neck_r1 = Torso.addOrReplaceChild("Neck_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -13.0F, -5.0F, 10.0F, 7.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(4, 14).addBox(-3.0F, -6.0F, -3.0F, 8.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 3.0F, 4.0F, 0.6545F, 0.0F, 0.0F));

        PartDefinition Head = Body.addOrReplaceChild("Head", CubeListBuilder.create(), PartPose.offset(-1.0F, -6.6F, -5.0F));

        PartDefinition EarL_r1 = Head.addOrReplaceChild("EarL_r1", CubeListBuilder.create().texOffs(18, 51).addBox(1.0F, -3.0F, 3.0F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2F, -1.3F, -5.6F, 0.3818F, -0.0891F, 0.2935F));

        PartDefinition Jaw_r1 = Head.addOrReplaceChild("Jaw_r1", CubeListBuilder.create().texOffs(5, 56).addBox(-2.0F, -3.0F, -6.0F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(1.5F, 3.575F, -2.9F, 0.4102F, 0.0F, 0.0F));

        PartDefinition Muzzle_r1 = Head.addOrReplaceChild("Muzzle_r1", CubeListBuilder.create().texOffs(6, 43).addBox(-2.0F, -2.0F, -6.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 2.825F, -3.3F, 0.2618F, 0.0F, 0.0F));

        PartDefinition EarR_r1 = Head.addOrReplaceChild("EarR_r1", CubeListBuilder.create().texOffs(0, 50).addBox(-3.0F, -3.0F, 3.0F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8F, -1.3F, -5.6F, 0.3818F, 0.0891F, -0.2935F));

        PartDefinition Head_r1 = Head.addOrReplaceChild("Head_r1", CubeListBuilder.create().texOffs(0, 29).addBox(-4.0F, -5.0F, -2.0F, 6.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 2.8F, -3.3F, 0.2618F, 0.0F, 0.0F));

        PartDefinition ArmL = Body.addOrReplaceChild("ArmL", CubeListBuilder.create(), PartPose.offset(6.0F, -2.0F, -2.0F));

        PartDefinition ArmL_r1 = ArmL.addOrReplaceChild("ArmL_r1", CubeListBuilder.create().texOffs(48, 16).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 18.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, -0.1745F, 0.0F, -0.2618F));

        PartDefinition ArmR = Body.addOrReplaceChild("ArmR", CubeListBuilder.create(), PartPose.offset(-6.0F, -3.0F, -2.0F));

        PartDefinition ArmR_r1 = ArmR.addOrReplaceChild("ArmR_r1", CubeListBuilder.create().texOffs(30, 16).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 18.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1745F, 0.0F, 0.2618F));

        PartDefinition LegL = Body.addOrReplaceChild("LegL", CubeListBuilder.create(), PartPose.offsetAndRotation(3.0F, 5.0F, 3.0F, -0.1745F, 0.0F, 0.0F));

        PartDefinition LowerLegL_r1 = LegL.addOrReplaceChild("LowerLegL_r1", CubeListBuilder.create().texOffs(48, 51).addBox(1.0F, -3.0F, 0.0F, 3.0F, 10.0F, 3.0F, new CubeDeformation(-0.05F)), PartPose.offsetAndRotation(-0.5F, 6.8F, -0.4F, -0.2997F, -0.06F, -0.1917F));

        PartDefinition UpperLegL_r1 = LegL.addOrReplaceChild("UpperLegL_r1", CubeListBuilder.create().texOffs(44, 38).addBox(-1.0F, -2.0F, -1.0F, 5.0F, 8.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7F, 0.4F, -1.5F, -0.2997F, -0.06F, -0.1917F));

        PartDefinition LegR = Body.addOrReplaceChild("LegR", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.0F, 5.0F, 3.0F, -0.1745F, 0.0F, 0.0F));

        PartDefinition LowerLegR_r1 = LegR.addOrReplaceChild("LowerLegR_r1", CubeListBuilder.create().texOffs(27, 51).addBox(-4.0F, -3.0F, 0.0F, 3.0F, 10.0F, 3.0F, new CubeDeformation(-0.05F)), PartPose.offsetAndRotation(0.5F, 6.8F, -0.4F, -0.2997F, 0.06F, 0.1917F));

        PartDefinition UpperLegR_r1 = LegR.addOrReplaceChild("UpperLegR_r1", CubeListBuilder.create().texOffs(23, 38).addBox(-4.0F, -2.0F, -1.0F, 5.0F, 8.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.7F, 0.4F, -1.5F, -0.2997F, 0.06F, 0.1917F));

        PartDefinition Tail = Body.addOrReplaceChild("Tail", CubeListBuilder.create(), PartPose.offset(0.0F, 6.1F, 5.3F));

        PartDefinition Tail_r1 = Tail.addOrReplaceChild("Tail_r1", CubeListBuilder.create().texOffs(48, 0).addBox(-2.0F, -6.0F, -3.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.4F, 6.0F, 1.2217F, 0.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    public void setupAnim(WerewolfEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.applyHeadRotation(netHeadYaw, headPitch);

        this.animateWalk(WerewolfAnimations.ANIM_WEREWOLF_RUN, limbSwing, limbSwingAmount, 2f, 2.5f);
        this.animate(entity.idleAnimationState, WerewolfAnimations.ANIM_WEREWOLF_IDLE, ageInTicks, 1f);

    }

    private void applyHeadRotation(float headYaw, float headPitch) {
        headYaw = Mth.clamp(headYaw, -30f, 30f);
        headPitch = Mth.clamp(headPitch, -25f, 45);

        this.Head.yRot = headYaw * ((float)Math.PI / 180f);
        this.Head.xRot = headPitch *  ((float)Math.PI / 180f);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        Body.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }

    @Override
    public ModelPart root() {
        return Body;
    }
}

package com.aetherium.entities.client.model;

import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.entity.mob.RavagerEntity;
import net.minecraft.util.Identifier;

/** Procedural cuboid model for the Devorador, driven by its own articulated bone hierarchy. */
public final class DevoradorModel extends EntityModel<RavagerEntity> {
    public static final EntityModelLayer LAYER = new EntityModelLayer(
            Identifier.of("aetherium_entities", "devorador_del_umbral"), "main");

    private final ModelPart root, body, shell, head, jawLower;
    private final ModelPart[] legs;
    private final ModelPart[] feelers;

    public DevoradorModel(ModelPart root) {
        super(root);
        this.root = root;
        body = root.getChild("body");
        shell = body.getChild("carapace");
        head = body.getChild("head");
        jawLower = head.getChild("jaw_lower");
        legs = new ModelPart[] {
                body.getChild("foreleg_front_left"), body.getChild("foreleg_front_right"),
                body.getChild("foreleg_rear_left"), body.getChild("foreleg_rear_right"),
                body.getChild("hindleg_left"), body.getChild("hindleg_right")
        };
        feelers = new ModelPart[] {
                head.getChild("feeler_left"), head.getChild("feeler_center"), head.getChild("feeler_right")
        };
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData data = new ModelData();
        ModelPart root = data.getRoot();
        ModelPart body = root.addChild("body", ModelPartBuilder.create()
                .uv(0, 0).cuboid(-6, -3, -7, 12, 6, 14)
                .uv(0, 22).cuboid(-5, -5, -5, 10, 3, 11), ModelTransform.pivot(0, 8, 0));
        ModelPart shell = body.addChild("carapace", ModelPartBuilder.create()
                .uv(0, 38).cuboid(-6, -2, -7, 12, 4, 13)
                .uv(38, 38).cuboid(-8, -1, -3, 3, 5, 8)
                .uv(38, 38).cuboid(5, -1, -5, 4, 6, 8), ModelTransform.pivot(0, -2, 0));
        shell.addChild("spines_left", ModelPartBuilder.create()
                .uv(48, 0).cuboid(-1, -5, -1, 2, 5, 2), ModelTransform.pivot(-4, -1, 0));
        shell.addChild("spines_right", ModelPartBuilder.create()
                .uv(48, 0).cuboid(-1, -6, -1, 2, 6, 2), ModelTransform.pivot(4, -1, -2));
        ModelPart head = body.addChild("head", ModelPartBuilder.create()
                .uv(0, 52).cuboid(-3, -3, -5, 6, 5, 6)
                .uv(24, 52).cuboid(-1, -4, -4, 2, 1, 3), ModelTransform.pivot(0, -1, -6));
        head.addChild("jaw_upper", ModelPartBuilder.create()
                .uv(24, 58).cuboid(-3, -1, -5, 6, 2, 5), ModelTransform.pivot(0, 0, -1));
        head.addChild("jaw_lower", ModelPartBuilder.create()
                .uv(24, 58).cuboid(-2.5f, 0, -5, 5, 2, 5), ModelTransform.pivot(0, 2, -1));
        head.addChild("sensory_slit", ModelPartBuilder.create()
                .uv(48, 10).cuboid(-0.5f, -2, -5.1f, 1, 1, 0.2f), ModelTransform.pivot(0, -1, 0));
        body.addChild("foreleg_front_left", limb(-1, -1), ModelTransform.pivot(-5, 0, -3));
        body.addChild("foreleg_front_right", limb(1, -1), ModelTransform.pivot(5, 0, -3));
        body.addChild("foreleg_rear_left", limb(-1, 1), ModelTransform.pivot(-6, 0, 3));
        body.addChild("foreleg_rear_right", limb(1, 1), ModelTransform.pivot(6, 0, 3));
        body.addChild("hindleg_left", ModelPartBuilder.create().uv(32, 22)
                .cuboid(-2, -1, 0, 4, 4, 6).cuboid(-2, 2, 4, 4, 3, 6),
                ModelTransform.pivot(-4, 1, 5));
        body.addChild("hindleg_right", ModelPartBuilder.create().uv(32, 22)
                .cuboid(-2, -1, 0, 4, 4, 6).cuboid(-2, 2, 4, 4, 3, 6),
                ModelTransform.pivot(4, 1, 5));
        head.addChild("feeler_left", feeler(), ModelTransform.pivot(-3, 1, -2));
        head.addChild("feeler_center", feeler(), ModelTransform.pivot(0, 1, -3));
        head.addChild("feeler_right", feeler(), ModelTransform.pivot(3, 1, -2));
        return TexturedModelData.of(data, 64, 64);
    }

    private static ModelPartBuilder limb(int side, int z) {
        return ModelPartBuilder.create().uv(0, 38)
                .cuboid(-1.5f, -1, -2, 3, 4, 4)
                .uv(14, 38).cuboid(side < 0 ? -3 : 1, 1, z < 0 ? -5 : 1, 2, 2, 5);
    }

    private static ModelPartBuilder feeler() {
        return ModelPartBuilder.create().uv(52, 14).cuboid(-0.5f, 0, -1, 1, 7, 1);
    }

    @Override
    public void setAngles(RavagerEntity entity, float limbAngle, float limbDistance,
                          float animationProgress, float headYaw, float headPitch) {
        root.pitch = 0;
        body.pitch = 0;
        body.roll = 0;
        shell.pitch = 0;
        head.pitch = headPitch * 0.35f * ((float)Math.PI / 180f);
        head.yaw = headYaw * 0.35f * ((float)Math.PI / 180f);
        float moving = Math.min(1.0f, limbDistance);
        float gait = (float)Math.sin(limbAngle * 0.8f) * moving;
        body.pivotY = 8 + (float)Math.abs(gait) * 0.7f;
        body.pitch = moving * 0.06f;
        legs[0].pitch = gait * 0.8f;
        legs[1].pitch = -gait * 0.8f;
        legs[2].pitch = -gait * 0.65f;
        legs[3].pitch = gait * 0.65f;
        legs[4].pitch = -gait * 0.55f;
        legs[5].pitch = gait * 0.55f;
        float breath = (float)Math.sin(animationProgress * 0.09f);
        shell.pitch = breath * 0.025f;
        jawLower.pitch = (entity.getTarget() != null && entity.squaredDistanceTo(entity.getTarget()) < 9.0) ? -0.55f : -0.025f + breath * 0.025f;
        feelers[0].roll = (float)Math.sin(animationProgress * 0.13f) * 0.22f;
        feelers[1].pitch = (float)Math.sin(animationProgress * 0.11f) * 0.18f;
        feelers[2].roll = -(float)Math.sin(animationProgress * 0.13f) * 0.22f;
        if (entity.hurtTime > 0) body.roll = (float)Math.sin(animationProgress * 1.8f) * 0.16f;
        if (entity.deathTime > 0) body.roll = Math.min(1.2f, entity.deathTime * 0.06f);
    }

    @Override
    public void setAngles(RavagerEntity entity) {
        setAngles(entity, 0, 0, entity.age, 0, 0);
    }

    public ModelPart root() { return root; }
}
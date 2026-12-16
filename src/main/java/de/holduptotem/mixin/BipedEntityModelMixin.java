package de.holduptotem.mixin;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BipedEntityModel.class)
public abstract class BipedEntityModelMixin {
    @Shadow public ModelPart head;
    @Shadow public ModelPart rightArm;
    @Shadow public ModelPart leftArm;

    @Inject(method = "setAngles", at = @At("TAIL"))
    private void holdUpTotem$poseArms(LivingEntityRenderState state, CallbackInfo ci) {
        if (!(state instanceof PlayerEntityRenderState)) return;
        int arms = ((TotemArmState) state).holdUpTotem$getArms();
        if (arms == 0) return;

        float forward = this.head.pitch - 1.5707963F;
        float side = this.head.yaw;

        if ((arms & 1) != 0) {
            this.rightArm.pitch = forward;
            this.rightArm.yaw = side - 0.1F;
            this.rightArm.roll = 0.0F;
        }
        if ((arms & 2) != 0) {
            this.leftArm.pitch = forward;
            this.leftArm.yaw = side + 0.1F;
            this.leftArm.roll = 0.0F;
        }
    }
}

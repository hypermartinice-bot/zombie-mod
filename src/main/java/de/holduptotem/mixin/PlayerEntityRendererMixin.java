package de.holduptotem.mixin;

import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Arm;
import net.minecraft.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntityRenderer.class)
public abstract class PlayerEntityRendererMixin {
    @Inject(method = "updateRenderState", at = @At("TAIL"))
    private void holdUpTotem$readHands(PlayerEntity player, PlayerEntityRenderState state, float tickDelta, CallbackInfo ci) {
        int arms = 0;
        boolean rightMain = player.getMainArm() == Arm.RIGHT;

        if (player.getMainHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
            arms |= rightMain ? 1 : 2;
        }
        if (player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
            arms |= rightMain ? 2 : 1;
        }
        ((TotemArmState) state).holdUpTotem$setArms(arms);
    }
}

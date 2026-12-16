package de.holduptotem.mixin;

import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(PlayerEntityRenderState.class)
public abstract class PlayerRenderStateMixin implements TotemArmState {
    @Unique private int holdUpTotem$arms;

    @Override
    public void holdUpTotem$setArms(int arms) {
        this.holdUpTotem$arms = arms;
    }

    @Override
    public int holdUpTotem$getArms() {
        return this.holdUpTotem$arms;
    }
}

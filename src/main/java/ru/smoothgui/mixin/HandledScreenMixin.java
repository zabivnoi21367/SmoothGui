package ru.smoothgui.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import org.joml.Matrix3x2fStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.smoothgui.SmoothGuiConfig;

@Mixin(HandledScreen.class)
public abstract class HandledScreenMixin {

    @Unique
    private long smoothgui$startTime = -1L;

    @Unique
    private boolean smoothgui$transformed = false;

    @Inject(method = "render", at = @At("HEAD"))
    private void smoothgui$startAnimation(
            DrawContext context,
            int mouseX,
            int mouseY,
            float delta,
            CallbackInfo ci
    ) {
        smoothgui$transformed = false;

        if (!SmoothGuiConfig.enabled
                || !SmoothGuiConfig.inventoryAnimation
                || !((Object) this instanceof InventoryScreen)) {
            return;
        }

        if (smoothgui$startTime < 0) {
            smoothgui$startTime = System.nanoTime();
        }

        float speed = Math.max(
                0.1f,
                SmoothGuiConfig.animationSpeed
        );

        float progress = (System.nanoTime() - smoothgui$startTime)
                / 1_000_000f / (180f / speed);

        progress = Math.min(progress, 1.0f);

        float eased = 1.0f
                - (float) Math.pow(1.0f - progress, 3);

        float scale = 0.90f + 0.10f * eased;

        HandledScreen<?> screen =
                (HandledScreen<?>)(Object)this;

        Matrix3x2fStack matrices = context.getMatrices();

        matrices.pushMatrix();

        matrices.translate(
                screen.width / 2.0f,
                screen.height / 2.0f
        );

        matrices.scale(scale, scale);

        matrices.translate(
                -screen.width / 2.0f,
                -screen.height / 2.0f
        );

        smoothgui$transformed = true;
    }

    @Inject(method = "render", at = @At("RETURN"))
    private void smoothgui$finishAnimation(
            DrawContext context,
            int mouseX,
            int mouseY,
            float delta,
            CallbackInfo ci
    ) {
        if (smoothgui$transformed) {
            context.getMatrices().popMatrix();
            smoothgui$transformed = false;
        }
    }
}

package ru.smoothgui.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HandledScreen.class)
public abstract class HandledScreenMixin {

    @Unique
    private boolean smoothgui$logged = false;

    @Inject(method = "render", at = @At("HEAD"))
    private void smoothgui$test(
            DrawContext context,
            int mouseX,
            int mouseY,
            float delta,
            CallbackInfo ci
    ) {
        if (!smoothgui$logged) {
            smoothgui$logged = true;

            System.out.println("[SmoothGui] Screen: "
                    + this.getClass().getName());

            System.out.println("[SmoothGui] Is InventoryScreen: "
                    + ((Object) this instanceof InventoryScreen));
        }
    }
}

package ru.smoothgui;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class SmoothGuiScreen extends Screen {

    private final Screen parent;

    private ButtonWidget inventoryButton;
    private ButtonWidget chestButton;
    private ButtonWidget craftingButton;
    private ButtonWidget enabledButton;
    private ButtonWidget speedButton;

    public SmoothGuiScreen(Screen parent) {
        super(Text.literal("SmoothGui"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int startY = this.height / 2 - 85;

        inventoryButton = addDrawableChild(ButtonWidget.builder(
                inventoryText(),
                button -> {
                    SmoothGuiConfig.inventoryAnimation =
                            !SmoothGuiConfig.inventoryAnimation;
                    button.setMessage(inventoryText());
                }
        ).dimensions(centerX - 100, startY, 200, 20).build());

        chestButton = addDrawableChild(ButtonWidget.builder(
                chestText(),
                button -> {
                    SmoothGuiConfig.chestAnimation =
                            !SmoothGuiConfig.chestAnimation;
                    button.setMessage(chestText());
                }
        ).dimensions(centerX - 100, startY + 27, 200, 20).build());

        craftingButton = addDrawableChild(ButtonWidget.builder(
                craftingText(),
                button -> {
                    SmoothGuiConfig.craftingAnimation =
                            !SmoothGuiConfig.craftingAnimation;
                    button.setMessage(craftingText());
                }
        ).dimensions(centerX - 100, startY + 54, 200, 20).build());

        enabledButton = addDrawableChild(ButtonWidget.builder(
                enabledText(),
                button -> {
                    SmoothGuiConfig.enabled = !SmoothGuiConfig.enabled;
                    button.setMessage(enabledText());
                }
        ).dimensions(centerX - 100, startY + 81, 200, 20).build());

        speedButton = addDrawableChild(ButtonWidget.builder(
                speedText(),
                button -> {
                    SmoothGuiConfig.animationSpeed += 0.25f;

                    if (SmoothGuiConfig.animationSpeed > 2.0f) {
                        SmoothGuiConfig.animationSpeed = 0.5f;
                    }

                    button.setMessage(speedText());
                }
        ).dimensions(centerX - 100, startY + 108, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(
                Text.literal("Готово"),
                button -> close()
        ).dimensions(centerX - 100, startY + 140, 200, 20).build());
    }

    private Text inventoryText() {
        return Text.literal("Инвентарь: " +
                (SmoothGuiConfig.inventoryAnimation ? "ВКЛ" : "ВЫКЛ"));
    }

    private Text chestText() {
        return Text.literal("Сундуки: " +
                (SmoothGuiConfig.chestAnimation ? "ВКЛ" : "ВЫКЛ"));
    }

    private Text craftingText() {
        return Text.literal("Верстак: " +
                (SmoothGuiConfig.craftingAnimation ? "ВКЛ" : "ВЫКЛ"));
    }

    private Text enabledText() {
        return Text.literal("SmoothGui: " +
                (SmoothGuiConfig.enabled ? "ВКЛ" : "ВЫКЛ"));
    }

    private Text speedText() {
        return Text.literal("Скорость: " +
                SmoothGuiConfig.animationSpeed + "x");
    }

    @Override
    public void render(DrawContext context, int mouseX,
                       int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);

        context.drawCenteredTextWithShadow(
                this.textRenderer,
                Text.literal("SmoothGui Settings"),
                this.width / 2,
                this.height / 2 - 115,
0xFF55E6A5
        );

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public void close() {
        if (this.client != null) {
            this.client.setScreen(parent);
        }
    }
}


package dev.krypt.client.gui;

import dev.krypt.client.config.KryptSettings;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class KryptScreen extends Screen {

    private static final int PANEL_WIDTH = 520;
    private static final int PANEL_HEIGHT = 320;

    private int panelX;
    private int panelY;

    public KryptScreen() {
        super(Component.literal("KRYPT CLIENT"));
    }

    @Override
    protected void init() {
        panelX = (this.width - PANEL_WIDTH) / 2;
        panelY = (this.height - PANEL_HEIGHT) / 2;

        String[] tabs = {
            "Popular",
            "Visuals",
            "Configs",
            "Settings",
            "About"
        };

        for (int i = 0; i < tabs.length; i++) {
            String tab = tabs[i];

            addRenderableWidget(
                Button.builder(Component.literal(tab), button ->
                    KryptSettings.activeTab = tab
                )
                .bounds(panelX + 15, panelY + 65 + i * 38, 125, 30)
                .build()
            );
        }
    }

    @Override
    public void render(
        GuiGraphics graphics,
        int mouseX,
        int mouseY,
        float partialTick
    ) {
        // Затемнение мира без размытия
        graphics.fill(
            0, 0,
            this.width, this.height,
            0x80000000
        );

        int x = panelX;
        int y = panelY;

        graphics.fill(
            x, y,
            x + PANEL_WIDTH, y + PANEL_HEIGHT,
            0xF00D1018
        );

        graphics.fill(
            x, y,
            x + PANEL_WIDTH, y + 3,
            0xFF00D6FF
        );

        graphics.fill(
            x + 10, y + 42,
            x + PANEL_WIDTH - 10, y + 43,
            0xFF263747
        );

        graphics.drawString(
            this.font,
            Component.literal("KRYPT CLIENT"),
            x + 16,
            y + 16,
            0xFF00D6FF
        );

        graphics.drawString(
            this.font,
            Component.literal("0.1.0"),
            x + PANEL_WIDTH - 48,
            y + 17,
            0xFF8A9AAE
        );

        graphics.fill(
            x + 150, y + 55,
            x + 151, y + PANEL_HEIGHT - 15,
            0xFF263747
        );

        graphics.drawString(
            this.font,
            Component.literal(KryptSettings.activeTab.toUpperCase()),
            x + 170,
            y + 65,
            0xFFFFFFFF
        );

        renderContent(graphics, x + 170, y + 95);

        // Отрисовка кнопок интерфейса
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    private void renderContent(GuiGraphics graphics, int x, int y) {
        switch (KryptSettings.activeTab) {
            case "Popular" -> {
                drawInfo(graphics, x, y, "Popular visual configurations");
                drawInfo(graphics, x, y + 25, "Coming soon");
            }

            case "Visuals" -> {
                drawInfo(graphics, x, y, "Visual settings");

                drawToggle(graphics, x, y + 35, "FPS Counter", KryptSettings.showFPS);
                drawToggle(graphics, x, y + 65, "Coordinates", KryptSettings.showCoordinates);
                drawToggle(graphics, x, y + 95, "Full Bright", KryptSettings.fullBright);
            }

            case "Configs" -> {
                drawInfo(graphics, x, y, "Your downloaded configurations");
                drawInfo(graphics, x, y + 25, "No configurations yet");
            }

            case "Settings" -> {
                drawInfo(graphics, x, y, "Client settings");

                drawToggle(graphics, x, y + 35, "Animations", KryptSettings.animations);
                drawToggle(graphics, x, y + 65, "Notifications", KryptSettings.notifications);
                drawToggle(graphics, x, y + 95, "Client Enabled", KryptSettings.enabled);
            }

            case "About" -> {
                drawInfo(graphics, x, y, "KRYPT CLIENT");
                drawInfo(graphics, x, y + 25, "Version: 0.1.0");
                drawInfo(graphics, x, y + 50, "Minecraft: 1.21.11");
                drawInfo(graphics, x, y + 75, "Fabric Edition");
            }

            default -> drawInfo(graphics, x, y, "Select a tab");
        }

        graphics.drawString(
            this.font,
            Component.literal("RIGHT SHIFT  |  CLOSE MENU"),
            x,
            panelY + PANEL_HEIGHT - 30,
            0xFF65788C
        );
    }

    private void drawInfo(
        GuiGraphics graphics,
        int x,
        int y,
        String text
    ) {
        graphics.drawString(
            this.font,
            Component.literal(text),
            x,
            y,
            0xFFB8C7D9
        );
    }

    private void drawToggle(
        GuiGraphics graphics,
        int x,
        int y,
        String name,
        boolean enabled
    ) {
        drawInfo(graphics, x, y, name);

        graphics.drawString(
            this.font,
            Component.literal(enabled ? "ON" : "OFF"),
            x + 240,
            y,
            enabled ? 0xFF00D6FF : 0xFFFF6262
        );

        graphics.fill(
            x,
            y + 17,
            x + 275,
            y + 18,
            0xFF263747
        );
    }

    @Override
    public boolean mouseClicked(
        double mouseX,
        double mouseY,
        int button
    ) {
        if (button == 0) {
            int contentX = panelX + 170;
            int contentY = panelY + 95;

            if (mouseX >= contentX && mouseX <= contentX + 275) {
                int row = (int) ((mouseY - contentY - 25) / 30);

                if (KryptSettings.activeTab.equals("Visuals")) {
                    if (row == 0) KryptSettings.toggle("fps");
                    if (row == 1) KryptSettings.toggle("coordinates");
                    if (row == 2) KryptSettings.toggle("fullbright");
                }

                if (KryptSettings.activeTab.equals("Settings")) {
                    if (row == 0) KryptSettings.toggle("animations");
                    if (row == 1) KryptSettings.toggle("notifications");
                    if (row == 2) KryptSettings.toggle("enabled");
                }
            }
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}

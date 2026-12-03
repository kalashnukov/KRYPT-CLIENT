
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
                Button.builder(Component.literal(tab), button -> {
                    KryptSettings.activeTab = tab;
                    rebuildWidgets();
                })
                .bounds(panelX + 15, panelY + 65 + i * 38, 125, 30)
                .build()
            );
        }

        int contentX = panelX + 170;
        int contentY = panelY + 100;

        switch (KryptSettings.activeTab) {
            case "Visuals" -> {
                addToggleButton(contentX, contentY, "FPS Counter", "fps", KryptSettings.showFPS);
                addToggleButton(contentX, contentY + 40, "Coordinates", "coordinates", KryptSettings.showCoordinates);
                addToggleButton(contentX, contentY + 80, "Full Bright", "fullbright", KryptSettings.fullBright);
            }

            case "Settings" -> {
                addToggleButton(contentX, contentY, "Animations", "animations", KryptSettings.animations);
                addToggleButton(contentX, contentY + 40, "Notifications", "notifications", KryptSettings.notifications);
                addToggleButton(contentX, contentY + 80, "Client Enabled", "enabled", KryptSettings.enabled);
            }
        }
    }

    private void addToggleButton(
        int x,
        int y,
        String name,
        String setting,
        boolean enabled
    ) {
        String state = enabled ? "ON" : "OFF";

        addRenderableWidget(
            Button.builder(
                Component.literal(name + "  [" + state + "]"),
                button -> {
                    KryptSettings.toggle(setting);
                    rebuildWidgets();
                }
            )
            .bounds(x, y, 275, 30)
            .build()
        );
    }

    @Override
    public void render(
        GuiGraphics graphics,
        int mouseX,
        int mouseY,
        float partialTick
    ) {
        renderBackground(graphics, mouseX, mouseY, partialTick);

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
            }

            case "Configs" -> {
                drawInfo(graphics, x, y, "Your downloaded configurations");
                drawInfo(graphics, x, y + 25, "No configurations yet");
            }

            case "Settings" -> {
                drawInfo(graphics, x, y, "Client settings");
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

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}

package dev.krypt.client.gui;

import dev.krypt.client.KryptClient;
import dev.krypt.client.config.KryptSettings;
import net.minecraft.util.Util;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.List;

/** Main KRYPT ClickGUI window (stage 1: skeleton, tabs, animation, settings). */
public class KryptScreen extends Screen {
    private static final List<String> TABS = List.of(
            "Combat", "Visuals", "Movement", "Player", "Misc",
            "Exploits", "Scripts", "Configs", "Settings");

    private static final int CYAN = 0xFF38D9FF;
    private static final int PANEL = 0xB0101820;
    private static final int PANEL_DARK = 0xC00A0F16;

    private static final int WIN_W = 420;
    private static final int WIN_H = 260;
    private static final int SIDEBAR_W = 100;

    private long openedAt;
    private long tabChangedAt;
    private String currentTab;

    public KryptScreen() {
        super(Component.literal("KRYPT CLIENT"));
    }

    @Override
    protected void init() {
        openedAt = Util.getMillis();
        tabChangedAt = openedAt;
        String saved = KryptSettings.get().lastTab;
        currentTab = TABS.contains(saved) ? saved : TABS.get(0);
        buildWidgets();
    }

    private int winX() {
        return (this.width - WIN_W) / 2;
    }

    private int winY() {
        return (this.height - WIN_H) / 2;
    }

    private void buildWidgets() {
        this.clearWidgets();
        int x = winX();
        int y = winY();

        int by = y + 40;
        for (String tab : TABS) {
            String label = tab.equals(currentTab) ? "> " + tab : tab;
            this.addRenderableWidget(Button.builder(Component.literal(label), b -> selectTab(tab))
                    .pos(x + 6, by)
                    .size(SIDEBAR_W - 12, 16)
                    .build());
            by += 18;
        }

        this.addRenderableWidget(Button.builder(Component.literal("X"), b -> this.onClose())
                .pos(x + WIN_W - 22, y + 6)
                .size(16, 16)
                .build());

        if (currentTab.equals("Settings")) {
            KryptSettings s = KryptSettings.get();
            this.addRenderableWidget(Button.builder(
                            Component.literal("Animations: " + (s.animations ? "ON" : "OFF")),
                            b -> {
                                s.animations = !s.animations;
                                KryptSettings.save();
                                buildWidgets();
                            })
                    .pos(x + SIDEBAR_W + 16, y + 56)
                    .size(160, 18)
                    .build());
        }
    }

    private void selectTab(String tab) {
        currentTab = tab;
        KryptSettings.get().lastTab = tab;
        KryptSettings.save();
        tabChangedAt = Util.getMillis();
        buildWidgets();
    }

    private static float ease(float t) {
        t = Math.max(0f, Math.min(1f, t));
        return 1f - (1f - t) * (1f - t) * (1f - t);
    }

    private static int withAlpha(int argb, float a) {
        int alpha = (int) (((argb >>> 24) & 0xFF) * Math.max(0f, Math.min(1f, a)));
        return (alpha << 24) | (argb & 0x00FFFFFF);
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        boolean anim = KryptSettings.get().animations;
        float open = anim ? ease((Util.getMillis() - openedAt) / 250f) : 1f;
        float tabFade = anim ? ease((Util.getMillis() - tabChangedAt) / 180f) : 1f;

        int x = winX();
        int y = winY() + (int) ((1f - open) * 12);

        // Light dimming of the world: Minecraft stays visible behind the UI.
        g.fill(0, 0, this.width, this.height, withAlpha(0x60000000, open));

        // Glow: several expanding translucent layers.
        for (int i = 4; i >= 1; i--) {
            g.fill(x - i, y - i, x + WIN_W + i, y + WIN_H + i, withAlpha(0x1438D9FF, open));
        }

        // Window and sidebar.
        g.fill(x, y, x + WIN_W, y + WIN_H, withAlpha(PANEL, open));
        g.fill(x, y, x + SIDEBAR_W, y + WIN_H, withAlpha(PANEL_DARK, open));
        g.fill(x + SIDEBAR_W, y, x + SIDEBAR_W + 1, y + WIN_H, withAlpha(CYAN, open * 0.6f));
        g.fill(x, y, x + WIN_W, y + 1, withAlpha(CYAN, open));

        // Logo.
        g.drawString(this.font, "KRYPT", x + 10, y + 10, CYAN);
        g.drawString(this.font, "CLIENT " + KryptClient.VERSION, x + 10, y + 22, 0xFF8FA3B0);

        // Tab title.
        int cx = x + SIDEBAR_W + 16;
        g.drawString(this.font, currentTab, cx, y + 12, withAlpha(0xFFFFFFFF, tabFade));
        g.fill(cx, y + 26, cx + 60, y + 27, withAlpha(CYAN, tabFade));

        String hint = currentTab.equals("Settings")
                ? "Settings are saved automatically."
                : "This section arrives in a later development stage.";
        g.drawString(this.font, hint, cx, y + 40, withAlpha(0xFF8FA3B0, tabFade));

        super.render(g, mouseX, mouseY, delta);
    }

    @Override
    public void renderBackground(GuiGraphics g, int mouseX, int mouseY, float delta) {
        // Vanilla blur is disabled on purpose so the world stays visible.
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}

package dev.krypt.client;

import com.mojang.blaze3d.platform.InputConstants;
import dev.krypt.client.config.KryptSettings;
import dev.krypt.client.gui.KryptScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class KryptClient implements ClientModInitializer {
    public static final String MOD_ID = "krypt";
    public static final String VERSION = "0.1.0";
    public static final Logger LOGGER = LoggerFactory.getLogger("KRYPT CLIENT");

    private static KeyMapping openGuiKey;

    @Override
    public void onInitializeClient() {
        KryptSettings.load();

        KeyMapping.Category category = KeyMapping.Category.register(Identifier.fromNamespaceAndPath(MOD_ID, "main"));
        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.krypt.open_gui",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                category
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGuiKey.consumeClick()) {
                if (client.screen == null) {
                    client.setScreen(new KryptScreen());
                }
            }
        });

        LOGGER.info("KRYPT CLIENT {} loaded", VERSION);
    }
}

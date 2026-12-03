package dev.krypt.client.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import dev.krypt.client.KryptClient;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/** Global client settings, stored in .minecraft/config/krypt/settings.json */
public final class KryptSettings {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("krypt").resolve("settings.json");
    private static KryptSettings instance = new KryptSettings();

    /** Smooth interface animations. */
    public boolean animations = true;
    /** Last opened tab. */
    public String lastTab = "Visuals";

    public static KryptSettings get() {
        return instance;
    }

    public static void load() {
        if (!Files.exists(FILE)) {
            save();
            return;
        }
        try (Reader reader = Files.newBufferedReader(FILE, StandardCharsets.UTF_8)) {
            KryptSettings loaded = GSON.fromJson(reader, KryptSettings.class);
            if (loaded != null) {
                instance = loaded;
            }
        } catch (Exception e) {
            // A corrupted file must never break game startup.
            KryptClient.LOGGER.error("Failed to read KRYPT settings, using defaults", e);
            instance = new KryptSettings();
        }
    }

    public static void save() {
        try {
            Files.createDirectories(FILE.getParent());
            try (Writer writer = Files.newBufferedWriter(FILE, StandardCharsets.UTF_8)) {
                GSON.toJson(instance, writer);
            }
        } catch (IOException e) {
            KryptClient.LOGGER.error("Failed to save KRYPT settings", e);
        }
    }
}

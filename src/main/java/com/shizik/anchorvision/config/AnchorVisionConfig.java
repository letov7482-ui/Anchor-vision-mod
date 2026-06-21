package com.shizik.anchorvision.config;

import net.fabricmc.loader.api.FabricLoader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class AnchorVisionConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final File CONFIG_FILE = new File(FabricLoader.getInstance().getConfigDir().toFile(), "anchorvision.json");

    public static class ConfigData {
        public int redRadius = 5;
        public int yellowRadius = 5;
        public int toggleKey = 66; // F8

        public ConfigData() {}
    }

    private static ConfigData config = new ConfigData();

    public static void load() {
        if (CONFIG_FILE.exists()) {
            try (FileReader reader = new FileReader(CONFIG_FILE)) {
                config = GSON.fromJson(reader, ConfigData.class);
                if (config == null) {
                    config = new ConfigData();
                }
            } catch (IOException e) {
                e.printStackTrace();
                config = new ConfigData();
            }
        } else {
            save();
        }
    }

    public static void save() {
        try {
            CONFIG_FILE.getParentFile().mkdirs();
            try (FileWriter writer = new FileWriter(CONFIG_FILE)) {
                GSON.toJson(config, writer);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static int getRedRadius() {
        return Math.max(1, Math.min(config.redRadius, 20));
    }

    public static int getYellowRadius() {
        return Math.max(1, Math.min(config.yellowRadius, 20));
    }

    public static void setRedRadius(int radius) {
        config.redRadius = radius;
        save();
    }

    public static void setYellowRadius(int radius) {
        config.yellowRadius = radius;
        save();
    }

    public static int getToggleKey() {
        return config.toggleKey;
    }

    public static void setToggleKey(int key) {
        config.toggleKey = key;
        save();
    }
}

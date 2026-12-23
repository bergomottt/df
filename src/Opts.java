package com.example.smoke;

import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
import net.fabricmc.loader.api.FabricLoader;

public final class Opts {
    static boolean burn = false;
    static boolean rotate = true;

    static {
        try (InputStream in = Files.newInputStream(file())) {
            Properties p = new Properties();
            p.load(in);
            burn = Boolean.parseBoolean(p.getProperty("burn", "false"));
            rotate = Boolean.parseBoolean(p.getProperty("rotate", "true"));
        } catch (Exception ignored) {
        }
    }

    private static Path file() {
        return FabricLoader.getInstance().getConfigDir().resolve("smokemod_extra.properties");
    }

    private static void save() {
        Properties p = new Properties();
        p.setProperty("burn", String.valueOf(burn));
        p.setProperty("rotate", String.valueOf(rotate));
        try (OutputStream out = Files.newOutputStream(file())) {
            p.store(out, null);
        } catch (Exception ignored) {
        }
    }

    static void setBurn(boolean v) { burn = v; SmokeClient.burned = 0f; save(); }
    static void setRotate(boolean v) { rotate = v; save(); }

    public static float burnStep() { return burn ? 0.08f : 0f; }
    public static float spin() { return rotate ? JumpCircles.spin : 0f; }
    public static float twist() { return rotate ? JumpCircles.twist : 0f; }
}

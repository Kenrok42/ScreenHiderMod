package net.ei3.screenhider.client;

import com.mojang.blaze3d.platform.NativeImage;
import net.ei3.screenhider.ScreenHider;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.LayeredDraw;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.fml.loading.FMLPaths;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class ScreenOverlay implements LayeredDraw.Layer {

    public static boolean loaded = false;
    public static int width;
    public static int height;
    private static final ResourceLocation CUSTOM = ResourceLocation.fromNamespaceAndPath("screenhider", "custom_overlay");
    private static final ResourceLocation BASIC = ResourceLocation.fromNamespaceAndPath("screenhider", "textures/standartoverlay.png");
    static void draw(GuiGraphics graphics) {
        if (!OverlayState.visible) { return;}
        if (loaded) {
            graphics.pose().pushPose();
            graphics.pose().translate(0,0, 500);
            graphics.blit(CUSTOM,
                    0,
                    0,
                    Minecraft.getInstance().getWindow().getGuiScaledWidth(),
                    Minecraft.getInstance().getWindow().getGuiScaledHeight(),
                    0,
                    0,
                    width,
                    height,
                    width,
                    height);
            graphics.pose().popPose();
        } else {
            graphics.pose().pushPose();
            graphics.pose().translate(0, 0, 500);
            graphics.blit(BASIC,
                    0,
                    0,
                    Minecraft.getInstance().getWindow().getGuiScaledWidth(),
                    Minecraft.getInstance().getWindow().getGuiScaledHeight(),
                    0,
                    0,
                    1920,
                    1080,
                    1920,
                    1080);
            graphics.pose().popPose();
        }
    }
    public static void load() {
        Path configDir = FMLPaths.CONFIGDIR.get();
        Path file = configDir.resolve("screenhider/overlay.png");
        if (!Files.exists(file)) {
            loaded = false;
            ScreenHider.LOGGER.info("No custom image");
            Minecraft.getInstance().getTextureManager().release(CUSTOM);
            return;
        }
        try (InputStream in = Files.newInputStream(file)) {
            NativeImage image = NativeImage.read(in);
            Minecraft.getInstance().getTextureManager().release(CUSTOM);
            Minecraft.getInstance().getTextureManager().register(CUSTOM, new DynamicTexture(image));
            width = image.getWidth();
            height = image.getHeight();
            loaded = true;

        } catch (IOException e)
        {
            loaded = false;
        }
    }
    @Override
    public void render(GuiGraphics graphics, DeltaTracker delta) {
        if (Minecraft.getInstance().screen != null) { return;}
        draw(graphics);
    }
}

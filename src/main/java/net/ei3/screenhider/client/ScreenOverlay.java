package net.ei3.screenhider.client;

import com.mojang.blaze3d.platform.NativeImage;
import net.ei3.screenhider.ScreenHider;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.client.gui.GuiLayer;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class ScreenOverlay implements GuiLayer {

    public static boolean loaded = false;
    public static int width;
    public static int height;
    private static final Identifier CUSTOM = Identifier.fromNamespaceAndPath("screenhider", "custom_overlay");
    private static final Identifier BASIC = Identifier.fromNamespaceAndPath("screenhider", "textures/standartoverlay.png");
    static void draw(GuiGraphicsExtractor graphics) {
        if (!OverlayState.visible) { return;}
        if (loaded) {
            graphics.nextStratum();
            graphics.blit(RenderPipelines.GUI_TEXTURED, CUSTOM,
                    0, 0,
                    0,0,
                    Minecraft.getInstance().getWindow().getGuiScaledWidth(),
                    Minecraft.getInstance().getWindow().getGuiScaledHeight(),
                    width, height,
                    width, height);
        } else {
            graphics.nextStratum();
            graphics.blit(RenderPipelines.GUI_TEXTURED, BASIC,
                    0, 0,
                    0, 0,
                    Minecraft.getInstance().getWindow().getGuiScaledWidth(),
                    Minecraft.getInstance().getWindow().getGuiScaledHeight(),
                    1920, 1080,
                    1920, 1080);
        }
    }
    public static void load() {
        Path configDir = FMLPaths.CONFIGDIR.get();
        Path file = configDir.resolve("screenhider/overlay.png");
        if (!Files.exists(file)) {
            loaded = false;
            Minecraft.getInstance().getTextureManager().release(CUSTOM);
            return;
        }
        try (InputStream in = Files.newInputStream(file)) {
            NativeImage image = NativeImage.read(in);
            Minecraft.getInstance().getTextureManager().release(CUSTOM);
            Minecraft.getInstance().getTextureManager().register(CUSTOM,
                    new DynamicTexture(() -> "screenhider overlay", image));
            width = image.getWidth();
            height = image.getHeight();
            loaded = true;

        } catch (IOException e)
        {
            loaded = false;
        }
    }
    @Override
    public void render(GuiGraphicsExtractor graphics, DeltaTracker delta) {
        if (Minecraft.getInstance().screen != null) { return;}
        draw(graphics);
    }
}

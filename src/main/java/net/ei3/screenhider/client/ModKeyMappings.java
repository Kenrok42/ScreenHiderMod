package net.ei3.screenhider.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.ei3.screenhider.ScreenHider;
import net.minecraft.client.KeyMapping;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.settings.KeyConflictContext;
import org.lwjgl.glfw.GLFW;

@EventBusSubscriber(modid = ScreenHider.MODID, value = Dist.CLIENT)
public class ModKeyMappings {

    // hide screen

    public static final KeyMapping HIDE_SCREEN = new KeyMapping(
            "key.screenhider.hide_screen",
            KeyConflictContext.UNIVERSAL,
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_F6,
            "key.categories.screenhider"
    );

    // close the game

    public static final KeyMapping CLOSE = new KeyMapping(
            "key.screenhider.close",
            KeyConflictContext.UNIVERSAL,
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_F7,
            "key.categories.screenhider"

    );

    @SubscribeEvent
    public static void register(RegisterKeyMappingsEvent event) {
        event.register(HIDE_SCREEN);
        event.register(CLOSE);
    }
}

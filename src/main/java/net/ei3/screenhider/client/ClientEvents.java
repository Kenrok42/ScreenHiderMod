package net.ei3.screenhider.client;


import net.ei3.screenhider.Config;
import net.ei3.screenhider.ScreenHider;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.ScreenEvent;

@EventBusSubscriber(modid = ScreenHider.MODID, value = Dist.CLIENT)
public class ClientEvents {
    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        if (Config.HOLD_TO_SHOW.get()) {
            if(Minecraft.getInstance().screen == null) {
                boolean held = ModKeyMappings.HIDE_SCREEN.isDown();
                if(held && !OverlayState.visible) {
                    OverlayState.visible = !OverlayState.visible;
                    ScreenOverlay.load();
                }
                OverlayState.visible = held;
            }
        } else {
            while (ModKeyMappings.HIDE_SCREEN.consumeClick()) {
                OverlayState.visible = !OverlayState.visible;
                ScreenOverlay.load();
            }
        }
        while (ModKeyMappings.CLOSE.consumeClick()) {
            Minecraft.getInstance().stop();
        }
    }
    @SubscribeEvent
    public static void onScreenKey(ScreenEvent.KeyPressed.Pre event) {

        if (ModKeyMappings.HIDE_SCREEN.matches(event.getKeyCode(), event.getScanCode())) {
            if(Config.HOLD_TO_SHOW.get()) {
                if(!OverlayState.visible)
                {
                    ScreenOverlay.load();
                }
                OverlayState.visible = true;
            } else {
                OverlayState.visible = !OverlayState.visible;
                ScreenOverlay.load();
            }
        }
        if (ModKeyMappings.CLOSE.matches(event.getKeyCode(), event.getScanCode())) {
            Minecraft.getInstance().stop();
        }
    }
    @SubscribeEvent
    public static void onScreenKeyReleased(ScreenEvent.KeyReleased.Pre event) {
        if (Config.HOLD_TO_SHOW.get() && ModKeyMappings.HIDE_SCREEN.matches(event.getKeyCode(), event.getScanCode())) {
            OverlayState.visible = false;
        }
    }
    @SubscribeEvent
    public static void onScreenRenderer(ScreenEvent.Render.Post event) {
        ScreenOverlay.draw(event.getGuiGraphics());
    }
}


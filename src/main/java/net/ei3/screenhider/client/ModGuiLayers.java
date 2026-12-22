package net.ei3.screenhider.client;

import net.ei3.screenhider.ScreenHider;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;

@EventBusSubscriber(modid = ScreenHider.MODID, value = Dist.CLIENT)
public class ModGuiLayers {
    @SubscribeEvent
    public static void register(RegisterGuiLayersEvent event) {
        event.registerAboveAll(ResourceLocation.fromNamespaceAndPath(ScreenHider.MODID, "overlay"), new ScreenOverlay());
    }
}

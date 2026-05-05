package org.infpancakefactory.reconnectionchat.entry.neoforge;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import org.infpancakefactory.reconnectionchat.Instance;

@EventBusSubscriber
public class DataGenEntry {
    @SubscribeEvent
    public static void onGatherDataClient(GatherDataEvent.Client event) {
        var generator = event.getGenerator();
        var output = generator.getPackOutput();
        generator.addProvider(
                true,
                new NeoForgeModelProvider(output, Instance.MOD_INSTANCE.MOD_ID)
        );
    }
}

package org.infpancakefactory.ccb.housemap.entry.neoforge;

import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import org.infpancakefactory.ccb.housemap.Instance;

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

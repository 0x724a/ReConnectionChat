package org.infpancakefactory.ccb.housemap.entry.neoforge;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.registries.RegisterEvent;
import org.infpancakefactory.ccb.housemap.CommonEntrypoint;
import org.infpancakefactory.ccb.housemap.Instance;
import org.infpancakefactory.ccb.housemap.statics.block.ModBlocks;
import org.infpancakefactory.ccb.housemap.statics.config.ModCommonConfig;
import org.infpancakefactory.ccb.housemap.statics.item.ModItems;

@Mod(CommonEntrypoint.MOD_ID)
public class NeoForgeEntrypoint {
    public NeoForgeEntrypoint(ModContainer container, IEventBus bus) {
        CommonEntrypoint.init();
        ModBlocks.BLOCKS.register(bus);
        ModItems.ITEMS.register(bus);
        if (FMLEnvironment.getDist() == Dist.CLIENT)
            container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
        container.registerConfig(ModConfig.Type.COMMON, ModCommonConfig.spec, CommonEntrypoint.MOD_ID + "-common.toml");

    }

}
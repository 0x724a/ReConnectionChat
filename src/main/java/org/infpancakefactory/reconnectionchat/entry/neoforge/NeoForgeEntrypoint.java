package org.infpancakefactory.reconnectionchat.entry.neoforge;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.fml.common.Mod;
import org.infpancakefactory.reconnectionchat.CommonEntrypoint;
import org.infpancakefactory.reconnectionchat.statics.config.ModCommonConfig;

@Mod(CommonEntrypoint.MOD_ID)
public class NeoForgeEntrypoint {
    public NeoForgeEntrypoint(ModContainer container, IEventBus bus) {
        CommonEntrypoint.init();
        if (FMLEnvironment.getDist() == Dist.CLIENT)
            container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
        container.registerConfig(ModConfig.Type.COMMON, ModCommonConfig.spec, CommonEntrypoint.MOD_ID + "-common.toml");

    }

}
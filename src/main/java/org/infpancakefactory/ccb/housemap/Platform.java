package org.infpancakefactory.ccb.housemap;

import org.infpancakefactory.ccb.housemap.entry.neoforge.NeoForgePlatformImpl;

public interface Platform {
    Platform INSTANCE = new NeoForgePlatformImpl();

    boolean isModLoaded(String modid);
    String loader();

    boolean isClientSide();
}

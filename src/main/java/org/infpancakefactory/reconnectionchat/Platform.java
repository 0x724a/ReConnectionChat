package org.infpancakefactory.reconnectionchat;

import org.infpancakefactory.reconnectionchat.entry.neoforge.NeoForgePlatformImpl;

public interface Platform {
    Platform INSTANCE = new NeoForgePlatformImpl();

    boolean isModLoaded(String modid);
    String loader();

    boolean isClientSide();
}

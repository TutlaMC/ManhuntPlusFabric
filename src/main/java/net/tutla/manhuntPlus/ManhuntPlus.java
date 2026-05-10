package net.tutla.manhuntPlus;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.tutla.manhuntPlus.util.ServerUtil;

public class ManhuntPlus implements ModInitializer {

    @Override
    public void onInitialize() {
        ServerLifecycleEvents.SERVER_STARTED.register(server -> {
            ServerUtil.server = server;
        });
        ServerLifecycleEvents.SERVER_STOPPED.register(server -> {
            ServerUtil.server = null;
        });
    }
}

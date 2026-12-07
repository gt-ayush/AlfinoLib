package me.alfie.alfinolib.datapacks;

import com.mojang.logging.LogUtils;
import me.alfie.alfinolib.datapacks.server.ServerDatapackManager;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import org.slf4j.Logger;

public final class Datapacks {

    public static final Logger LOGGER = LogUtils.getLogger();

    public static void init() {
        ServerLifecycleEvents.SERVER_STARTING.register(ServerDatapackManager::onServerStart);
        ServerLifecycleEvents.SERVER_STARTED.register(ServerDatapackManager::onServerFinished);
        ServerLifecycleEvents.END_DATA_PACK_RELOAD.register((server, resourceManager, success) -> {
            if (success) {
                ServerDatapackManager.onServerReload(server);
            }
        });
        ServerLifecycleEvents.SYNC_DATA_PACK_CONTENTS.register(ServerDatapackManager::onPlayerSync);
        ServerLifecycleEvents.SERVER_STOPPED.register(ServerDatapackManager::onServerStop);
    }
}

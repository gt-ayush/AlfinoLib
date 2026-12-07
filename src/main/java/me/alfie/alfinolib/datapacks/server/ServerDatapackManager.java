package me.alfie.alfinolib.datapacks.server;

import me.alfie.alfinolib.datapacks.*;
import me.alfie.alfinolib.networking.Networking;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;

import java.util.HashMap;
import java.util.Map;

public final class ServerDatapackManager {

    private static ServerDatapackManager INSTANCE;
    private static MinecraftServer SERVER;
    private static boolean serverStarted;

    private DataMap dataMap;

    /**
     * Gets the processed datapack data for a given key.
     * @param key the datapack key
     * @return the processed datapack data
     * @param <T> the expected return type
     */
    public static <T> T get(DatapackKey<T> key) {
        return getInstance().dataMap.get(key);
    }

    public static ServerDatapackManager getInstance() {
        if(INSTANCE == null) {
            Datapacks.LOGGER.error("Server not initialised, unable to get instance of ServerDatapackManager.");
            throw new IllegalStateException("Server not initialised!");
        }
        return INSTANCE;
    }

    public MinecraftServer getServer() {
        return SERVER;
    }

    /**Initialise the ServerDatapackManager*/
    public static void onServerStart(MinecraftServer server) {
        SERVER = server;
        INSTANCE = new ServerDatapackManager();
        serverStarted = false;
        Datapacks.LOGGER.debug("ServerDatapackManager initialised.");
    }

    /**Pull data after server loads*/
    public static void onServerFinished(MinecraftServer server) {
        Datapacks.LOGGER.debug("Server finished loading, attempting to pull datapacks...");
        pullData();
        serverStarted = true;
    }

    public static void onServerReload(MinecraftServer server) {
        if (!serverStarted) {
            return;
        }

        Datapacks.LOGGER.debug("Reloading datapacks, attempting to pull datapacks...");
        pullData();
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            sendSyncPacket(player);
        }
    }

    public static void onPlayerSync(ServerPlayer player, boolean joined) {
        if (joined && INSTANCE != null && INSTANCE.dataMap != null) {
            sendSyncPacket(player);
        }
    }

    public static void onServerStop(MinecraftServer server) {
        SERVER = null;
        INSTANCE = null;
        serverStarted = false;
        Datapacks.LOGGER.debug("ServerDatapackManager uninitialised, datapacks unloaded.");
    }

    /**
     * Pull data from each datapack and build a {@link DataMap}.
     */
    private static void pullData() {
        Map<DatapackKey<?>, Object> result = new HashMap<>();

        for (Map.Entry<DatapackKey<?>, ModDatapack<?, ?>> entry : ServerDatapackRegistry.entrySet()) {
            ModDatapack<?, ?> datapack = entry.getValue();
            result.put(entry.getKey(), datapack.getData());
            Datapacks.LOGGER.debug("Successfully pulled data for {}", datapack);
        }

        getInstance().dataMap = new DataMap(result);
        ServerDatapackUpdatedEvent.fire(getInstance().getServer());
    }

    private static void sendSyncPacket(ServerPlayer player) {
        Datapacks.LOGGER.debug("Sending sync packet to {}", player);

        Networking.sendToClient(player, new SyncClientDatapackPacket(getInstance().dataMap));
    }



}

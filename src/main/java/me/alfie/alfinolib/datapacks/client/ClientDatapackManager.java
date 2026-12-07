package me.alfie.alfinolib.datapacks.client;

import me.alfie.alfinolib.datapacks.DataMap;
import me.alfie.alfinolib.datapacks.DatapackKey;
import me.alfie.alfinolib.datapacks.Datapacks;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.Minecraft;

import java.util.HashMap;

public class ClientDatapackManager {

    private static DataMap dataMap = new DataMap(new HashMap<>());

    public static void init() {
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> onServerLeave());
    }

    public static void setDataMap(DataMap newDataMap) {
        dataMap = newDataMap;
        ClientDatapackUpdatedEvent.fire(Minecraft.getInstance().player);
    }

    public static void onServerLeave() {
        Datapacks.LOGGER.info("Client disconnected, clearing client dataMap");
        dataMap = new DataMap(new HashMap<>());
    }

    public static <T> T get(DatapackKey<T> key) {
        return dataMap.get(key);
    }
}

package me.alfie.alfinolib;

import me.alfie.alfinolib.datapacks.client.ClientDatapackManager;
import me.alfie.alfinolib.networking.Networking;
import net.fabricmc.api.ClientModInitializer;

public final class AlfinoLibClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ClientDatapackManager.init();
        Networking.initClient();
    }
}

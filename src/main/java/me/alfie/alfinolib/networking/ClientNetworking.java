package me.alfie.alfinolib.networking;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.entity.player.Player;

public final class ClientNetworking {

    private ClientNetworking() {
    }

    static <P extends NetworkPacket<P>> void registerPacket(CustomPacketPayload.Type<P> type) {
        ClientPlayNetworking.registerGlobalReceiver(type, (packet, context) ->
                context.client().execute(() -> {
                    Player player = context.client().player;
                    if (player != null) {
                        packet.exec(player);
                    }
                })
        );
    }

    static <P extends NetworkPacket<P>> void sendToServer(P packet) {
        ClientPlayNetworking.send(packet);
    }
}

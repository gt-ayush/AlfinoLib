package me.alfie.alfinolib.networking;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.entity.player.Player;

public interface NetworkPacket<P extends CustomPacketPayload> extends CustomPacketPayload {

    void exec(Player player);

}

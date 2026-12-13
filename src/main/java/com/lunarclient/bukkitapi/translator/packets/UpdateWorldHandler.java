package com.lunarclient.bukkitapi.translator.packets;

import com.lunarclient.apollo.player.v1.UpdatePlayerWorldMessage;
import com.lunarclient.bukkitapi.apollo.ProtobufPacketUtil;
import com.lunarclient.bukkitapi.nethandler.client.LCPacketUpdateWorld;
import com.lunarclient.bukkitapi.translator.PacketHandler;
import org.bukkit.entity.Player;

public class UpdateWorldHandler implements PacketHandler<LCPacketUpdateWorld> {

    @Override
    public void handle(Player viewer, LCPacketUpdateWorld packet) {
        UpdatePlayerWorldMessage message = UpdatePlayerWorldMessage.newBuilder()
                .setWorld(packet.getWorld())
                .build();

        ProtobufPacketUtil.sendPacket(viewer, message);
    }

}
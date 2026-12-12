package com.lunarclient.bukkitapi.translator.packets;

import com.lunarclient.apollo.border.v1.RemoveBorderMessage;
import com.lunarclient.bukkitapi.apollo.ProtobufPacketUtil;
import com.lunarclient.bukkitapi.nethandler.client.LCPacketWorldBorderRemove;
import com.lunarclient.bukkitapi.translator.PacketHandler;
import org.bukkit.entity.Player;

public class WorldBorderRemoveHandler implements PacketHandler<LCPacketWorldBorderRemove> {

    @Override
    public void handle(Player viewer, LCPacketWorldBorderRemove packet) {
        RemoveBorderMessage message = RemoveBorderMessage.newBuilder()
                .setId(packet.getId())
                .build();

        ProtobufPacketUtil.sendPacket(viewer, message);
    }

}

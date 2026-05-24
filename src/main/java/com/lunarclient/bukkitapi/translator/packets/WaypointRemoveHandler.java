package com.lunarclient.bukkitapi.translator.packets;

import com.lunarclient.apollo.waypoint.v1.RemoveWaypointMessage;
import com.lunarclient.bukkitapi.apollo.ProtobufPacketUtil;
import com.lunarclient.bukkitapi.nethandler.shared.LCPacketWaypointRemove;
import com.lunarclient.bukkitapi.translator.PacketHandler;
import org.bukkit.entity.Player;

public class WaypointRemoveHandler implements PacketHandler<LCPacketWaypointRemove> {

    @Override
    public void handle(Player viewer, LCPacketWaypointRemove packet) {
        RemoveWaypointMessage message = RemoveWaypointMessage.newBuilder()
                .setName(packet.getName())
                .build();

        ProtobufPacketUtil.sendPacket(viewer, message);
    }

}

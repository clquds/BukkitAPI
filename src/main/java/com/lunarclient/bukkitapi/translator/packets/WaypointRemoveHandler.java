package com.lunarclient.bukkitapi.translator.packets;

import com.google.gson.JsonObject;
import com.lunarclient.bukkitapi.apollo.JsonPacketUtil;
import com.lunarclient.bukkitapi.nethandler.shared.LCPacketWaypointRemove;
import com.lunarclient.bukkitapi.translator.PacketHandler;
import org.bukkit.entity.Player;

public class WaypointRemoveHandler implements PacketHandler<LCPacketWaypointRemove> {

    @Override
    public void handle(Player player, LCPacketWaypointRemove packet) {
        JsonObject message = new JsonObject();

        message.addProperty("@type", "type.googleapis.com/lunarclient.apollo.waypoint.v1.RemoveWaypointMessage");
        message.addProperty("name", packet.getName());

        JsonPacketUtil.sendPacket(player, message);
    }

}

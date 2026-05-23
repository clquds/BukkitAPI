package com.lunarclient.bukkitapi.translator.packets;

import com.google.gson.JsonObject;
import com.lunarclient.bukkitapi.apollo.JsonPacketUtil;
import com.lunarclient.bukkitapi.apollo.JsonUtil;
import com.lunarclient.bukkitapi.nethandler.shared.LCPacketWaypointAdd;
import com.lunarclient.bukkitapi.translator.PacketHandler;
import org.bukkit.entity.Player;

import java.awt.*;

public class WaypointAddHandler implements PacketHandler<LCPacketWaypointAdd> {

    @Override
    public void handle(Player player, LCPacketWaypointAdd packet) {
        JsonObject message = new JsonObject();

        message.addProperty("@type", "type.googleapis.com/lunarclient.apollo.waypoint.v1.DisplayWaypointMessage");
        message.addProperty("name", packet.getName());
        message.add("location", JsonUtil.createBlockLocationObject(packet.getWorld(), packet.getX(), packet.getY(), packet.getZ()));
        message.add("color", JsonUtil.createColorObject(new Color(packet.getColor())));
        message.addProperty("prevent_removal", packet.isForced());
        message.addProperty("hidden", !packet.isVisible());

        JsonPacketUtil.sendPacket(player, message);
    }

}

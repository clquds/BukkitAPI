package com.lunarclient.bukkitapi.translator.packets;

import com.lunarclient.apollo.waypoint.v1.DisplayWaypointMessage;
import com.lunarclient.bukkitapi.apollo.ProtobufPacketUtil;
import com.lunarclient.bukkitapi.apollo.ProtobufUtil;
import com.lunarclient.bukkitapi.nethandler.shared.LCPacketWaypointAdd;
import com.lunarclient.bukkitapi.translator.PacketHandler;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;

import java.awt.*;
import java.util.UUID;

public class WaypointAddHandler implements PacketHandler<LCPacketWaypointAdd> {

    @Override
    public void handle(Player viewer, LCPacketWaypointAdd packet) {
        DisplayWaypointMessage message = DisplayWaypointMessage.newBuilder()
                .setName(packet.getName())
                .setLocation(ProtobufUtil.createBlockLocationProto(new Location(getWorld(packet.getWorld()), packet.getX(), packet.getY(), packet.getZ())))
                .setColor(ProtobufUtil.createColorProto(new Color(packet.getColor())))
                .setPreventRemoval(packet.isForced())
                .setHidden(!packet.isVisible())
                .build();

        ProtobufPacketUtil.sendPacket(viewer, message);
    }

    // legacy packet used world uuid
    private World getWorld(String uuid) {
        UUID worldId = UUID.fromString(uuid);
        return Bukkit.getWorld(worldId);
    }

}

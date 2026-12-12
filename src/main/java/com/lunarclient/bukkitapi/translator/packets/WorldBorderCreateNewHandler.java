package com.lunarclient.bukkitapi.translator.packets;

import com.lunarclient.apollo.border.v1.DisplayBorderMessage;
import com.lunarclient.bukkitapi.apollo.ProtobufPacketUtil;
import com.lunarclient.bukkitapi.apollo.ProtobufUtil;
import com.lunarclient.bukkitapi.nethandler.client.LCPacketWorldBorderCreateNew;
import com.lunarclient.bukkitapi.translator.PacketHandler;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.entity.Player;

import java.awt.*;
import java.util.UUID;

public class WorldBorderCreateNewHandler implements PacketHandler<LCPacketWorldBorderCreateNew> {

    @Override
    public void handle(Player viewer, LCPacketWorldBorderCreateNew packet) {
        DisplayBorderMessage message = DisplayBorderMessage.newBuilder()
                .setId(packet.getId())
                .setWorld(getWorld(packet.getWorld()))
                .setCancelEntry(packet.isCancelsEntry())
                .setCancelExit(packet.isCancelsExit())
                .setCanShrinkOrExpand(packet.isCanShrinkExpand())
                .setColor(ProtobufUtil.createColorProto(new Color(packet.getColor())))
                .setBounds(ProtobufUtil.createCuboid2DProto(packet.getMinX(), packet.getMinZ(), packet.getMaxX(), packet.getMaxZ()))
                .build();

        ProtobufPacketUtil.sendPacket(viewer, message);
    }

    // legacy packet used world uuid
    private String getWorld(String uuid) {
        UUID worldId = UUID.fromString(uuid);
        World world = Bukkit.getWorld(worldId);

        if (world == null) return null;
        return world.getName();
    }

}

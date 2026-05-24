package com.lunarclient.bukkitapi.translator.packets;

import com.lunarclient.apollo.nametag.v1.OverrideNametagMessage;
import com.lunarclient.apollo.nametag.v1.ResetNametagMessage;
import com.lunarclient.bukkitapi.apollo.AdventureUtil;
import com.lunarclient.bukkitapi.apollo.ProtobufPacketUtil;
import com.lunarclient.bukkitapi.apollo.ProtobufUtil;
import com.lunarclient.bukkitapi.nethandler.client.LCPacketNametagsOverride;
import com.lunarclient.bukkitapi.translator.PacketHandler;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public final class NametagsOverrideHandler implements PacketHandler<LCPacketNametagsOverride> {

    @Override
    public void handle(Player viewer, LCPacketNametagsOverride packet) {
        if (packet.getTags() == null) { // handle null as reset nametag
            ResetNametagMessage message = ResetNametagMessage.newBuilder()
                    .setPlayerUuid(ProtobufUtil.createUuidProto(packet.getPlayer()))
                    .build();

            ProtobufPacketUtil.sendPacket(viewer, message);
            return;
        }

        List<String> lines = packet.getTags().stream()
                .map(Component::text)
                .map(AdventureUtil::toJson)
                .collect(Collectors.toList());

        // reverse it to match legacy api
        Collections.reverse(lines);

        OverrideNametagMessage message = OverrideNametagMessage.newBuilder()
                .setPlayerUuid(ProtobufUtil.createUuidProto(packet.getPlayer()))
                .addAllAdventureJsonLines(lines)
                .build();

        ProtobufPacketUtil.sendPacket(viewer, message);
    }

}
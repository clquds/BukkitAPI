package com.lunarclient.bukkitapi.translator.packets;

import com.lunarclient.apollo.team.v1.TeamMember;
import com.lunarclient.apollo.team.v1.UpdateTeamMembersMessage;
import com.lunarclient.bukkitapi.apollo.ProtobufPacketUtil;
import com.lunarclient.bukkitapi.apollo.ProtobufUtil;
import com.lunarclient.bukkitapi.nethandler.client.LCPacketTeammates;
import com.lunarclient.bukkitapi.translator.PacketHandler;
import org.bukkit.Location;
import org.bukkit.entity.Player;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

public class TeammatesHandler implements PacketHandler<LCPacketTeammates> {

    @Override
    public void handle(Player viewer, LCPacketTeammates packet) {
        List<TeamMember> teammates = packet.getPlayers().entrySet().stream()
                .map(entry -> {
                    UUID uuid = entry.getKey();
                    Map<String, Double> loc = entry.getValue();

                    double x = loc.get("x");
                    double y = loc.get("y");
                    double z = loc.get("z");

                    return TeamMember.newBuilder()
                            .setPlayerUuid(ProtobufUtil.createUuidProto(uuid))
                            .setLocation(ProtobufUtil.createLocationProto(new Location(viewer.getWorld(), x, y, z)))
                            .build();
                })
                .collect(Collectors.toList());

        UpdateTeamMembersMessage message = UpdateTeamMembersMessage.newBuilder()
                .addAllMembers(teammates)
                .build();

        ProtobufPacketUtil.sendPacket(viewer, message);
    }

}

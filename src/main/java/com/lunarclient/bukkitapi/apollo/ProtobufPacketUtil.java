package com.lunarclient.bukkitapi.apollo;

import com.google.protobuf.Any;
import com.google.protobuf.GeneratedMessageV3;
import com.lunarclient.bukkitapi.LunarClientAPI;
import org.bukkit.entity.Player;

public class ProtobufPacketUtil {

    public static void sendPacket(Player player, GeneratedMessageV3 message) {
        byte[] bytes = Any.pack(message).toByteArray();
        player.sendPluginMessage(LunarClientAPI.getInstance(), "lunar:apollo", bytes);
    }

}

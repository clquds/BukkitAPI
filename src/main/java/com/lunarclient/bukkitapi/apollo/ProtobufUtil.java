package com.lunarclient.bukkitapi.apollo;

import com.lunarclient.apollo.common.v1.BlockLocation;
import com.lunarclient.apollo.common.v1.Uuid;
import org.bukkit.Location;

import java.awt.*;
import java.util.UUID;

public class ProtobufUtil {

    public static Uuid createUuidProto(UUID object) {
        return Uuid.newBuilder()
                .setHigh64(object.getMostSignificantBits())
                .setLow64(object.getLeastSignificantBits())
                .build();
    }

    public static com.lunarclient.apollo.common.v1.Color createColorProto(Color object) {
        return com.lunarclient.apollo.common.v1.Color.newBuilder()
                .setColor(object.getRGB())
                .build();
    }

    public static BlockLocation createBlockLocationProto(Location location) {
        return BlockLocation.newBuilder()
                .setWorld(location.getWorld().getName())
                .setX(location.getBlockX())
                .setY(location.getBlockY())
                .setZ(location.getBlockZ())
                .build();
    }

}

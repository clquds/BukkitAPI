package com.lunarclient.bukkitapi.apollo;

import com.lunarclient.apollo.common.v1.BlockLocation;
import com.lunarclient.apollo.common.v1.Cuboid2D;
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
        return createBlockLocationProto(location.getWorld().getName(), location.getBlockX(), location.getBlockY(), location.getBlockZ());
    }

    public static BlockLocation createBlockLocationProto(String world, int x, int y, int z) {
        return BlockLocation.newBuilder()
                .setWorld(world)
                .setX(x)
                .setY(y)
                .setZ(z)
                .build();
    }

    public static Cuboid2D createCuboid2DProto(double minX, double minZ, double maxX, double maxZ) {
        return Cuboid2D.newBuilder()
                .setMinX(minX)
                .setMinZ(minZ)
                .setMaxX(maxX)
                .setMaxZ(maxZ)
                .build();
    }

    public static com.lunarclient.apollo.common.v1.Location createLocationProto(Location location) {
        return com.lunarclient.apollo.common.v1.Location.newBuilder()
                .setWorld(location.getWorld().getName())
                .setX(location.getX())
                .setY(location.getY())
                .setZ(location.getZ())
                .build();
    }

}

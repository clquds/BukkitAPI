package com.lunarclient.bukkitapi.translator;

import com.lunarclient.bukkitapi.nethandler.LCPacket;
import com.lunarclient.bukkitapi.nethandler.client.LCPacketNametagsOverride;
import com.lunarclient.bukkitapi.nethandler.client.LCPacketStaffModState;
import com.lunarclient.bukkitapi.nethandler.client.LCPacketWorldBorderCreateNew;
import com.lunarclient.bukkitapi.nethandler.client.LCPacketWorldBorderRemove;
import com.lunarclient.bukkitapi.nethandler.shared.LCPacketWaypointAdd;
import com.lunarclient.bukkitapi.nethandler.shared.LCPacketWaypointRemove;
import com.lunarclient.bukkitapi.translator.packets.*;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;

public final class PacketTranslator {

    // legacy packet class -> translator/handler class
    private static final Map<Class<? extends LCPacket>, PacketHandler<?>> handlers = new HashMap<>();

    static {
        register(LCPacketStaffModState.class, new StaffModStateHandler());
        register(LCPacketWaypointAdd.class, new WaypointAddHandler());
        register(LCPacketWaypointRemove.class, new WaypointRemoveHandler());
        register(LCPacketNametagsOverride.class, new NametagsOverrideHandler());
        register(LCPacketWorldBorderCreateNew.class, new WorldBorderCreateNewHandler());
        register(LCPacketWorldBorderRemove.class, new WorldBorderRemoveHandler());
    }

    public static <T extends LCPacket> void register(Class<T> clazz, PacketHandler<T> handler) {
        handlers.put(clazz, handler);
    }

    @SuppressWarnings("unchecked")
    public static boolean translate(Player player, LCPacket packet) {
        PacketHandler<LCPacket> handler = (PacketHandler<LCPacket>) handlers.get(packet.getClass());

        if (handler == null) {
            Bukkit.getLogger().warning("Unhandled packet: " + packet.getClass().getSimpleName());
            return false;
        }

        handler.handle(player, packet);
        return true;
    }
}

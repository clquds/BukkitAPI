package com.lunarclient.bukkitapi.translator.packets;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.lunarclient.bukkitapi.apollo.JsonPacketUtil;
import com.lunarclient.bukkitapi.translator.PacketHandler;
import com.lunarclient.bukkitapi.nethandler.client.LCPacketStaffModState;
import org.bukkit.entity.Player;

import java.util.stream.Stream;

public class StaffModStateHandler implements PacketHandler<LCPacketStaffModState> {

    @Override
    public void handle(Player player, LCPacketStaffModState packet) {
        String value = packet.isState()
                ? "type.googleapis.com/lunarclient.apollo.staffmod.v1.EnableStaffModsMessage"
                : "type.googleapis.com/lunarclient.apollo.staffmod.v1.DisableStaffModsMessage";

        // we do 1 (which is x-ray) because that's the only one that works.
        // we don't need to check the module that was enabled for now.
        JsonArray staffMods = Stream.of(1)
                .map(JsonPrimitive::new)
                .collect(JsonArray::new, JsonArray::add, JsonArray::addAll);

        JsonObject message = new JsonObject();

        message.addProperty("@type", value);
        message.add("staff_mods", staffMods);

        JsonPacketUtil.sendPacket(player, message);
    }

}

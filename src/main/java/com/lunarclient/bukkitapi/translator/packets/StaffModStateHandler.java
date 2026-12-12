package com.lunarclient.bukkitapi.translator.packets;

import com.google.protobuf.GeneratedMessageV3;
import com.lunarclient.apollo.staffmod.v1.DisableStaffModsMessage;
import com.lunarclient.apollo.staffmod.v1.EnableStaffModsMessage;
import com.lunarclient.apollo.staffmod.v1.StaffMod;
import com.lunarclient.bukkitapi.apollo.ProtobufPacketUtil;
import com.lunarclient.bukkitapi.nethandler.client.LCPacketStaffModState;
import com.lunarclient.bukkitapi.object.StaffModule;
import com.lunarclient.bukkitapi.translator.PacketHandler;
import org.bukkit.entity.Player;

public class StaffModStateHandler implements PacketHandler<LCPacketStaffModState> {

    @Override
    public void handle(Player viewer, LCPacketStaffModState packet) {
        StaffMod mod = toApolloMod(packet.getMod());

        if (mod == StaffMod.STAFF_MOD_UNSPECIFIED || mod == StaffMod.UNRECOGNIZED) {
            return;
        }

        GeneratedMessageV3 message = packet.isState()
                ? EnableStaffModsMessage.newBuilder().addStaffMods(mod).setEnabledByDefault(true).build() // legacy api had it enabled by default
                : DisableStaffModsMessage.newBuilder().addStaffMods(mod).build();

        ProtobufPacketUtil.sendPacket(viewer, message);
    }

    // currently ONLY x-ray works in legacy AND apollo. we can adjust this later if needed
    private StaffMod toApolloMod(String mod) {
        StaffModule legacy = StaffModule.valueOf(mod);

        if (legacy == StaffModule.XRAY) {
            return StaffMod.STAFF_MOD_XRAY;
        }

        return StaffMod.STAFF_MOD_UNSPECIFIED;
    }

}

package com.lunarclient.bukkitapi.translator;

import com.lunarclient.bukkitapi.nethandler.LCPacket;
import org.bukkit.entity.Player;

public interface PacketHandler<T extends LCPacket> {

    void handle(Player player, T packet);

}

package com.lunarclient.bukkitapi.apollo;

import lombok.NonNull;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;

public class AdventureUtil {

    public static String toJson(@NonNull Component component) {
        return GsonComponentSerializer.gson().serialize(component);
    }

}

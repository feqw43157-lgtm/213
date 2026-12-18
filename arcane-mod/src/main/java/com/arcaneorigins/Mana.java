package com.arcaneorigins;

import net.minecraft.world.entity.player.Player;

public final class Mana {
    private static final String KEY = "arcane_mana";

    private Mana() {
    }

    public static int get(Player player) {
        return player.getPersistentData().getInt(KEY);
    }

    public static void set(Player player, int value) {
        int max = Config.MAX_MANA.getAsInt();
        player.getPersistentData().putInt(KEY, Math.max(0, Math.min(value, max)));
    }

    public static boolean consume(Player player, int amount) {
        int mana = get(player);
        if (mana < amount) {
            return false;
        }
        set(player, mana - amount);
        return true;
    }

    public static void add(Player player, int amount) {
        set(player, get(player) + amount);
    }
}

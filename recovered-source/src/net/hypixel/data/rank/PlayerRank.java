/*
 * Decompiled with CFR 0.152.
 */
package net.hypixel.data.rank;

import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public enum PlayerRank {
    NORMAL(1),
    YOUTUBER(2),
    GAME_MASTER(3),
    ADMIN(4);

    private static final Collection<PlayerRank> VALUES;
    private static final Map<Integer, PlayerRank> BY_ID;
    private final int id;

    public static Collection<PlayerRank> getValues() {
        return VALUES;
    }

    public static Optional<PlayerRank> getById(int n) {
        return Optional.ofNullable(BY_ID.get(n));
    }

    private PlayerRank(int n2) {
        this.id = n2;
    }

    public int getId() {
        return this.id;
    }

    static {
        VALUES = Arrays.asList(PlayerRank.values());
        BY_ID = VALUES.stream().collect(Collectors.toMap(PlayerRank::getId, Function.identity()));
    }
}


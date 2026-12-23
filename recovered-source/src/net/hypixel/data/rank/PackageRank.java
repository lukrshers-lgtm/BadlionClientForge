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
public enum PackageRank {
    NONE(1),
    VIP(2),
    VIP_PLUS(3),
    MVP(4),
    MVP_PLUS(5);

    private static final Collection<PackageRank> VALUES;
    private static final Map<Integer, PackageRank> BY_ID;
    private final int id;

    public static Collection<PackageRank> getValues() {
        return VALUES;
    }

    public static Optional<PackageRank> getById(int n) {
        return Optional.ofNullable(BY_ID.get(n));
    }

    private PackageRank(int n2) {
        this.id = n2;
    }

    public int getId() {
        return this.id;
    }

    static {
        VALUES = Arrays.asList(PackageRank.values());
        BY_ID = VALUES.stream().collect(Collectors.toMap(PackageRank::getId, Function.identity()));
    }
}


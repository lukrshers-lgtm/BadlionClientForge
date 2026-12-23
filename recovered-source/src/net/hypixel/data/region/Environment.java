/*
 * Decompiled with CFR 0.152.
 */
package net.hypixel.data.region;

import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public enum Environment {
    PRODUCTION(0),
    BETA(1),
    TEST(2);

    private static final Collection<Environment> VALUES;
    private static final Map<Integer, Environment> BY_ID;
    private final int id;

    public static Collection<Environment> getValues() {
        return VALUES;
    }

    public static Optional<Environment> getById(int n) {
        return Optional.ofNullable(BY_ID.get(n));
    }

    private Environment(int n2) {
        this.id = n2;
    }

    public int getId() {
        return this.id;
    }

    static {
        VALUES = Arrays.asList(Environment.values());
        BY_ID = VALUES.stream().collect(Collectors.toMap(Environment::getId, Function.identity()));
    }
}


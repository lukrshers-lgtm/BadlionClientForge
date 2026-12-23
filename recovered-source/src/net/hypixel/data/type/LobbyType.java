/*
 * Decompiled with CFR 0.152.
 */
package net.hypixel.data.type;

import java.util.Arrays;
import java.util.Collection;
import net.badlion.a.C02744_aBO;
import net.hypixel.data.type.ServerType;

@C02744_aBO
public enum LobbyType implements ServerType
{
    MAIN("Main Lobby"),
    TOURNAMENT("Tournament Hall");

    private static final Collection<LobbyType> VALUES;
    private final String name;

    public static Collection<LobbyType> getValues() {
        return VALUES;
    }

    private LobbyType(String string2) {
        this.name = string2;
    }

    @Override
    public String getName() {
        return this.name;
    }

    static {
        VALUES = Arrays.asList(LobbyType.values());
    }
}


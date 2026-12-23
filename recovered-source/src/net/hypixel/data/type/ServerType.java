/*
 * Decompiled with CFR 0.152.
 */
package net.hypixel.data.type;

import java.util.Optional;
import net.hypixel.data.type.GameType;
import net.hypixel.data.type.LobbyType;

public interface ServerType {
    public String name();

    public String getName();

    public static Optional<ServerType> valueOf(String string) {
        try {
            return Optional.of(GameType.valueOf(string));
        }
        catch (IllegalArgumentException illegalArgumentException) {
            try {
                return Optional.of(LobbyType.valueOf(string));
            }
            catch (IllegalArgumentException illegalArgumentException2) {
                return Optional.empty();
            }
        }
    }
}


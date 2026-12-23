/*
 * Decompiled with CFR 0.152.
 */
package net.hypixel.modapi.error;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import net.badlion.a.C02744_aBO;
import net.hypixel.modapi.error.ErrorReason;

@C02744_aBO
public enum BuiltinErrorReason implements ErrorReason
{
    DISABLED(1),
    INTERNAL_SERVER_ERROR(2),
    RATE_LIMITED(3),
    INVALID_PACKET_VERSION(4),
    NO_LONGER_SUPPORTED(5);

    private static final Map<Integer, BuiltinErrorReason> BY_ID;
    private final int id;

    static BuiltinErrorReason getById(int n) {
        return BY_ID.get(n);
    }

    private BuiltinErrorReason(int n2) {
        this.id = n2;
    }

    @Override
    public int getId() {
        return this.id;
    }

    static {
        BY_ID = Arrays.stream(BuiltinErrorReason.values()).collect(Collectors.toMap(BuiltinErrorReason::getId, Function.identity()));
    }
}


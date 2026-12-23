/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public enum C02429_VS {
    NONE(-1),
    LINEAR(9729),
    EXP(2048),
    EXP2(2049);

    private final int capabilityId;

    private C02429_VS(int n2) {
        this.capabilityId = n2;
    }

    public int getCapabilityId() {
        return this.capabilityId;
    }

    public static C02429_VS fromCapabilityId(int n) {
        switch (n) {
            case 9729: {
                return LINEAR;
            }
            case 2048: {
                return EXP;
            }
            case 2049: {
                return EXP2;
            }
        }
        throw new RuntimeException("Unexpected fog capability " + n);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C03128_aIb {
    private UUID disconnectUuid;
    private String state;

    public UUID bzk() {
        return this.disconnectUuid;
    }

    public String getState() {
        return this.state;
    }

    public boolean bzl() {
        return "KICKED".equals(this.state);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02367_UJ;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05254_fy
extends Event {
    private final C02367_UJ qw;

    public C05254_fy(C02367_UJ c02367_UJ) {
        super(C06391_a.PLAYER_TELEPORT);
        this.qw = c02367_UJ;
    }

    public C02367_UJ kw() {
        return this.qw;
    }
}


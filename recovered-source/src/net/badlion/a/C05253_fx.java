/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02367_UJ;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05253_fx
extends Event {
    private C02367_UJ rl;
    private boolean rm;
    private boolean critical;

    public C05253_fx(C02367_UJ c02367_UJ, boolean bl, boolean bl2) {
        super(C06391_a.PLAYER_HIT_ENTITY);
        this.rl = c02367_UJ;
        this.rm = bl;
        this.critical = bl2;
    }

    public C02367_UJ lu() {
        return this.rl;
    }

    public boolean isCritical() {
        return this.critical;
    }

    public boolean lv() {
        return this.rm;
    }
}


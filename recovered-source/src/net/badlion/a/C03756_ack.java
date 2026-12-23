/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02744_aBO;
import net.badlion.a.C03751_acf;
import net.badlion.a.C03752_acg;
import net.badlion.a.C03753_ach;

@C02744_aBO
public class C03756_ack
extends C03753_ach {
    private C03752_acg sessionKey;
    private long keepAliveRate;
    private long tipWaveRate;
    private long tipCycleRate;

    public C03756_ack() {
    }

    public C03756_ack(boolean bl) {
        super(bl);
    }

    public C03752_acg asG() {
        return this.sessionKey;
    }

    public long asH() {
        return this.keepAliveRate;
    }

    public long asI() {
        return this.tipWaveRate;
    }

    public long asJ() {
        return this.tipCycleRate;
    }

    @Override
    public C03751_acf asE() {
        return C03751_acf.LOGIN;
    }
}


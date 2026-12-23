/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02423_VM;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05222_fS
extends Event {
    private final C02423_VM rI;

    public C05222_fS(C02423_VM c02423_VM) {
        super(C06391_a.SWITCH_ACCOUNT);
        this.rI = c02423_VM;
    }

    public C02423_VM lT() {
        return this.rI;
    }
}


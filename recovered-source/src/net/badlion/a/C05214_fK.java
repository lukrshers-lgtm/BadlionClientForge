/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02444_Vh;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05214_fK
extends Event {
    private final C02444_Vh rt;
    private final C02444_Vh itemStack;
    private final int slot;
    private final int ru;

    public C05214_fK(C02444_Vh c02444_Vh, C02444_Vh c02444_Vh2, int n, int n2) {
        super(C06391_a.SERVER_SET_SLOT);
        this.rt = c02444_Vh;
        this.itemStack = c02444_Vh2;
        this.slot = n;
        this.ru = n2;
    }

    public C02444_Vh lA() {
        return this.rt;
    }

    public C02444_Vh lB() {
        return this.itemStack;
    }

    public int slot() {
        return this.slot;
    }

    public int lC() {
        return this.ru;
    }

    public boolean lD() {
        return this.ru == -1 || this.ru == -2 || this.ru == 0;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02364_UG;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02566_Xx;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05226_fW
extends Event {
    private final C02554_Xl blockPos;
    private final C02566_Xx rM;
    private final C02364_UG rN;

    public C05226_fW(C02554_Xl c02554_Xl, C02566_Xx c02566_Xx, C02364_UG c02364_UG) {
        super(C06391_a.USE_ITEM);
        this.blockPos = c02554_Xl;
        this.rM = c02566_Xx;
        this.rN = c02364_UG;
    }

    public C02554_Xl kx() {
        return this.blockPos;
    }

    public C02566_Xx lW() {
        return this.rM;
    }

    public C02364_UG lX() {
        return this.rN;
    }
}


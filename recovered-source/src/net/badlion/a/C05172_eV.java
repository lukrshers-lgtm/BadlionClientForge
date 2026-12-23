/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02367_UJ;
import net.badlion.a.C03210_aKD;
import net.badlion.a.C05125_db;
import net.badlion.a.C05173_eW;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05172_eV
extends Event {
    private final C02367_UJ qw;
    private final int qJ;
    private final int qK;

    public C05172_eV(C02367_UJ c02367_UJ, int n, int n2) {
        super(C06391_a.ENTITY_ADDED);
        this.qw = c02367_UJ;
        this.qJ = n;
        this.qK = n2;
        if (C03210_aKD.bEz() && c02367_UJ != null) {
            C05125_db.jp.b(new C05173_eW(this, c02367_UJ), 0L);
        }
    }

    public C02367_UJ kw() {
        return this.qw;
    }

    public int kK() {
        return this.qJ;
    }

    public int kL() {
        return this.qK;
    }
}


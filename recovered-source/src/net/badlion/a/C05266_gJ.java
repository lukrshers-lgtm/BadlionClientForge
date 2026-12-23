/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05125_db;
import net.badlion.a.C05270_gN;
import net.badlion.clientcommon.util.C06939_aY;

public final class C05266_gJ
extends C06939_aY<String>
implements C05270_gN {
    private final String key;
    private final String domain;
    private final String tg;
    private final boolean th;
    private final boolean ti;
    private final boolean tj;
    private final boolean tk;
    private final boolean tl;

    public C05266_gJ(String string, String string2, String string3, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5) {
        this.key = string;
        this.domain = string2;
        this.tg = string3;
        this.th = bl;
        this.ti = bl2;
        this.tj = bl3;
        this.tk = bl4;
        this.tl = bl5;
    }

    @Override
    protected String run() {
        return C05125_db.jl.a(this.key, this.domain, this.tg, this.th, this.ti, this.tj, this.tk, this.tl);
    }

    @Override
    public String nz() {
        return (String)this.get();
    }
}


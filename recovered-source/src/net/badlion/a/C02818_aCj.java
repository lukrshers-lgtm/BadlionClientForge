/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02474_WK;
import net.badlion.a.C02809_aCa;
import net.badlion.a.C02813_aCe;
import net.badlion.a.C05125_db;

public class C02818_aCj
extends C02813_aCe {
    private final C02474_WK csl;
    private String csm;

    public C02818_aCj(C02809_aCa c02809_aCa, String string, String string2, String string3) {
        super(c02809_aCa, string, string2);
        this.csl = string2.contains("INSIDER") ? C05125_db.jd.dY("blc/textures/gui/premium/" + string3) : C05125_db.jd.dY("blc/textures/slideout/mods/chatui/flags/" + string3);
        this.setHidden(true);
    }

    public void init() {
        if (this.csm != null) {
            return;
        }
        this.csm = C05125_db.jl.ad(this.channel, this.csl.ait());
    }

    public String bqj() {
        return this.csm;
    }
}


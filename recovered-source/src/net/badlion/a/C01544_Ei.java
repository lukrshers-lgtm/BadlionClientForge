/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01730_II;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05321_hL;
import net.badlion.a.C06310_zu;

public class C01544_Ei<T extends C01544_Ei<?>>
extends C01348_Ay<T> {
    private final String text;
    protected C01328_Ae<?> CF;
    protected C01331_Ah<?> adx;

    public C01544_Ei(String string, String string2) {
        this(string, string2, null);
    }

    public C01544_Ei(String string, String string2, String string3) {
        this.text = string2;
        this.bT("gsm-result-container");
        if (string != null && !string.isEmpty()) {
            this.CF = ((C01328_Ae)((C01328_Ae)new C01328_Ae(string).bT("gsm-result-icon")).bx(true)).a(C01328_Ae.N02077_a.BOTH);
            this.y(this.CF);
        }
        this.d((C06310_zu)((C01331_Ah)new C01331_Ah(string2).bT("gsm-result-text")).N(true));
        if (this.adx != null) {
            this.y(this.adx);
        }
        if (string3 != null && !string3.isEmpty()) {
            this.y((C06310_zu<?>)((C06310_zu)((C01328_Ae)((C01328_Ae)new C01328_Ae(C05272_gP.vD).bT("gsm-hover-tooltip-help-icon")).bx(true)).a(C01328_Ae.N02077_a.BOTH)).y((C06310_zu<?>)new C01730_II(string3, new String[0]).bT("hover-tooltip-text")));
        }
    }

    public String getText() {
        return this.text;
    }

    @Override
    public void onClick() {
        if (this.Hv instanceof C05321_hL) {
            C05125_db.minecraft.k((C02508_Ws)null);
        }
        super.onClick();
        this.Hv.close();
    }
}


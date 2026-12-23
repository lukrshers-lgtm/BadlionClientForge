/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C05125_db;
import net.badlion.a.C05263_gG;
import net.badlion.a.C06310_zu;

public class C06305_zp
extends C01325_Ab<C06305_zp> {
    private final C01331_Ah<?> CG;
    private final String ED;
    private N07706_a VN;
    private String url;

    public C06305_zp(String string, String string2, N07706_a n07706_a) {
        this(string, string2, n07706_a, null);
    }

    public C06305_zp(String string, String string2, N07706_a n07706_a, String string3) {
        this.VN = n07706_a;
        this.ED = string;
        this.url = string3;
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        this.CG = (C01331_Ah)new C01331_Ah(string2).bT("alert-message");
        c06310_zuArray[0] = this.CG;
        ((C06305_zp)this.bT("alert")).d(c06310_zuArray);
        if (string != null && !string.isEmpty()) {
            this.bT(string + "-alert");
            this.CG.bT(string + "-alert-message");
        }
        this.AL();
        this.a(C01856_Kc.CURSOR_TYPE, C01856_Kc.MOUSE_CLICK);
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (this.url != null && this.H(n, n2)) {
            C05125_db.minecraft.dI(this.url);
            return true;
        }
        return super.m(n, n2, n3);
    }

    @Override
    public C05263_gG.N06624_a B(int n, int n2) {
        if (this.url != null && this.H(n, n2)) {
            return C05263_gG.N06624_a.HAND;
        }
        return super.B(n, n2);
    }

    public C06305_zp a(N07706_a n07706_a) {
        this.AK();
        this.VN = n07706_a;
        this.AL();
        this.AM();
        return this;
    }

    public C06305_zp bR(String string) {
        this.CG.ca(string);
        return this;
    }

    public C06305_zp bS(String string) {
        this.url = string;
        return this;
    }

    public C06305_zp ao(float f2) {
        this.CG.aa(f2);
        if (this.CG.isRegistered()) {
            this.CG.bm(true);
        }
        return this;
    }

    private void AK() {
        this.bU("alert-" + this.VN.classSuffix);
        this.CG.bU("alert-message-" + this.VN.classSuffix);
        if (this.ED != null && !this.ED.isEmpty()) {
            this.bU(this.ED + "-alert-" + this.VN.classSuffix);
            this.CG.bU(this.ED + "-alert-message-" + this.VN.classSuffix);
        }
    }

    private void AL() {
        this.bT("alert-" + this.VN.classSuffix);
        this.CG.bT("alert-message-" + this.VN.classSuffix);
        if (this.ED != null && !this.ED.isEmpty()) {
            this.bT(this.ED + "-alert-" + this.VN.classSuffix);
            this.CG.bT(this.ED + "-alert-message-" + this.VN.classSuffix);
        }
    }

    private void AM() {
        this.nx();
        this.CG.nx();
    }

    public static enum N07706_a {
        SUCCESS("success"),
        INFO("info"),
        ERROR("error"),
        WARNING("warning");

        private final String classSuffix;

        private N07706_a(String string2) {
            this.classSuffix = string2;
        }
    }
}


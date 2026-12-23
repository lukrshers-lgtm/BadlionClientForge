/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02573_YD;
import net.badlion.a.C02610_Yo;
import net.badlion.a.C02625_ZC;
import net.badlion.a.C02640_ZR;
import net.badlion.a.C02672_Zx;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C05125_db;
import net.badlion.a.C05304_gv;

@Deprecated
public class C02671_Zw
extends C05125_db {
    public C05304_gv kE;
    private C02573_YD kQ;

    public C02671_Zw(C02749_aBT c02749_aBT) {
        super(new C02640_ZR(), c02749_aBT, false);
        C05125_db.je = new C02625_ZC();
        C05125_db.jl = new C02672_Zx();
    }

    @Override
    public C05304_gv fD() {
        return this.kE;
    }

    @Override
    public C02573_YD getModProfileManager() {
        if (this.kQ == null) {
            this.kQ = new C02573_YD(new C02610_Yo());
        }
        return this.kQ;
    }
}


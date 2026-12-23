/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.tuple.Pair
 */
package net.badlion.a;

import net.badlion.a.C01312_AO;
import net.badlion.a.C01343_At;
import net.badlion.a.C01570_FH;
import net.badlion.a.C02583_YN;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.apache.commons.lang3.tuple.Pair;

public class C04892_ayG
implements C02583_YN {
    private final String cnW;
    private final String cnX;
    private final C01343_At.N02094_a cnY;
    private final C01343_At.N02094_a cnZ;

    public C04892_ayG(String string, C01343_At.N02094_a n02094_a, String string2, C01343_At.N02094_a n02094_a2) {
        this.cnW = string;
        this.cnX = string2;
        this.cnY = n02094_a;
        this.cnZ = n02094_a2;
    }

    @Override
    public Pair<String, C06310_zu<?>> a(C02613_Yr c02613_Yr, float f2) {
        C06309_zt c06309_zt = (C06309_zt)new C06309_zt().bT("mod-option-double-button-container");
        c06309_zt.d(new C06310_zu[]{((C01312_AO)new C01312_AO(this.cnW).bT("mod-option-button")).f(this.cnY), ((C01312_AO)new C01312_AO(this.cnX).bT("mod-option-button")).f(this.cnZ)});
        C01570_FH c01570_FH = new C01570_FH(f2, "", (String)null, c06309_zt);
        return Pair.of((Object)(this.cnW + " " + this.cnX), (Object)c01570_FH);
    }
}


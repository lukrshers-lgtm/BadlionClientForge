/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Comparator;
import net.badlion.a.C02438_Vb;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04199_alC;
import net.badlion.a.C04233_alk;
import net.badlion.a.C04246_alx;
import net.badlion.a.C04463_aqB;
import net.badlion.a.C04467_aqF;
import net.badlion.a.C05125_db;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;

public class C04465_aqD
extends C06223_yM {
    private final C06309_zt bOP;
    private String bOQ;
    private int bOR;

    public C04465_aqD(String string) {
        this.bOQ = string;
        this.bQ("skyblock-spiritleap-overlay");
        this.bOP = (C06309_zt)new C06309_zt().bT("spirit-leap-buttons-container");
        this.p(this.bOP);
        C04246_alx c04246_alx = C04083_ait.bhE.aJB().orElse(null);
        if (c04246_alx != null) {
            C04233_alk c04233_alk = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().aCK().fx(1);
            this.p(new C04463_aqB(c04246_alx, c04233_alk, c04199_alC -> this.jr(c04199_alC.fs(false))));
        }
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        this.aWH();
    }

    private void aWH() {
        if (!C04083_ait.bhE.aJB().isPresent()) {
            return;
        }
        C04246_alx c04246_alx = C04083_ait.bhE.aJB().get();
        this.bOP.Bj().Bi();
        this.bOP.Bi();
        this.bOR = 0;
        ArrayList<C04467_aqF> arrayList = new ArrayList<C04467_aqF>();
        for (C04199_alC object : c04246_alx.aKP()) {
            if (object.lb()) continue;
            if (!object.isDead() && object.aJE() != null) {
                ++this.bOR;
            }
            C04467_aqF c04467_aqF = new C04467_aqF(object, object.fs(false).equals(this.bOQ));
            arrayList.add(c04467_aqF);
            c04467_aqF.f(() -> this.jr(object.fs(false)));
        }
        arrayList.sort(Comparator.comparing(C04467_aqF::getName));
        for (C04467_aqF c04467_aqF : arrayList) {
            this.bOP.y(c04467_aqF);
        }
        this.bOP.Bl();
    }

    private void jr(String string) {
        if (C05125_db.minecraft.UT() == null || C05125_db.minecraft.UQ() == null || C05125_db.minecraft.UQ().Zi() == null) {
            return;
        }
        C02438_Vb c02438_Vb = C05125_db.minecraft.UQ().Zi();
        for (int i = 0; i < c02438_Vb.ZW(); ++i) {
            String string2;
            C02444_Vh c02444_Vh = c02438_Vb.cJ(i);
            if (c02444_Vh.isEmpty() || !c02444_Vh.aaH() || !(string2 = C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName())).equals(string) && !string2.endsWith(" " + string)) continue;
            C05125_db.minecraft.UT().dp(i);
            return;
        }
    }

    @Override
    public void Y(boolean bl) {
        C05125_db.minecraft.UQ().Zp();
    }

    public void KO() {
        if (!C04083_ait.bhE.aJB().isPresent()) {
            return;
        }
        C04246_alx c04246_alx = C04083_ait.bhE.aJB().get();
        int n = 0;
        for (C04199_alC c04199_alC : c04246_alx.aKP()) {
            if (c04199_alC.lb() || c04199_alC.isDead() || c04199_alC.aJE() == null) continue;
            ++n;
        }
        if (n != this.bOR) {
            this.aWH();
        }
    }

    public void js(String string) {
        this.bOQ = string;
        this.aWH();
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01813_Jm;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04612_ass;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05691_oK
extends C06223_yM {
    private final C06310_zu<?> Jb;
    private final C01331_Ah Jc;
    private final C01331_Ah Jd;
    private final C01331_Ah Je;
    private C01331_Ah Jf;
    private C01331_Ah Jg;
    private C01331_Ah Jh;
    private final C04617_asx currentLocation;
    private final boolean Ji = C04617_asx.isInTheRift();

    public C05691_oK() {
        this.currentLocation = C04617_asx.getCurrentLocation();
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[1];
        this.Jb = new C01325_Ab().bT("sba-bottom-info-bar-container");
        c06310_zuArray2[0] = this.Jb;
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("full-screen-anchor-corners")).d(c06310_zuArray2);
        this.c(c06310_zuArray);
        if (this.uK()) {
            C06310_zu[] c06310_zuArray3 = new C06310_zu[2];
            c06310_zuArray3[0] = (C06310_zu)((C01328_Ae)new C01328_Ae(C05272_gP.ym).bT("sba-bottom-info-bar-left-icon")).p(29.0f, 27.0f);
            this.Jf = (C01331_Ah)((C01331_Ah)new C01331_Ah(this.uE()).bT("sba-bottom-info-bar-left-text")).a(new C01813_Jm(new C02797_aCO(-65536), C01739_IR.N02514_a.NORMAL, true));
            c06310_zuArray3[1] = this.Jf;
            this.Jb.d(c06310_zuArray3);
        }
        if (!this.Ji) {
            C06310_zu[] c06310_zuArray4 = new C06310_zu[2];
            c06310_zuArray4[0] = (C06310_zu)((C01328_Ae)new C01328_Ae(C05272_gP.yn).bT("sba-bottom-info-bar-left-icon")).p(24.0f, 28.0f);
            this.Jg = (C01331_Ah)((C01331_Ah)new C01331_Ah(this.uF()).bT("sba-bottom-info-bar-left-text")).a(new C01813_Jm(new C02797_aCO(-13828352), C01739_IR.N02514_a.NORMAL, true));
            c06310_zuArray4[1] = this.Jg;
            this.Jb.d(c06310_zuArray4);
        }
        C06310_zu[] c06310_zuArray5 = new C06310_zu[2];
        c06310_zuArray5[0] = (C06310_zu)((C01328_Ae)new C01328_Ae(C05272_gP.yo).bT("sba-bottom-info-bar-left-icon")).p(26.0f, 32.0f);
        this.Jc = (C01331_Ah)((C01331_Ah)new C01331_Ah(this.uG()).bT("sba-bottom-info-bar-left-text")).a(new C01813_Jm(new C02797_aCO(-14366977), C01739_IR.N02514_a.NORMAL, true));
        c06310_zuArray5[1] = this.Jc;
        this.Jb.d(c06310_zuArray5);
        if (!this.Ji) {
            C06310_zu[] c06310_zuArray6 = new C06310_zu[2];
            c06310_zuArray6[0] = (C06310_zu)((C01328_Ae)new C01328_Ae(C05272_gP.yp).bT("sba-bottom-info-bar-left-icon")).p(24.0f, 24.0f);
            this.Jh = (C01331_Ah)((C01331_Ah)new C01331_Ah(this.uH()).bT("sba-bottom-info-bar-left-text")).a(new C01813_Jm(new C02797_aCO(-8192), C01739_IR.N02514_a.NORMAL, true));
            c06310_zuArray6[1] = this.Jh;
            this.Jb.d(c06310_zuArray6);
        }
        C06310_zu[] c06310_zuArray7 = new C06310_zu[3];
        c06310_zuArray7[0] = (C06310_zu)((C01328_Ae)new C01328_Ae(C05272_gP.yq).bT("sba-bottom-info-bar-left-icon")).p(34.0f, 34.0f);
        this.Jd = (C01331_Ah)((C01331_Ah)new C01331_Ah(this.uI()).bT("sba-bottom-info-bar-left-text")).a(new C01813_Jm(new C02797_aCO(-13828352), C01739_IR.N02514_a.NORMAL, true));
        c06310_zuArray7[1] = this.Jd;
        this.Je = (C01331_Ah)((C01331_Ah)new C01331_Ah(this.uJ()).bT("sba-bottom-info-bar-right-text")).a(new C01813_Jm(C02797_aCO.afV, C01739_IR.N02514_a.NORMAL, true));
        c06310_zuArray7[2] = this.Je;
        this.Jb.d(c06310_zuArray7);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    private String uE() {
        int n = C04083_ait.bhf.aEx();
        int n2 = C04083_ait.bhf.aEz();
        int n3 = C04083_ait.bhf.aEy();
        return n + n2 + "/" + n3;
    }

    private String uF() {
        return String.valueOf(C04083_ait.bhf.aEA());
    }

    private String uG() {
        int n = C04083_ait.bhf.aEv();
        int n2 = C04083_ait.bhf.aEw();
        return n + "/" + n2;
    }

    private String uH() {
        double d2 = C04612_ass.baL();
        boolean bl = C04612_ass.baM();
        return bl ? C01883_LC.b("Piggy: {0}", d2) : C01883_LC.b("Purse: {0}", d2);
    }

    private String uI() {
        String string = null;
        if (C04617_asx.isGuesting()) {
            string = C01883_LC.b("Visiting", new Object[0]);
        } else if (C04617_asx.isInDungeon()) {
            string = C01883_LC.b("Dungeons", new Object[0]);
        } else {
            C04617_asx c04617_asx = C04617_asx.getCurrentLocation();
            if (c04617_asx != null) {
                string = c04617_asx.getScoreboardName();
            }
        }
        if (string == null) {
            string = C01883_LC.b("Unknown Location", new Object[0]);
        }
        return string;
    }

    private String uJ() {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("EEE d MMM, yyyy HH:mm");
        LocalDateTime localDateTime = LocalDateTime.now();
        return dateTimeFormatter.format(localDateTime);
    }

    private boolean uK() {
        if (this.currentLocation != null && this.currentLocation.getRiftArea() == C04617_asx.N05869_a.STILLGORE_CHATEAU) {
            return true;
        }
        return !this.Ji;
    }

    @Override
    public void tick() {
        if (this.uK()) {
            this.Jf.ca(this.uE());
        }
        if (!this.Ji) {
            this.Jg.ca(this.uF());
            this.Jh.ca(this.uH());
        }
        this.Jc.ca(this.uG());
        this.Jd.ca(this.uI());
        this.Je.ca(this.uJ());
        for (C06310_zu<?> c06310_zu : this.Jb.getChildren()) {
            c06310_zu.oA();
            c06310_zu.Bl();
        }
        this.Jb.Bl();
        super.tick();
    }
}


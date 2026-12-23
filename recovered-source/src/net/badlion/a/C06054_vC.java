/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.File;
import java.util.Iterator;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01519_EJ;
import net.badlion.a.C01685_HQ;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02752_aBW;
import net.badlion.a.C04785_awF;
import net.badlion.a.C04803_awX;
import net.badlion.a.C05125_db;
import net.badlion.a.C06055_vD;
import net.badlion.a.C06056_vE;
import net.badlion.a.C06057_vF;
import net.badlion.a.C06058_vG;
import net.badlion.a.C06059_vH;
import net.badlion.a.C06060_vI;
import net.badlion.a.C06061_vJ;
import net.badlion.a.C06062_vK;
import net.badlion.a.C06063_vL;
import net.badlion.a.C06064_vM;
import net.badlion.a.C06065_vN;
import net.badlion.a.C06066_vO;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public class C06054_vC
extends C06223_yM {
    public static final File Qf = new File(C05125_db.minecraft.UF() + "/schematics");
    @C02752_aBW
    public static final String Qg = C01883_LC.b("Export Schematic", new Object[0]);
    @C02752_aBW
    public static final String Qh = C01883_LC.b("Save Selection As Schematic", new Object[0]);
    private final C01519_EJ Qi;
    private final C01519_EJ Qj;
    private final C01519_EJ Qk;
    private final C01519_EJ Ql;
    private final C01519_EJ Qm;
    private final C01519_EJ Qn;
    private final C01312_AO<?> Qo;
    private final C01312_AO<?> Qp;
    private String filename;
    private final C01518_EI<?> Qq;
    private String format;
    private Iterator<String> Qr;

    public C06054_vC() {
        this.aM(true);
        this.Qr = null;
        this.format = this.xp();
        this.filename = "";
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[3];
        C06310_zu[] c06310_zuArray3 = new C06310_zu[2];
        c06310_zuArray3[0] = ((C01312_AO)((C01312_AO)new C01312_AO(C01883_LC.b("Red Point", new Object[0])).bT("schematica-menu-export-button")).bT("schematica-menu-export-red-point-button")).f(new C06055_vD(this));
        C06310_zu[] c06310_zuArray4 = new C06310_zu[3];
        this.Qi = (C01519_EJ)new C01519_EJ("X", new C06059_vH(this)).cl(String.valueOf(C04785_awF.ckY.getX())).Bc();
        c06310_zuArray4[0] = this.Qi;
        this.Qj = (C01519_EJ)new C01519_EJ("Y", new C06060_vI(this)).cl(String.valueOf(C04785_awF.ckY.getY())).Bc();
        c06310_zuArray4[1] = this.Qj;
        this.Qk = (C01519_EJ)new C01519_EJ("Z", new C06061_vJ(this)).cl(String.valueOf(C04785_awF.ckY.getZ())).Bc();
        c06310_zuArray4[2] = this.Qk;
        c06310_zuArray3[1] = ((C06309_zt)new C06309_zt().bT("schematica-menu-export-point-numbers-container")).d(c06310_zuArray4);
        c06310_zuArray2[0] = ((C06309_zt)new C06309_zt().bT("schematica-menu-export-point-container")).d(c06310_zuArray3);
        C06310_zu[] c06310_zuArray5 = new C06310_zu[2];
        c06310_zuArray5[0] = ((C01312_AO)((C01312_AO)new C01312_AO(C01883_LC.b("Blue Point", new Object[0])).bT("schematica-menu-export-button")).bT("schematica-menu-export-blue-point-button")).f(new C06062_vK(this));
        C06310_zu[] c06310_zuArray6 = new C06310_zu[3];
        this.Ql = (C01519_EJ)new C01519_EJ("X", new C06063_vL(this)).cl(String.valueOf(C04785_awF.ckZ.getX())).Bc();
        c06310_zuArray6[0] = this.Ql;
        this.Qm = (C01519_EJ)new C01519_EJ("Y", new C06064_vM(this)).cl(String.valueOf(C04785_awF.ckZ.getY())).Bc();
        c06310_zuArray6[1] = this.Qm;
        this.Qn = (C01519_EJ)new C01519_EJ("Z", new C06065_vN(this)).cl(String.valueOf(C04785_awF.ckZ.getZ())).Bc();
        c06310_zuArray6[2] = this.Qn;
        c06310_zuArray5[1] = ((C01325_Ab)new C01325_Ab().bT("schematica-menu-export-point-numbers-container")).d(c06310_zuArray6);
        c06310_zuArray2[1] = ((C06309_zt)new C06309_zt().bT("schematica-menu-export-point-container")).d(c06310_zuArray5);
        C06310_zu[] c06310_zuArray7 = new C06310_zu[5];
        c06310_zuArray7[0] = new C01331_Ah(Qh).bT("schematica-menu-export-save-title");
        this.Qp = (C01312_AO)((C01312_AO)new C01312_AO(C01883_LC.b("Format: Alpha (standard)", new Object[0])).bT("schematica-menu-export-save-button")).f(new C06066_vO(this));
        c06310_zuArray7[1] = this.Qp;
        this.Qq = (C01518_EI)new C01518_EI(C01883_LC.b("File Name", new Object[0]), (C07049_cx<String>)new C06056_vE(this)).bT("schematica-menu-export-save-input-field");
        c06310_zuArray7[2] = this.Qq;
        this.Qo = (C01312_AO)((C01312_AO)new C01312_AO(C04785_awF.ckV ? C01883_LC.b("Hide Selection", new Object[0]) : C01883_LC.b("Show Selection", new Object[0])).bT("schematica-menu-export-save-button")).f(new C06057_vF(this));
        c06310_zuArray7[3] = this.Qo;
        c06310_zuArray7[4] = ((C01312_AO)((C01312_AO)new C01312_AO(C01883_LC.b("Save", new Object[0])).bT("schematica-menu-export-save-button")).bT("schematica-menu-export-save-button-save")).f(new C06058_vG(this));
        c06310_zuArray2[2] = ((C01325_Ab)new C01325_Ab().bT("schematica-menu-export-save-container")).d(c06310_zuArray7);
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("schematica-menu-export-container")).d(c06310_zuArray2);
        C01685_HQ c01685_HQ = (C01685_HQ)new C01685_HQ(Qg, C01883_LC.translate("Export a part of the world to schematic", new Object[0])).d(c06310_zuArray);
        this.p(c01685_HQ);
        this.zy().v(c01685_HQ);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    private String xp() {
        if (this.Qr == null) {
            assert (C04803_awX.clr.size() > 0) : C01883_LC.b("No formats are defined!", new Object[0]);
            assert (C04803_awX.clr.containsKey(C04803_awX.cls)) : C01883_LC.b("The default format does not exist!", new Object[0]);
            this.Qr = C04803_awX.clr.keySet().iterator();
            while (!this.Qr.next().equals(C04803_awX.cls)) {
            }
            return C04803_awX.cls;
        }
        if (!this.Qr.hasNext()) {
            this.Qr = C04803_awX.clr.keySet().iterator();
        }
        return this.Qr.next();
    }

    static /* synthetic */ C01519_EJ a(C06054_vC c06054_vC) {
        return c06054_vC.Qi;
    }

    static /* synthetic */ C01519_EJ b(C06054_vC c06054_vC) {
        return c06054_vC.Qj;
    }

    static /* synthetic */ C01519_EJ c(C06054_vC c06054_vC) {
        return c06054_vC.Qk;
    }

    static /* synthetic */ C01519_EJ d(C06054_vC c06054_vC) {
        return c06054_vC.Ql;
    }

    static /* synthetic */ C01519_EJ e(C06054_vC c06054_vC) {
        return c06054_vC.Qm;
    }

    static /* synthetic */ C01519_EJ f(C06054_vC c06054_vC) {
        return c06054_vC.Qn;
    }

    static /* synthetic */ String a(C06054_vC c06054_vC, String string) {
        c06054_vC.format = string;
        return c06054_vC.format;
    }

    static /* synthetic */ String g(C06054_vC c06054_vC) {
        return c06054_vC.xp();
    }

    static /* synthetic */ String h(C06054_vC c06054_vC) {
        return c06054_vC.format;
    }

    static /* synthetic */ C01312_AO i(C06054_vC c06054_vC) {
        return c06054_vC.Qp;
    }

    static /* synthetic */ String b(C06054_vC c06054_vC, String string) {
        c06054_vC.filename = string;
        return c06054_vC.filename;
    }

    static /* synthetic */ C01312_AO j(C06054_vC c06054_vC) {
        return c06054_vC.Qo;
    }

    static /* synthetic */ String k(C06054_vC c06054_vC) {
        return c06054_vC.filename;
    }

    static /* synthetic */ C01518_EI l(C06054_vC c06054_vC) {
        return c06054_vC.Qq;
    }
}


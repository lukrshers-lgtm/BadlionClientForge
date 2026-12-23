/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01308_AK;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01683_HO;
import net.badlion.a.C01685_HQ;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02752_aBW;
import net.badlion.a.C04785_awF;
import net.badlion.a.C04790_awK;
import net.badlion.a.C04795_awP;
import net.badlion.a.C05125_db;
import net.badlion.a.C06077_vZ;
import net.badlion.a.C06131_wa;
import net.badlion.a.C06132_wb;
import net.badlion.a.C06134_wd;
import net.badlion.a.C06135_we;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06076_vY
extends C06223_yM {
    private static final Logger LOGGER = LogManager.getLogger(C06076_vY.class);
    @C02752_aBW
    public static final String QF = C01883_LC.b("Materials", new Object[0]);
    private final C06309_zt QG;
    private C04790_awK QH = C04790_awK.NAME_ASC;
    private final List<C04795_awP> QI;
    private String fileName = "Schematica-materials";

    public C06076_vY() {
        this.aM(true);
        this.QI = C04785_awF.ckU.getMaterials(C05125_db.minecraft.UQ(), C04785_awF.ckX, C05125_db.minecraft.kA());
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("schematica-menu-material-header")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.translate("Material", new Object[0])).bT("schematica-menu-material-label"), new C01308_AK("{0}", this.QH, C04790_awK.values(), new C06077_vZ(this), new C06131_wa(this)).bT("schematica-menu-material-button")});
        this.QG = (C06309_zt)((C06309_zt)new C06309_zt().bT("schematica-menu-material-container")).l(this.xu());
        c06310_zuArray[1] = this.QG;
        c06310_zuArray[2] = ((C01325_Ab)new C01325_Ab().bT("schematica-menu-material-footer-container")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Name", new Object[0])).f(new C06132_wb(this))).bT("schematica-menu-material-footer-button"), ((C01312_AO)new C01312_AO(C01883_LC.b("Save To File", new Object[0])).f(new C06134_wd(this))).bT("schematica-menu-material-footer-button"), ((C01312_AO)new C01312_AO(C01883_LC.b("Done", new Object[0])).f(new C06135_we(this))).bT("schematica-menu-material-footer-button")});
        C01685_HQ c01685_HQ = (C01685_HQ)new C01685_HQ(QF, C01883_LC.b("List of materials needed for schematic", new Object[0])).d(c06310_zuArray);
        this.p(c01685_HQ);
        this.zy().v(c01685_HQ);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    public void xt() {
        this.QG.rE();
        this.QG.getChildren().clear();
        this.QG.l(this.xu());
        this.QG.k(this);
        this.QG.Bl();
    }

    public List<C06310_zu<?>> xu() {
        ArrayList arrayList = new ArrayList();
        this.QH.sort(this.QI);
        for (C04795_awP c04795_awP : this.QI) {
            arrayList.add(new C01683_HO(c04795_awP));
        }
        return arrayList;
    }

    static /* synthetic */ C04790_awK a(C06076_vY c06076_vY, C04790_awK c04790_awK) {
        c06076_vY.QH = c04790_awK;
        return c06076_vY.QH;
    }

    static /* synthetic */ String a(C06076_vY c06076_vY) {
        return c06076_vY.fileName;
    }

    static /* synthetic */ String a(C06076_vY c06076_vY, String string) {
        c06076_vY.fileName = string;
        return c06076_vY.fileName;
    }

    static /* synthetic */ List b(C06076_vY c06076_vY) {
        return c06076_vY.QI;
    }

    static /* synthetic */ Logger vV() {
        return LOGGER;
    }
}


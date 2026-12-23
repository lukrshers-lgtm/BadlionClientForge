/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import net.badlion.a.C01299_AB;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01489_Dg;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01529_ET;
import net.badlion.a.C01883_LC;
import net.badlion.a.C04843_axK;
import net.badlion.a.C04849_axQ;
import net.badlion.a.C04851_axS;
import net.badlion.a.C04852_axT;
import net.badlion.a.C04886_ayA;
import net.badlion.a.C04887_ayB;
import net.badlion.a.C05125_db;
import net.badlion.a.C05794_qH;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C04937_ayz
extends C05794_qH {
    private static final C01529_ET cnN = new C04886_ayA();
    private static final C01529_ET cnO = new C04887_ayB();
    private C04852_axT Fu;
    private boolean Fv;

    public C04937_ayz(double d2, double d3, double d4) {
        super(false);
        C04851_axS c04851_axS = new C04851_axS();
        c04851_axS.B(d2);
        c04851_axS.C(d3);
        c04851_axS.D(d4);
        c04851_axS.a(new C04849_axQ());
        c04851_axS.bmp();
        C04843_axK c04843_axK = C05125_db.getInstance().getActiveModProfile().getWaypoints();
        ArrayList<C04852_axT> arrayList = new ArrayList<C04852_axT>(c04843_axK.blI());
        arrayList.add(null);
        this.Fu = arrayList.stream().filter(c04852_axT -> c04852_axT != null && c04852_axT.getName().equals(c04843_axK.lastSelectedGroupName)).findFirst().orElse(null);
        if (this.Fu == null) {
            c04843_axK.lastSelectedGroupName = null;
            this.Fu = (C04852_axT)arrayList.get(0);
        }
        this.Fv = false;
        if (this.Fu == null) {
            this.Fu = new C04852_axT();
            this.Fv = true;
            c04843_axK.lastSelectedGroupName = this.Fu.getName();
        }
        C01518_EI c01518_EI = (C01518_EI)((C06310_zu)((C01518_EI)((C01518_EI)((C01518_EI)new C01518_EI().bT("popup-menu-input-field")).f("lite-popup-menu-input-field-inner")).z(string -> {
            this.Fu.lc((String)string);
            c04843_axK.lastSelectedGroupName = this.Fu.getName();
        })).ck(this.Fu.getName())).bj(!this.Fv);
        C01331_Ah c01331_Ah = (C01331_Ah)((C01331_Ah)new C01331_Ah("<->").bT("lite-popup-menu-label")).bj(!this.Fv);
        C01518_EI c01518_EI2 = (C01518_EI)((C06310_zu)((C01518_EI)((C01518_EI)((C01518_EI)((C01518_EI)new C01518_EI().bT("popup-menu-input-field")).f("lite-popup-menu-input-field-inner")).z(string -> {
            c04843_axK.expiryDurationMS = c04843_axK.expireSetting.getTimeMS((String)string);
        })).ck(c04843_axK.expireSetting.formatTime(c04843_axK.expiryDurationMS))).c(cnN)).bj(c04843_axK.expireSetting == C04843_axK.N06151_e.NEVER);
        C01331_Ah c01331_Ah2 = (C01331_Ah)((C01331_Ah)new C01331_Ah("<->").bT("lite-popup-menu-label")).bj(c04843_axK.expireSetting == C04843_axK.N06151_e.NEVER);
        C06310_zu[] c06310_zuArray = new C06310_zu[6];
        c06310_zuArray[0] = ((C01325_Ab)new C01325_Ab().bT("lite-popup-menu-header")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.translate("Add Waypoint From Chat", new Object[0])).bT("lite-popup-menu-header-title-small"), new C01299_AB("lite-popup-menu").f(this::close)});
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        c06310_zuArray2[0] = new C01331_Ah(C01883_LC.b("Name", new Object[0])).bT("lite-popup-menu-label");
        c06310_zuArray2[1] = ((C01518_EI)((C01518_EI)((C01518_EI)new C01518_EI().bT("popup-menu-input-field")).f("lite-popup-menu-input-field-inner")).z(c04851_axS::setName)).ck(c04851_axS.getName());
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("lite-popup-menu-anchor-row")).d(c06310_zuArray2);
        c06310_zuArray[2] = ((C06309_zt)new C06309_zt().bT("lite-popup-menu-anchor-row")).d(new C06310_zu[]{(C06310_zu)((C01331_Ah)new C01331_Ah(C01883_LC.b("XYZ  ", new Object[0])).bT("lite-popup-menu-label")).P(8.0f), ((C01518_EI)((C01518_EI)((C01518_EI)((C01518_EI)new C01518_EI().bT("popup-menu-input-field")).f("lite-popup-menu-input-field-inner")).z(string -> {
            try {
                c04851_axS.B(Double.parseDouble(string));
            }
            catch (Exception exception) {
                // empty catch block
            }
        })).ck(String.valueOf(c04851_axS.getX()))).c(cnO), ((C01518_EI)((C01518_EI)((C01518_EI)((C01518_EI)new C01518_EI().bT("popup-menu-input-field")).f("lite-popup-menu-input-field-inner")).z(string -> {
            try {
                c04851_axS.C(Double.parseDouble(string));
            }
            catch (Exception exception) {
                // empty catch block
            }
        })).ck(String.valueOf(c04851_axS.getY()))).c(cnO), ((C01518_EI)((C01518_EI)((C01518_EI)((C01518_EI)new C01518_EI().bT("popup-menu-input-field")).f("lite-popup-menu-input-field-inner")).z(string -> {
            try {
                c04851_axS.D(Double.parseDouble(string));
            }
            catch (Exception exception) {
                // empty catch block
            }
        })).ck(String.valueOf(c04851_axS.lg()))).c(cnO)});
        c06310_zuArray[3] = ((C06309_zt)new C06309_zt().bT("lite-popup-menu-anchor-row")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Group", new Object[0])).bT("lite-popup-menu-label"), (C06310_zu)((C01489_Dg)new C01489_Dg<C04852_axT>(this.Fu, arrayList.toArray(new C04852_axT[0]), c04852_axT -> {
            if (c04852_axT == null) {
                this.Fv = true;
                this.Fu = new C04852_axT();
                c01518_EI.ck(this.Fu.getName());
            } else {
                this.Fv = false;
                this.Fu = c04852_axT;
            }
            c04843_axK.lastSelectedGroupName = this.Fu.getName();
            c01518_EI.bj(!this.Fv);
            c01331_Ah.bj(!this.Fv);
        }, c04852_axT -> c04852_axT == null ? C01883_LC.b("+ New Group", new Object[0]) : c04852_axT.getName()).bT("popup-menu-input-field")).K(0.4f), c01331_Ah, c01518_EI});
        c06310_zuArray[4] = ((C06309_zt)new C06309_zt().bT("lite-popup-menu-anchor-row")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Expire", new Object[0])).bT("lite-popup-menu-label"), (C06310_zu)((C01489_Dg)new C01489_Dg<C04843_axK.N06151_e>(c04843_axK.expireSetting, C04843_axK.N06151_e.values(), n06151_e -> {
            c04843_axK.expireSetting = n06151_e;
            c01518_EI2.ck("");
            c04843_axK.expiryDurationMS = -1L;
            if (n06151_e == C04843_axK.N06151_e.NEVER) {
                c01331_Ah2.bj(true);
                c01518_EI2.bj(true);
            } else {
                c01331_Ah2.bj(false);
                c01518_EI2.bj(false);
            }
        }, C04843_axK.N06151_e::getDisplay).bT("popup-menu-input-field")).K(0.4f), c01331_Ah2, c01518_EI2});
        c06310_zuArray[5] = ((C01325_Ab)new C01325_Ab().bT("lite-popup-menu-footer")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Add Waypoint", new Object[0])).c("lite-popup-menu-btn", "lite-popup-confirm")).f(() -> {
            this.Fu.a(c04851_axS);
            if (c04843_axK.expireSetting != C04843_axK.N06151_e.NEVER) {
                c04851_axS.aq(System.currentTimeMillis() + c04843_axK.expiryDurationMS);
            }
            if (this.Fv) {
                c04843_axK.blI().add(this.Fu);
            }
            this.close();
        })});
        Object t = ((C01325_Ab)new C01325_Ab().bT("lite-popup-menu")).d(c06310_zuArray);
        this.p((C06310_zu<?>)t);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }
}


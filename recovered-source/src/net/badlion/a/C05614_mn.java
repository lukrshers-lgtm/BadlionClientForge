/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.ArrayList;
import net.badlion.a.C01299_AB;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01489_Dg;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01883_LC;
import net.badlion.a.C04843_axK;
import net.badlion.a.C04851_axS;
import net.badlion.a.C04852_axT;
import net.badlion.a.C05125_db;
import net.badlion.a.C05794_qH;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05614_mn
extends C05794_qH {
    private C04852_axT Fu;
    private boolean Fv;

    public C05614_mn(C04851_axS c04851_axS) {
        super(false);
        C04843_axK c04843_axK = C05125_db.getInstance().getActiveModProfile().getWaypoints();
        ArrayList<C04852_axT> arrayList = new ArrayList<C04852_axT>(c04843_axK.blI());
        arrayList.add(null);
        this.Fu = (C04852_axT)arrayList.get(0);
        this.Fv = false;
        if (this.Fu == null) {
            this.Fu = new C04852_axT();
            this.Fv = true;
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = new C01331_Ah(C01883_LC.b("Name", new Object[0])).bT("lite-popup-menu-label");
        Object t = ((C01518_EI)((C01518_EI)((C01518_EI)new C01518_EI().bT("popup-menu-input-field")).f("lite-popup-menu-input-field-inner")).z(string -> this.Fu.lc((String)string))).ck(this.Fu.getName());
        c06310_zuArray[1] = t;
        C06309_zt c06309_zt = (C06309_zt)((C06309_zt)new C06309_zt().bT("lite-popup-menu-anchor-row")).d(c06310_zuArray);
        if (!this.Fv) {
            c06309_zt.bj(true);
        }
        C06310_zu[] c06310_zuArray2 = new C06310_zu[6];
        c06310_zuArray2[0] = ((C01325_Ab)new C01325_Ab().bT("lite-popup-menu-header")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.translate("Add Waypoint", new Object[0])).bT("lite-popup-menu-header-title-small"), new C01299_AB("lite-popup-menu").f(this::close)});
        C06310_zu[] c06310_zuArray3 = new C06310_zu[2];
        c06310_zuArray3[0] = new C01331_Ah(C01883_LC.b("Name", new Object[0])).bT("lite-popup-menu-label");
        c06310_zuArray3[1] = ((C01518_EI)((C01518_EI)((C01518_EI)new C01518_EI().bT("popup-menu-input-field")).f("lite-popup-menu-input-field-inner")).z(c04851_axS::setName)).ck(c04851_axS.getName());
        c06310_zuArray2[1] = ((C06309_zt)new C06309_zt().bT("lite-popup-menu-anchor-row")).d(c06310_zuArray3);
        c06310_zuArray2[2] = ((C06309_zt)new C06309_zt().bT("lite-popup-menu-anchor-row")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("X:", new Object[0])).bT("lite-popup-menu-label"), ((C01518_EI)((C01518_EI)((C01518_EI)new C01518_EI().bT("popup-menu-input-field")).f("lite-popup-menu-input-field-inner")).z(string -> {
            try {
                c04851_axS.B(Double.parseDouble(string));
            }
            catch (Exception exception) {
                // empty catch block
            }
        })).ck("" + c04851_axS.getX()), new C01331_Ah(C01883_LC.b("Y:", new Object[0])).bT("lite-popup-menu-label"), ((C01518_EI)((C01518_EI)((C01518_EI)new C01518_EI().bT("popup-menu-input-field")).f("lite-popup-menu-input-field-inner")).z(string -> {
            try {
                c04851_axS.C(Double.parseDouble(string));
            }
            catch (Exception exception) {
                // empty catch block
            }
        })).ck("" + c04851_axS.getY()), new C01331_Ah(C01883_LC.b("Z:", new Object[0])).bT("lite-popup-menu-label"), ((C01518_EI)((C01518_EI)((C01518_EI)new C01518_EI().bT("popup-menu-input-field")).f("lite-popup-menu-input-field-inner")).z(string -> {
            try {
                c04851_axS.D(Double.parseDouble(string));
            }
            catch (Exception exception) {
                // empty catch block
            }
        })).ck("" + c04851_axS.lg())});
        c06310_zuArray2[3] = ((C06309_zt)new C06309_zt().bT("lite-popup-menu-anchor-row")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Group", new Object[0])).bT("lite-popup-menu-label"), new C01489_Dg<C04852_axT>((C04852_axT)arrayList.get(0), (T[])arrayList.toArray(new C04852_axT[0]), c04852_axT -> {
            if (c04852_axT == null) {
                this.Fv = true;
                this.Fu = new C04852_axT();
                t.ck(this.Fu.getName());
            } else {
                this.Fv = false;
                this.Fu = c04852_axT;
            }
            c06309_zt.bj(!this.Fv);
        }, (Function<C04852_axT, String>)((Function)c04852_axT -> c04852_axT == null ? C01883_LC.b("New Group", new Object[0]) : c04852_axT.getName())).bT("popup-menu-dropdown")});
        c06310_zuArray2[4] = c06309_zt;
        c06310_zuArray2[5] = ((C01325_Ab)new C01325_Ab().bT("lite-popup-menu-footer")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Cancel", new Object[0])).bT("lite-popup-menu-btn")).f(this::close), ((C01312_AO)new C01312_AO(C01883_LC.b("Confirm", new Object[0])).c("lite-popup-menu-btn", "lite-popup-confirm")).f(() -> {
            this.Fu.a(c04851_axS);
            if (this.Fv) {
                c04843_axK.blI().add(this.Fu);
            }
            this.close();
        })});
        Object t2 = ((C01325_Ab)new C01325_Ab().bT("lite-popup-menu")).d(c06310_zuArray2);
        this.p((C06310_zu<?>)t2);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.List;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01488_Df;
import net.badlion.a.C01489_Dg;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01558_Ew;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05523_lB;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public class C01511_EB<T extends C01511_EB<?>>
extends C01558_Ew<T> {
    protected C01489_Dg<?> adL;

    public <D extends C01488_Df> C01511_EB(String string, D d2, D[] DArray, C07049_cx<D> c07049_cx, Function<D, String> function) {
        super(string, d2, DArray, c07049_cx, function);
    }

    @Override
    protected <D> void b(String string, D d2, D[] DArray, C07049_cx<D> c07049_cx, Function<D, String> function) {
        boolean bl = C05125_db.minecraft.kA() != null;
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        this.adL = (C01489_Dg)new C01489_Dg<D>(d2, DArray, c07049_cx, function).bT("lite-left-igm-dropdown");
        c06310_zuArray[0] = this.adL;
        this.BI = (C01523_EN)new C01523_EN().bT("lite-left-igm-search");
        c06310_zuArray[1] = this.BI;
        this.adI = (C01325_Ab)((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("lite-left-igm-search-container")).aH(2)).d(c06310_zuArray);
        if (bl) {
            this.adI.y((C06310_zu<?>)((C01300_AC)new C01300_AC("lite-left-igm-pencil", C05272_gP.wJ).f(() -> C05125_db.getInstance().fI().l(C05523_lB.qS()))).d(new C06310_zu[]{new C01730_II(C01883_LC.b("Enable GUI Editing", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.DOWN)}));
        }
        this.y(this.adI);
    }

    @Override
    public <D> void a(String string, D d2, D[] DArray, C07049_cx<D> c07049_cx, Function<D, String> function) {
        List<C06310_zu<?>> list = this.adI.getChildren();
        int n = list.indexOf(this.adL);
        this.adL.rE();
        list.remove(this.adL);
        this.adL = (C01489_Dg)new C01489_Dg<D>(d2, DArray, c07049_cx, function).bT("lite-left-igm-dropdown");
        this.adI.a(n, this.adL);
        this.adL.k(this.Hv);
        this.adI.Bl();
    }
}


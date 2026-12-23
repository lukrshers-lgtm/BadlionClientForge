/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.text.SimpleDateFormat;
import java.util.Locale;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01687_HS;
import net.badlion.a.C01689_HU;
import net.badlion.a.C01690_HV;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02712_aAj;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06121_wQ;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C01688_HT
extends C01325_Ab<C01688_HT> {
    private static final Logger LOGGER = LogManager.getLogger(C01688_HT.class);
    private final C06121_wQ ajV;
    private final C02712_aAj ajU;
    private final C01346_Aw ajW;
    private boolean selected = false;

    public C01688_HT(C06121_wQ c06121_wQ, C02712_aAj c02712_aAj) {
        this.ajV = c06121_wQ;
        this.ajU = c02712_aAj;
        this.a(C01856_Kc.RENDER, C01856_Kc.MOUSE_CLICK);
        C02712_aAj.N03617_a n03617_a = c02712_aAj.boY();
        String string = "";
        switch (n03617_a) {
            case APPROVED: {
                string = "hd-skin-menu-skin-info-approved";
                break;
            }
            case DENIED: {
                string = "hd-skin-menu-skin-info-denied";
            }
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("hd-skin-menu-skin-labels-container")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Name:", new Object[0])).bT("hd-skin-menu-skin-label"), new C01331_Ah(C01883_LC.b("Date:", new Object[0])).bT("hd-skin-menu-skin-label"), new C01331_Ah(C01883_LC.b("Status:", new Object[0])).bT("hd-skin-menu-skin-label"), new C01331_Ah(C01883_LC.b("Active:", new Object[0])).bT("hd-skin-menu-skin-label")});
        C06310_zu[] c06310_zuArray2 = new C06310_zu[4];
        c06310_zuArray2[0] = new C01331_Ah(c02712_aAj.getSkinName()).bT("hd-skin-menu-skin-info-text");
        c06310_zuArray2[1] = new C01331_Ah(C01883_LC.b(new SimpleDateFormat("MM/dd/yyyy").format(c02712_aAj.boW()), new Object[0])).bT("hd-skin-menu-skin-info-text");
        c06310_zuArray2[2] = ((C01331_Ah)new C01331_Ah(C01883_LC.b(n03617_a.name().charAt(0) + n03617_a.name().substring(1).toLowerCase(Locale.ROOT), new Object[0])).bT("hd-skin-menu-skin-info-text")).bT(string);
        C06310_zu[] c06310_zuArray3 = new C06310_zu[1];
        this.ajW = (C01346_Aw)new C01346_Aw(new MutableBoolean(), new C01689_HU(this)).bT("hd-skin-menu-skin-info-toggle");
        c06310_zuArray3[0] = this.ajW;
        c06310_zuArray2[3] = ((C06309_zt)new C06309_zt().bT("hd-skin-menu-skin-info-line")).d(c06310_zuArray3);
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("hd-skin-menu-skin-info-container")).d(c06310_zuArray2);
        c06310_zuArray[2] = ((C06309_zt)new C06309_zt().bT("hd-skin-menu-skin-skin-container")).d(new C06310_zu[]{new C01687_HS(c02712_aAj).bT("hd-skin-menu-skin-skin"), ((C01300_AC)new C01300_AC(C05272_gP.vk).bT("hd-skin-menu-skin-delete-icon")).f(new C01690_HV(this))});
        ((C01688_HT)this.bT("hd-skin-menu-skin-container")).d(c06310_zuArray);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        super.a(c01739_IR);
        if (this.selected) {
            C05265_gI.c(this.x, this.y, this.width, this.height, 4.0f, 4.0f, c01739_IR.HF().getColor());
        }
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        boolean bl = super.m(n, n2, n3);
        if (!bl && this.H(n, n2)) {
            this.ajV.a(this);
            return true;
        }
        return bl;
    }

    public void setSelected(boolean bl) {
        this.selected = bl;
    }

    public void cx(boolean bl) {
        this.ajW.BZ().setValue(bl);
    }

    public C02712_aAj Gg() {
        return this.ajU;
    }

    static /* synthetic */ C02712_aAj c(C01688_HT c01688_HT) {
        return c01688_HT.ajU;
    }

    static /* synthetic */ Logger eR() {
        return LOGGER;
    }

    static /* synthetic */ C06121_wQ d(C01688_HT c01688_HT) {
        return c01688_HT.ajV;
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01310_AM;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01664_Gw;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05787_qA;
import net.badlion.a.C05788_qB;
import net.badlion.a.C05833_qu;
import net.badlion.a.C05834_qv;
import net.badlion.a.C05835_qw;
import net.badlion.a.C05836_qx;
import net.badlion.a.C05837_qy;
import net.badlion.a.C05838_qz;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06241_ye;
import net.badlion.a.C06247_yk;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C05832_qt
extends C06223_yM {
    private static final Logger LOGGER = LogManager.getLogger(C05832_qt.class);
    private final List<String> Ft = new ArrayList<String>();
    private final C01664_Gw<?> Fr;
    private final C01300_AC<?> Lv;
    private final C01300_AC<?> Lw;
    private final C06309_zt Lx;
    private boolean Ly = false;
    private int Lz;

    public C05832_qt() {
        this.g(C06227_yQ.Aj());
        this.aN(true);
        this.aM(true);
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[3];
        this.Lv = ((C01300_AC)((C01300_AC)((C01300_AC)new C01300_AC("lite-advertisement-popup", C05272_gP.uX).f(new C05834_qv(this))).aH(2)).bj(true)).h(new C05833_qu(this));
        c06310_zuArray2[0] = this.Lv;
        this.Fr = ((C01664_Gw)new C01664_Gw().bT("lite-advertisement-popup-image-slider")).j(new C05835_qw(this));
        c06310_zuArray2[1] = this.Fr;
        this.Lw = ((C01300_AC)((C01300_AC)((C01300_AC)new C01300_AC("lite-advertisement-popup", C05272_gP.uY).f(new C05837_qy(this))).aH(2)).bj(true)).h(new C05836_qx(this));
        c06310_zuArray2[2] = this.Lw;
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("lite-advertisement-popup-image-slider-anchor")).d(c06310_zuArray2);
        this.Lx = (C06309_zt)new C06309_zt().bT("lite-advertisement-popup-image-sub-anchor");
        c06310_zuArray[1] = this.Lx;
        c06310_zuArray[2] = ((C06309_zt)new C06309_zt().bT("lite-advertisement-popup-image-button-anchor")).d(new C06310_zu[]{new C01312_AO("lite-advertisement-popup-exit", C01883_LC.b("Exit", new Object[0])).f(new C05838_qz(this))});
        Object t = ((C06309_zt)new C06309_zt().bT("lite-advertisement-popup-container")).d(c06310_zuArray);
        this.rD();
        this.Lx.l(this.vI());
        this.p((C06310_zu<?>)t);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    @Override
    public void tick() {
        if (this.Ly && this.Lz++ > 0 && this.Lz % 200 == 0) {
            this.Fr.a(C01664_Gw.N02436_a.FORWARD);
        }
        this.Lv.bj(this.Fr.getIndex() == 0);
        this.Lw.bj(this.Fr.getIndex() == this.Fr.Ff() - 1);
        super.tick();
    }

    @Override
    public boolean aj(int n) {
        boolean bl = super.aj(n);
        if (!bl) {
            if (n > 0) {
                this.Fr.a(C01664_Gw.N02436_a.FORWARD);
                this.Ly = false;
                return true;
            }
            if (n < 0) {
                this.Fr.a(C01664_Gw.N02436_a.BACKWARD);
                this.Ly = false;
                return true;
            }
        }
        return bl;
    }

    @Override
    public boolean p(int n, int n2, int n3) {
        boolean bl = super.p(n, n2, n3);
        if (!bl) {
            this.close(true);
        }
        return bl;
    }

    private void rD() {
        if (C06247_yk.imagePanels != null) {
            ArrayList<C06241_ye> arrayList = new ArrayList<C06241_ye>(C06247_yk.imagePanels.mainImagePanels);
            ArrayList<Object> arrayList2 = new ArrayList<Object>();
            Iterator iterator = arrayList.iterator();
            while (iterator.hasNext()) {
                C06241_ye c06241_ye = (C06241_ye)iterator.next();
                if (C05125_db.getInstance().fu().hs().contains(c06241_ye.yQ())) continue;
                arrayList2.add(c06241_ye);
                iterator.remove();
            }
            arrayList2.addAll(arrayList);
            try {
                for (C06241_ye c06241_ye : arrayList2) {
                    c06241_ye.aB(true);
                    if (c06241_ye.getTextureKey() == null) continue;
                    this.Fr.cx(c06241_ye.getTextureKey().nz());
                    this.Ft.add(c06241_ye.bC("litemainmenu"));
                }
            }
            catch (Exception exception) {
                LOGGER.warn((Object)exception);
            }
        }
    }

    private Collection<C06310_zu<?>> vI() {
        ArrayList arrayList = new ArrayList();
        int n = 0;
        while (n < this.Fr.Ff()) {
            String string = this.Fr.bn(n);
            int n2 = n++;
            arrayList.add((C06310_zu<?>)((C01310_AM)((C01348_Ay)((C01310_AM)new C01310_AM("lite-advertisement-popup").bT("lite-advertisement-popup-image-sub-image")).j(new C05788_qB(this, n2))).f(new C05787_qA(this, n2))).d(new C06310_zu[]{new C01328_Ae(string).bT("lite-advertisement-popup-image-sub-image-icon")}));
        }
        return arrayList;
    }

    @Override
    public void close(boolean bl) {
        super.close(bl);
        C06247_yk c06247_yk = C06247_yk.imagePanels;
        if (c06247_yk == null) {
            return;
        }
        for (C06241_ye c06241_ye : c06247_yk.mainImagePanels) {
            if (c06241_ye.yR()) continue;
            c06241_ye.yN();
        }
    }

    static /* synthetic */ C01300_AC a(C05832_qt c05832_qt) {
        return c05832_qt.Lv;
    }

    static /* synthetic */ C01664_Gw b(C05832_qt c05832_qt) {
        return c05832_qt.Fr;
    }

    static /* synthetic */ boolean a(C05832_qt c05832_qt, boolean bl) {
        c05832_qt.Ly = bl;
        return c05832_qt.Ly;
    }

    static /* synthetic */ List c(C05832_qt c05832_qt) {
        return c05832_qt.Ft;
    }

    static /* synthetic */ Logger qI() {
        return LOGGER;
    }

    static /* synthetic */ C01300_AC d(C05832_qt c05832_qt) {
        return c05832_qt.Lw;
    }
}


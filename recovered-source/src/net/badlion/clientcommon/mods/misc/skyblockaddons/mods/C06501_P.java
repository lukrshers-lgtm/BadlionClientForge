/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.ArrayList;
import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C01316_AS;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01855_Kb;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02501_Wl;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04364_aoI;
import net.badlion.a.C04531_arQ;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05651_nX;
import net.badlion.a.C05678_ny;
import net.badlion.a.C05685_oE;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06272_zI;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06502_Q;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06501_P
extends C06223_yM {
    private static final Logger LOGGER = LogManager.getLogger(C06501_P.class);
    private final N07981_c[] bIt = new N07981_c[]{new N07981_c(this, 0.0, -93.0, N07982_d.AROUND_INVENTORY, N07980_b.HORIZONTAL_CENTER, 7, 0), new N07981_c(this, 0.0, 93.0, N07982_d.AROUND_INVENTORY, N07980_b.HORIZONTAL_CENTER, 7, 1), new N07981_c(this, -100.0, 0.0, N07982_d.AROUND_INVENTORY, N07980_b.VERTICAL_CENTER, 7, 2), new N07981_c(this, 100.0, 0.0, N07982_d.AROUND_INVENTORY, N07980_b.VERTICAL_CENTER, 7, 3), new N07981_c(this, 20.0, 20.0, N07982_d.FROM_CORNER, N07980_b.HORIZONTAL_LEFT, 5, 4), new N07981_c(this, -20.0, 20.0, N07982_d.FROM_CORNER, N07980_b.HORIZONTAL_RIGHT, 5, 5), new N07981_c(this, 20.0, -20.0, N07982_d.FROM_CORNER, N07980_b.HORIZONTAL_LEFT, 5, 6), new N07981_c(this, -20.0, -20.0, N07982_d.FROM_CORNER, N07980_b.HORIZONTAL_RIGHT, 5, 7), new N07981_c(this, 0.5, 20.0, N07982_d.FROM_CORNER, N07980_b.HORIZONTAL_CENTER, 5, 8), new N07981_c(this, 0.5, -20.0, N07982_d.FROM_CORNER, N07980_b.HORIZONTAL_CENTER, 5, 9), new N07981_c(this, 20.0, 0.5, N07982_d.FROM_CORNER, N07980_b.VERTICAL_CENTER, 5, 10), new N07981_c(this, -20.0, 0.5, N07982_d.FROM_CORNER, N07980_b.VERTICAL_CENTER, 5, 11)};
    private boolean bIu;
    private int bIv = 0;
    private int bIw = 0;

    public C06501_P(boolean bl) {
        this.bIu = bl;
        this.bQ("skyblock-inventory-buttons");
        if (this.bIu) {
            this.zy().be(true);
        }
        this.init();
        this.aG(false);
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    @Override
    public void tick() {
        boolean bl;
        if (C05125_db.minecraft.UQ() == null || C05125_db.minecraft.UQ().Zi() == null) {
            return;
        }
        int n = C05125_db.minecraft.UQ().Zi().ZW();
        if (C05125_db.minecraft.UT() != null && C05125_db.minecraft.UT().afP()) {
            n += 100;
        }
        if (this.bIv != n) {
            this.bIv = n;
            this.aUg();
        }
        boolean bl2 = C05125_db.getInstance().fI().p(C05685_oE.class);
        boolean bl3 = C05125_db.minecraft.UT() != null && (C05125_db.minecraft.UT().afO() || C05125_db.minecraft.UT().afS());
        boolean bl4 = bl = !bl3 || bl2 || !C04617_asx.isOnSkyblock() || C05125_db.minecraft.kA() == null || C05125_db.getInstance().fI().p(C05651_nX.class) || C05125_db.getInstance().fI().p(C05678_ny.class) || !C04083_ait.bib.C(C06501_P.class);
        if (bl && C05125_db.getInstance().fI().p(C06501_P.class)) {
            C05125_db.getInstance().fI().o(C06501_P.class);
        }
        super.tick();
    }

    @Override
    public void I(int n, int n2) {
        super.I(n, n2);
        this.aUg();
    }

    @Override
    public boolean tj() {
        return true;
    }

    public void aUg() {
        for (N07981_c n07981_c : this.bIt) {
            n07981_c.aUm();
            n07981_c.aUg();
        }
    }

    public static void aUh() {
        boolean bl;
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.inventoryButtonsEnabled.isFalse()) {
            return;
        }
        if (!C04083_ait.bib.C(C06501_P.class)) {
            return;
        }
        C02508_Ws c02508_Ws = C05125_db.minecraft.UT();
        boolean bl2 = C05125_db.getInstance().fI().p(C05685_oE.class);
        boolean bl3 = C05125_db.getInstance().fI().p(C05651_nX.class) || C05125_db.getInstance().fI().p(C05678_ny.class);
        boolean bl4 = bl = bl2 || bl3;
        if (!(c02508_Ws == null || c02508_Ws.afK() != C02501_Wl.CONTAINER && !c02508_Ws.afK().isInventoryType() || bl || C05125_db.getInstance().fI().p(C06501_P.class))) {
            if (C04531_arQ.c(c02508_Ws.afQ())) {
                return;
            }
            C05125_db.getInstance().fI().d(new C06501_P(false));
        }
    }

    private static enum N07982_d {
        AROUND_INVENTORY,
        FROM_CORNER;

    }

    private static enum N07980_b {
        HORIZONTAL_LEFT,
        HORIZONTAL_CENTER,
        HORIZONTAL_RIGHT,
        VERTICAL_TOP,
        VERTICAL_CENTER,
        VERTICAL_BOTTOM;

    }

    private class N07981_c {
        private final int bID;
        private final int bIE;
        private double x;
        private double y;
        private N07982_d bIF;
        private N07980_b bIG;
        private ArrayList<N07979_a> bIH = new ArrayList();
        private int aJB;
        private C06501_P bII;

        public N07981_c(C06501_P c06501_P2, double d2, double d3, N07982_d n07982_d, N07980_b n07980_b, int n, int n2) {
            this.bIE = n2;
            this.x = d2;
            this.y = d3;
            this.bIF = n07982_d;
            this.bIG = n07980_b;
            this.aJB = n;
            this.bII = c06501_P2;
            this.bID = C06501_P.this.bIw;
            C06501_P c06501_P3 = C06501_P.this;
            c06501_P3.bIw = c06501_P3.bIw + n;
            this.aUm();
            this.aUg();
        }

        public ArrayList<N07979_a> aUk() {
            return this.bIH;
        }

        public int aUl() {
            return this.bIH.size();
        }

        public void aUm() {
            for (N07979_a cloneable2 : this.bIH) {
                cloneable2.rE();
                cloneable2.bIz.getElements().remove(cloneable2);
            }
            C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            ArrayList<N07979_a> arrayList = new ArrayList<N07979_a>(this.aJB);
            for (int i = 0; i < this.aJB; ++i) {
                int n = i + this.bID;
                while (c04083_ait.inventoryButtonItems.size() <= n) {
                    c04083_ait.inventoryButtonItems.add("");
                }
                while (c04083_ait.inventoryButtonCommands.size() <= n) {
                    c04083_ait.inventoryButtonCommands.add("");
                }
                String string = c04083_ait.inventoryButtonItems.get(n);
                String string2 = c04083_ait.inventoryButtonCommands.get(n);
                arrayList.add(new N07979_a(this.bII, string, string2, n));
            }
            this.bIH = arrayList;
        }

        public void aUg() {
            if (C05125_db.minecraft.UT() == null) {
                return;
            }
            float f2 = (float)C05125_db.minecraft.UI() / (float)C05125_db.minecraft.UT().getWidth();
            this.g(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ(), f2);
        }

        public void g(int n, int n2, float f2) {
            double d2;
            double d3;
            double d4;
            int n3 = this.aUl();
            if (this.bIF == N07982_d.AROUND_INVENTORY) {
                d4 = (double)n / 2.0 + this.x * (double)f2;
                d3 = (double)n2 / 2.0 + this.y * (double)f2;
                d2 = Math.floor(C05125_db.minecraft.UQ().Zi().ZW() / 9 - 4);
                d2 = !C05125_db.minecraft.UT().afO() ? 0.3 : (d2 -= 2.0);
                if (this.y > 0.0) {
                    d3 += (double)(8.0f * f2) * d2;
                } else if (this.y < 0.0) {
                    d3 -= (double)(8.0f * f2) * d2;
                }
                if (C05125_db.minecraft.UT().afP()) {
                    d4 += (double)(77.0f * f2);
                }
                if (C05125_db.getInstance().fr() == C02749_aBT.v1_8 && !C05125_db.minecraft.UT().afO() && !C05125_db.minecraft.UQ().YR().isEmpty() && C05125_db.getInstance().getActiveModProfile().getBetterframesConfig().getCenteredPotionInventory().isFalse() && C05125_db.getInstance().getActiveModProfile().getPotionStatus().bfj()) {
                    d4 += (double)(60.0f * f2);
                }
            } else {
                d2 = this.x;
                double d5 = this.y;
                d2 = Math.abs(d2) < 1.0 ? (d2 *= (double)n) : (d2 *= (double)f2);
                d5 = Math.abs(d5) < 1.0 ? (d5 *= (double)n2) : (d5 *= (double)f2);
                d4 = d2 >= 0.0 ? d2 : (double)n + d2;
                d3 = d5 >= 0.0 ? d5 : (double)n2 + d5;
            }
            if (this.bIG == N07980_b.HORIZONTAL_CENTER) {
                d4 -= (double)((float)(12 * (n3 - 1)) * f2);
            }
            if (this.bIG == N07980_b.HORIZONTAL_RIGHT) {
                d4 -= (double)((float)(24 * (n3 - 1)) * f2);
            }
            if (this.bIG == N07980_b.VERTICAL_CENTER) {
                d3 -= (double)((float)(12 * (n3 - 1)) * f2);
            }
            if (this.bIG == N07980_b.VERTICAL_BOTTOM) {
                d3 -= (double)((float)(24 * (n3 - 1)) * f2);
            }
            for (N07979_a n07979_a : this.bIH) {
                n07979_a.D((float)d4, (float)d3, f2);
                if (this.bIG == N07980_b.HORIZONTAL_LEFT || this.bIG == N07980_b.HORIZONTAL_CENTER || this.bIG == N07980_b.HORIZONTAL_RIGHT) {
                    d4 += (double)(24.0f * f2);
                    continue;
                }
                d3 += (double)(24.0f * f2);
            }
            if (C05125_db.minecraft.UT().afP() && this.bIE == 2) {
                for (N07979_a n07979_a : this.bIH) {
                    n07979_a.bj(true);
                }
            }
            if (C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().enableItemsUi.isTrue() && (this.bIE == 5 || this.bIE == 7 || this.bIE == 11)) {
                for (N07979_a n07979_a : this.bIH) {
                    n07979_a.bj(true);
                }
            }
            if (C05125_db.getInstance().getActiveModProfile().getBetterframesConfig().getWatermarkLocation() == BetterFramesConfig.N06442_h.ABOVE_INVENTORY && this.bIE == 0) {
                for (N07979_a n07979_a : this.bIH) {
                    n07979_a.bj(true);
                }
            }
            if (C05125_db.getInstance().getActiveModProfile().getBetterframesConfig().getWatermarkLocation() == BetterFramesConfig.N06442_h.UNDER_INVENTORY && this.bIE == 1) {
                for (N07979_a n07979_a : this.bIH) {
                    n07979_a.bj(true);
                }
            }
            if (C05125_db.getInstance().getActiveModProfile().getBetterframesConfig().getWatermarkLocation() == BetterFramesConfig.N06442_h.BOTTOM_RIGHT && this.bIE == 7) {
                for (N07979_a n07979_a : this.bIH) {
                    n07979_a.bj(true);
                }
            }
        }
    }

    public class N07979_a
    extends C01325_Ab {
        private C06272_zI WU;
        private String bIx;
        private String bIy;
        private C06223_yM bIz;
        private boolean Hx;
        private C01316_AS Hy;
        private int bIA;
        private int bIB = 5;

        public N07979_a(C06223_yM c06223_yM, String string, String string2, int n) {
            this.bIz = c06223_yM;
            this.bIA = n;
            this.bT("sib-menu-item");
            this.c(C01856_Kc.MOUSE_CLICK);
            this.c(C01856_Kc.MOUSE_HOVER);
            this.iR(string2);
            this.iQ(string);
            if (c06223_yM instanceof C06501_P) {
                this.bIz.p(this);
                this.k(this.bIz);
            }
        }

        public N07979_a aUi() {
            return new N07979_a(this.bIz, this.bIx, this.bIy, this.bIA);
        }

        public N07979_a m(C06223_yM c06223_yM) {
            return new N07979_a(c06223_yM, this.bIx, this.bIy, this.bIA);
        }

        @Override
        public boolean m(int n, int n2, int n3) {
            if (!(this.bIz instanceof C06501_P)) {
                return false;
            }
            if (!this.H(n, n2)) {
                return false;
            }
            if (C06501_P.this.bIu) {
                C05125_db.getInstance().fI().a((C06223_yM)new C06502_Q(this, C06501_P.this), true);
                return true;
            }
            C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
            if (c02374_UQ == null) {
                return true;
            }
            c02374_UQ.dP(this.bIy);
            return true;
        }

        @Override
        public boolean d(int n, int n2, boolean bl) {
            if (this.bIy.length() <= 1) {
                return false;
            }
            if (bl) {
                this.Hx = false;
                this.sU();
                return false;
            }
            this.Hx = this.H(n, n2);
            this.sU();
            return this.Hx;
        }

        private void sU() {
            if (this.Hv.tj() && this.Hx) {
                if (this.Hy == null) {
                    this.Hy = (C01316_AS)((C01316_AS)new C01316_AS().Ba()).bT("sib-chat-hover");
                    if (this.Hy.getLayer() == 0) {
                        this.Hy.aH(this.bIB);
                    }
                    this.y(this.Hy);
                    this.Hy.y((C06310_zu<?>)new C01331_Ah(this.bIy).bT("sim-menu-item-lore"));
                    this.Hy.k(this.bIz);
                    this.Bl();
                }
                return;
            }
            this.sY();
        }

        private void sY() {
            if (this.Hy != null) {
                this.Hy.rE();
                this.x(this.Hy);
                this.Hy = null;
                this.Bl();
            }
        }

        public void iQ(String string) {
            this.bIx = string;
            if (C06501_P.this.bIu && this.bIz instanceof C06501_P && this.bIy.length() <= 1) {
                this.Bi();
                if (this.WU != null) {
                    this.WU.bj(true);
                    this.WU = null;
                }
                return;
            }
            C04364_aoI c04364_aoI = C04083_ait.bhy.aFL().get(this.bIx);
            if (c04364_aoI == null) {
                if ("BARRIER".equals(string)) {
                    LOGGER.error("Cant find barrier in items list for inventory buttons!");
                    return;
                }
                this.iQ("BARRIER");
                return;
            }
            C02444_Vh c02444_Vh = c04364_aoI.BB();
            this.Bi();
            if (this.WU != null) {
                this.WU.bj(true);
                this.WU = null;
            }
            this.WU = (C06272_zI)new C06272_zI(c02444_Vh).bT("sib-menu-item-item");
            this.y(this.WU);
        }

        public void iR(String string) {
            this.bIy = string;
        }

        public void D(float f2, float f3, float f4) {
            if (!C06501_P.this.bIu) {
                this.bj(this.bIy.length() <= 1);
            }
            this.m(f2 - f4 * 10.0f, f3 - f4 * 10.0f);
            C01855_Kb c01855_Kb = C05125_db.getInstance().fu().hy();
            this.p(f4 * 20.0f / c01855_Kb.getScaleFactor(), f4 * 20.0f / c01855_Kb.getScaleFactor());
            this.Bl();
        }

        public int aUj() {
            return this.bIA;
        }

        public N07979_a gr(int n) {
            this.bIB = n;
            return this;
        }
    }
}


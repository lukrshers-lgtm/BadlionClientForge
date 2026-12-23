/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02426_VP;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02445_Vi;
import net.badlion.a.C02448_Vl;
import net.badlion.a.C02450_Vn;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C02606_Yk;
import net.badlion.a.C03119_aIS;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04267_amR;
import net.badlion.a.C04468_aqG;
import net.badlion.a.C04490_aqc;
import net.badlion.a.C04491_aqd;
import net.badlion.a.C04498_aqk;
import net.badlion.a.C04569_asB;
import net.badlion.a.C05125_db;
import net.badlion.a.C05687_oG;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07027_cb;
import net.badlion.clientcommon.util.C07064_p;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C04469_aqH
extends C04490_aqc {
    private static final Logger LOGGER = LogManager.getLogger(C04469_aqH.class);
    private static final String[] bPc = new String[]{"Fullscreen", "Window"};
    private static final String[] bPd = new String[]{"2", "3", "4", "5"};
    private static final String[] bPe = new String[]{"Tiny", "Small", "Medium", "Large"};
    private static final String[] bPf = new String[]{"Default Light", "Default Dark", "Dark Blue"};
    private static final C04498_aqk[] bPg = new C04498_aqk[]{C04498_aqk.DEFAULT_LIGHT, C04498_aqk.DEFAULT_DARK, C04498_aqk.DARK_BLUE};
    private static final String[] bPh = new String[]{"Locked", "Visual", "Disabled"};
    private static final String[] bPi = new String[]{"Default", "Small", "Normal", "Large"};
    private static boolean bPj = false;
    private final C07064_p bPk = new C07064_p(0.0, C07064_p.N08660_a.SIN_OUT);
    private final C07064_p bPl = new C07064_p(0.0, C07064_p.N08660_a.SIN_IN_OUT);
    private final C07064_p bPm = new C07064_p(0.0, C07064_p.N08660_a.SIN_IN_OUT);
    private final C07064_p bPn = new C07064_p(1.0, C07064_p.N08660_a.SIN_IN_OUT);
    private final C07064_p bPo = new C07064_p(0.0, C07064_p.N08660_a.SIN_IN_OUT);
    private int bPp = 0;
    private C04468_aqG bPq = null;
    private long bPr = 0L;
    private int bPs = 0;
    public String blK = "";
    private String bPt = "";
    private boolean bPu = false;
    private C02444_Vh bPv = null;
    private C02444_Vh bPw = null;
    private int bPx = 0;
    private int bPy = 0;
    private boolean bPz = false;
    private long bPA = 0L;
    private boolean bPB = false;
    private boolean bPC = false;
    private List<C04468_aqG> bPD = null;

    public static boolean aWS() {
        if (!C04083_ait.bib.aVV() || C04083_ait.bib.aVW().getClass() != C04469_aqH.class) {
            return false;
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.storageOverlayLockedSlots.getValue() != 0;
    }

    @Override
    public boolean p(C02508_Ws c02508_Ws) {
        if (this.bPC && this.bPD != null) {
            return true;
        }
        if (!c02508_Ws.afO()) {
            return false;
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.customStorageOverlay.isFalse()) {
            return false;
        }
        if (this.aWY() && this.bPz) {
            return false;
        }
        return this.aWY() || this.aWZ() || this.aXa();
    }

    @Override
    public void KO() {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        this.bPl.hk(c04083_ait.storageMenuAnimationsEnabled.getValue());
        this.bPm.hk(c04083_ait.storageMenuAnimationsEnabled.getValue());
        this.bPn.hk(c04083_ait.storageMenuAnimationsEnabled.getValue());
        this.bPo.hk(c04083_ait.storageMenuAnimationsEnabled.getValue());
        for (C04468_aqG c04468_aqG : this.aXb()) {
            if (c04468_aqG == null) continue;
            c04468_aqG.aWM().hk(c04083_ait.storageMenuAnimationsEnabled.getValue());
            c04468_aqG.aWN().hk(c04083_ait.storageMenuAnimationsEnabled.getValue());
        }
        if (this.adj % 3 == 0) {
            C04468_aqG c04468_aqG;
            List<C04468_aqG> list = this.aXb();
            if (this.bPx >= list.size()) {
                this.bPx = 0;
            }
            if ((c04468_aqG = (C04468_aqG)list.get(this.bPx)) != null) {
                C05125_db.jP.U("StorageOverlay", "menu-" + c04468_aqG.aWO() + "-" + c04468_aqG.aWP());
            }
            ++this.bPx;
        }
        super.KO();
    }

    @Override
    public void aVO() {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        C05125_db.jP.a(bPg[c04083_ait.storageOverlayTheme.getValue()]);
        if (this.bPC) {
            super.aVO();
            return;
        }
        if (C05125_db.minecraft.UQ() == null || !(C05125_db.minecraft.UQ().Zi() instanceof C02437_Va)) {
            this.bPz = false;
            this.bPq = null;
            return;
        }
        for (C04468_aqG c04468_aqG : this.aXb()) {
            if (c04468_aqG == null || !c04468_aqG.aWK()) continue;
            C05125_db.jP.U("StorageOverlay", "menu-" + c04468_aqG.aWO() + "-" + c04468_aqG.aWP());
        }
        C02437_Va c02437_Va = (C02437_Va)C05125_db.minecraft.UQ().Zi();
        c02437_Va.ZX();
        if (this.aWY()) {
            Object object2;
            int n;
            for (n = 0; n < 9; ++n) {
                object2 = c02437_Va.cJ(9 + n);
                if (object2.isEmpty()) continue;
                String object = C02489_WZ.getTextWithoutFormattingCodes(object2.getDisplayName());
                if (object.equals("Locked Page")) {
                    this.aXb().set(n, null);
                    continue;
                }
                if (this.aXb().get(n) == null) {
                    this.aXb().set(n, new C04468_aqG(n + 1, true));
                    C05125_db.jP.U("StorageOverlay", "menu-true-" + (n + 1));
                    continue;
                }
                if (this.aXb().get(n).aWP() == n + 1) continue;
                this.aXb().set(n, null);
            }
            for (n = 0; n < 18; ++n) {
                object2 = c02437_Va.cJ(27 + n);
                if (object2.isEmpty()) continue;
                String string = C02489_WZ.getTextWithoutFormattingCodes(object2.getDisplayName());
                if (string.startsWith("Locked ") || string.startsWith("Empty ")) {
                    this.aXb().set(n + 9, null);
                    continue;
                }
                if (this.aXb().get(n + 9) == null) {
                    this.aXb().set(n + 9, new C04468_aqG(n + 1, false));
                    C05125_db.jP.U("StorageOverlay", "menu-false-" + (n + 1));
                    continue;
                }
                if (this.aXb().get(n + 9).aWP() == n + 1) continue;
                this.aXb().set(n + 9, null);
            }
        } else if ((long)this.adj - this.bPA > 40L) {
            this.bPz = false;
        }
        if ((long)this.adj - this.bPr > 40L) {
            if (this.aWY()) {
                if (this.bPq == null) {
                    return;
                }
                this.bPq.gb(true);
                this.bPq = null;
                this.bPr = this.adj;
            } else if (c02437_Va.ZR() != null) {
                if (this.bPq != null && this.bPq.jt(c02437_Va.ZR())) {
                    return;
                }
                int n = 0;
                for (C04468_aqG c04468_aqG : this.aXb()) {
                    ++n;
                    if (c04468_aqG == null || !c04468_aqG.jt(c02437_Va.ZR())) continue;
                    this.bPq = c04468_aqG;
                    this.bPr = this.adj;
                    this.gC(n);
                }
            }
        }
        super.aVO();
    }

    private void gC(int n) {
        C04083_ait c04083_ait = C04054_aiQ.getSkyblockAddons();
        double d2 = this.aWX();
        double d3 = (double)C05125_db.minecraft.UK() / d2;
        double d4 = (double)C05125_db.minecraft.UL() / d2;
        int n2 = 164;
        int n3 = 102;
        int n4 = -this.bPp;
        if (c04083_ait.storageMenuStyle.getValue() == 0 && !this.bPC) {
            int n5 = 18;
            int n6 = (int)(d3 / (double)(n2 + n5));
            int n7 = (int)((double)(n3 + n5) * Math.ceil((float)n / (float)n6) + (double)n5);
            int n8 = n7 - n5 * 2 - n3;
            if (n4 > n8) {
                this.bPp = -n8;
            } else if ((double)n4 + d4 < (double)n7) {
                this.bPp = (int)(-((double)n7 - d4));
            }
        } else {
            int n9 = 9;
            int n10 = c04083_ait.storageMenuChestsPerRow.getValue() + 2;
            int n11 = 75 * (c04083_ait.storageMenuHeight.getValue() + 2);
            int n12 = (int)((double)(n3 + n9) * Math.ceil((float)n / (float)n10) + (double)n9);
            int n13 = n12 - n9 * 2 - n3;
            if (n4 > n13) {
                this.bPp = -n13;
            } else if (n4 + n11 < n12) {
                this.bPp = -(n12 - n11);
            }
        }
    }

    @Override
    public void a(C02508_Ws c02508_Ws, int n, int n2, float f2) {
        int n3;
        int n4;
        int n5;
        this.aVT();
        if (!this.bPC && !c02508_Ws.afO()) {
            return;
        }
        double d2 = this.aWX();
        double d3 = (double)C05125_db.minecraft.UK() / d2;
        double d4 = (double)C05125_db.minecraft.UL() / d2;
        C06920_aF.matrixMode(5889, false);
        C06920_aF.glPushMatrix(false);
        C06920_aF.identity(false);
        C06920_aF.glOrtho(0.0f, (float)(d3 * d2), (float)(d4 * d2), 0.0f, 1000.0f, 3000.0f, false);
        C06920_aF.matrixMode(5888, false);
        C05125_db.iW.aet();
        C05125_db.iW.y(d2, d2, 1.0);
        n = (int)((double)n / d2);
        n2 = (int)((double)n2 / d2);
        d3 /= d2;
        C05125_db.jP.a("StorageOverlay", c02508_Ws, n, n2);
        C05125_db.jP.pushState();
        C05125_db.jP.y(d2, d2, 1.0);
        if (this.bPB) {
            C05125_db.jP.T("textinput", "StorageOverlay-Search");
            this.bPB = false;
        }
        if (C05125_db.jP.C((n5 = (int)((double)((n4 = (int)(this.bPo.getValue() * d3 / 3.0)) + 10) - 36.0 * this.bPo.getValue())) - 2, 8, 20, 20) != -1) {
            this.bPu = !this.bPu;
            this.bPo.d(this.bPu ? 1.0 : 0.0, 250L);
        }
        if ((n3 = (int)(this.bPo.getValue() * d3 / 3.0)) > 0) {
            C05125_db.jP.pushState();
            C05125_db.jP.fY(false);
            C05125_db.jP.fV(false);
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.storageMenuStyle.getValue() == 0 && !this.bPC) {
            this.aWT();
        } else {
            this.aWU();
        }
        if (n3 > 0) {
            C05125_db.jP.aWf();
        }
        this.aWV();
        C05125_db.jP.end("StorageOverlay");
        C05125_db.iW.aeu();
        C06920_aF.matrixMode(5889, false);
        C06920_aF.glPopMatrix(false);
        C06920_aF.matrixMode(5888, false);
    }

    /*
     * WARNING - void declaration
     */
    private void aWT() {
        int n;
        int n2;
        int n3;
        int n4;
        int n5;
        Object object;
        boolean bl;
        double d2 = this.aWX();
        double d3 = (double)C05125_db.minecraft.UK() / d2;
        double d4 = (double)C05125_db.minecraft.UL() / d2;
        C02437_Va c02437_Va = (C02437_Va)C05125_db.minecraft.UQ().Zi();
        C02444_Vh c02444_Vh = C05125_db.minecraft.UQ().YN().abk();
        boolean bl2 = bl = !c02444_Vh.isEmpty();
        if (this.aWY() && this.bPq != null || this.bPq == null && !this.aWY() || this.bPq != null && !this.aWY() && !this.bPq.jt(c02437_Va.ZR())) {
            bl = false;
        }
        if (bl) {
            C05125_db.jP.fV(false);
        }
        boolean bl3 = C05125_db.jP.S("textinput", "StorageOverlay-Search");
        int n6 = C05125_db.jP.cq("Search!") + 2;
        this.bPn.d(bl3 ? 3.0 : 1.0, 200L);
        n6 = (int)((double)n6 * this.bPn.getValue());
        C05125_db.iW.s(0.0f, 0.0f, 100.0f);
        String string = C05125_db.jP.a("StorageOverlay-Search", (int)(d3 - (double)n6 - 10.0), 10, n6, 10, "Search!", true);
        C05125_db.iW.s(0.0f, 0.0f, -100.0f);
        if (!string.equals("")) {
            C05125_db.jP.jk(string);
        }
        if (!string.equals(this.bPt)) {
            object = this.aXb().iterator();
            while (object.hasNext()) {
                C04468_aqG c04468_aqG = (C04468_aqG)object.next();
                if (c04468_aqG == null) continue;
                C05125_db.jP.jm("menu-" + c04468_aqG.aWO() + "-" + c04468_aqG.aWP());
            }
        }
        if ((object = this.bPq) != null) {
            C05125_db.jP.pushState();
            C05125_db.jP.fY(false);
            C05125_db.jP.fV(false);
            C05125_db.jP.fZ(false);
        }
        int n7 = 164;
        int n8 = 102;
        int n9 = 18;
        int n10 = (int)(d3 / (double)(n7 + n9));
        int n11 = (int)((d3 - (double)(n10 * (n7 + n9)) + (double)n9) / 2.0);
        int n12 = (int)this.bPk.getValue();
        int n13 = this.bPp;
        int n14 = (int)((double)(n8 + n9) * Math.ceil((float)this.bPs / (float)n10) - d4 + (double)n9);
        if (n13 < -n14) {
            n13 = -n14;
        }
        if (n13 > 0) {
            n13 = 0;
        }
        this.bPk.d(n13, 250L);
        int n15 = 0;
        this.bPs = 0;
        C05125_db.jP.fZ(false);
        for (C04468_aqG c04468_aqG : this.aXb()) {
            if (c04468_aqG == null) continue;
            if (!string.equals("")) {
                if (!c04468_aqG.ju(string)) continue;
                c04468_aqG.gb(true);
            }
            if (!this.bPt.equals("")) {
                c04468_aqG.gb(true);
            }
            ++this.bPs;
            if (c04468_aqG == object) {
                ++n15;
                continue;
            }
            n5 = n15 % n10 * (n7 + n9) + n11;
            n4 = n12 + n9 + n15 / n10 * (n8 + n9);
            if (c04468_aqG.aWQ()) {
                c04468_aqG.gb(false);
                c04468_aqG.aWM().d(n5, 250L);
                c04468_aqG.aWN().d(n4 - n12, 250L);
            }
            int n16 = n3 = c04468_aqG.aWM().zE() || c04468_aqG.aWN().zE() ? 1 : 0;
            if (n3 != 0) {
                ++n15;
                continue;
            }
            n2 = 164;
            int n17 = 38;
            if (c04468_aqG.aWR()) {
                n17 = 18 * c04468_aqG.aWI().size() / 9 + 12;
                if (C05125_db.jP.D(n5 - 2, n4 - 2, n2 + 4, n17 + 4)) {
                    C05125_db.jP.jm("menu-" + c04468_aqG.aWO() + "-" + c04468_aqG.aWP());
                }
                C05125_db.jP.c("menu-" + c04468_aqG.aWO() + "-" + c04468_aqG.aWP(), n5 - 2, n4 - 2, n2 + 4, n17 + 4);
                n = C05125_db.jP.a(c04468_aqG.getName(), n5, n4, c04468_aqG.aWI());
            } else {
                if (C05125_db.jP.D(n5 - 2, n4 - 2, n2 + 4, n17 + 4)) {
                    C05125_db.jP.jm("menu-" + c04468_aqG.aWO() + "-" + c04468_aqG.aWP());
                }
                C05125_db.jP.c("menu-" + c04468_aqG.aWO() + "-" + c04468_aqG.aWP(), n5 - 2, n4 - 2, n2 + 4, n17 + 4);
                n = C05125_db.jP.C(n5, n4, n2, n17);
                C05125_db.jP.z(n5, n4, n2, n17);
                C05125_db.jP.a("\u00a7fClick to Load!", n5 + n2 / 2, n4 + n17 / 2, true);
            }
            C05125_db.jP.jl("menu-" + c04468_aqG.aWO() + "-" + c04468_aqG.aWP());
            if (n != -1 && this.aWY()) {
                this.bPq = c04468_aqG;
                if (c04468_aqG.aWO()) {
                    C05125_db.minecraft.UQ().dP("/enderchest " + c04468_aqG.aWP());
                } else {
                    C05125_db.minecraft.UQ().dP("/backpack " + c04468_aqG.aWP());
                }
                this.bPr = this.adj;
            }
            c04468_aqG.aWM().d(n5, 0L);
            c04468_aqG.aWN().d(n4 - n12, 0L);
            ++n15;
        }
        n15 = 0;
        for (C04468_aqG c04468_aqG : this.aXb()) {
            if (c04468_aqG == null || !string.equals("") && !c04468_aqG.ju(string)) continue;
            if (c04468_aqG == object) {
                ++n15;
                continue;
            }
            int n17 = n5 = c04468_aqG.aWM().zE() || c04468_aqG.aWN().zE() ? 1 : 0;
            if (n5 == 0) {
                ++n15;
                continue;
            }
            n4 = (int)c04468_aqG.aWM().getValue();
            if (C05125_db.jP.D(n4 - 2, (n3 = (int)c04468_aqG.aWN().getValue() + n12) - 2, (n = 164) + 4, (n2 = 18 * c04468_aqG.aWI().size() / 9 + 12) + 4)) {
                C05125_db.jP.jm("menu-" + c04468_aqG.aWO() + "-" + c04468_aqG.aWP());
            }
            C05125_db.jP.c("menu-" + c04468_aqG.aWO() + "-" + c04468_aqG.aWP(), n4 - 2, n3 - 2, n + 4, n2 + 4);
            C05125_db.iW.s(0.0f, 0.0f, 30.0f);
            C05125_db.jP.a(c04468_aqG.getName(), n4, n3, c04468_aqG.aWI());
            C05125_db.iW.s(0.0f, 0.0f, -30.0f);
            C05125_db.jP.jl("menu-" + c04468_aqG.aWO() + "-" + c04468_aqG.aWP());
            ++n15;
        }
        C05125_db.jP.fZ(true);
        int n19 = (int)(119.0 * this.bPl.getValue()) * 0x1000000;
        C05125_db.iW.s(0.0f, 0.0f, 60.0f);
        C05125_db.jP.f(0, 0, (int)d3, (int)d4, n19);
        if (object != null) {
            int n18;
            C05125_db.jP.fV(!bl);
            C05125_db.jP.fZ(true);
            C05125_db.jP.aWf();
            if (!((C04468_aqG)object).jt(c02437_Va.ZR())) {
                C05125_db.jP.fY(false);
            }
            C05125_db.jP.pushState();
            this.bPl.d(1.0, 250L);
            int n21 = 84;
            n5 = 18 * (((C04468_aqG)object).aWI().size() / 9) + 12;
            for (C04468_aqG c04468_aqG : this.aXb()) {
                if (c04468_aqG == null || c04468_aqG != this.bPq || c04468_aqG.aWR()) continue;
                n5 = 38;
            }
            int n22 = (int)((d3 - (double)n7) / 2.0);
            int n23 = (int)((d4 - (double)n5 - (double)n21 + 6.0) / 2.0);
            ((C04468_aqG)object).aWM().d(n22, 250L);
            ((C04468_aqG)object).aWN().d(n23 - n12, 250L);
            n = (int)((C04468_aqG)object).aWM().getValue();
            n2 = (int)((C04468_aqG)object).aWN().getValue() + n12;
            for (C04468_aqG object2 : this.aXb()) {
                if (object2 == null || object2 != this.bPq) continue;
                if (object2.aWR()) {
                    if (object2.jt(c02437_Va.ZR())) {
                        List<C02448_Vl> n24 = object2.aWL();
                        C05125_db.jP.a(object2.getName(), n, n2, n24, true, false);
                        continue;
                    }
                    List<C02444_Vh> i = object2.aWI();
                    C05125_db.jP.a(object2.getName(), n, n2, i);
                    continue;
                }
                int n26 = 164;
                n18 = 38;
                C05125_db.jP.C(n, n2, n26, n18);
                C05125_db.jP.z(n, n2, n26, n18);
                C05125_db.jP.a("\u00a7fClick to Load!", n + n26 / 2, n2 + n18 / 2, true);
            }
            C05125_db.jP.C(n, n2, n7, n5);
            ArrayList arrayList = new ArrayList();
            if (C05125_db.getInstance().fr().is1_16AndUp()) {
                C02445_Vi i = C05125_db.minecraft.UQ().YO();
                for (int j = 9; j < i.ZW() - 1; ++j) {
                    arrayList.add(i.cK(j));
                }
            } else {
                void var31_39;
                int n25 = c02437_Va.ZS();
                while (var31_39 < c02437_Va.ZW()) {
                    arrayList.add(c02437_Va.cK((int)var31_39));
                    ++var31_39;
                }
            }
            this.bPm.d(n23 + n5 + 6, this.bPm.getValue() == 0.0 ? 0L : 250L);
            int n20 = (int)this.bPm.getValue();
            C05125_db.jP.a("Inventory", n22, n20, arrayList, true, true);
            C05125_db.jP.C(n22, n20, n7, n21);
            if (!string.equals("")) {
                C05125_db.jP.jk(null);
            }
            int n24 = (int)(d3 / 2.0 + (double)(n7 / 2) + (double)(n9 / 2));
            n18 = (int)(d4 / 2.0 - 8.0);
            C05125_db.jP.z(n24 - 2, n18 - 2, 20, 20);
            C05125_db.jP.A(n24, n18, 16, 16);
            int n25 = C05125_db.jP.a(c02437_Va.cJ(7), n24, n18, true);
            if (n25 != -1 && !c02437_Va.cJ(7).isEmpty() && this.bPq.jt(c02437_Va.ZR()) && !C02489_WZ.getTextWithoutFormattingCodes(c02437_Va.cJ(7).getDisplayName()).trim().equals("")) {
                C05125_db.jP.aWg().L(7, 0, C02606_Yk.PICKUP.ordinal());
                this.bPq.gb(true);
                boolean bl4 = false;
                for (C04468_aqG c04468_aqG2 : this.aXb()) {
                    if (c04468_aqG2 == null) continue;
                    if (bl4) {
                        this.bPq = c04468_aqG2;
                        break;
                    }
                    if (this.bPq != c04468_aqG2) continue;
                    bl4 = true;
                }
                this.bPr = this.adj;
            }
            n24 = (int)(d3 / 2.0 - (double)(n7 / 2) - (double)(n9 / 2) - 16.0);
            n18 = (int)(d4 / 2.0 - 8.0);
            C05125_db.jP.z(n24 - 2, n18 - 2, 20, 20);
            C05125_db.jP.A(n24, n18, 16, 16);
            n25 = C05125_db.jP.a(c02437_Va.cJ(6), n24, n18, true);
            if (n25 != -1 && !c02437_Va.cJ(6).isEmpty() && this.bPq.jt(c02437_Va.ZR()) && !c02437_Va.cJ(6).getDisplayName().trim().equals("")) {
                C05125_db.jP.aWg().L(6, 0, C02606_Yk.PICKUP.ordinal());
                this.bPq.gb(true);
                C04468_aqG c04468_aqG = null;
                for (C04468_aqG c04468_aqG2 : this.aXb()) {
                    if (c04468_aqG2 == null) continue;
                    if (this.bPq == c04468_aqG2 && c04468_aqG != null) {
                        this.bPq = c04468_aqG;
                        break;
                    }
                    c04468_aqG = c04468_aqG2;
                }
                this.bPr = this.adj;
            }
            n24 = (int)(d3 / 2.0 + (double)(n7 / 2) + (double)(n9 / 2));
            n18 = n23 + 2;
            C05125_db.jP.z(n24 - 2, n18 - 2, 20, 20);
            C05125_db.jP.A(n24, n18, 16, 16);
            n25 = C05125_db.jP.a(c02437_Va.cJ(0), n24, n18, true);
            if (n25 != -1 && this.bPq.jt(c02437_Va.ZR()) && !c02437_Va.cJ(1).isEmpty()) {
                C05125_db.jP.aWg().L(1, 0, C02606_Yk.PICKUP.ordinal());
                this.bPq.gb(true);
                this.bPq = null;
                this.bPr = this.adj;
            }
            if ((n25 = C05125_db.jP.C(0, 0, (int)d3, (int)d4)) != -1) {
                C05125_db.jP.aWg().L(1, 0, C02606_Yk.PICKUP.ordinal());
                if (this.bPq != null) {
                    this.bPq.gb(true);
                }
                this.bPq = null;
                this.bPr = this.adj;
            }
            C05125_db.jP.aWf();
        } else {
            if (!string.equals("")) {
                C05125_db.jP.jk(null);
            }
            this.bPl.d(0.0, 250L);
            this.bPm.d(0.0, 0L);
        }
        C05125_db.iW.s(0.0f, 0.0f, -60.0f);
        if (bl) {
            C05125_db.jP.fV(true);
            C05125_db.jP.aWh();
        }
        C05125_db.iW.s(0.0f, 0.0f, 100.0f);
        C05125_db.jP.a("StorageOverlay-Search", (int)(d3 - (double)n6 - 10.0), 10, n6, 10, "Search!", true);
        C05125_db.iW.s(0.0f, 0.0f, -100.0f);
        this.bPt = string;
    }

    private void aWU() {
        int n;
        int n2;
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        double d2 = this.aWX();
        double d3 = (double)C05125_db.minecraft.UK() / d2;
        double d4 = (double)C05125_db.minecraft.UL() / d2;
        int n3 = c04083_ait.storageMenuChestsPerRow.getValue() + 2;
        int n4 = 164;
        int n5 = 102;
        int n6 = 9;
        int n7 = (int)this.bPk.getValue();
        int n8 = 84;
        int n9 = (n4 + n6) * n3 + n6;
        int n10 = 75 * (c04083_ait.storageMenuHeight.getValue() + 2);
        int n11 = (int)(d4 / 2.0 - (double)(n10 / 2) - (double)(n8 / 2));
        ArrayList<C02448_Vl> arrayList = new ArrayList<C02448_Vl>();
        C02437_Va c02437_Va = null;
        boolean bl = false;
        if (!this.bPC) {
            c02437_Va = (C02437_Va)C05125_db.minecraft.UQ().Zi();
            C02444_Vh c02444_Vh = C05125_db.minecraft.UQ().YN().abk();
            boolean bl2 = bl = !c02444_Vh.isEmpty();
            if (this.aWY() && this.bPq != null || this.bPq == null && !this.aWY() || this.bPq != null && !this.aWY() && !this.bPq.jt(c02437_Va.ZR())) {
                bl = false;
            }
            if (bl) {
                C05125_db.jP.fV(false);
            }
            if (C05125_db.getInstance().fr().is1_16AndUp()) {
                C02445_Vi c02445_Vi = C05125_db.minecraft.UQ().YO();
                for (int i = 9; i < c02445_Vi.ZW() - 1; ++i) {
                    arrayList.add(c02445_Vi.cK(i));
                }
            } else {
                for (int i = c02437_Va.ZS(); i < c02437_Va.ZW(); ++i) {
                    arrayList.add(c02437_Va.cK(i));
                }
            }
        }
        this.bPm.d(n11 + n10 + 2, this.bPm.getValue() == 0.0 ? 0L : 250L);
        int n12 = (int)this.bPm.getValue();
        if (this.bPC && this.bPD.get((int)0).bPb) {
            C05125_db.jP.a("Inventory", (int)(d3 / 2.0 - (double)(n4 / 2)), n12, this.bPD.get(0).aWI(), true);
        } else {
            C05125_db.jP.a("Inventory", (int)(d3 / 2.0 - (double)(n4 / 2)), n12, arrayList, true, true);
        }
        C05125_db.iW.s(0.0f, 0.0f, 100.0f);
        int n13 = C05125_db.jP.cq("Inventory");
        String string = C05125_db.jP.a("StorageOverlay-Search", (int)(d3 / 2.0 - (double)(n4 / 2) + (double)n13 + 10.0), n12 + 2, n4 - 12 - n13, 7, "Search!", false);
        C05125_db.iW.s(0.0f, 0.0f, -100.0f);
        if (!string.equals("")) {
            C05125_db.jP.jk(string);
        }
        if (!string.equals(this.bPt)) {
            for (C04468_aqG c04468_aqG : this.aXb()) {
                if (c04468_aqG == null) continue;
                C05125_db.jP.jm("menu-" + c04468_aqG.aWO() + "-" + c04468_aqG.aWP());
            }
        }
        if ((n2 = this.bPp) < -(n = (int)((double)(n5 + n6) * Math.ceil((float)this.bPs / (float)n3) - (double)n10 + (double)n6))) {
            n2 = -n;
        }
        if (n2 > 0) {
            n2 = 0;
        }
        this.bPk.d(n2, 250L);
        C05125_db.jP.z((int)(d3 / 2.0 - (double)(n9 / 2)), n11, n9, n10);
        C05125_db.jP.A((int)(d3 / 2.0 - (double)(n9 / 2) + 2.0), n11 + 2, n9 - 4, n10 - 4);
        C05125_db.jP.pushState();
        C05125_db.jP.w((int)(d3 / 2.0 - (double)(n9 / 2) + 2.0), n11 + 2, n9 - 4, n10 - 4);
        int n14 = 0;
        this.bPs = 0;
        C05125_db.jP.fZ(false);
        for (C04468_aqG c04468_aqG : this.aXb()) {
            int n15;
            boolean bl3;
            if (c04468_aqG == null || c04468_aqG.bPb) continue;
            if (!string.equals("")) {
                if (!c04468_aqG.ju(string)) continue;
                c04468_aqG.gb(true);
            }
            if (!this.bPt.equals("")) {
                c04468_aqG.gb(true);
            }
            ++this.bPs;
            int n16 = (int)((double)(n14 % n3 * (n4 + n6)) + d3 / 2.0 - (double)(n9 / 2) + (double)n6);
            int n17 = n7 + n6 + n14 / n3 * (n5 + n6) + n11;
            if (c04468_aqG.aWQ()) {
                c04468_aqG.gb(true);
                c04468_aqG.aWM().d(n16, 250L);
                c04468_aqG.aWN().d(n17 - n7, 250L);
            }
            boolean bl4 = bl3 = c04468_aqG.aWM().zE() || c04468_aqG.aWN().zE();
            if (bl3) {
                n16 = (int)c04468_aqG.aWM().getValue();
                n17 = (int)c04468_aqG.aWN().getValue() + n7;
            } else {
                c04468_aqG.aWM().d(n16, 0L);
                c04468_aqG.aWN().d(n17 - n7, 0L);
            }
            int n18 = 164;
            int n19 = 38;
            if (!this.bPC && c02437_Va != null && c04468_aqG.jt(c02437_Va.ZR())) {
                C05125_db.jP.fZ(true);
                List<C02448_Vl> list = c04468_aqG.aWL();
                n19 = 18 * list.size() / 9 + 12;
                C05125_db.jP.a(c04468_aqG.getName(), n16, n17, list, true, false);
                C05125_db.jP.fZ(false);
                n15 = -1;
            } else {
                if (this.bPC || c04468_aqG.aWR()) {
                    n19 = 18 * c04468_aqG.aWI().size() / 9 + 12;
                    if (C05125_db.jP.D(n16 - 2, n17 - 2, n18 + 4, n19 + 4)) {
                        C05125_db.jP.jm("menu-" + c04468_aqG.aWO() + "-" + c04468_aqG.aWP());
                    }
                    C05125_db.jP.c("menu-" + c04468_aqG.aWO() + "-" + c04468_aqG.aWP(), n16 - 2, n17 - 2, n18 + 4, n19 + 4);
                    n15 = C05125_db.jP.a(c04468_aqG.getName(), n16, n17, c04468_aqG.aWI());
                } else {
                    if (C05125_db.jP.D(n16 - 2, n17 - 2, n18 + 4, n19 + 4)) {
                        C05125_db.jP.jm("menu-" + c04468_aqG.aWO() + "-" + c04468_aqG.aWP());
                    }
                    C05125_db.jP.c("menu-" + c04468_aqG.aWO() + "-" + c04468_aqG.aWP(), n16 - 2, n17 - 2, n18 + 4, n19 + 4);
                    n15 = C05125_db.jP.C(n16, n17, n18, n19);
                    C05125_db.jP.z(n16, n17, n18, n19);
                    C05125_db.jP.a("\u00a7fClick to Load!", n16 + n18 / 2, n17 + n19 / 2, true);
                }
                C05125_db.jP.jl("menu-" + c04468_aqG.aWO() + "-" + c04468_aqG.aWP());
            }
            if (this.bPq == c04468_aqG) {
                C05125_db.jP.f(n16, n17 + 10, n18 - 2, 2, -256);
                C05125_db.jP.f(n16, n17 + 10, 2, n19 - 10, -256);
                C05125_db.jP.f(n16 + n18 - 2, n17 + 10, 2, n19 - 10, -256);
                C05125_db.jP.f(n16, n17 + n19 - 2, n18 - 2, 2, -256);
            }
            if (n15 != -1 && (this.bPq != null && this.bPq.jt(c02437_Va.ZR()) || this.bPq == null && this.aWY())) {
                this.bPq = c04468_aqG;
                if (c04468_aqG.aWO()) {
                    C05125_db.minecraft.UQ().dP("/enderchest " + c04468_aqG.aWP());
                } else {
                    C05125_db.minecraft.UQ().dP("/backpack " + c04468_aqG.aWP());
                }
                this.bPr = this.adj;
            }
            ++n14;
        }
        C05125_db.jP.aWf();
        if (bl) {
            C05125_db.jP.fV(true);
            C05125_db.jP.aWh();
        }
        if (!string.equals("")) {
            C05125_db.jP.jk(null);
        }
        this.bPt = string;
    }

    private void aWV() {
        int n;
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        double d2 = this.aWX();
        double d3 = (double)C05125_db.minecraft.UK() / d2;
        double d4 = (double)C05125_db.minecraft.UL() / d2;
        int n2 = (int)(this.bPo.getValue() * d3 / 3.0);
        int n3 = (int)(d3 / 3.0);
        int n4 = n2 - n3;
        C05125_db.iW.s(0.0f, 0.0f, 100.0f);
        if (n2 > 0) {
            C05125_db.jP.z(n4 - 1, 0, (int)(d3 / 3.0), (int)d4);
            C05125_db.jP.A(n4 - 1, 0, (int)(d3 / 3.0 - 2.0), (int)d4);
            C05125_db.jP.z(n4 - 1, 0, (int)(d3 / 3.0), 36);
        }
        int n5 = (int)((double)(n2 + 10) - 36.0 * this.bPo.getValue());
        if (this.bPv == null) {
            this.bPv = C05125_db.minecraft.UX().j("compass", false);
            this.bPw = C05125_db.minecraft.UX().j("barrier", false);
        }
        C02444_Vh c02444_Vh = this.bPu ? this.bPw : this.bPv;
        C05125_db.jP.y(n5, 10, 16, 16);
        C05125_db.jP.d(c02444_Vh, n5, 10);
        if (C05125_db.jP.D(n5 - 2, 8, 20, 20)) {
            ArrayList<String> arrayList = new ArrayList<String>();
            arrayList.add(this.bPu ? "Close Options" : "Open Options");
            C05125_db.jP.au(arrayList);
        }
        if (n2 > 0) {
            C05125_db.jP.a("Options", n4 + n3 / 2 - 13, 16, true, C05125_db.jP.f("Settings", n3 - 56, 20));
            this.bPy = 46;
            if (!this.bPC) {
                if (this.g("Edit Backpacks", n2, n4)) {
                    this.bPA = this.adj;
                    this.bPz = true;
                    if (!this.aWY()) {
                        C05125_db.jP.aWg().L(1, 0, C02606_Yk.PICKUP.ordinal());
                        this.bPq = null;
                    }
                    this.bPu = false;
                    this.bPo.d(0.0, 250L);
                }
                this.bz(n4, n3);
            }
            this.a("Animations", c04083_ait.storageMenuAnimationsEnabled, n2, n4);
            if (this.a("Menu Theme", c04083_ait.storageOverlayTheme, bPf, n2, n4)) {
                for (C04468_aqG c04468_aqG : this.aXb()) {
                    if (c04468_aqG == null) continue;
                    C05125_db.jP.jm("menu-" + c04468_aqG.aWO() + "-" + c04468_aqG.aWP());
                }
                C05125_db.jP.a(bPg[c04083_ait.storageOverlayTheme.getValue()]);
            }
            if (!this.bPC && this.a("Menu Style", c04083_ait.storageMenuStyle, bPc, n2, n4) && c04083_ait.storageMenuStyle.getValue() == 1) {
                this.aWW();
            }
            if (this.bPC || c04083_ait.storageMenuStyle.getValue() == 1) {
                this.a("Width", c04083_ait.storageMenuChestsPerRow, bPd, n2, n4);
                this.a("Height", c04083_ait.storageMenuHeight, bPe, n2, n4);
            }
            this.a("Autofocus Input Box", c04083_ait.storageOverlayAutofocusInputbox, n2, n4);
            this.a("Locked Slots", c04083_ait.storageOverlayLockedSlots, bPh, n2, n4);
            this.a("Gui Scale", c04083_ait.storageOverlayScale, bPi, n2, n4);
            C05125_db.jP.C(n4, 0, n3, (int)d4);
        }
        if (this.bPu && (n = C05125_db.jP.C(0, 0, (int)d3, (int)d4)) != -1) {
            this.bPu = false;
            this.bPo.d(0.0, 250L);
        }
        int n6 = (int)(119.0 * this.bPo.getValue()) * 0x1000000;
        C05125_db.jP.f(n2, 0, (int)d3, (int)d4, n6);
        C05125_db.iW.s(0.0f, 0.0f, -100.0f);
    }

    private void aWW() {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        double d2 = this.aWX();
        double d3 = (double)C05125_db.minecraft.UK() / d2;
        double d4 = (double)C05125_db.minecraft.UL() / d2;
        int n = c04083_ait.storageMenuChestsPerRow.getValue() + 2;
        int n2 = 164;
        int n3 = 9;
        int n4 = 84;
        int n5 = (n2 + n3) * n + n3;
        while ((double)n5 > d3 * 0.9 && c04083_ait.storageMenuChestsPerRow.getValue() > 0) {
            c04083_ait.storageMenuChestsPerRow.decrement();
            n = c04083_ait.storageMenuChestsPerRow.getValue() + 2;
            n5 = (n2 + n3) * n + n3;
        }
        int n6 = 75 * (c04083_ait.storageMenuHeight.getValue() + 2);
        while ((double)(n6 + n4) > d4 * 0.9 && c04083_ait.storageMenuHeight.getValue() > 0) {
            c04083_ait.storageMenuHeight.decrement();
            n6 = 75 * (c04083_ait.storageMenuHeight.getValue() + 2);
        }
    }

    private void a(String string, MutableBoolean mutableBoolean, int n, int n2) {
        int n3;
        String string2 = string + ": ";
        if (C05125_db.jP.a(string2 = string2 + (mutableBoolean.getValue() != false ? (Object)((Object)C02489_WZ.GREEN) + "ON" : (Object)((Object)C02489_WZ.RED) + "OFF"), n2 + 10, this.bPy, n - 20, 16, 1 + ((n - 19) / 2 - (n3 = (int)((double)C05125_db.jP.cq(string2) * 1.6)) / 2)) != -1) {
            mutableBoolean.setValue(mutableBoolean.getValue() == false);
        }
        this.bPy += 26;
    }

    private boolean a(String string, MutableInt mutableInt, String[] stringArray, int n, int n2) {
        int n3;
        String string2 = string + ": ";
        if (mutableInt.getValue() >= stringArray.length) {
            mutableInt.setValue(0);
        }
        if (C05125_db.jP.a(string2 = string2 + stringArray[mutableInt.getValue()], n2 + 10, this.bPy, n - 20, 16, 1 + ((n - 19) / 2 - (n3 = (int)((double)C05125_db.jP.cq(string2) * 1.6)) / 2)) != -1) {
            mutableInt.setValue(mutableInt.getValue() + 1);
            if (mutableInt.getValue() >= stringArray.length) {
                mutableInt.setValue(0);
            }
            this.bPy += 26;
            return true;
        }
        this.bPy += 26;
        return false;
    }

    private boolean g(String string, int n, int n2) {
        int n3 = (int)((double)C05125_db.jP.cq(string) * 1.6);
        if (C05125_db.jP.a(string, n2 + 10, this.bPy, n - 20, 16, 1 + ((n - 19) / 2 - n3 / 2)) != -1) {
            this.bPy += 26;
            return true;
        }
        this.bPy += 26;
        return false;
    }

    private void bz(int n, int n2) {
        C05125_db.jP.aj(n, this.bPy, n2 - 3);
        this.bPy += 10;
    }

    private double aWX() {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.storageOverlayScale.getValue() != 0) {
            int n = c04083_ait.storageOverlayScale.getValue();
            return (double)n / (double)C07027_cb.bCU();
        }
        return 1.0;
    }

    @Override
    public void a(C02508_Ws c02508_Ws, int n, int n2, int n3) {
        double d2 = this.aWX();
        C05125_db.jP.c("StorageOverlay", (int)((double)n / d2), (int)((double)n2 / d2), n3);
        super.a(c02508_Ws, n, n2, n3);
    }

    @Override
    public void b(C02508_Ws c02508_Ws, int n, int n2, int n3) {
        double d2 = this.aWX();
        C05125_db.jP.d("StorageOverlay", (int)((double)n / d2), (int)((double)n2 / d2), n3);
        super.b(c02508_Ws, n, n2, n3);
    }

    @Override
    public boolean a(C02508_Ws c02508_Ws, int n, char c2, boolean bl) {
        super.a(c02508_Ws, n, c2, bl);
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.storageOverlayAutofocusInputbox.isTrue() && !this.bPu && Character.isAlphabetic(c2)) {
            this.bPB = true;
            C05125_db.jP.a("StorageOverlay", n, c2, bl);
            return true;
        }
        if (C05125_db.jP.a("StorageOverlay", n, c2, bl)) {
            return true;
        }
        if (this.bPC && (n == 1 || n == 256) && bl) {
            C04491_aqd.bNk.uY();
            return true;
        }
        return false;
    }

    public boolean C(Class clazz) {
        return false;
    }

    @Override
    public boolean aVQ() {
        return false;
    }

    @Override
    public void a(C02508_Ws c02508_Ws, int n) {
        int n2;
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        double d2 = this.aWX();
        double d3 = (double)C05125_db.minecraft.UK() / d2;
        double d4 = (double)C05125_db.minecraft.UL() / d2;
        if (c04083_ait.storageMenuStyle.getValue() == 0 && !this.bPC) {
            if (this.bPq != null) {
                return;
            }
            int n3 = 164;
            int n4 = 102;
            int n5 = 18;
            int n6 = (int)(d3 / (double)(n3 + n5));
            n2 = (int)((double)(n4 + n5) * Math.ceil((float)this.bPs / (float)n6) - d4 + (double)n5);
        } else {
            int n7 = c04083_ait.storageMenuChestsPerRow.getValue() + 2;
            int n8 = 102;
            int n9 = 9;
            int n10 = 75 * (c04083_ait.storageMenuHeight.getValue() + 2);
            n2 = (int)((double)(n8 + n9) * Math.ceil((float)this.bPs / (float)n7) - (double)n10 + (double)n9);
        }
        this.bPp += n / C07027_cb.bCU();
        if (this.bPp < -n2) {
            this.bPp = -n2;
        }
        if (this.bPp > 0) {
            this.bPp = 0;
        }
        this.bPk.d(this.bPp, 250L);
        super.a(c02508_Ws, n);
    }

    @Override
    public void uY() {
        C05125_db.jP.ji("StorageOverlay");
        C05125_db.jP.jj("StorageOverlay");
        if (this.bPC) {
            C05125_db.jp.m(() -> {
                if (C05125_db.getInstance().fI().p(C05687_oG.class)) {
                    C05125_db.getInstance().fI().r(C05687_oG.class).aS(false);
                    C05125_db.getInstance().fI().r(C05687_oG.class).aI(true);
                }
            });
            this.bPC = false;
        }
        this.bPD = null;
        for (C04468_aqG c04468_aqG : this.aXb()) {
            if (c04468_aqG == null) continue;
            c04468_aqG.aWJ();
        }
        super.uY();
    }

    @Override
    public void aVP() {
        C05125_db.jP.jn("StorageOverlay");
        super.aVP();
    }

    private boolean aWY() {
        return "Storage".equals(C04569_asB.bbc().orElse(null));
    }

    private boolean aWZ() {
        return C04569_asB.bbc().map(string -> string.contains(" Backpack ") && string.contains("(Slot #")).orElse(false);
    }

    private boolean aXa() {
        return C04569_asB.bbc().map(string -> string.startsWith("Ender Chest (")).orElse(false);
    }

    private List<C04468_aqG> aXb() {
        List<C04468_aqG> list;
        if (this.bPC && this.bPD != null) {
            return this.bPD;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return Collections.emptyList();
        }
        if (!bPj) {
            this.aXc();
        }
        if ((list = C04083_ait.bhr.aFf().storageGuiInventories.get(c02374_UQ.WM() + " - " + this.blK)) == null) {
            int n;
            list = new ArrayList<C04468_aqG>();
            for (n = 0; n < 9; ++n) {
                list.add(null);
            }
            for (n = 0; n < 18; ++n) {
                list.add(null);
            }
            C04083_ait.bhr.aFf().storageGuiInventories.put(c02374_UQ.WM() + " - " + this.blK, list);
        }
        return list;
    }

    public void a(List<C03119_aIS.N04114_l> list, C03119_aIS.N04114_l n04114_l, C03119_aIS.N04114_l n04114_l2) {
        C04468_aqG c04468_aqG;
        int n;
        Object object;
        int n2;
        Object object2;
        if (C05125_db.getInstance().fI().p(C05687_oG.class)) {
            C05125_db.getInstance().fI().r(C05687_oG.class).aS(true);
            C05125_db.getInstance().fI().r(C05687_oG.class).aI(false);
        }
        int n3 = 0;
        this.bPD = new ArrayList<C04468_aqG>();
        if (n04114_l != null && n04114_l.bzD() != null && n04114_l.bzD().ej("i")) {
            object2 = n04114_l.bzD().n("i", 10);
            n2 = 36;
            object = new C04468_aqG(0, false);
            ((C04468_aqG)object).setName("Inventory");
            ((C04468_aqG)object).av(this.a((C02426_VP)object2, n2, 0));
            ((C04468_aqG)object).bPb = true;
            this.bPD.add((C04468_aqG)object);
        }
        if (n04114_l2 != null && n04114_l2.bzD() != null && n04114_l2.bzD().ej("i")) {
            object2 = n04114_l2.bzD().n("i", 10);
            n2 = 45;
            int n4 = object2.adB() / 45;
            for (n = 0; n < n4; ++n) {
                c04468_aqG = new C04468_aqG(n + 1, true);
                c04468_aqG.setName("Ender Chest (" + (n + 1) + "/" + n4 + ")");
                c04468_aqG.av(this.a((C02426_VP)object2, n2, n * n2));
                this.bPD.add(c04468_aqG);
            }
        }
        for (C03119_aIS.N04114_l n04114_l3 : list) {
            object = null;
            n = 45;
            if (n04114_l3 != null && n04114_l3.bzD() != null && n04114_l3.bzD().ej("i")) {
                object = n04114_l3.bzD().n("i", 10);
                n = object.adB() > n ? object.adB() : Math.min(n, object.adB());
            }
            c04468_aqG = new C04468_aqG(n3++, false);
            c04468_aqG.setName("Backpack #" + n3);
            c04468_aqG.av(this.a((C02426_VP)object, n, 0));
            this.bPD.add(c04468_aqG);
        }
        C05125_db.jp.m(() -> {
            this.bPC = true;
        });
    }

    private List<C02444_Vh> a(C02426_VP c02426_VP, int n, int n2) {
        ArrayList<C02444_Vh> arrayList = new ArrayList<C02444_Vh>();
        for (int i = n2; i < n + n2; ++i) {
            C02444_Vh c02444_Vh = null;
            if (c02426_VP != null && i < c02426_VP.adB()) {
                C02425_VO c02425_VO = c02426_VP.cY(i);
                c02444_Vh = C05687_oG.a(c02425_VO);
            }
            if (c02444_Vh == null || c02444_Vh.isEmpty()) {
                arrayList.add(C02450_Vn.aLm);
                continue;
            }
            arrayList.add(c02444_Vh);
        }
        return arrayList;
    }

    private void aXc() {
        bPj = true;
        C04083_ait.bhc.a((Map<C04267_amR, C03119_aIS.N04122_t> map) -> {
            if (!(map != null && map.containsKey((Object)C04267_amR.BACKPACK) && map.containsKey((Object)C04267_amR.BACKPACK_ICONS) && map.containsKey((Object)C04267_amR.ENDERCHEST))) {
                return;
            }
            C05125_db.jp.b(() -> {
                int n;
                Object j;
                Object object;
                Object i;
                C03119_aIS.N04122_t n04122_t = (C03119_aIS.N04122_t)map.get((Object)C04267_amR.BACKPACK);
                C03119_aIS.N04122_t n04122_t2 = (C03119_aIS.N04122_t)map.get((Object)C04267_amR.BACKPACK_ICONS);
                C03119_aIS.N04122_t n04122_t3 = (C03119_aIS.N04122_t)map.get((Object)C04267_amR.ENDERCHEST);
                if (n04122_t == null || n04122_t2 == null || n04122_t3 == null || n04122_t3.inventories.isEmpty()) {
                    LOGGER.debug("Found no storage inventory data for player!");
                    return;
                }
                for (Map.Entry<Integer, C03119_aIS.N04114_l> object42 : n04122_t.inventories.entrySet()) {
                    Object object2;
                    int arrayList = object42.getKey();
                    C03119_aIS.N04114_l n2 = object42.getValue();
                    i = "Backpack (Slot #" + (arrayList + 1) + ")";
                    object = n04122_t2.inventories.get(arrayList);
                    if (object != null && ((C03119_aIS.N04114_l)object).bzD() != null && ((C03119_aIS.N04114_l)object).bzD().ej("i") && (j = ((C03119_aIS.N04114_l)object).bzD().n("i", 10)).adB() == 1 && (object2 = j.cY(0)).ej("tag") && object2.en("tag").ej("display")) {
                        i = C02489_WZ.getTextWithoutFormattingCodes(object2.en("tag").en("display").getString("Name"));
                        i = (String)i + " (Slot #" + (arrayList + 1) + ")";
                    }
                    if (!n2.bzD().ej("i")) continue;
                    j = n2.bzD().n("i", 10);
                    object2 = new ArrayList();
                    for (int k = 0; k < Math.min(j.adB(), 45); ++k) {
                        C02425_VO c02425_VO = j.cY(k);
                        C02444_Vh c02444_Vh = C05687_oG.a(c02425_VO);
                        object2.add(c02444_Vh);
                    }
                    i = this.aXb().get(arrayList + 9);
                    if (i == null) {
                        i = new C04468_aqG(arrayList + 1, false);
                        this.aXb().set(arrayList + 9, (C04468_aqG)i);
                    }
                    ((C04468_aqG)i).setName((String)i);
                    ((C04468_aqG)i).av((List<C02444_Vh>)object2);
                }
                C03119_aIS.N04114_l n04114_l = n04122_t3.inventories.get(0);
                if (!n04114_l.bzD().ej("i")) {
                    return;
                }
                C02426_VP c02426_VP = n04114_l.bzD().n("i", 10);
                ArrayList<ArrayList<C02444_Vh>> arrayList = new ArrayList<ArrayList<C02444_Vh>>();
                for (n = 0; n < c02426_VP.adB(); ++n) {
                    i = c02426_VP.cY(n);
                    object = C05687_oG.a((C02425_VO)i);
                    arrayList.add((ArrayList<C02444_Vh>)object);
                }
                n = (int)Math.ceil((double)arrayList.size() / 45.0);
                for (int k = 0; k < n; ++k) {
                    object = new ArrayList<C02444_Vh>();
                    for (int i2 = 0; i2 < Math.min(45, arrayList.size() - k * 45); ++i2) {
                        object.add(arrayList.get(i2 + k * 45));
                    }
                    j = this.aXb().get(k);
                    if (j == null) {
                        j = new C04468_aqG(k + 1, true);
                        this.aXb().set(k, (C04468_aqG)j);
                    }
                    ((C04468_aqG)j).setName("Ender Chest (" + (k + 1) + "/" + n + ")");
                    ((C04468_aqG)j).av((List<C02444_Vh>)object);
                }
            }, 0L);
        }, C04267_amR.BACKPACK, C04267_amR.BACKPACK_ICONS, C04267_amR.ENDERCHEST);
    }

    public void gR(String string) {
        this.blK = string;
        bPj = false;
    }
}


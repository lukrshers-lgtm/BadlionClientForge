/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.List;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01594_Ff;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01813_Jm;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01948_MO;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05263_gG;
import net.badlion.a.C05269_gM;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06931_aQ;
import net.badlion.clientcommon.util.C06956_ap;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableInt;

public class C01593_Fe
extends C01325_Ab<C01593_Fe> {
    public static boolean afA = false;
    private static final List<C02565_Xw.N03455_a> afB = Arrays.asList(C02565_Xw.N03455_a.KEY_F1, C02565_Xw.N03455_a.KEY_F2, C02565_Xw.N03455_a.KEY_F3, C02565_Xw.N03455_a.KEY_F4, C02565_Xw.N03455_a.KEY_F4, C02565_Xw.N03455_a.KEY_F5, C02565_Xw.N03455_a.KEY_F6, C02565_Xw.N03455_a.KEY_F7, C02565_Xw.N03455_a.KEY_F8, C02565_Xw.N03455_a.KEY_F9, C02565_Xw.N03455_a.KEY_F10, C02565_Xw.N03455_a.KEY_F11, C02565_Xw.N03455_a.KEY_F12, C02565_Xw.N03455_a.KEY_UNKNOWN, C02565_Xw.N03455_a.KEY_ESCAPE, C02565_Xw.N03455_a.KEY_CAPS_LOCK, C02565_Xw.N03455_a.KEY_SCROLL_LOCK, C02565_Xw.N03455_a.KEY_POWER);
    private final C01730_II SL;
    private final MutableInt renderStringId = new MutableInt(-1);
    private final String category;
    private C05295_gm afC;
    private boolean Hx = false;
    private C07049_cx<C05295_gm> Pk;
    private boolean afD = false;
    private int afE = -1;
    private int afF = -1;
    private int afG = -1;
    private int afH = -1;

    public C01593_Fe(C05295_gm c05295_gm, String string) {
        if (c05295_gm == null) {
            throw new IllegalArgumentException("MultiKeybind element created with null keybind!");
        }
        this.afC = c05295_gm;
        this.category = string;
        this.a(C01856_Kc.RENDER, C01856_Kc.KEY_PRESS, C01856_Kc.KEY_RELEASE, C01856_Kc.MOUSE_CLICK, C01856_Kc.MOUSE_HOVER, C01856_Kc.CURSOR_TYPE);
        this.bT("keybind");
        this.SL = ((C01730_II)new C01730_II(this.Ew(), new String[0]).a(C01731_IJ.N02504_a.LEFT)).cC(true);
        this.y(this.SL);
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        C06227_yQ c06227_yQ = C05125_db.getInstance().fI();
        if (!this.afD) {
            if (n3 == 0 && this.H(n, n2) && !c06227_yQ.Ah()) {
                this.afC.G(true);
                C06227_yQ.bc(true);
                this.afD = true;
                c06227_yQ.q(this);
                this.SL.cA("");
                this.SL.cD(true);
                return true;
            }
        } else {
            int n4 = -100 + n3;
            return this.bm(n4);
        }
        return false;
    }

    @Override
    public C05263_gG.N06624_a B(int n, int n2) {
        if (C06956_ap.b(n, n2, (double)this.x, this.y, (double)this.width, this.height)) {
            return C05263_gG.N06624_a.HAND;
        }
        return super.B(n, n2);
    }

    @Override
    public boolean d(char c2, int n) {
        if (n <= -98) {
            return false;
        }
        if (this.afD) {
            return this.bm(n);
        }
        return false;
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        if (bl) {
            this.Hx = false;
            return false;
        }
        this.Hx = this.H(n, n2);
        return this.Hx;
    }

    /*
     * Enabled aggressive block sorting
     */
    private boolean bm(int n) {
        if (n == C05125_db.jG.j(C02565_Xw.N03455_a.KEY_ESCAPE)) {
            this.afE = 0;
            this.afF = -1;
            this.afG = -1;
            this.afH = -1;
            this.save();
            return true;
        }
        C02565_Xw.N03455_a n03455_a = C05125_db.jG.dL(n);
        if (this.afC.ml()) {
            if (C05125_db.jG.l(n03455_a)) {
                if (!this.aa(this.afG, this.afH)) {
                    this.cancel();
                    return true;
                }
                this.afF = n;
            } else if (C05125_db.jG.m(n03455_a)) {
                if (!this.aa(this.afF, this.afH)) {
                    this.cancel();
                    return true;
                }
                this.afG = n;
            } else if (C05125_db.jG.n(n03455_a)) {
                if (!this.aa(this.afF, this.afG)) {
                    this.cancel();
                    return true;
                }
                this.afH = n;
            } else {
                if ((this.afF >= 0 || this.afG >= 0 || this.afH >= 0) && afB.contains((Object)n03455_a)) {
                    C05125_db.getInstance().fI().b(new C05823_qk(C01883_LC.b("Keybind", new Object[0]), C01883_LC.b("You are not allowed to combine keys with {0}", C05125_db.minecraft.getKeyName(n)), C01883_LC.b("Ok", new Object[0]), null, null), true);
                    this.cancel();
                    return true;
                }
                this.afE = n;
                this.save();
                return true;
            }
        }
        if (this.afE == -1) {
            this.afE = n;
        }
        if (!this.afC.ml()) {
            this.save();
        }
        return true;
    }

    @Override
    public boolean e(char c2, int n) {
        if (this.afD) {
            this.save();
            return true;
        }
        return false;
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        float f2;
        super.a(c01739_IR);
        C05269_gM<?> c05269_gM = this.nv();
        C01813_Jm c01813_Jm = c05269_gM.om();
        C05125_db.iW.aen();
        C05125_db.iW.aea();
        String string = "";
        if (this.afD) {
            if (this.afC.ml()) {
                if (this.afF >= 0) {
                    string = string + "CTRL + ";
                } else if (this.afG >= 0) {
                    string = string + "ALT + ";
                } else if (this.afH >= 0) {
                    string = string + "SHIFT + ";
                }
            }
            string = System.currentTimeMillis() % 1000L > 500L ? string + "" : string + "____";
        } else {
            string = this.afC.getName();
        }
        float f3 = c01813_Jm.Ji();
        float f4 = this.width - 2.0f;
        String string2 = C06931_aQ.a(string, f4, new C01594_Ff(this, f3));
        if (string2 != null) {
            f2 = C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_BOLD, f3, string2);
        } else {
            f2 = C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_BOLD, f3, string);
            string2 = string;
        }
        float f5 = this.x + (this.width - f2) * 0.5f;
        float f6 = this.y + this.height * 0.5f;
        boolean bl = C05125_db.jI.c(this.afC, this.category);
        int n = 255;
        if (bl && !this.afD) {
            n = 0;
        }
        C06908_U c06908_U = c01813_Jm.getTextColor().Ay();
        C05125_db.customFontManager.a(this.Hv, this.Wf, this.renderStringId, c01739_IR.om().Jj(), f5, f6, f3, string2, C01948_MO.DESCENT, C01948_MO.ASCENT, c06908_U.getRed(), c06908_U.getGreen() & n, c06908_U.getBlue() & n, c06908_U.getAlpha());
    }

    @Override
    protected C02797_aCO d(C05269_gM<?> c05269_gM) {
        if (this.Hx && c05269_gM.oh() != null) {
            return c05269_gM.oh();
        }
        return super.d(c05269_gM);
    }

    private boolean aa(int n, int n2) {
        if (n != -1 || n2 != -1) {
            C05125_db.getInstance().fI().b(new C05823_qk(C01883_LC.b("Keybind", new Object[0]), C01883_LC.b("You can only use CTRL + ?, ALT + ? or SHIFT + ? and no CTRL + SHIFT + ? combination", new Object[0]), C01883_LC.b("Ok", new Object[0]), null, null), true);
            return false;
        }
        return true;
    }

    private void cancel() {
        this.afE = -1;
        this.afF = -1;
        this.afG = -1;
        this.afH = -1;
        C06227_yQ.bc(false);
        this.afC.G(false);
        this.afD = false;
        C05125_db.getInstance().fI().q((C06310_zu<?>)null);
        this.SL.cA(this.Ew());
    }

    private void save() {
        this.afC.reset();
        if (this.afE != -1) {
            this.afC.mi().setValue(this.afF >= 0 && this.afF != this.afE);
            this.afC.mj().setValue(this.afG >= 0 && this.afG != this.afE);
            this.afC.mk().setValue(this.afH >= 0 && this.afH != this.afE);
            this.afC.b(C05125_db.jG.dL(this.afE));
        }
        this.cancel();
        if (this.Pk != null) {
            this.Pk.update(this.afC);
        }
        C05125_db.getInstance().getModProfileManager().aof();
    }

    public C01593_Fe C(C07049_cx<C05295_gm> c07049_cx) {
        this.Pk = c07049_cx;
        return this;
    }

    public C01593_Fe e(C05295_gm c05295_gm) {
        if (c05295_gm == null) {
            throw new RuntimeException("MultiKeybind element received update with null keybind!");
        }
        this.afC = c05295_gm;
        return this;
    }

    private String Ew() {
        String string = C05125_db.jI.a(this.afC, this.category);
        return string != null ? C01883_LC.b("Overridden by: {0}", string) : "";
    }
}


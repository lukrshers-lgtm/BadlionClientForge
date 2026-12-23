/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01813_Jm;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01948_MO;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02468_WE;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C05125_db;
import net.badlion.a.C05263_gG;
import net.badlion.a.C05269_gM;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06956_ap;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableInt;

public class C01596_Fh
extends C01325_Ab<C01596_Fh> {
    private final MutableInt renderStringId = new MutableInt(-1);
    private C07049_cx<Integer> Pk;
    private C02468_WE afL;
    private boolean afD = false;
    private long afM = -1L;

    public C01596_Fh(C02468_WE c02468_WE) {
        this.a(c02468_WE);
        this.a(C01856_Kc.RENDER, C01856_Kc.KEY_PRESS, C01856_Kc.MOUSE_CLICK, C01856_Kc.KEY_RELEASE, C01856_Kc.CURSOR_TYPE);
        this.bT("keybind");
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (!this.afD) {
            if (this.afM != -1L && System.currentTimeMillis() - this.afM <= 250L) {
                this.afM = -1L;
                return false;
            }
            if (n3 == 0 && C06956_ap.b(n, n2, (double)this.x, this.y, (double)this.width, this.height)) {
                C06227_yQ.bc(true);
                this.afD = true;
                C05125_db.getInstance().fI().q(this);
                return true;
            }
        } else {
            this.i(n3, true);
            return true;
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
        if (this.afD) {
            if (n == C05125_db.jG.j(C02565_Xw.N03455_a.KEY_ESCAPE)) {
                C05125_db.minecraft.getGameSettings().a(this.afL, C05125_db.getInstance().fr().is1_14AndUp() ? -1 : 0, false);
                this.cancel();
                return true;
            }
            if (n < 0) {
                this.i(n + 100, true);
            } else {
                this.i(n, false);
            }
        }
        return super.d(c2, n);
    }

    @Override
    public boolean e(char c2, int n) {
        if (this.afD) {
            this.cancel();
            return true;
        }
        return false;
    }

    private void cancel() {
        C06227_yQ.bc(false);
        this.afD = false;
        C05125_db.getInstance().fI().q((C06310_zu<?>)null);
    }

    private void i(int n, boolean bl) {
        C05125_db.minecraft.getGameSettings().a(this.afL, n, bl);
        this.afM = System.currentTimeMillis();
        this.cancel();
        if (this.Pk != null) {
            this.Pk.update(bl ? n - 100 : n);
        }
        C05125_db.getInstance().getWrapper().getModProfileManager().aof();
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        String string;
        boolean bl;
        super.a(c01739_IR);
        C05269_gM<?> c05269_gM = this.nv();
        C01813_Jm c01813_Jm = c05269_gM.om();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.aen();
        C05125_db.iW.aea();
        boolean bl2 = bl = this.afL.getKeyCode() == -1 || this.afL.getKeyCode() == 0;
        if (this.afD) {
            string = System.currentTimeMillis() % 1000L > 500L ? "" : "____";
        } else {
            String string2 = this.Ey().ahY();
            string = string2 != null && !bl ? string2 : "NONE";
            string = string.toUpperCase(Locale.ROOT);
        }
        float f2 = c01813_Jm.Ji();
        float f3 = this.width - 2.0f;
        string = C05125_db.customFontManager.a(f3, C01953_MT.OPEN_SANS_BOLD, f2, string);
        float f4 = C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_BOLD, f2, string);
        float f5 = this.x + (this.width - f4) * 0.5f;
        float f6 = this.y + this.height * 0.5f;
        boolean bl3 = false;
        if (!bl) {
            bl3 = C05125_db.jI.b(this.afL.getKeyCode(), this.afL);
        }
        int n = 255;
        if (bl3 && !this.afD) {
            n = 0;
        }
        C06908_U c06908_U = c01813_Jm.getTextColor().Ay();
        C05125_db.customFontManager.a(this.Hv, this.Wf, this.renderStringId, c01739_IR.om().Jj(), f5, f6, f2, string, C01948_MO.DESCENT, C01948_MO.ASCENT, c06908_U.getRed(), c06908_U.getGreen() & n, c06908_U.getBlue() & n, c06908_U.getAlpha());
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
    }

    public C02468_WE Ey() {
        return this.afL;
    }

    public void a(C02468_WE c02468_WE) {
        this.afL = c02468_WE;
    }

    public C01596_Fh D(C07049_cx<Integer> c07049_cx) {
        this.Pk = c07049_cx;
        return this;
    }
}


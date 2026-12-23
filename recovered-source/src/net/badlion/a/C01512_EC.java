/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.commons.lang3.SystemUtils
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01513_ED;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01527_ER;
import net.badlion.a.C01529_ET;
import net.badlion.a.C01533_EX;
import net.badlion.a.C01570_FH;
import net.badlion.a.C01576_FN;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01813_Jm;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01857_Kd;
import net.badlion.a.C01948_MO;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C05125_db;
import net.badlion.a.C05263_gG;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05269_gM;
import net.badlion.a.C05650_nW;
import net.badlion.a.C05656_nc;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06930_aP;
import net.badlion.clientcommon.util.C07028_cc;
import net.badlion.clientcommon.util.C07040_co;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.SystemUtils;
import org.apache.commons.lang3.mutable.MutableInt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class C01512_EC
extends C01331_Ah<C01512_EC> {
    private static final int adM = 500;
    private static final float adN = 0.2f;
    private static final int adO = 500;
    private static final float adP = 0.0625f;
    private final StringBuilder adQ;
    private String adR = "";
    private final boolean adS;
    private String adT;
    private C01529_ET adU;
    private int maxLength;
    private boolean adV;
    private boolean adW;
    private boolean adX;
    private boolean focused;
    private int adY;
    @NotNull
    private N02278_g adZ = new N02276_e(0, null);
    private int[] aea;
    private int aeb;
    private float aec;
    private float aed;
    private float aee;
    private int aef;
    private int aeg;
    private float aeh;
    private int aei;
    private float aej;
    private float aek;
    @Nullable
    private String KH = null;
    private int ael = -1;
    private int aem;
    private int aen;
    private int aeo;
    private int aep;
    private int aeq;
    private N02275_d aer = N02275_d.NONE;
    private long aes;
    private long aet;
    private long aeu;
    private final MutableInt aev = new MutableInt(-1);
    private final List<C01533_EX> aew = new ArrayList<C01533_EX>();
    private int aex = 0;
    private long aey = -1L;
    private long aez = -1L;
    private C07040_co<Boolean> aeA;
    private C07049_cx<String> aeB;
    private C07049_cx<String> aeC;
    private C07049_cx<String> aeD;
    private C07049_cx<String> aeE;
    private C07049_cx<Void> aeF;

    protected C01512_EC(float f2, C01529_ET c01529_ET, String string, int n, boolean bl) {
        super(string, f2);
        this.adU = c01529_ET;
        this.maxLength = n;
        this.adS = bl;
        this.adQ = new StringBuilder();
        this.adT = string;
        this.aea = new int[1];
        this.aeb = 1;
        this.a(C01856_Kc.KEY_PRESS, C01856_Kc.MOUSE_MOVE, C01856_Kc.MOUSE_ACTION, C01856_Kc.MOUSE_CLICK, C01856_Kc.CURSOR_TYPE, C01856_Kc.TICK, C01856_Kc.VISIBILITY);
        if (C05125_db.getInstance() != null) {
            this.bT("unfocused-text");
        }
        this.cc(false);
        this.DP();
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        float f2;
        float f3;
        float f4;
        this.aef = 0;
        this.aeg = 0;
        float f5 = 0.0f;
        if ((double)this.maxLength * 0.2 >= (double)this.adY) {
            String string = "(" + this.adY + ")";
            f5 = C05125_db.customFontManager.a(this.XK, this.nv().om().Ji(), string) + 2.0f;
        }
        if ((f4 = Math.max(0.0f, this.aec + (f3 = this.nv().om().Ji() * 0.0625f) - this.width + f5)) > (f2 = Math.min(this.aec, (float)C02524_XH.cy(this.aek)))) {
            f4 = f2;
        }
        this.aej = C02524_XH.v(this.aej, f4, f2);
        this.aek = 0.0f;
        this.aeh = 0.0f;
        this.aei = 0;
        if (this.adZ instanceof N02273_b) {
            N02273_b n02273_b = (N02273_b)this.adZ;
            for (int i = n02273_b.DY(); i <= n02273_b.DZ(); ++i) {
                int n = this.aea[i];
                int n2 = Math.min(n + n02273_b.Eb(), this.be(i));
                float f6 = this.X(n, n2);
                if (!(f6 >= this.aeh)) continue;
                this.aeh = f6;
                this.aei = n2;
            }
        }
        super.a(c01739_IR);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    protected void a(MutableInt mutableInt, MutableInt mutableInt2, String string, float f2, float f3, C01739_IR c01739_IR, C01813_Jm c01813_Jm) {
        try {
            float f4;
            C07028_cc.V((int)this.x, (int)this.y, (int)this.width, (int)this.height);
            int n = this.aef + string.length();
            float f5 = f2 - this.aej;
            float f6 = 0.0f;
            float f7 = c01813_Jm.Ji();
            C01953_MT c01953_MT = c01739_IR.om().Jj();
            float f8 = C05125_db.customFontManager.a(c01953_MT, f7, C01948_MO.ASCENT, C01948_MO.DESCENT);
            if (this.adQ.length() == 0) {
                c01813_Jm = this.nv().on();
                n = 0;
            }
            float f9 = 0.0f;
            f9 += C05125_db.customFontManager.a(c01953_MT, f7, this.XR, C01948_MO.ASCENT);
            f9 += C05125_db.customFontManager.a(c01953_MT, f7, this.XS, C01948_MO.ASCENT);
            f9 = (float)Math.ceil((double)f9 * 0.5);
            if (this.KH != null && this.ael >= this.aef && this.ael <= n) {
                f4 = this.X(this.aef, this.ael);
                float f10 = this.X(this.ael, this.ael + this.KH.length());
                C05265_gI.a((float)((int)(f5 + f4)), (float)((int)(f3 + f9)), f10, (float)((int)f8), c01739_IR.HD().brm());
            }
            if (this.focused) {
                f4 = this.a(f7, c01813_Jm) * this.XJ;
                if (this.adX) {
                    f6 = this.a(f2, f3 + f9, c01813_Jm);
                    C07028_cc.bCZ();
                    C07028_cc.V((int)this.x, (int)this.y, (int)(this.width - f6), (int)this.height);
                }
                if (this.adZ instanceof N02276_e) {
                    N02276_e n02276_e = (N02276_e)this.adZ;
                    int n2 = Math.min(n02276_e.aeO, n02276_e.aeN);
                    int n3 = Math.max(n02276_e.aeO, n02276_e.aeN);
                    if (this.aef <= n3 && n2 <= n) {
                        int n4 = Math.max(n2, this.aef);
                        int n5 = Math.min(n3, n);
                        float f11 = this.X(this.aef, n4);
                        float f12 = this.X(n4, n5);
                        float f13 = this.X(n5, n);
                        if (n3 > n5) {
                            f12 += this.f(' ');
                        }
                        float f14 = f11 + f12 + f13 + f7 * 0.0625f - this.width + f6;
                        this.aek = Math.max(this.aek, f14);
                        if (f12 != 0.0f) {
                            C05265_gI.a((float)((int)(f5 + f11)), (float)((int)(f3 + f9)), f12, (float)((int)f8), c01739_IR.HD());
                        }
                    }
                    if (this.aef <= this.adZ.aeO && this.adZ.aeO <= n) {
                        this.aec = this.X(this.aef, this.adZ.aeO);
                        this.aee = f3;
                        this.a(f5 + this.aec, f3 + f9, f8, c01813_Jm);
                    }
                } else if (this.adZ instanceof N02273_b) {
                    N02273_b n02273_b = (N02273_b)this.adZ;
                    int n6 = n02273_b.DY();
                    int n7 = n02273_b.DZ();
                    if (this.aeg >= n6 && this.aeg <= n7) {
                        this.aee = Math.min(this.aee, f3);
                        int n8 = Math.min(this.aef + n02273_b.Eb(), n);
                        float f15 = this.X(this.aef, Math.min(n, this.aef + n02273_b.Ea()));
                        float f16 = this.X(this.aef, n8);
                        if (this.aef + n02273_b.Eb() > n) {
                            f16 = Math.max(this.aeh, f16);
                            n8 = Math.max(n8, this.aei);
                        }
                        float f17 = f16 + this.X(n8, n) + f7 * 0.0625f - this.width + f6;
                        this.aek = Math.max(this.aek, f17);
                        C05265_gI.a((float)((int)(f5 + f15)), f3, f16 - f15, f4, c01739_IR.HD());
                        float f18 = n02273_b.aeL < 0 ? f15 : f16;
                        this.a(f5 + f18, f3, (float)Math.ceil(f4), c01813_Jm);
                        this.aec = Math.max(f18, this.aec);
                    }
                }
            } else {
                f5 = f2;
            }
            this.aef = n;
            ++this.aeg;
            if (this.aef < this.adQ.length() && this.adQ.charAt(this.aef) == '\n') {
                ++this.aef;
            }
            super.a(mutableInt, mutableInt2, string, f5, f3, c01739_IR, c01813_Jm);
        }
        finally {
            C07028_cc.bCZ();
        }
    }

    private void a(float f2, float f3, float f4, C01813_Jm c01813_Jm) {
        long l = System.currentTimeMillis();
        if (l - this.aet < 1024L || (l & 0x200L) != 0L) {
            long l2;
            float f5 = c01813_Jm.Ji();
            int n = (int)(f5 * 0.0625f);
            if (n == 0) {
                ++n;
            }
            if ((l2 = l - this.aeu) < 500L) {
                double d2 = 0.006283185307179587;
                double d3 = C02524_XH.sin(d2 * (double)l2);
                double d4 = d3 * C02524_XH.sin(10.0 * d2 * (double)l2);
                f2 = (float)((double)f2 + (double)(0.2f * f5) * d4);
            }
            C05265_gI.a((float)((int)f2), (float)((int)f3), (float)n, (float)((int)f4), c01813_Jm.getTextColor());
        }
    }

    private float a(float f2, float f3, C01813_Jm c01813_Jm) {
        int n;
        int n2;
        int n3;
        String string = "(" + this.adY + ")";
        float f4 = C05125_db.customFontManager.a(this.XK, c01813_Jm.Ji(), string);
        if (this.adY <= 0) {
            n3 = 220;
            n2 = 64;
            n = 64;
        } else if ((double)this.maxLength * 0.2 >= (double)this.adY) {
            n3 = 255;
            n2 = 111;
            n = 0;
        } else {
            return 0.0f;
        }
        C05125_db.customFontManager.a(this.Hv, this.Wf, this.aev, this.XK, f2 + this.width - f4, f3, c01813_Jm.Ji(), string, C01948_MO.ASCENT, C01948_MO.ASCENT, n3, n2, n, 255);
        return f4 + 2.0f;
    }

    @Override
    public boolean d(char c2, int n) {
        C01533_EX c01533_EX;
        if (!this.focused || n < 0) {
            return false;
        }
        C02565_Xw.N03455_a n03455_a = C05125_db.jG.dL(n);
        this.aer = N02275_d.NONE;
        String string = "";
        if (C05125_db.minecraft != null) {
            string = C05125_db.minecraft.getKeyName(n);
        }
        if (this.cg(string)) {
            return true;
        }
        if (this.e(n03455_a)) {
            return true;
        }
        if (this.g(n03455_a)) {
            return true;
        }
        if (this.f(n03455_a)) {
            return true;
        }
        if (this.h(n03455_a)) {
            return true;
        }
        if (c2 < ' ') {
            return false;
        }
        if (c2 == '\u00a7') {
            return false;
        }
        if (!this.e(c2)) {
            this.DN();
            return true;
        }
        boolean bl = true;
        if (!this.aew.isEmpty() && !(c01533_EX = this.aew.get(this.aew.size() - 1)).isFinished()) {
            if (c01533_EX.El() != C01533_EX.N02300_a.TYPING) {
                c01533_EX.bl(this.adZ.aeO);
                c01533_EX.cn(this.adQ.toString());
            } else {
                bl = false;
            }
        }
        if (bl) {
            this.a(new C01533_EX(C01533_EX.N02300_a.TYPING, this.adQ.toString(), this.adZ.aeO));
        }
        this.adZ.write(c2);
        this.cc(true);
        this.aey = System.currentTimeMillis();
        return true;
    }

    @Override
    public void G(int n, int n2) {
        this.aep = n;
        this.aeq = n2;
        switch (this.aer) {
            case SELECTING_CHARS: 
            case SELECTING_WORDS: 
            case SELECTING_LINES: 
            case DRAG: {
                break;
            }
            default: {
                return;
            }
        }
        N02276_e n02276_e = this.adZ.Ef();
        int n3 = this.f(n, n2, true);
        int n4 = this.aem;
        switch (this.aer) {
            case SELECTING_CHARS: {
                n4 = n02276_e.aeN;
                break;
            }
            case SELECTING_WORDS: {
                if (n3 < this.aem) {
                    n3 = this.a(n3 + 1, N02277_f.BEHIND);
                    n4 = this.aen;
                    break;
                }
                if (n3 > this.aen) {
                    n3 = this.a(n3 - 1, N02277_f.AHEAD);
                    break;
                }
                n3 = this.aen;
                break;
            }
            case SELECTING_LINES: {
                if (n3 < this.aem) {
                    n3 = this.aea[this.bc(n3)];
                    n4 = this.aen;
                    break;
                }
                if (n3 > this.aen) {
                    n3 = this.be(this.bc(n3));
                    break;
                }
                n3 = this.aen;
                break;
            }
            case DRAG: {
                n02276_e.Z(n3, n02276_e.aeN);
                return;
            }
        }
        n02276_e.Z(n3, n4);
    }

    @Override
    public boolean a(int n, int n2, int n3, C01857_Kd.N02652_a n02652_a) {
        N02276_e n02276_e = this.adZ.Ef();
        long l = System.currentTimeMillis();
        int n4 = this.f(n, n2, true);
        boolean bl = this.adZ.H(n, n2);
        boolean bl2 = n4 != this.aeo;
        switch (n02652_a) {
            case PRESS: {
                boolean bl3;
                if (!this.H(n, n2)) {
                    if (this.isFocused() && this.aeE != null) {
                        this.aeE.update(this.adQ.toString());
                    }
                    this.cb(false);
                    return false;
                }
                if (!this.DW()) {
                    return false;
                }
                if (this.aeD != null) {
                    this.aeD.update(this.adQ.toString());
                }
                this.cb(true);
                boolean bl4 = bl3 = l - this.aes < 500L;
                if (n3 == 2 && this.Hv instanceof C05650_nW && this.aeF != null) {
                    this.aeF.update(null);
                }
                N02275_d n02275_d = N02275_d.SELECTING_CHARS;
                this.aes = l;
                this.aeo = n4;
                if (bl3 && !bl2 && !this.isShiftDown()) {
                    switch (this.aer) {
                        case SELECTED_WORDS: {
                            n02275_d = N02275_d.SELECTING_LINES;
                            break;
                        }
                        case SELECTED_CHARS: 
                        case SELECTED_LINES: {
                            n02275_d = N02275_d.SELECTING_WORDS;
                        }
                    }
                }
                if (this.isShiftDown() || !bl || bl3 && !bl2) {
                    int n5 = n02276_e.aeN;
                    switch (n02275_d) {
                        case SELECTING_CHARS: {
                            if (this.isShiftDown()) break;
                            n5 = n4;
                            break;
                        }
                        case SELECTING_WORDS: {
                            n02276_e.Z(n4, n5);
                            n4 = this.a(n4, N02277_f.AHEAD);
                            n5 = this.a(n4, N02277_f.BEHIND);
                            break;
                        }
                        case SELECTING_LINES: {
                            int n6 = this.bc(n4);
                            n5 = this.aea[n6];
                            n4 = this.be(n6);
                        }
                    }
                    this.aem = Math.min(n4, n5);
                    this.aen = Math.max(n4, n5);
                    n02276_e.Z(n4, n5);
                } else {
                    n02275_d = N02275_d.PRE_DRAG;
                    n02276_e.Z(n4, n02276_e.aeN);
                }
                this.aer = n02275_d;
                break;
            }
            case RELEASE: {
                N02275_d n02275_d = N02275_d.NONE;
                switch (this.aer) {
                    case SELECTING_CHARS: {
                        n02275_d = N02275_d.SELECTED_CHARS;
                        break;
                    }
                    case SELECTING_WORDS: {
                        n02275_d = N02275_d.SELECTED_WORDS;
                        break;
                    }
                    case SELECTING_LINES: {
                        n02275_d = N02275_d.SELECTED_LINES;
                        break;
                    }
                    case PRE_DRAG: {
                        n02276_e.Z(n4, n4);
                        n02275_d = N02275_d.SELECTED_CHARS;
                        break;
                    }
                    case DRAG: {
                        String string = this.getSelectedText();
                        n02276_e.write(string);
                        n02276_e.Z(this.adZ.aeO, this.adZ.aeO + string.length());
                        this.cc(true);
                    }
                }
                this.aer = n02275_d;
                break;
            }
            case DRAG: {
                if (this.aer != N02275_d.PRE_DRAG) break;
                this.aer = N02275_d.DRAG;
            }
        }
        return this.isFocused();
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        return this.isFocused();
    }

    @Override
    public void nQ() {
        super.nQ();
        if (this.focused) {
            this.enableRepeatEvents(false);
            C06227_yQ.bc(false);
        }
    }

    @Override
    public void J(boolean bl) {
        if (!bl) {
            this.enableRepeatEvents(false);
            if (this.focused) {
                C06227_yQ.bc(false);
            }
        }
    }

    public C01512_EC b(C01331_Ah.N02081_a n02081_a, C01331_Ah.N02081_a n02081_a2) {
        if (n02081_a != C01331_Ah.N02081_a.ZERO) {
            throw new UnsupportedOperationException();
        }
        return (C01512_EC)super.a(n02081_a, n02081_a2);
    }

    @Override
    public C05263_gG.N06624_a B(int n, int n2) {
        return this.H(n, n2) ? C05263_gG.N06624_a.EDIT_TEXT : null;
    }

    @Override
    public void tick() {
        if (this.aey != -1L && this.aey + 1000L < System.currentTimeMillis()) {
            this.f(this.adQ.toString(), this.adZ.aeO);
        } else if (this.aez != -1L && this.aez + 1000L < System.currentTimeMillis()) {
            this.f(this.adQ.toString(), this.adZ.aeO);
        }
        switch (this.aer) {
            case SELECTING_CHARS: 
            case SELECTING_WORDS: 
            case SELECTING_LINES: 
            case DRAG: {
                float f2 = (float)this.aep - this.x;
                if (f2 > this.width) {
                    f2 -= this.width;
                } else if (f2 >= 0.0f) {
                    return;
                }
                this.aej += f2;
                break;
            }
            default: {
                return;
            }
        }
        int n = this.aep;
        int n2 = this.aeq;
        int n3 = C02524_XH.O(n, (int)this.x, (int)(this.x + this.width));
        int n4 = C02524_XH.O(n2, (int)this.y, (int)(this.y + this.height));
        this.G(n3, n4);
        this.aep = n;
        this.aeq = n2;
    }

    public C01512_EC cf(String string) {
        return this.a(string, true, true);
    }

    public C01512_EC a(String string, boolean bl, boolean bl2) {
        if (string == null) {
            string = "";
        }
        this.adQ.setLength(0);
        this.aea = new int[1];
        this.aeb = 1;
        this.adZ.Ef().Z(0, 0);
        this.adZ.write(string);
        this.DP();
        this.cc(bl2);
        if (bl) {
            this.aew.clear();
            this.aex = 0;
            this.aey = -1L;
            this.aez = -1L;
        }
        return this;
    }

    public void selectAll() {
        this.adZ.Ef().Z(this.adQ.length(), 0);
    }

    public C01512_EC cb(boolean bl) {
        if (this.focused == (bl &= this.DW())) {
            return this;
        }
        if (bl) {
            this.focused = true;
            this.aet = System.currentTimeMillis();
            if (this.Hv != null) {
                for (C06310_zu<?> c06285_zV : this.Hv.getElements()) {
                    Object object;
                    if (!(c06285_zV instanceof C01518_EI) || (object = ((C01518_EI)c06285_zV).Eg()) == null || object == this) continue;
                    ((C01512_EC)object).cb(false);
                }
                if (this.Hv instanceof C05656_nc) {
                    C06285_zV c06285_zV;
                    C01512_EC c01512_EC = ((C05656_nc)this.Hv).sk().Eg();
                    if (this != c01512_EC) {
                        c01512_EC.cb(false);
                    }
                    if ((c06285_zV = ((C05656_nc)this.Hv).sj()) != null) {
                        for (C06310_zu c06310_zu : c06285_zV.getElements()) {
                            C06285_zV c06285_zV2;
                            if (!(c06310_zu instanceof C01576_FN) || (c06285_zV2 = ((C01576_FN)c06310_zu).EJ()) == null) continue;
                            for (C06310_zu<?> c06310_zu2 : c06285_zV2.getElements()) {
                                C01512_EC c01512_EC2;
                                C06310_zu<?> c06310_zu3;
                                if (!(c06310_zu2 instanceof C01570_FH) || !((c06310_zu3 = ((C01570_FH)c06310_zu2).EF()) instanceof C01518_EI) || (c01512_EC2 = ((C01518_EI)c06310_zu3).Eg()) == null || c01512_EC2 == this) continue;
                                c01512_EC2.cb(false);
                            }
                        }
                    }
                }
            }
        } else {
            this.adZ = new N02276_e(this.adZ.aeO, null);
            this.aec = 0.0f;
            this.aed = 0.0f;
            this.aej = 0.0f;
            this.focused = false;
        }
        C06227_yQ.bc(bl);
        this.enableRepeatEvents(bl);
        return this;
    }

    private boolean cg(String string) {
        if (!this.DQ()) {
            return false;
        }
        switch (string.toUpperCase(Locale.ROOT)) {
            case "Z": {
                if (this.aew.size() - this.aex > 0) {
                    C01533_EX c01533_EX = this.aew.get(this.aew.size() - this.aex - 1);
                    if (c01533_EX != null) {
                        this.a(c01533_EX.Em(), false, true);
                        this.setCaretPosition(c01533_EX.Eo());
                        ++this.aex;
                    }
                    return true;
                }
                return false;
            }
            case "Y": {
                if (this.aex > 0) {
                    C01533_EX c01533_EX = this.aew.get(this.aew.size() - this.aex);
                    if (c01533_EX != null) {
                        this.a(c01533_EX.En(), false, true);
                        this.setCaretPosition(c01533_EX.Ep());
                        --this.aex;
                    }
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    private boolean e(C02565_Xw.N03455_a n03455_a) {
        if (n03455_a == C02565_Xw.N03455_a.KEY_TAB) {
            boolean bl = C05125_db.jG.k(C02565_Xw.N03455_a.KEY_LSHIFT) || C05125_db.jG.k(C02565_Xw.N03455_a.KEY_RSHIFT);
            List<C01512_EC> list = this.p(this.Hv.getElements());
            if (list.isEmpty()) {
                return false;
            }
            int n = list.indexOf(this);
            if ((n += bl ? -1 : 1) == -1) {
                n = list.size() - 1;
            } else if (n == list.size()) {
                n = 0;
            }
            C01512_EC c01512_EC = list.get(n);
            if (c01512_EC != null && c01512_EC != this) {
                this.cb(false);
                c01512_EC.cb(true);
                return true;
            }
        }
        return false;
    }

    private boolean f(C02565_Xw.N03455_a n03455_a) {
        boolean bl;
        boolean bl2 = this.isShiftDown();
        boolean bl3 = this.DQ();
        boolean bl4 = this.isAltDown();
        if (this.adS && bl4 && bl2 && !(this.adZ instanceof N02273_b)) {
            this.adZ = new N02273_b(this.adZ.Ef());
        }
        if (!(!(bl = this.adZ.a(n03455_a, bl2, bl3)) || bl4 && bl2)) {
            this.adZ.Ef();
        }
        return bl;
    }

    private boolean g(C02565_Xw.N03455_a n03455_a) {
        int n;
        boolean bl = this.DQ();
        boolean bl2 = this.isShiftDown();
        String string = this.adQ.toString();
        int n2 = this.adZ.aeO;
        boolean bl3 = false;
        switch (n03455_a) {
            case KEY_BACK: {
                bl3 = this.adZ.Ed();
                if (bl3 || this.adZ.aeO <= 0) break;
                n = bl ? this.ba(this.adZ.aeO) : this.adZ.aeO - 1;
                this.adQ.delete(n, this.adZ.aeO);
                this.W(n, this.adZ.aeO);
                this.adZ.Ef().Z(n, n);
                bl3 = true;
                break;
            }
            case KEY_DELETE: {
                bl3 = this.adZ.Ed();
                if (bl3 || this.adZ.aeO >= this.adQ.length()) break;
                n = bl ? this.bb(this.adZ.aeO) : this.adZ.aeO + 1;
                this.adQ.delete(this.adZ.aeO, n);
                this.W(this.adZ.aeO, n);
                bl3 = true;
                break;
            }
            case KEY_RETURN: 
            case KEY_NUMPADENTER: {
                if (this.adS) {
                    if (!this.e('\n')) {
                        this.DN();
                        return true;
                    }
                    this.adZ.Ef().write('\n');
                    this.aey = System.currentTimeMillis();
                    break;
                }
                this.cb(false);
                if (this.aeC != null) {
                    this.aeC.update(this.adQ.toString());
                }
                return true;
            }
            case KEY_UP: {
                if (!bl || !bl2) {
                    return false;
                }
                if (this.adZ.a(N02274_c.UP)) break;
                return false;
            }
            case KEY_DOWN: {
                if (!bl || !bl2) {
                    return false;
                }
                if (this.adZ.a(N02274_c.DOWN)) break;
                return false;
            }
            case KEY_D: {
                if (!bl) {
                    return false;
                }
                if (this.adZ.Ee()) break;
                return false;
            }
            default: {
                return false;
            }
        }
        if (bl3) {
            int n3;
            C01533_EX c01533_EX;
            n = 1;
            if (this.aew.size() > 0 && !(c01533_EX = this.aew.get(this.aew.size() - 1)).isFinished()) {
                if (c01533_EX.El() != C01533_EX.N02300_a.DELETING) {
                    c01533_EX.bl(n2);
                    c01533_EX.cn(string);
                } else {
                    n = 0;
                }
            }
            if ((n3 = string.length() - this.adQ.length()) > 1) {
                this.a(new C01533_EX(C01533_EX.N02300_a.DELETING, string, this.adQ.toString(), n2, this.adZ.aeO));
            } else {
                if (n != 0) {
                    this.a(new C01533_EX(C01533_EX.N02300_a.DELETING, string, n2));
                }
                this.aez = System.currentTimeMillis();
            }
        }
        this.cc(true);
        return true;
    }

    private boolean h(C02565_Xw.N03455_a n03455_a) {
        String string;
        if (!this.DQ()) {
            return false;
        }
        String string2 = this.DU();
        int n = this.adZ.aeO;
        switch (n03455_a) {
            case KEY_C: 
            case KEY_X: {
                C05125_db.jG.eH(this.adZ.getText());
                if (n03455_a != C02565_Xw.N03455_a.KEY_X) break;
                this.adZ.Ed();
                break;
            }
            case KEY_V: {
                string = C02489_WZ.getTextWithoutFormattingCodes(C05125_db.jG.getClipboard());
                if (string.isEmpty()) break;
                if (!this.ch(string)) {
                    this.DN();
                    return true;
                }
                this.adZ.write(string);
                break;
            }
            default: {
                return false;
            }
        }
        if (n03455_a != C02565_Xw.N03455_a.KEY_C) {
            this.cc(true);
        }
        string = this.DU();
        this.a(new C01533_EX(C01533_EX.N02300_a.CLIPBOARD, string2, string, n, this.adZ.aeO));
        return true;
    }

    private List<C01512_EC> p(List<C06310_zu<?>> list) {
        ArrayList<C01512_EC> arrayList = new ArrayList<C01512_EC>();
        for (C06310_zu<?> c06310_zu : list) {
            C01512_EC c01512_EC;
            if (c06310_zu instanceof C01512_EC && (c01512_EC = (C01512_EC)c06310_zu).DW()) {
                arrayList.add(c01512_EC);
            }
            arrayList.addAll(this.p(c06310_zu.getChildren()));
        }
        return arrayList;
    }

    public void aK(String string) {
        if (string == null || string.isEmpty()) {
            this.KH = null;
            this.ael = -1;
            return;
        }
        this.KH = string;
        this.ael = this.adQ.indexOf(this.KH, 0);
        if (this.ael != -1) {
            this.adZ.Ef().Z(this.ael, this.ael);
        }
    }

    public void a(N02277_f n02277_f) {
        if (this.KH == null) {
            this.ael = -1;
            return;
        }
        if (this.ael == -1) {
            this.aK(this.KH);
        }
        if (this.ael == -1) {
            return;
        }
        if (n02277_f == N02277_f.AHEAD) {
            this.ael = this.adQ.indexOf(this.KH, this.ael + this.KH.length());
            if (this.ael == -1) {
                this.ael = this.adQ.indexOf(this.KH, 0);
            }
        } else if (n02277_f == N02277_f.BEHIND) {
            this.ael = this.adQ.lastIndexOf(this.KH, this.ael - this.KH.length());
            if (this.ael == -1) {
                this.ael = this.adQ.lastIndexOf(this.KH, this.adQ.length());
            }
        }
        if (this.ael != -1) {
            this.adZ.Ef().Z(this.ael, this.ael);
        }
    }

    private boolean ch(String string) {
        if (!this.adU.a(string)) {
            return false;
        }
        if (this.maxLength == Integer.MAX_VALUE) {
            return true;
        }
        int n = this.adW ? C02489_WZ.countLengthNoFormatting(this.adQ) : this.adQ.length();
        return this.adY >= n;
    }

    private boolean e(char c2) {
        return this.adY > 0 && this.adU.g(c2);
    }

    private void DN() {
        this.aet = System.currentTimeMillis();
        if (this.aet - this.aeu >= 500L) {
            this.aeu = this.aet;
        }
    }

    private void cc(boolean bl) {
        if (this.maxLength == Integer.MAX_VALUE) {
            this.adY = this.maxLength;
        } else {
            int n = this.adW ? C02489_WZ.countLengthNoFormatting(this.adQ) : this.adQ.length();
            this.adY = this.maxLength - n;
        }
        if (this.adQ.length() == 0) {
            super.ca(this.adT);
        } else if (this.adV) {
            super.ca(StringUtils.repeat((char)'*', (int)this.adQ.length()) + this.adR);
        } else {
            super.ca(this.adQ + this.adR);
        }
        if (bl && this.aeB != null) {
            this.aeB.update(this.adQ.toString());
        }
        this.ael = -1;
        this.aet = System.currentTimeMillis();
    }

    public void ci(String string) {
        if (Objects.equals(this.adR, string)) {
            return;
        }
        this.adR = string;
        this.cc(false);
    }

    private int f(int n, int n2, boolean bl) {
        int n3;
        float f2 = C02524_XH.v((float)n2 - this.y, 0.0f, this.height);
        float f3 = 1.0f;
        C01813_Jm c01813_Jm = this.nv().om();
        float f4 = c01813_Jm.Ji();
        float f5 = this.a(f4, c01813_Jm);
        float f6 = f5 * this.XJ;
        C01948_MO c01948_MO = C01948_MO.DESCENT;
        C01948_MO c01948_MO2 = C01948_MO.DESCENT;
        switch (this.nv().oz()) {
            case ZERO: {
                f3 = 0.0f;
                c01948_MO2 = C01948_MO.ASCENT;
                c01948_MO = C01948_MO.ASCENT;
                break;
            }
            case HALF: {
                f3 = 0.5f;
                c01948_MO2 = C01948_MO.ASCENT;
            }
            case ONE: {
                f3 *= this.getHeight() - f6 * (float)(this.aeb - 1) - f5;
            }
        }
        f3 -= C05125_db.customFontManager.a(this.XK, f4, this.XR, c01948_MO) * 0.5f;
        int n4 = (int)Math.floor((f2 -= (f3 -= C05125_db.customFontManager.a(this.XK, f4, this.XS, c01948_MO2) * 0.5f)) / f6);
        if (n4 < 0) {
            n3 = 0;
        } else if (this.aeb <= n4) {
            n3 = this.adQ.length();
        } else {
            int n5 = this.aea[n4];
            int n6 = this.be(n4);
            float f7 = 1.0f;
            float f8 = C02524_XH.v((float)n - this.x, 0.0f, this.width) + this.aej;
            switch (this.nv().oy()) {
                case ZERO: {
                    f7 = 0.0f;
                    break;
                }
                case HALF: {
                    f7 = 0.5f;
                }
                case ONE: {
                    f7 *= this.getWidth() - this.bd(n4);
                }
            }
            n3 = this.a(n5, n6, f7, f8, bl);
        }
        return n3;
    }

    private int ba(int n) {
        if (this.adV) {
            return 0;
        }
        return this.b(n, N02277_f.BEHIND) + 1;
    }

    private int bb(int n) {
        if (this.adV) {
            return this.adQ.length();
        }
        while (n < this.adQ.length() && Character.isWhitespace(this.adQ.charAt(n))) {
            ++n;
        }
        return this.b(n, N02277_f.AHEAD);
    }

    private int a(int n, N02277_f n02277_f) {
        if (this.adV) {
            if (n02277_f == N02277_f.BEHIND) {
                return 0;
            }
            return this.adQ.length();
        }
        if (n02277_f == N02277_f.BEHIND) {
            --n;
        }
        if (n < 0) {
            return 0;
        }
        if (n >= this.adQ.length()) {
            return this.adQ.length();
        }
        boolean bl = Character.isWhitespace(this.adQ.charAt(n));
        n += n02277_f.offset;
        while (0 <= n && n < this.adQ.length() && Character.isWhitespace(this.adQ.charAt(n)) == bl) {
            n += n02277_f.offset;
        }
        if (n02277_f == N02277_f.BEHIND) {
            ++n;
        }
        return n;
    }

    private int b(int n, N02277_f n02277_f) {
        boolean bl = false;
        if (n02277_f == N02277_f.BEHIND) {
            bl = true;
            --n;
        }
        while (n >= 0) {
            if (n >= this.adQ.length()) {
                return this.adQ.length();
            }
            char c2 = this.adQ.charAt(n);
            if (Character.isWhitespace(c2)) {
                if (!bl) {
                    return n;
                }
            } else {
                bl = false;
            }
            n += n02277_f.offset;
        }
        return -1;
    }

    private int bc(int n) {
        int n2 = Arrays.binarySearch(this.aea, n);
        if (n2 < 0) {
            n2 = -(n2 + 2);
        }
        return n2;
    }

    private float bd(int n) {
        return this.X(this.aea[n], this.be(n));
    }

    private int be(int n) {
        if (n > this.aeb) {
            throw new IndexOutOfBoundsException("Trying to get line end for line " + n + " with line count " + this.aeb);
        }
        int n2 = n + 1;
        int n3 = this.adQ.length();
        if (n2 < this.aeb) {
            n3 = Math.min(this.aea[n2], n3);
        }
        if (n3 > 0 && this.adQ.charAt(n3 - 1) == '\n') {
            --n3;
        }
        return n3;
    }

    private int c(int n, int n2, float f2) {
        if (n2 < 0) {
            return 0;
        }
        if (n2 >= this.aeb) {
            return this.adQ.length();
        }
        int n3 = this.aea[n2];
        int n4 = this.be(n2);
        float f3 = 1.0f;
        float f4 = 1.0f;
        switch (this.nv().oy()) {
            case ZERO: {
                f3 = 0.0f;
                break;
            }
            case HALF: {
                f3 = 0.5f;
                f4 = 0.5f;
            }
            case ONE: {
                f3 *= -this.bd(n2);
                int n5 = this.bc(n);
                f2 -= f4 * this.bd(n5);
            }
        }
        return this.a(n3, n4, f3, f2, true);
    }

    private int a(int n, N02277_f n02277_f, float f2) {
        int n2 = this.bc(n) + n02277_f.offset;
        return this.c(n, n2, f2);
    }

    private int a(int n, int n2, float f2, float f3, boolean bl) {
        int n3;
        char c2 = '*';
        for (n3 = n; n3 < n2; ++n3) {
            if (!this.adV) {
                c2 = this.adQ.charAt(n3);
            }
            if (c2 == '\n') break;
            float f4 = f2 + this.f(c2);
            if (f4 > f3) {
                if (!bl || !(Math.abs(f2 - f3) > Math.abs(f4 - f3))) break;
                ++n3;
                break;
            }
            f2 = f4;
        }
        return n3;
    }

    private int DO() {
        int n = 0;
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        for (int i = 0; i < this.adQ.length(); ++i) {
            if (this.adQ.charAt(i) == '\n') {
                if (n4 > n2) {
                    n2 = n4;
                    n = n3;
                }
                ++n3;
                n4 = 0;
                continue;
            }
            ++n4;
        }
        if (n4 > n2) {
            n = n3;
        }
        return n;
    }

    private void DP() {
        int[] nArray = this.aea;
        StringBuilder stringBuilder = this.adQ;
        int n = stringBuilder.length();
        int n2 = 0;
        int n3 = 0;
        for (int i = 0; i <= n; ++i) {
            if (i != n && stringBuilder.charAt(i) != '\n') continue;
            if (n2 == nArray.length) {
                int n4 = n2 * 3 / 2 + 1;
                int[] nArray2 = new int[n4];
                System.arraycopy(nArray, 0, nArray2, 0, n2);
                nArray = nArray2;
            }
            nArray[n2++] = n3;
            n3 = i + 1;
        }
        Arrays.fill(nArray, n2, nArray.length, Integer.MAX_VALUE);
        this.aea = nArray;
        this.aeb = n2;
    }

    private void W(int n, int n2) {
        if (this.bc(n) != this.bc(n2)) {
            this.DP();
        }
    }

    private float X(int n, int n2) {
        if (n > n2) {
            return 0.0f;
        }
        float f2 = 0.0f;
        if (n2 >= this.adQ.length()) {
            for (int i = 0; i < n2 - this.adQ.length(); ++i) {
                f2 += this.f(this.adR.charAt(i));
            }
            n2 = this.adQ.length();
        }
        if (this.adV) {
            return this.f('*') * (float)(n2 - n) + f2;
        }
        float f3 = f2;
        for (int i = n; i < n2; ++i) {
            f3 += this.f(this.adQ.charAt(i));
        }
        return f3;
    }

    protected float f(char c2) {
        if (c2 == '\n' || this.XK == null) {
            return 0.0f;
        }
        return C05125_db.customFontManager.a(this.XK, this.nv().om().Ji(), c2);
    }

    protected boolean isShiftDown() {
        return C06930_aP.bBG();
    }

    protected boolean DQ() {
        if (SystemUtils.IS_OS_MAC_OSX) {
            return C06930_aP.bBH();
        }
        return C06930_aP.bBF();
    }

    protected boolean isAltDown() {
        return C06930_aP.bBI();
    }

    protected void enableRepeatEvents(boolean bl) {
        C05125_db.minecraft.dw(bl);
    }

    private void f(String string, int n) {
        if (this.aew.isEmpty()) {
            return;
        }
        C01533_EX c01533_EX = this.aew.get(this.aew.size() - 1);
        if (c01533_EX.isFinished()) {
            return;
        }
        c01533_EX.cn(string);
        c01533_EX.bl(n);
        this.aey = -1L;
        this.aez = -1L;
    }

    private void a(C01533_EX c01533_EX) {
        if (this.aex != 0) {
            ArrayList<C01533_EX> arrayList = new ArrayList<C01533_EX>(this.aew.subList(0, Math.max(0, this.aew.size() - this.aex)));
            this.aew.clear();
            this.aew.addAll(arrayList);
            this.aex = 0;
        }
        this.f(c01533_EX.Em(), c01533_EX.Eo());
        this.aew.add(c01533_EX);
        if (this.aew.size() > 100) {
            this.aew.remove(0);
        }
    }

    public int getCaretPosition() {
        return this.adZ.aeO;
    }

    public void setCaretPosition(int n) {
        this.adZ.Ef().Z(n, n);
    }

    public float DR() {
        return this.aec;
    }

    public float DS() {
        return this.aee;
    }

    public boolean isFocused() {
        return this.focused;
    }

    public int getMaxLength() {
        return this.maxLength;
    }

    public C01512_EC bf(int n) {
        this.maxLength = n;
        return this;
    }

    public int getLineCount() {
        return this.aeb;
    }

    public C01529_ET DT() {
        return this.adU;
    }

    public String getSelectedText() {
        return this.adZ.getText();
    }

    public String DU() {
        return this.adQ.toString();
    }

    public boolean isEmpty() {
        return this.adQ.length() == 0;
    }

    public void setPlaceholder(String string) {
        this.adT = string;
        this.cc(false);
    }

    public boolean DV() {
        return this.adV;
    }

    public void cd(boolean bl) {
        this.adW = bl;
        this.cc(false);
    }

    public C01512_EC ce(boolean bl) {
        this.adV = bl;
        this.cc(false);
        return this;
    }

    public boolean DW() {
        return this.aeA == null || this.aeA.get() != false;
    }

    public void m(C07040_co<Boolean> c07040_co) {
        this.aeA = c07040_co;
    }

    public void a(C01529_ET c01529_ET) {
        this.adU = c01529_ET;
    }

    public void q(C07049_cx<String> c07049_cx) {
        this.aeB = c07049_cx;
    }

    public void r(C07049_cx<String> c07049_cx) {
        this.aeC = c07049_cx;
    }

    public void s(C07049_cx<String> c07049_cx) {
        this.aeD = c07049_cx;
    }

    public void t(C07049_cx<String> c07049_cx) {
        this.aeE = c07049_cx;
    }

    public void u(C07049_cx<Void> c07049_cx) {
        this.aeF = c07049_cx;
    }

    public void cf(boolean bl) {
        this.adX = bl;
        this.cc(false);
    }

    @Override
    public /* synthetic */ C01331_Ah ca(String string) {
        return this.cf(string);
    }

    @Override
    public /* synthetic */ C05269_gM a(C01331_Ah.N02081_a n02081_a, C01331_Ah.N02081_a n02081_a2) {
        return this.b(n02081_a, n02081_a2);
    }

    private class N02273_b
    extends N02278_g {
        private final int aeI;
        private int aeJ;
        private int aeK;
        private int aeL;

        public N02273_b(@NotNull N02276_e n02276_e) {
            super(n02276_e.aeO);
            this.aeI = C01512_EC.this.bc(n02276_e.aeO);
            if (n02276_e.aeN != n02276_e.aeO) {
                int n = C01512_EC.this.bc(n02276_e.aeN);
                this.aeK = n - this.aeI;
                this.aeJ = n02276_e.aeN - C01512_EC.this.aea[n];
                this.aeL = n02276_e.aeO - C01512_EC.this.aea[this.aeI] - this.aeJ;
            } else {
                this.aeJ = n02276_e.aeO - C01512_EC.this.aea[this.aeI];
            }
        }

        public int DY() {
            return Math.min(this.aeI, this.aeI + this.aeK);
        }

        public int DZ() {
            return Math.max(this.aeI, this.aeI + this.aeK);
        }

        public int Ea() {
            return Math.min(this.aeJ, this.aeJ + this.aeL);
        }

        public int Eb() {
            return Math.max(this.aeJ, this.aeJ + this.aeL);
        }

        @Override
        protected boolean a(C02565_Xw.N03455_a n03455_a, boolean bl, boolean bl2) {
            int n;
            int n2;
            int n3 = -this.aeI;
            int n4 = C01512_EC.this.aeb - 1 - this.aeI;
            switch (n03455_a) {
                case KEY_UP: {
                    this.aeK = Math.min(n4, Math.max(n3, this.aeK - 1));
                    n2 = this.aeI + this.aeK + 1;
                    n = C01512_EC.this.aea[n2];
                    float f2 = C01512_EC.this.X(n, Math.min(C01512_EC.this.be(n2), n + this.Ea()));
                    this.aeL = C01512_EC.this.a(n + this.aeJ + this.aeL, N02277_f.BEHIND, f2);
                    this.aeL -= this.aeJ;
                    this.aeL -= C01512_EC.this.aea[n2 - 1];
                    break;
                }
                case KEY_DOWN: {
                    this.aeK = Math.min(n4, Math.max(n3, this.aeK + 1));
                    n2 = this.aeI + this.aeK - 1;
                    n = C01512_EC.this.aea[n2];
                    float f2 = C01512_EC.this.X(n, Math.min(C01512_EC.this.be(n2), n + this.Ea()));
                    this.aeL = C01512_EC.this.a(n + this.aeJ + this.aeL, N02277_f.AHEAD, f2);
                    this.aeL -= this.aeJ;
                    this.aeL -= C01512_EC.this.aea[n2 + 1];
                    break;
                }
                case KEY_LEFT: {
                    --this.aeL;
                    break;
                }
                case KEY_RIGHT: {
                    ++this.aeL;
                    break;
                }
                default: {
                    return false;
                }
            }
            n2 = C01512_EC.this.DO();
            n = -this.aeJ;
            int n5 = C01512_EC.this.be(n2) - C01512_EC.this.aea[n2] - this.aeJ;
            this.aeL = Math.min(n5, Math.max(n, this.aeL));
            C01512_EC.this.aet = System.currentTimeMillis();
            return true;
        }

        private void Ec() {
            int n = this.aeI + this.aeK;
            int n2 = C01512_EC.this.aea[n];
            int n3 = C01512_EC.this.be(n);
            this.aeO = n2 + (this.aeL < 0 ? this.Ea() : this.Eb());
            this.aeO = Math.max(n2, Math.min(n3, this.aeO));
        }

        @Override
        protected String getText() {
            StringBuilder stringBuilder = new StringBuilder();
            for (int i = this.DY(); i <= this.DZ(); ++i) {
                stringBuilder.append(C01512_EC.this.adQ, this.bh(i), this.bi(i)).append("\n");
            }
            if (stringBuilder.length() != 0) {
                stringBuilder.setLength(stringBuilder.length() - 1);
            }
            return stringBuilder.toString();
        }

        private int bh(int n) {
            int n2 = C01512_EC.this.aea[n];
            int n3 = C01512_EC.this.be(n);
            return Math.min(n3, Math.max(n2, n2 + this.Ea()));
        }

        private int bi(int n) {
            int n2 = C01512_EC.this.aea[n];
            int n3 = C01512_EC.this.be(n);
            return Math.min(n3, Math.max(n2 + 1, n2 + this.Eb()));
        }

        @Override
        protected boolean Ed() {
            int n;
            int n2 = this.DY();
            for (int i = n = this.DZ(); i >= n2; --i) {
                int n3 = this.bh(i);
                int n4 = this.bi(i);
                if (this.aeL == 0) {
                    --n3;
                }
                C01512_EC.this.adQ.delete(n3, n4);
            }
            C01512_EC.this.W(C01512_EC.this.aea[n2], C01512_EC.this.aea[n]);
            this.aeJ = this.Ea();
            if (this.aeL == 0) {
                --this.aeJ;
            } else {
                this.aeL = 0;
            }
            this.Ec();
            return true;
        }

        @Override
        protected void write(char c2) {
            int n;
            int n2 = this.DY();
            for (int i = n = this.DZ(); i >= n2; --i) {
                int n3 = this.bh(i);
                int n4 = this.bi(i);
                C01512_EC.this.adQ.delete(n3, n4);
                C01512_EC.this.adQ.insert(n3, c2);
            }
            C01512_EC.this.W(C01512_EC.this.aea[n2], C01512_EC.this.aea[n]);
            this.aeJ = this.Ea();
            ++this.aeJ;
            this.aeL = 0;
            this.Ec();
        }

        @Override
        protected void write(String string) {
            int n;
            int n2 = this.DY();
            for (int i = n = this.DZ(); i >= n2; --i) {
                int n3 = this.bh(i);
                int n4 = this.bi(i);
                C01512_EC.this.adQ.delete(n3, n4);
                C01512_EC.this.adQ.insert(n3, string);
            }
            C01512_EC.this.W(C01512_EC.this.aea[n2], C01512_EC.this.aea[n]);
            this.aeJ = this.Ea();
            this.aeJ += string.length();
            this.aeL = 0;
            this.Ec();
        }

        @Override
        protected boolean a(N02274_c n02274_c) {
            return true;
        }

        @Override
        protected boolean Ee() {
            int n = this.DY();
            int n2 = this.DZ();
            C01512_EC.this.a(new C01533_EX(C01533_EX.N02300_a.TYPING, C01512_EC.this.DU(), this.aeO));
            for (int i = n2; i >= n; --i) {
                int n3 = this.bh(i);
                int n4 = this.bi(i);
                String string = C01512_EC.this.adQ.substring(n3, n4);
                C01512_EC.this.adQ.insert(n4, string);
            }
            C01512_EC.this.W(C01512_EC.this.aea[n], C01512_EC.this.aea[n2]);
            return true;
        }

        @Override
        protected boolean H(int n, int n2) {
            throw new UnsupportedOperationException("ColumnSelector#isInside is not implemented");
        }
    }

    private class N02276_e
    extends N02278_g {
        private int aeN;

        private N02276_e(int n) {
            super(n);
            this.aeN = n;
        }

        @Override
        protected boolean a(C02565_Xw.N03455_a n03455_a, boolean bl, boolean bl2) {
            int n = this.aeO;
            int n2 = this.aeN;
            boolean bl3 = bl;
            switch (n03455_a) {
                case KEY_UP: {
                    n = C01512_EC.this.a(n, N02277_f.BEHIND, C01512_EC.this.aed);
                    break;
                }
                case KEY_DOWN: {
                    n = C01512_EC.this.a(n, N02277_f.AHEAD, C01512_EC.this.aed);
                    break;
                }
                case KEY_LEFT: {
                    if (!bl && n != n2) {
                        n = Math.min(n, n2);
                        break;
                    }
                    n = bl2 ? C01512_EC.this.ba(n) : n - 1;
                    n = Math.max(0, n);
                    break;
                }
                case KEY_RIGHT: {
                    if (!bl && n != n2) {
                        n = Math.max(n, n2);
                        break;
                    }
                    n = bl2 ? C01512_EC.this.bb(n) : n + 1;
                    n = Math.min(n, C01512_EC.this.adQ.length());
                    break;
                }
                case KEY_HOME: {
                    n = C01512_EC.this.adQ.lastIndexOf("\n", n - 1) + 1;
                    break;
                }
                case KEY_END: {
                    n = C01512_EC.this.adQ.indexOf("\n", n);
                    if (n != -1) break;
                    n = C01512_EC.this.adQ.length();
                    break;
                }
                case KEY_A: {
                    if (bl2) {
                        n2 = 0;
                        n = C01512_EC.this.adQ.length();
                        bl3 = true;
                        break;
                    }
                    return false;
                }
                default: {
                    return false;
                }
            }
            if (!bl3) {
                n2 = n;
            }
            this.Z(n, n2);
            return true;
        }

        @Override
        protected String getText() {
            int n = Math.min(this.aeN, this.aeO);
            int n2 = Math.max(this.aeN, this.aeO);
            return C01512_EC.this.adQ.substring(n, n2);
        }

        @Override
        protected boolean Ed() {
            if (this.aeO != this.aeN) {
                int n = Math.min(this.aeO, this.aeN);
                int n2 = this.aeO;
                int n3 = Math.max(this.aeO, this.aeN);
                if (n2 > n3) {
                    n2 -= n3 - n;
                } else if (n2 > n) {
                    n2 = n;
                }
                C01512_EC.this.adQ.delete(n, n3);
                C01512_EC.this.W(n, n3);
                this.Z(n2, n2);
                return true;
            }
            return false;
        }

        @Override
        protected void write(char c2) {
            this.Ed();
            C01512_EC.this.adQ.insert(this.aeO, c2);
            int n = this.aeO + 1;
            C01512_EC.this.W(this.aeO, n);
            this.Z(n, n);
        }

        @Override
        protected void write(String string) {
            this.Ed();
            C01512_EC.this.adQ.insert(this.aeO, string);
            int n = this.aeO + string.length();
            C01512_EC.this.W(this.aeO, n);
            this.Z(n, n);
        }

        @Override
        protected boolean a(N02274_c n02274_c) {
            if (!C01512_EC.this.adS) {
                return false;
            }
            int n = Math.min(this.aeO, this.aeN);
            int n2 = Math.max(this.aeO, this.aeN);
            int n3 = C01512_EC.this.bc(n);
            int n4 = C01512_EC.this.bc(n2);
            C01512_EC.this.a(new C01533_EX(C01533_EX.N02300_a.DELETING, C01512_EC.this.DU(), this.aeO));
            if (n02274_c == N02274_c.DOWN) {
                int n5 = n4 + 1;
                if (n5 >= C01512_EC.this.aeb) {
                    return false;
                }
                this.Y(n3, n5);
                for (int i = n5; i > n3 + 1; --i) {
                    this.Y(i, i - 1);
                }
                this.Z(C01512_EC.this.aea[n3 + 1], C01512_EC.this.be(n5));
            } else if (n02274_c == N02274_c.UP) {
                int n6 = n3 - 1;
                if (n6 < 0) {
                    return false;
                }
                this.Y(n4, n6);
                for (int i = n6; i < n4 - 1; ++i) {
                    this.Y(i, i + 1);
                }
                this.Z(C01512_EC.this.aea[n6], C01512_EC.this.be(n4 - 1));
            }
            return true;
        }

        private void Y(int n, int n2) {
            int n3 = Math.min(n, n2);
            int n4 = Math.max(n, n2);
            n = n3;
            n2 = n4;
            int n5 = C01512_EC.this.aea[n];
            int n6 = C01512_EC.this.be(n) + 1;
            int n7 = C01512_EC.this.aea[n2];
            int n8 = C01512_EC.this.be(n2) + 1;
            if (n8 > C01512_EC.this.adQ.length() || n8 < 0) {
                n8 = C01512_EC.this.adQ.length();
            }
            String string = C01512_EC.this.adQ.substring(n5, n6);
            String string2 = C01512_EC.this.adQ.substring(n7, n8);
            if (string.endsWith("\n") && !string2.endsWith("\n")) {
                string = string.substring(0, string.length() - 1);
                string2 = string2 + "\n";
            }
            C01512_EC.this.adQ.delete(n7, n8);
            C01512_EC.this.adQ.insert(n7, string);
            C01512_EC.this.adQ.delete(n5, n6);
            C01512_EC.this.adQ.insert(n5, string2);
            C01512_EC.this.DP();
        }

        @Override
        protected boolean Ee() {
            int n;
            if (!C01512_EC.this.adS) {
                return false;
            }
            C01512_EC.this.a(new C01533_EX(C01533_EX.N02300_a.TYPING, C01512_EC.this.DU(), this.aeO));
            int n2 = Math.min(this.aeO, this.aeN);
            int n3 = Math.max(this.aeO, this.aeN);
            int n4 = C01512_EC.this.bc(n2);
            int n5 = C01512_EC.this.bc(n3);
            StringBuilder stringBuilder = new StringBuilder();
            for (n = n4; n <= n5; ++n) {
                int n6 = C01512_EC.this.aea[n];
                int n7 = C01512_EC.this.be(n);
                String string = C01512_EC.this.adQ.substring(n6, n7);
                stringBuilder.append(string);
                stringBuilder.append("\n");
            }
            n = C01512_EC.this.be(n5) + 1;
            if (n >= C01512_EC.this.adQ.length()) {
                C01512_EC.this.adQ.append("\n");
                stringBuilder.setLength(stringBuilder.length() - 1);
                C01512_EC.this.adQ.append((CharSequence)stringBuilder);
            } else {
                C01512_EC.this.adQ.insert(n, stringBuilder);
            }
            C01512_EC.this.DP();
            return true;
        }

        @Override
        protected boolean H(int n, int n2) {
            int n3 = C01512_EC.this.f(n, n2, false);
            int n4 = Math.min(this.aeN, this.aeO);
            int n5 = Math.max(this.aeN, this.aeO);
            return n4 <= n3 && n3 < n5;
        }

        private void Z(int n, int n2) {
            if (this.aeO != n) {
                int n3 = C01512_EC.this.bc(n);
                C01512_EC.this.aec = C01512_EC.this.X(C01512_EC.this.aea[n3], n);
                C01512_EC.this.aed = C01512_EC.this.aec;
                if (C05125_db.getInstance() != null && C05125_db.customFontManager != null) {
                    C05269_gM<?> c05269_gM = C01512_EC.this.nv();
                    C01813_Jm c01813_Jm = c05269_gM.om();
                    float f2 = c01813_Jm.Ji();
                    float f3 = C01512_EC.this.a(f2, c01813_Jm) * C01512_EC.this.XJ;
                    C01512_EC.this.aee = f3 * (float)n3;
                }
                C01512_EC.this.aet = System.currentTimeMillis();
            }
            this.aeO = n;
            this.aeN = n2;
        }

        /* synthetic */ N02276_e(int n, C01513_ED c01513_ED) {
            this(n);
        }
    }

    private abstract class N02278_g {
        protected int aeO;

        public N02278_g(int n) {
            this.aeO = n;
        }

        private N02276_e Ef() {
            if (C01512_EC.this.adZ instanceof N02276_e) {
                return (N02276_e)C01512_EC.this.adZ;
            }
            N02276_e n02276_e = new N02276_e(this.aeO, null);
            C01512_EC.this.adZ = n02276_e;
            return n02276_e;
        }

        protected abstract boolean a(C02565_Xw.N03455_a var1, boolean var2, boolean var3);

        protected abstract String getText();

        protected abstract boolean Ed();

        protected abstract void write(char var1);

        protected abstract void write(String var1);

        protected abstract boolean a(N02274_c var1);

        protected abstract boolean Ee();

        protected abstract boolean H(int var1, int var2);
    }

    private static enum N02274_c {
        UP,
        DOWN;

    }

    public static enum N02277_f {
        AHEAD(1),
        BEHIND(-1);

        public final int offset;

        private N02277_f(int n2) {
            this.offset = n2;
        }
    }

    private static enum N02275_d {
        NONE,
        SELECTING_CHARS,
        SELECTED_CHARS,
        SELECTING_WORDS,
        SELECTED_WORDS,
        SELECTING_LINES,
        SELECTED_LINES,
        PRE_DRAG,
        DRAG;

    }

    public static final class N02272_a {
        private float XJ = 1.15f;
        private C01529_ET adU = C01527_ER.aff;
        private String adT = "";
        private int maxLength = Integer.MAX_VALUE;
        private boolean adS = false;
        private C07049_cx<String> aeB;
        private C07049_cx<String> aeC;
        private C07049_cx<String> aeD;
        private C07049_cx<String> aeE;

        public C01512_EC DX() {
            C01512_EC c01512_EC = new C01512_EC(this.XJ, this.adU, this.adT, this.maxLength, this.adS);
            c01512_EC.q(this.aeB);
            c01512_EC.r(this.aeC);
            c01512_EC.s(this.aeD);
            c01512_EC.t(this.aeE);
            return c01512_EC;
        }

        public N02272_a az(float f2) {
            this.XJ = f2;
            return this;
        }

        public N02272_a b(C01529_ET c01529_ET) {
            this.adU = c01529_ET;
            return this;
        }

        public N02272_a cj(String string) {
            this.adT = string;
            return this;
        }

        public N02272_a bg(int n) {
            this.maxLength = n;
            return this;
        }

        public N02272_a cg(boolean bl) {
            this.adS = bl;
            return this;
        }

        public N02272_a v(C07049_cx<String> c07049_cx) {
            this.aeB = c07049_cx;
            return this;
        }

        public N02272_a w(C07049_cx<String> c07049_cx) {
            this.aeC = c07049_cx;
            return this;
        }

        public N02272_a x(C07049_cx<String> c07049_cx) {
            this.aeD = c07049_cx;
            return this;
        }

        public N02272_a y(C07049_cx<String> c07049_cx) {
            this.aeE = c07049_cx;
            return this;
        }
    }
}


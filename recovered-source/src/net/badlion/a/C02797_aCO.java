/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.util.Locale;
import java.util.Objects;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class C02797_aCO
implements Cloneable {
    public static final C02797_aCO csr = new C02797_aCO(C06908_U.cEf);
    public static final C02797_aCO afV = new C02797_aCO(C06908_U.cEg);
    public static final C02797_aCO bDg = new C02797_aCO(-65536);
    public static final C02797_aCO bAL = new C02797_aCO(-16711936);
    public static final C02797_aCO afU = new C02797_aCO(-16776961);
    private static final C06908_U css = new C06908_U(0, 0, 0, 0);
    @C02746_aBQ
    protected boolean enabled = true;
    @C02746_aBQ
    private C06908_U color;
    @C02746_aBQ
    private int breathingSpeed = 1;
    @C02746_aBQ
    private C06908_U breathingColorStart;
    @C02746_aBQ
    private C06908_U breathingColorEnd;
    @C02746_aBQ
    private float colorModeSpeed = 0.5f;
    @C02746_aBQ
    private N03726_a mode = N03726_a.STATIC;
    @C02746_aBQ
    private boolean up = true;
    @C02746_aBQ
    private C06908_U secondaryColor = null;
    @C02746_aBQ
    private N03728_c gradientDirection = null;
    @C02746_aBQ
    private MutableBoolean gradientFlip = null;
    private transient MutableInt cst;
    private transient boolean csu = false;
    private transient C07049_cx<Boolean> agD = null;
    private transient long tL;
    private transient int lastTick;
    private transient int csv;

    public N03726_a bqV() {
        return this.mode;
    }

    public boolean bqW() {
        if (this.bqV() == N03726_a.CHROMA || this.bqV() == N03726_a.GRADIENT) {
            return true;
        }
        return this.csv > 0;
    }

    public C06908_U Ay() {
        if (!this.enabled) {
            return css;
        }
        return this.color;
    }

    public C06908_U bqX() {
        if (!this.enabled) {
            return css;
        }
        if (this.secondaryColor == null) {
            this.secondaryColor = new C06908_U(0, 0, 0, 255);
        }
        return this.secondaryColor;
    }

    public void a(N03728_c n03728_c) {
        this.gradientDirection = n03728_c;
    }

    public N03728_c bqY() {
        if (this.gradientDirection == null) {
            this.gradientDirection = N03728_c.HORIZONTAL;
        }
        return this.gradientDirection;
    }

    public MutableBoolean bqZ() {
        if (this.gradientFlip == null) {
            this.gradientFlip = new MutableBoolean(false);
        }
        return this.gradientFlip;
    }

    public int Y(float f2, float f3) {
        if (!this.isEnabled()) {
            return 0;
        }
        if (this.bre() != 0.0f) {
            return this.a(N03727_b.TOP_LEFT, f2 * f3, 0.0f, 0.0f, 0.0f);
        }
        if (f3 == 0.0f) {
            return this.dJ(f3);
        }
        return this.dJ(f2 / f3);
    }

    public int a(N03727_b n03727_b, float f2, float f3, float f4, float f5) {
        float f6;
        float f7;
        if (!this.isEnabled()) {
            return 0;
        }
        N03728_c n03728_c = this.bqY();
        if (this.bqZ().isTrue()) {
            if (n03728_c.horizontal != 0.0f) {
                switch (n03727_b) {
                    case TOP_LEFT: {
                        n03727_b = N03727_b.TOP_RIGHT;
                        break;
                    }
                    case BOTTOM_LEFT: {
                        n03727_b = N03727_b.BOTTOM_RIGHT;
                        break;
                    }
                    case BOTTOM_RIGHT: {
                        n03727_b = N03727_b.BOTTOM_LEFT;
                        break;
                    }
                    case TOP_RIGHT: {
                        n03727_b = N03727_b.TOP_LEFT;
                        break;
                    }
                }
            }
            if (n03728_c.vertical != 0.0f) {
                switch (n03727_b) {
                    case TOP_LEFT: {
                        n03727_b = N03727_b.BOTTOM_LEFT;
                        break;
                    }
                    case BOTTOM_LEFT: {
                        n03727_b = N03727_b.TOP_LEFT;
                        break;
                    }
                    case BOTTOM_RIGHT: {
                        n03727_b = N03727_b.TOP_RIGHT;
                        break;
                    }
                    case TOP_RIGHT: {
                        n03727_b = N03727_b.BOTTOM_RIGHT;
                        break;
                    }
                }
            }
        }
        if ((f7 = this.bre()) == 0.0f && n03728_c != N03728_c.QUAD) {
            f6 = n03727_b.horizontal * n03728_c.horizontal + n03727_b.vertical * n03728_c.vertical;
        } else {
            f2 += f4 * n03727_b.horizontal * n03728_c.horizontal;
            f3 += f5 * n03727_b.vertical * n03728_c.vertical;
            f6 = (float)(((double)C05125_db.getInstance().eW().bAr() * ((double)Math.round(10.0f * f7) / 5.0) - (double)(f2 * 10.0f) - (double)(f3 * 10.0f)) % 2000.0) / 1000.0f;
            if (f6 > 1.0f) {
                f6 -= 1.0f;
                f6 = 1.0f - f6;
            }
        }
        return this.dJ(f6);
    }

    private int dJ(float f2) {
        float f3 = this.bra();
        float f4 = this.brb();
        float f5 = this.brc();
        float f6 = (float)this.bqX().getRed() / 255.0f;
        float f7 = (float)this.bqX().getGreen() / 255.0f;
        float f8 = (float)this.bqX().getBlue() / 255.0f;
        float f9 = C02524_XH.e(f2, f3, f6);
        float f10 = C02524_XH.e(f2, f4, f7);
        float f11 = C02524_XH.e(f2, f5, f8);
        return C06910_W.S((int)(this.getAlpha() * 255.0f), (int)(f9 * 255.0f), (int)(f10 * 255.0f), (int)(f11 * 255.0f));
    }

    public float bra() {
        return (float)this.color.getRed() / 255.0f;
    }

    public float brb() {
        return (float)this.color.getGreen() / 255.0f;
    }

    public float brc() {
        return (float)this.color.getBlue() / 255.0f;
    }

    public float getAlpha() {
        return (float)this.color.getAlpha() / 255.0f;
    }

    public C02797_aCO() {
        this(-1);
    }

    public C02797_aCO(int n) {
        this.color = new C06908_U(C06910_W.getRed(n), C06910_W.getGreen(n), C06910_W.getBlue(n), C06910_W.getAlpha(n));
        this.cst = new MutableInt(n);
    }

    public C02797_aCO(int n, boolean bl) {
        this(n);
        this.enabled = bl;
    }

    public C02797_aCO(boolean bl) {
        this();
        this.enabled = bl;
    }

    public C02797_aCO(C06908_U c06908_U) {
        this.color = new C06908_U(c06908_U);
    }

    public C02797_aCO(float f2, float f3, float f4, float f5) {
        this.color = new C06908_U((int)(f2 * 255.0f), (int)(f3 * 255.0f), (int)(f4 * 255.0f), (int)(f5 * 255.0f));
    }

    public void init() {
        this.hN(C06910_W.c(this.color));
    }

    public C02797_aCO(C06908_U c06908_U, C06908_U c06908_U2) {
        this.mode = N03726_a.BREATHING;
        this.breathingColorStart = new C06908_U(c06908_U);
        this.breathingColorEnd = new C06908_U(c06908_U2);
        this.color = new C06908_U(c06908_U);
    }

    public C02797_aCO(N03726_a n03726_a) {
        this.mode = n03726_a;
    }

    public void awr() {
        if (this.mode == null) {
            this.mode = N03726_a.STATIC;
        }
        this.tL = System.currentTimeMillis();
        switch (this.mode) {
            case RAINBOW: 
            case CHROMA: {
                this.brg();
                break;
            }
            case BREATHING: {
                this.brf();
            }
        }
        if (this.csv > 0) {
            --this.csv;
        }
    }

    @Deprecated
    public int brd() {
        int n;
        if (!this.enabled) {
            return C06910_W.c(this.Ay());
        }
        MutableInt mutableInt = this.cst;
        if (mutableInt != null && (n = mutableInt.intValue()) != -1) {
            return n;
        }
        n = C06910_W.c(this.color);
        this.hN(n);
        return n;
    }

    public int Z(float f2, float f3) {
        if (!this.enabled) {
            return C06910_W.c(css);
        }
        if (this.mode == N03726_a.CHROMA) {
            return C06910_W.o(C06910_W.a(this.colorModeSpeed, (double)f2, (double)f3), this.getAlpha());
        }
        return this.brd();
    }

    public void setColor(int n) {
        this.color = new C06908_U(C06910_W.getRed(n), C06910_W.getGreen(n), C06910_W.getBlue(n), C06910_W.getAlpha(n));
        this.hN(n);
    }

    public void set(float f2, float f3, float f4, float f5) {
        this.color.set((int)(f2 * 255.0f), (int)f3 * 255, (int)f4 * 255, (int)f5 * 255);
        this.hN(C06910_W.c(this.color));
    }

    public void hL(int n) {
        this.secondaryColor = new C06908_U(C06910_W.getRed(n), C06910_W.getGreen(n), C06910_W.getBlue(n), C06910_W.getAlpha(n));
    }

    public void b(C06908_U c06908_U) {
        c06908_U.setAlpha(this.color.getAlpha());
        this.color = c06908_U;
        this.hN(C06910_W.c(this.color));
    }

    public void dK(float f2) {
        this.colorModeSpeed = f2;
    }

    public float bre() {
        return this.colorModeSpeed;
    }

    public void d(N03726_a n03726_a) {
        this.mode = n03726_a;
        this.csv = 20;
    }

    private void brf() {
        float f2 = 0.1f + C05125_db.getInstance().eW().eb(this.colorModeSpeed) * 0.9f;
        this.color.setAlpha((int)(255.0f * f2));
        this.hN(C06910_W.c(this.color));
    }

    private void brg() {
        int n = this.color.getAlpha();
        this.color.fromHSB(C05125_db.getInstance().eW().ea(this.colorModeSpeed), 0.95f, 0.95f);
        this.color.setAlpha(n);
        this.hN(C06910_W.c(this.color));
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public void setEnabled(boolean bl) {
        this.enabled = bl;
        if (this.agD != null) {
            this.agD.update(bl);
        }
    }

    public C02797_aCO K(C02797_aCO c02797_aCO) {
        this.enabled = c02797_aCO.enabled;
        this.color.b(c02797_aCO.Ay());
        this.hN(c02797_aCO.brd());
        this.mode = c02797_aCO.bqV();
        if (c02797_aCO.secondaryColor != null) {
            if (this.secondaryColor == null) {
                this.secondaryColor = new C06908_U();
            }
            this.secondaryColor.b(c02797_aCO.secondaryColor);
        } else {
            this.secondaryColor = null;
        }
        if (c02797_aCO.breathingColorStart != null) {
            if (this.breathingColorStart == null) {
                this.breathingColorStart = new C06908_U();
            }
            this.breathingColorStart.b(c02797_aCO.breathingColorStart);
        } else {
            this.breathingColorStart = null;
        }
        if (c02797_aCO.breathingColorEnd != null) {
            if (this.breathingColorEnd == null) {
                this.breathingColorEnd = new C06908_U();
            }
            this.breathingColorEnd.b(c02797_aCO.breathingColorEnd);
        } else {
            this.breathingColorEnd = null;
        }
        this.breathingSpeed = c02797_aCO.breathingSpeed;
        this.colorModeSpeed = c02797_aCO.colorModeSpeed;
        this.gradientDirection = c02797_aCO.gradientDirection;
        this.gradientFlip = c02797_aCO.gradientFlip == null ? null : new MutableBoolean(c02797_aCO.gradientFlip.getValue());
        this.up = c02797_aCO.up;
        return this;
    }

    public C02797_aCO c(C02797_aCO c02797_aCO, float f2) {
        float f3 = this.bra();
        float f4 = this.brb();
        float f5 = this.brc();
        float f6 = this.getAlpha();
        float f7 = c02797_aCO.bra();
        float f8 = c02797_aCO.brb();
        float f9 = c02797_aCO.brc();
        float f10 = c02797_aCO.getAlpha();
        float f11 = C02524_XH.e(f2, f3, f7);
        float f12 = C02524_XH.e(f2, f4, f8);
        float f13 = C02524_XH.e(f2, f5, f9);
        float f14 = C02524_XH.e(f2, f6, f10);
        C02797_aCO c02797_aCO2 = new C02797_aCO(f11, f12, f13, f14);
        c02797_aCO2.d((double)f2 < 0.5 ? this.mode : c02797_aCO.mode);
        c02797_aCO2.dK((double)f2 < 0.5 ? this.colorModeSpeed : c02797_aCO.colorModeSpeed);
        return c02797_aCO2;
    }

    public C02797_aCO dL(float f2) {
        this.color.setAlpha((int)(f2 * 255.0f));
        this.hN(C06910_W.c(this.color));
        return this;
    }

    public C02797_aCO e(N03726_a n03726_a) {
        if (n03726_a != null) {
            this.csu = true;
            if (this.mode != n03726_a) {
                this.mode = n03726_a;
            }
        } else {
            this.csu = false;
        }
        return this;
    }

    public boolean brh() {
        return this.csu;
    }

    public boolean equals(Object object) {
        if (!(object instanceof C02797_aCO)) {
            return false;
        }
        C02797_aCO c02797_aCO = (C02797_aCO)object;
        if (this.mode != c02797_aCO.mode) {
            return false;
        }
        if (this.mode == N03726_a.STATIC || this.mode == N03726_a.BREATHING) {
            return this.Ay().equals(c02797_aCO.Ay());
        }
        return true;
    }

    public int hashCode() {
        if (this.mode == N03726_a.STATIC) {
            return Objects.hash(this.color);
        }
        if (this.mode == N03726_a.BREATHING) {
            return Objects.hash(this.breathingColorStart, this.breathingColorEnd);
        }
        return Objects.hash(new Object[]{this.mode});
    }

    public void Q(C07049_cx<Boolean> c07049_cx) {
        this.agD = c07049_cx;
    }

    public String bri() {
        return Integer.toHexString(this.color.getRed()).toUpperCase(Locale.ROOT) + Integer.toHexString(this.color.getGreen()).toUpperCase(Locale.ROOT) + Integer.toHexString(this.color.getBlue()).toUpperCase(Locale.ROOT) + " Opacity: " + Math.round((double)this.color.getAlpha() / 255.0 * 100.0) + "%";
    }

    public boolean zM() {
        return this.color.getAlpha() == 0;
    }

    public long brj() {
        return this.tL;
    }

    public boolean brk() {
        return this.bqV() == N03726_a.CHROMA;
    }

    public C02797_aCO brl() {
        C02797_aCO c02797_aCO = new C02797_aCO();
        c02797_aCO.K(this);
        return c02797_aCO;
    }

    public boolean hM(int n) {
        if (this.lastTick != n) {
            this.lastTick = n;
            return true;
        }
        return false;
    }

    public void bind() {
        this.bO(0, 0);
    }

    public void bO(int n, int n2) {
        if (this.brk()) {
            this.color.set(C06910_W.getChromaColor(this.bre(), n, n2));
        }
        C06908_U c06908_U = this.Ay();
        C05125_db.iW.color((float)c06908_U.getRed() / 255.0f, (float)c06908_U.getGreen() / 255.0f, (float)c06908_U.getBlue() / 255.0f, (float)c06908_U.getAlpha() / 255.0f);
    }

    private void hN(int n) {
        MutableInt mutableInt = this.cst;
        if (mutableInt == null) {
            this.cst = new MutableInt(n);
        } else {
            mutableInt.setValue(n);
        }
    }

    public C02797_aCO brm() {
        return new C02797_aCO(this.color.bAX());
    }

    public /* synthetic */ Object clone() {
        return this.brl();
    }

    public static enum N03727_b {
        TOP_LEFT(0.0f, 0.0f),
        BOTTOM_LEFT(0.0f, 1.0f),
        BOTTOM_RIGHT(1.0f, 1.0f),
        TOP_RIGHT(1.0f, 0.0f);

        public final float horizontal;
        public final float vertical;

        private N03727_b(float f2, float f3) {
            this.horizontal = f2;
            this.vertical = f3;
        }

        public boolean isLeft() {
            return this == TOP_LEFT || this == BOTTOM_LEFT;
        }

        public boolean isTop() {
            return this == TOP_LEFT || this == TOP_RIGHT;
        }
    }

    public static enum N03728_c {
        HORIZONTAL(C01883_LC.cW("Horizontal"), 1.0f, 0.0f),
        VERTICAL(C01883_LC.cW("Vertical"), 0.0f, 1.0f),
        QUAD(C01883_LC.cW("4-Way"), 1.0f, 1.0f);

        private final String label;
        public final float horizontal;
        public final float vertical;

        private N03728_c(String string2, float f2, float f3) {
            this.label = string2;
            this.horizontal = f2;
            this.vertical = f3;
        }

        public String toString() {
            return C01883_LC.translate(this.label, new Object[0]);
        }
    }

    public static enum N03726_a {
        BREATHING(C01883_LC.cW("Breathing")),
        RAINBOW(C01883_LC.cW("Rainbow")),
        STATIC(C01883_LC.cW("Static")),
        CHROMA(C01883_LC.cW("Chroma")),
        GRADIENT(C01883_LC.cW("Gradient"));

        private static final N03726_a[] VALUES;
        private static final N03726_a[] NO_OPACITY_NO_GRADIENT;
        private static final N03726_a[] OPACITY_NO_GRADIENT;
        private static final N03726_a[] NO_OPACITY_GRADIENT;
        private final String label;

        private N03726_a(String string2) {
            this.label = string2;
        }

        public static N03726_a[] getAvailableOptions(boolean bl, boolean bl2) {
            if (!bl && !bl2) {
                return NO_OPACITY_NO_GRADIENT;
            }
            if (bl && !bl2) {
                return OPACITY_NO_GRADIENT;
            }
            if (!bl && bl2) {
                return NO_OPACITY_GRADIENT;
            }
            return VALUES;
        }

        public String toString() {
            return C01883_LC.translate(this.label, new Object[0]);
        }

        static {
            VALUES = N03726_a.values();
            NO_OPACITY_NO_GRADIENT = new N03726_a[]{RAINBOW, STATIC, CHROMA};
            OPACITY_NO_GRADIENT = new N03726_a[]{BREATHING, RAINBOW, STATIC, CHROMA};
            NO_OPACITY_GRADIENT = new N03726_a[]{RAINBOW, STATIC, CHROMA, GRADIENT};
        }
    }
}


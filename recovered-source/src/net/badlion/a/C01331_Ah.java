/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Splitter
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.Iterators
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import com.google.common.base.Splitter;
import com.google.common.collect.Iterables;
import com.google.common.collect.Iterators;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import net.badlion.a.C01332_Ai;
import net.badlion.a.C01730_II;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01800_JZ;
import net.badlion.a.C01813_Jm;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01869_Kp;
import net.badlion.a.C01948_MO;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.badlion.a.C05269_gM;
import net.badlion.a.C06293_zd;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06931_aQ;
import net.badlion.clientcommon.util.C06996_bc;
import net.badlion.clientcommon.util.C07027_cb;
import net.badlion.clientcommon.util.C07040_co;
import org.apache.commons.lang3.mutable.MutableInt;

public class C01331_Ah<T extends C01331_Ah<?>>
extends C06310_zu<T>
implements C06293_zd {
    protected static final Splitter XF = Splitter.on((char)'\n');
    protected final List<String> XG = new ArrayList<String>();
    protected final List<C02555_Xm> XH = new ArrayList<C02555_Xm>();
    protected final List<MutableInt> XI = new ArrayList<MutableInt>();
    protected final float XJ;
    protected String text;
    protected C01953_MT XK;
    protected boolean XL = true;
    private boolean XM = true;
    private C01730_II XN;
    private boolean XO;
    protected boolean XP;
    protected boolean XQ;
    protected C01948_MO XR = C01948_MO.ASCENT;
    protected C01948_MO XS = C01948_MO.ASCENT;
    protected C02444_Vh XT = null;
    protected C02555_Xm XU;
    protected C07040_co<C02797_aCO> XC;
    protected int XV = 0;
    protected int fontSize;
    private float opacity = 1.0f;

    public C01331_Ah(String string) {
        this(string, 1.0f);
    }

    public C01331_Ah(String string, C02555_Xm c02555_Xm) {
        this(string, c02555_Xm, 1.0f);
    }

    public C01331_Ah(String string, C02555_Xm c02555_Xm, float f2) {
        this.XJ = f2;
        this.text = string == null ? "" : string;
        this.XU = c02555_Xm;
        this.c(C01856_Kc.RENDER);
    }

    public C01331_Ah(String string, float f2) {
        this.XJ = f2;
        this.text = string == null ? "" : string;
        this.c(C01856_Kc.RENDER);
    }

    @Override
    public void init() {
        C05269_gM<?> c05269_gM = this.nv();
        if (c05269_gM.oB() && !c05269_gM.oF()) {
            C01813_Jm c01813_Jm = c05269_gM.oC();
            if (c01813_Jm == null) {
                c01813_Jm = this.nv().om();
            }
            this.a(c01813_Jm, c05269_gM.oD(), c05269_gM.oE());
        }
        super.init();
        this.fontSize = c05269_gM.oF() ? this.e(c05269_gM) : -1;
        this.XL = true;
    }

    protected int e(C05269_gM<?> c05269_gM) {
        C01813_Jm c01813_Jm = c05269_gM.om();
        if (c01813_Jm != null && c01813_Jm.Jj() != null) {
            this.XK = c01813_Jm.Jj();
            float f2 = this.a(this.text, c01813_Jm.Ji(), c01813_Jm);
            if (this.width < f2) {
                return (int)(c01813_Jm.Ji() / (f2 / this.width));
            }
        }
        return -1;
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        int n;
        super.a(c01739_IR);
        C05125_db.iW.aea();
        C05269_gM<?> c05269_gM = this.nv();
        C01813_Jm c01813_Jm = c05269_gM.om();
        C01953_MT c01953_MT = c01813_Jm.Jj();
        float f2 = this.fontSize == -1 ? c01813_Jm.Ji() : (float)this.fontSize;
        this.XK = c01953_MT;
        this.a(c01953_MT, f2, this.width, c01813_Jm);
        float f3 = this.y;
        float f4 = 1.0f;
        float f5 = this.a(f2, c01813_Jm) * this.XJ;
        switch (this.nv().oz()) {
            case HALF: {
                f4 = 0.5f;
            }
            case ONE: {
                n = this.XG.size();
                if (!c01813_Jm.Jl()) {
                    --n;
                }
                f3 += f4 * (this.getHeight() - f5 * (float)n);
                break;
            }
        }
        n = -1;
        for (int i = 0; i < this.XG.size(); ++i) {
            MutableInt mutableInt;
            this.XV = i;
            String string = this.XG.get(i);
            float f6 = this.x;
            float f7 = 1.0f;
            boolean bl = false;
            if (c05269_gM.ox() && !c05269_gM.ov()) {
                String string2 = C06931_aQ.a(string, this.width, new C01332_Ai(this, f2, c01813_Jm));
                mutableInt = this.getChildren();
                if (string2 == null && this.XG.size() > 1 && i == 0) {
                    string2 = string + "...";
                }
                if (string2 != null) {
                    string = string2;
                    if (this.XM) {
                        if (mutableInt.size() == 0) {
                            this.XN = (C01730_II)new C01730_II(this.text, new String[0]).cF(true);
                            this.y(this.XN);
                            this.XN.k(this.Hv);
                            this.XN.bm(true);
                        } else if (mutableInt.get(0) instanceof C01730_II) {
                            this.XN.cA(this.text);
                        }
                    }
                    bl = true;
                } else if (this.XN != null) {
                    this.x(this.XN);
                    this.XN.rE();
                    this.XN = null;
                }
            }
            float f8 = this.a(string, f2, c01813_Jm);
            switch (this.nv().oy()) {
                case HALF: {
                    f7 = 0.5f;
                }
                case ONE: {
                    f6 += f7 * (this.getWidth() - f8);
                    break;
                }
            }
            mutableInt = this.XI.get(++n);
            MutableInt mutableInt2 = this.XI.get(++n);
            this.a(mutableInt, mutableInt2, string, f6, f3, c01739_IR, c01813_Jm);
            f3 += f5;
            if (bl) break;
        }
        this.a(c05269_gM.op(), c05269_gM.oe());
    }

    protected void a(MutableInt mutableInt, MutableInt mutableInt2, String string, float f2, float f3, C01739_IR c01739_IR, C01813_Jm c01813_Jm) {
        Object object;
        if (string.isEmpty()) {
            return;
        }
        if (this.XO) {
            mutableInt = null;
            mutableInt2 = null;
        }
        float f4 = this.fontSize == -1 ? c01813_Jm.Ji() : (float)this.fontSize;
        C05125_db.iW.aen();
        if (c01813_Jm.Jg() && !c01813_Jm.Jl()) {
            int n = (int)(255.0f * this.opacity);
            if (this.XU != null && this.XV < this.XH.size()) {
                C05125_db.customFontManager.a(mutableInt2, this.XK, f2 + 1.0f, f3 + 1.0f, f4, this.XH.get(this.XV), C01948_MO.ASCENT, C01948_MO.ASCENT, 0, 0, 0, n, false);
            } else {
                C05125_db.customFontManager.a(this.Hv, this.Wf, mutableInt2, this.XK, f2 + 2.0f, f3 + 2.0f, f4, string, this.XR, this.XS, 0, 0, 0, n);
            }
        }
        Object object2 = c01813_Jm.getTextColor();
        if (this.XC != null && (object = this.XC.get()) != null) {
            object2 = object;
        }
        object = new C06908_U(((C02797_aCO)object2).Ay());
        if (c01813_Jm.Jl()) {
            float f5 = f4 / (float)C05125_db.minecraft.UP().abV();
            float f6 = (float)C05125_db.minecraft.UK() / (float)C05125_db.minecraft.UI();
            if (C05125_db.minecraft.isUnicode() && C05125_db.getInstance().fr().is1_17AndUp()) {
                f5 *= f6 * 3.0f;
            }
            float f7 = f5;
            C06920_aF.glPushMatrix();
            C06920_aF.glScaled(f5, f5, 1.0);
            if (C05125_db.getInstance().fr().is1_17AndUp() && !C05125_db.minecraft.isUnicode()) {
                f5 *= 3.0f / (float)C07027_cb.bCU();
            }
            switch (this.nv().oz()) {
                case HALF: {
                    f3 += 2.0f;
                    break;
                }
                case ONE: {
                    f3 += 4.0f;
                }
            }
            C06920_aF.glTranslatef(0.0f, 0.0f, 1.0f);
            f2 = (float)Math.ceil(f2 / f7);
            f3 = Math.round(f3 / f7);
            if (C05125_db.minecraft.isUnicode() && C05125_db.getInstance().fr().is1_17AndUp()) {
                f2 *= f6 * 3.0f;
                f3 *= f6 * 3.0f;
                f2 = (float)Math.ceil(f2);
            }
            if (this.XU != null && this.XV < this.XH.size()) {
                C05125_db.minecraft.UP().a(this.XH.get(this.XV), (int)f2, (int)f3, (C02797_aCO)object2, f5);
            } else {
                C05125_db.minecraft.UP().a(string, (int)f2, (int)f3, (C02797_aCO)object2, f5, true);
            }
            C06920_aF.glPopMatrix();
        } else {
            if (this.XT != null) {
                C04083_ait.bhn.a(this.XT, new ArrayList<String>(Arrays.asList(this.text)));
            }
            ((C06908_U)object).setAlpha((int)((float)((C06908_U)object).getAlpha() * this.opacity));
            if (this.XU != null && this.XV < this.XH.size()) {
                C05125_db.customFontManager.a(mutableInt, this.XK, f2, f3, f4, this.XH.get(this.XV), this.XR, this.XS, ((C06908_U)object).getRed(), ((C06908_U)object).getGreen(), ((C06908_U)object).getBlue(), ((C06908_U)object).getAlpha(), false);
            } else {
                C05125_db.customFontManager.a(this.Hv, this.Wf, mutableInt, this.XK, f2, f3, f4, string, this.XR, this.XS, ((C06908_U)object).getRed(), ((C06908_U)object).getGreen(), ((C06908_U)object).getBlue(), ((C06908_U)object).getAlpha());
            }
            if (this.XT != null) {
                C04083_ait.bhn.aHg();
            }
        }
    }

    @Override
    protected void b(C01739_IR c01739_IR) {
        boolean bl = this.sZ;
        super.b(c01739_IR);
        if (bl) {
            switch (this.nv().oz()) {
                case ZERO: {
                    this.XR = C01948_MO.ASCENT;
                    this.XS = C01948_MO.ASCENT;
                    break;
                }
                case HALF: {
                    this.XR = C01948_MO.DESCENT;
                    this.XS = C01948_MO.ASCENT;
                    break;
                }
                case ONE: {
                    this.XR = C01948_MO.DESCENT;
                    this.XS = C01948_MO.DESCENT;
                }
            }
        }
    }

    public T a(C01948_MO c01948_MO, C01948_MO c01948_MO2) {
        this.XR = c01948_MO;
        this.XS = c01948_MO2;
        return (T)this;
    }

    public T h(boolean bl, boolean bl2) {
        this.XP = bl;
        this.XQ = bl2;
        this.XL = true;
        return (T)this;
    }

    public void a(C01813_Jm c01813_Jm, float f2, float f3) {
        C01953_MT c01953_MT;
        float f4 = C05125_db.getInstance().fu().hy().getScaleFactor();
        f2 *= f4;
        float f5 = c01813_Jm.Ji();
        this.XK = c01953_MT = c01813_Jm.Jj();
        float f6 = this.b(f5, c01813_Jm) + 1.0f;
        float f7 = C05125_db.customFontManager.a(c01953_MT, f5, C01948_MO.ASCENT, C01948_MO.DESCENT);
        float f8 = this.a(f5, c01813_Jm) * this.XJ;
        f2 = C02524_XH.v(f6, f3, f2);
        this.XL = true;
        this.a(this.XK, f5, f2, c01813_Jm);
        if (this.nl() == null || this.nl() instanceof C01869_Kp) {
            this.p(f2 / f4, ((float)(this.XG.size() - 1) * f8 + f7) / f4);
        } else {
            this.M(f2 / f4);
        }
        this.a(C01800_JZ.UNINITIALIZED);
        this.nx();
    }

    public String getText() {
        return this.text;
    }

    public T ca(String string) {
        if (string == null) {
            string = "";
        }
        if (Objects.equals(this.text, string)) {
            return (T)this;
        }
        this.text = string;
        this.XL = true;
        return (T)this;
    }

    public T BX() {
        this.XM = false;
        return (T)this;
    }

    protected float a(float f2, C01813_Jm c01813_Jm) {
        if (c01813_Jm.Jl()) {
            return f2 + 3.0f;
        }
        return C05125_db.customFontManager.a(this.XK, f2);
    }

    protected void a(C01953_MT c01953_MT, float f2, float f3, C01813_Jm c01813_Jm) {
        if (this.XL) {
            this.XG.clear();
            this.XI.clear();
            if (this.nv().ov()) {
                Iterators.addAll(this.XG, (Iterator)new C06996_bc(f2, c01953_MT, this.text, f3 - 1.0f, 0.0f, c01813_Jm.Jl()));
                if (this.XU != null) {
                    this.XH.clear();
                    this.XH.addAll(this.XU.H(this.XG));
                }
            } else if (!this.nv().ow()) {
                Iterables.addAll(this.XG, (Iterable)XF.split((CharSequence)this.text));
                if (this.XU != null) {
                    this.XH.clear();
                    this.XH.addAll(this.XU.q(XF.toString(), Integer.MAX_VALUE));
                }
            } else {
                this.XG.add(this.text);
                if (this.XU != null) {
                    this.XH.clear();
                    this.XH.add(this.XU);
                }
            }
            int n = this.XG.size();
            for (int i = 0; i < n; ++i) {
                this.XI.add(new MutableInt(-1));
                this.XI.add(new MutableInt(-1));
            }
            this.XL = false;
        }
    }

    private float b(float f2, C01813_Jm c01813_Jm) {
        float f3 = 0.0f;
        for (String string : XF.split((CharSequence)this.text)) {
            float f4 = this.a(string, f2, c01813_Jm);
            if (!(f3 < f4)) continue;
            f3 = f4;
        }
        return f3;
    }

    private float a(String string, float f2, C01813_Jm c01813_Jm) {
        if (c01813_Jm.Jl()) {
            int n = C05125_db.minecraft.UP().cq(string);
            float f3 = C05125_db.minecraft.UP().abV();
            float f4 = f2 / f3;
            return (float)n * f4;
        }
        return C05125_db.customFontManager.a(this.XK, (float)((int)f2), string);
    }

    public C01331_Ah<T> c(C02444_Vh c02444_Vh) {
        this.XT = c02444_Vh;
        return this;
    }

    public C01331_Ah<T> bA(boolean bl) {
        this.XO = bl;
        return this;
    }

    public C01331_Ah<T> d(C02555_Xm c02555_Xm) {
        this.XU = c02555_Xm;
        return this;
    }

    public C01331_Ah<?> e(C07040_co<C02797_aCO> c07040_co) {
        this.XC = c07040_co;
        return this;
    }

    @Override
    public void setOpacity(float f2) {
        this.opacity = f2;
    }

    @Override
    public void As() {
        this.opacity = 1.0f;
    }

    static /* synthetic */ float a(C01331_Ah c01331_Ah, String string, float f2, C01813_Jm c01813_Jm) {
        return c01331_Ah.a(string, f2, c01813_Jm);
    }

    public static enum N02081_a {
        ZERO,
        HALF,
        ONE;

    }
}


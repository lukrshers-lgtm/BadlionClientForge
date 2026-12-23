/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01807_Jg;
import net.badlion.a.C01809_Ji;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03786_adN;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05269_gM;
import net.badlion.a.C05270_gN;
import net.badlion.a.C06293_zd;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07040_co;
import net.badlion.clientcommon.util.C07058_j;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C01328_Ae<T extends C01328_Ae<?>>
extends C06310_zu<T>
implements C06293_zd {
    private static final Logger LOGGER = LogManager.getLogger(C01328_Ae.class);
    protected C07040_co<C02474_WK> Xw;
    protected C02474_WK WC;
    protected String textureKey;
    protected boolean Xx;
    protected boolean Xy = false;
    protected boolean Xz = false;
    protected boolean XA = false;
    protected N02077_a XB = N02077_a.HORIZONTAL;
    protected C03786_adN<Void> WH;
    protected C07040_co<C02797_aCO> XC;
    private float opacity = 1.0f;

    public C01328_Ae(BufferedImage bufferedImage) {
        if (bufferedImage != null) {
            this.textureKey = "img-" + bufferedImage.hashCode();
            if (!C05125_db.jl.md(this.textureKey)) {
                C05125_db.jl.e(this.textureKey, bufferedImage);
            }
        }
        this.Xy = true;
        this.setup();
    }

    public C01328_Ae(C07040_co<C02474_WK> c07040_co) {
        this.Xw = c07040_co;
        this.setup();
    }

    public C01328_Ae(C02474_WK c02474_WK) {
        this.WC = c02474_WK;
        this.setup();
    }

    public C01328_Ae(String string) {
        this.textureKey = string;
        this.setup();
    }

    public C01328_Ae(C05270_gN c05270_gN) {
        this(c05270_gN != null ? c05270_gN.nz() : null);
    }

    public void f(C02474_WK c02474_WK) {
        this.WC = c02474_WK;
    }

    public void cb(String string) {
        this.textureKey = string;
    }

    public final void a(C05270_gN c05270_gN) {
        this.cb(c05270_gN.nz());
    }

    private void setup() {
        this.c(C01856_Kc.RENDER);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        float f2;
        super.a(c01739_IR);
        C02797_aCO c02797_aCO = this.e(c01739_IR);
        c02797_aCO = new C02797_aCO().K(c02797_aCO).dL(c02797_aCO.getAlpha() * this.opacity);
        if (this.WH != null) {
            this.WH.accept(null);
        }
        C05125_db.iW.aea();
        C07058_j.N08650_a n08650_a = null;
        C02474_WK c02474_WK = this.WC;
        if (this.Xw != null) {
            try {
                c02474_WK = this.Xw.get();
            }
            catch (Exception exception) {
                LOGGER.error("Failed to get resource location", (Throwable)exception);
            }
        }
        if (c02474_WK != null) {
            if (!this.Xz) {
                if (!C05125_db.jl.b(c02474_WK)) {
                    return;
                }
                n08650_a = C05125_db.jl.c(c02474_WK);
            }
        } else if (this.textureKey != null) {
            if (!C05125_db.jl.md(this.textureKey)) {
                return;
            }
            n08650_a = C05125_db.jl.mh(this.textureKey);
        }
        float f3 = this.width;
        float f4 = this.height;
        float f5 = this.x;
        float f6 = this.y;
        if (this.XA && n08650_a != null) {
            float f7 = n08650_a.getWidth();
            float f8 = n08650_a.getHeight();
            switch (this.XB) {
                case HORIZONTAL: {
                    float f9 = f8 / f7;
                    f4 = f3 * f9;
                    break;
                }
                case VERTICAL: {
                    float f9 = f7 / f8;
                    f3 = f4 * f9;
                    break;
                }
                case BOTH: {
                    float f9 = f7 / f8;
                    f4 = this.height;
                    f3 = f4 * f9;
                    if (!(f3 > this.width)) break;
                    f9 = f8 / f7;
                    f3 = this.width;
                    f4 = f3 * f9;
                    break;
                }
                case FILL: {
                    f2 = f7 / f8;
                    float f10 = f8 / f7;
                    f4 = f3 * f10;
                    if (!(f4 < this.height)) break;
                    f4 = this.height;
                    f3 = f4 * f2;
                }
            }
            f5 += (this.width - f3) / 2.0f;
            f6 += (this.height - f4) / 2.0f;
        }
        C05269_gM<?> c05269_gM = this.nv();
        C01807_Jg c01807_Jg = c05269_gM.op();
        C01809_Ji c01809_Ji = c05269_gM.oe();
        if (c02474_WK != null) {
            C05265_gI.a((int)f5, (int)f6, f3, f4, c01809_Ji.IG(), c01809_Ji.II(), c01809_Ji.IH(), c01809_Ji.IJ(), c02797_aCO, true, true, c02474_WK, null, 0.0f, 0.0f, 1.0f, 1.0f);
        } else if (this.textureKey != null) {
            C05265_gI.a((int)f5, (int)f6, f3, f4, c01809_Ji.IG(), c01809_Ji.II(), c01809_Ji.IH(), c01809_Ji.IJ(), c02797_aCO, true, false, null, this.textureKey, 0.0f, 0.0f, 1.0f, 1.0f);
        }
        if (c01807_Jg.Iu()) {
            c01807_Jg.q(c01809_Ji.IC() ? c01809_Ji.IG() : 0.0f, c01809_Ji.ID() ? c01809_Ji.IH() : 0.0f, c01809_Ji.IF() ? c01809_Ji.IJ() : 0.0f, c01809_Ji.IE() ? c01809_Ji.II() : 0.0f);
            if (c01807_Jg.It()) {
                C05265_gI.a((float)((int)f5), (float)((int)f6), f3, f4, c01807_Jg);
            } else {
                f2 = c01807_Jg.Ij();
                C05265_gI.a((float)((int)f5) - f2, (float)((int)f6) - f2, f3 + f2, f4 + f2, c01807_Jg);
            }
        }
    }

    protected C02797_aCO e(C01739_IR c01739_IR) {
        Cloneable cloneable;
        if (this.XC != null && (cloneable = this.XC.get()) != null) {
            return cloneable;
        }
        cloneable = this.nv();
        if (((C05269_gM)cloneable).getColor() == null || C05269_gM.DEFAULT_COLOR.equals(((C05269_gM)cloneable).getColor())) {
            return new C02797_aCO();
        }
        return ((C05269_gM)cloneable).getColor();
    }

    public T bx(boolean bl) {
        this.XA = bl;
        return (T)this;
    }

    public T a(N02077_a n02077_a) {
        this.XB = n02077_a;
        return (T)this;
    }

    public T aq(float f2) {
        C05125_db.jl.a(this.WC);
        C07058_j.N08650_a n08650_a = C05125_db.jl.c(this.WC);
        this.p((float)n08650_a.getWidth() * f2, (float)n08650_a.getHeight() * f2);
        return (T)this;
    }

    public T by(boolean bl) {
        this.Xz = bl;
        return (T)this;
    }

    public T d(C03786_adN<Void> c03786_adN) {
        this.WH = c03786_adN;
        return (T)this;
    }

    public T d(C07040_co<C02797_aCO> c07040_co) {
        this.XC = c07040_co;
        return (T)this;
    }

    public T d(BufferedImage bufferedImage) {
        if (!this.Xy) {
            throw new IllegalStateException("Icon is not buffered image type!");
        }
        if (this.textureKey != null && this.Xx) {
            C05125_db.jl.mg(this.textureKey);
        }
        if (bufferedImage != null) {
            this.textureKey = C05125_db.jl.bAc();
            C05125_db.jl.e(this.textureKey, bufferedImage);
        } else {
            this.textureKey = null;
        }
        return (T)this;
    }

    @Override
    public void setOpacity(float f2) {
        this.opacity = f2;
    }

    @Override
    public void As() {
        this.opacity = 1.0f;
    }

    public T bz(boolean bl) {
        this.Xx = bl;
        return (T)this;
    }

    public static enum N02077_a {
        HORIZONTAL,
        VERTICAL,
        BOTH,
        FILL;

    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01764_Iq;
import net.badlion.a.C01798_JX;
import net.badlion.a.C01799_JY;
import net.badlion.a.C01800_JZ;
import net.badlion.a.C01810_Jj;
import net.badlion.a.C01863_Kj;
import net.badlion.a.C01869_Kp;
import net.badlion.a.C01874_Ku;
import net.badlion.a.C01876_Kw;
import net.badlion.a.C01953_MT;
import net.badlion.a.C05125_db;
import net.badlion.a.C05269_gM;
import net.badlion.a.C06312_zw;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class C05264_gH<T extends C05264_gH<?>>
extends C05269_gM<T> {
    private static final Logger LOGGER = LogManager.getLogger(C05264_gH.class);
    private static final C01876_Kw sS = new C01874_Ku(0.0f);
    public static final C01863_Kj sT = new C01869_Kp(0.0f);
    public float x;
    public float y;
    protected float sU;
    protected float sV;
    public float width;
    public float height;
    protected C01800_JZ sW = C01800_JZ.UNINITIALIZED;
    protected C05264_gH<?> sX;
    private final LinkedHashSet<String> sY = new LinkedHashSet();
    protected boolean sZ = true;
    private C05269_gM<?> ta = null;

    public abstract void a(C01739_IR var1);

    public float getX() {
        return this.x;
    }

    public float getY() {
        return this.y;
    }

    public float getWidth() {
        return this.width;
    }

    public float getHeight() {
        return this.height;
    }

    public void setWidth(float f2) {
        if (this.width != f2) {
            this.width = f2;
            if (this.sW == C01800_JZ.DONE) {
                this.a(C01800_JZ.READY);
            }
        }
    }

    public void x(float f2) {
        if (this.height != f2) {
            this.height = f2;
            if (this.sW == C01800_JZ.DONE) {
                this.a(C01800_JZ.READY);
            }
        }
    }

    @Override
    public C01876_Kw ni() {
        C05269_gM<?> c05269_gM = this.nv();
        C01876_Kw c01876_Kw = c05269_gM.equals(this) ? super.ni() : c05269_gM.ni();
        if (c01876_Kw == null) {
            c01876_Kw = sS;
        }
        return c01876_Kw;
    }

    @Override
    public C01876_Kw nj() {
        C05269_gM<?> c05269_gM = this.nv();
        C01876_Kw c01876_Kw = c05269_gM.equals(this) ? super.nj() : c05269_gM.nj();
        if (c01876_Kw == null) {
            c01876_Kw = sS;
        }
        return c01876_Kw;
    }

    @Override
    public C01863_Kj nk() {
        C05269_gM<?> c05269_gM = this.nv();
        C01863_Kj c01863_Kj = c05269_gM.equals(this) ? super.nk() : c05269_gM.nk();
        if (c01863_Kj == null) {
            c01863_Kj = sT;
        }
        return c01863_Kj;
    }

    @Override
    public C01863_Kj nl() {
        C05269_gM<?> c05269_gM = this.nv();
        C01863_Kj c01863_Kj = c05269_gM.equals(this) ? super.nl() : c05269_gM.nl();
        if (c01863_Kj == null) {
            c01863_Kj = sT;
        }
        return c01863_Kj;
    }

    @Override
    public C01798_JX nm() {
        C05269_gM<?> c05269_gM = this.nv();
        C01798_JX c01798_JX = c05269_gM.equals(this) ? super.nm() : c05269_gM.nm();
        return c01798_JX;
    }

    @Override
    public C01799_JY nn() {
        C05269_gM<?> c05269_gM = this.nv();
        C01799_JY c01799_JY = c05269_gM.equals(this) ? super.nn() : c05269_gM.nn();
        return c01799_JY;
    }

    public T a(C05264_gH<?> c05264_gH) {
        this.sX = c05264_gH;
        return (T)this;
    }

    public void no() {
    }

    public float np() {
        if (this.sX == null) {
            return this.ni().a(this, C05125_db.minecraft.UI(), C01863_Kj.N02659_a.WIDTH);
        }
        return this.sX.sU + this.ni().a(this, C05125_db.minecraft.UI(), C01863_Kj.N02659_a.WIDTH);
    }

    public float nq() {
        if (this.sX == null) {
            return this.nj().a(this, C05125_db.minecraft.UJ(), C01863_Kj.N02659_a.HEIGHT);
        }
        return this.sX.sV + this.nj().a(this, C05125_db.minecraft.UJ(), C01863_Kj.N02659_a.HEIGHT);
    }

    public void nr() {
        C01863_Kj c01863_Kj = this.nk();
        C01863_Kj c01863_Kj2 = this.nl();
        if (c01863_Kj.isInitialized()) {
            this.width = c01863_Kj.Ky();
        }
        if (c01863_Kj2.isInitialized()) {
            this.height = c01863_Kj2.Ky();
        }
        if (c01863_Kj.isInitialized() && c01863_Kj2.isInitialized()) {
            this.a(C01800_JZ.READY);
        }
    }

    public void a(C01800_JZ c01800_JZ) {
        this.sW = c01800_JZ;
    }

    public C01800_JZ ns() {
        return this.sW;
    }

    public void setPositions() {
        if (this.sW != C01800_JZ.READY && this.sW != C01800_JZ.DONE) {
            return;
        }
        C05264_gH<?> c05264_gH = this.sX;
        if (c05264_gH instanceof C06312_zw) {
            c05264_gH = c05264_gH.sX;
        }
        if (c05264_gH != null && c05264_gH.ns() != C01800_JZ.DONE) {
            return;
        }
        if (this instanceof C06312_zw && !((C06312_zw)this).Bv()) {
            return;
        }
        this.x = this.np();
        this.y = this.nq();
        this.sU = this.x;
        this.sV = this.y;
        this.a(C01800_JZ.DONE);
    }

    public float nt() {
        return this.sU;
    }

    public float nu() {
        return this.sV;
    }

    public C05269_gM<?> nv() {
        if (this.ta == null) {
            this.sZ = true;
        }
        if (this.sZ) {
            this.b(C05125_db.getInstance().fI().zX().HX());
        }
        return this.ta;
    }

    public List<String> getClasses() {
        return new ArrayList<String>(this.sY);
    }

    public T an(String string) {
        this.sY.addAll(Arrays.asList(string.split(" ")));
        this.sZ = true;
        return (T)this;
    }

    public T f(List<String> list) {
        this.sY.addAll(list);
        this.sZ = true;
        return (T)this;
    }

    public T b(String ... stringArray) {
        this.sY.addAll(Arrays.asList(stringArray));
        this.sZ = true;
        return (T)this;
    }

    public T ao(String string) {
        for (String string2 : string.split(" ")) {
            this.sY.remove(string2);
        }
        this.sZ = true;
        return (T)this;
    }

    public T nw() {
        this.sY.clear();
        this.sZ = true;
        return (T)this;
    }

    public T nx() {
        this.sZ = true;
        this.b(C05125_db.getInstance().fI().zX().HX());
        return (T)this;
    }

    /*
     * WARNING - void declaration
     */
    protected void b(C01739_IR c01739_IR) {
        if (this.sZ) {
            void var4_7;
            StringBuilder stringBuilder = new StringBuilder();
            for (String object2 : this.sY) {
                stringBuilder.append(object2).append(" ");
            }
            Object object3 = null;
            Object var4_5 = null;
            if (this.ta != null) {
                object3 = this.ta.tW;
                C01863_Kj c01863_Kj = this.ta.tX;
            }
            this.nS();
            C05264_gH c05264_gH = c01739_IR.cC(stringBuilder.toString());
            if (c05264_gH != null) {
                this.b(c05264_gH);
            } else {
                c05264_gH = this;
            }
            this.a(c05264_gH);
            this.ta = c05264_gH;
            if (object3 != null && object3.equals(this.ta.tW) && ((C01863_Kj)object3).isInitialized()) {
                c05264_gH.tW = object3;
            }
            if (var4_7 != null && var4_7.equals(this.ta.tX) && var4_7.isInitialized()) {
                c05264_gH.tX = var4_7;
            }
            this.sZ = false;
        }
    }

    protected void a(C05269_gM<?> c05269_gM) {
        if (c05269_gM.guiFont == null) {
            c05269_gM.guiFont = C01953_MT.OPEN_SANS_BOLD;
        }
        if (c05269_gM.color == null) {
            c05269_gM.color = C05269_gM.DEFAULT_COLOR;
        }
        if (c05269_gM.textData == null) {
            c05269_gM.textData = C05269_gM.tP;
        }
        if (c05269_gM.roundingData == null) {
            c05269_gM.roundingData = C05269_gM.tQ;
        }
        if (c05269_gM.outlineData == null) {
            c05269_gM.outlineData = C05269_gM.tR;
        }
        if (!(c05269_gM.nT() == null || this instanceof C06312_zw || c05269_gM.nT().Bx() != C06312_zw.N07718_d.SCROLL && c05269_gM.nT().Bw() != C06312_zw.N07718_d.SCROLL)) {
            C01810_Jj c01810_Jj = c05269_gM.nV();
            if (c01810_Jj == null) {
                try {
                    c05269_gM.scrollbarData = tT.IR();
                }
                catch (CloneNotSupportedException cloneNotSupportedException) {
                    LOGGER.catching((Throwable)cloneNotSupportedException);
                }
                c05269_gM.E(6.0f);
                c05269_gM.B(8.0f);
            } else if (c01810_Jj.nm() == null) {
                c05269_gM.B(8.0f);
                c05269_gM.E(6.0f);
            }
        }
        if (this instanceof C01764_Iq && c05269_gM.sliderData == null) {
            c05269_gM.sliderData = C05269_gM.tS;
        }
        if (this instanceof C01331_Ah) {
            if (c05269_gM.uo == null) {
                c05269_gM.uo = C01331_Ah.N02081_a.ZERO;
            }
            if (c05269_gM.un == null) {
                c05269_gM.un = C01331_Ah.N02081_a.ZERO;
            }
        }
    }

    public String toString() {
        return this.getClass().getSimpleName() + "(classes=" + this.sY + ")";
    }
}


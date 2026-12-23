/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.joml.Matrix4f
 */
package net.badlion.a;

import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;
import net.badlion.a.C01828_KA;
import net.badlion.a.C01878_Ky;
import net.badlion.a.C01948_MO;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02573_YD;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C07004_bk;
import net.badlion.clientcommon.util.C07027_cb;
import org.apache.commons.lang3.mutable.MutableInt;
import org.joml.Matrix4f;

public class C01837_KJ
implements C01878_Ky {
    public static boolean apP = false;
    private final C01828_KA<String> apQ = new C01828_KA<String>("", false, true);
    private final C01828_KA<C02797_aCO> apm = new C01828_KA<C02797_aCO>(C02797_aCO.afV, false, true);
    private final C01828_KA<Boolean> apR = new C01828_KA<Boolean>(true, false, true);
    private final C01828_KA<Double> apv = new C01828_KA<Double>(1.0, false, true);
    private final C01828_KA<Boolean> apS = new C01828_KA<Object>(null, true, true);
    private final MutableInt apT = new MutableInt(-1);
    private Float apI = null;
    private double apU = 1.0;

    public C01837_KJ() {
    }

    public C01837_KJ(String string) {
        this.apQ.l(string);
    }

    public C01837_KJ cL(String string) {
        this.apQ.l(string);
        return this;
    }

    public C01837_KJ r(Supplier<String> supplier) {
        this.apQ.a(supplier);
        return this;
    }

    public C01837_KJ A(C02797_aCO c02797_aCO) {
        this.apm.l(c02797_aCO);
        return this;
    }

    public C01837_KJ s(Supplier<C02797_aCO> supplier) {
        this.apm.a(supplier);
        return this;
    }

    public C01837_KJ c(C02489_WZ c02489_WZ) {
        this.A(c02489_WZ.getModColor().brl().dL(1.0f));
        return this;
    }

    public C01837_KJ t(Supplier<C02489_WZ> supplier) {
        AtomicReference atomicReference = new AtomicReference();
        AtomicReference atomicReference2 = new AtomicReference();
        this.s(() -> {
            C02489_WZ c02489_WZ = (C02489_WZ)((Object)((Object)supplier.get()));
            if (c02489_WZ != atomicReference.get()) {
                atomicReference.set(c02489_WZ);
                atomicReference2.set(((C02489_WZ)((Object)((Object)supplier.get()))).getModColor().brl().dL(1.0f));
            }
            return (C02797_aCO)atomicReference2.get();
        });
        return this;
    }

    public C01837_KJ cX(boolean bl) {
        this.apR.l(bl);
        return this;
    }

    public C01837_KJ l(double d2) {
        this.apv.l(d2);
        return this;
    }

    public C01837_KJ u(Supplier<Double> supplier) {
        this.apv.a(supplier);
        return this;
    }

    @Override
    public void r(float f2, float f3, float f4, float f5) {
        if (this.apQ.get().isEmpty()) {
            return;
        }
        double d2 = this.apv.get();
        C06920_aF.glPushMatrix();
        if (this.Lk()) {
            Matrix4f matrix4f = C06920_aF.getMatrix(5888);
            double d3 = Math.sqrt(matrix4f.m00() * matrix4f.m00() + matrix4f.m01() * matrix4f.m01() + matrix4f.m02() * matrix4f.m02());
            this.apU = d3 *= (double)C07027_cb.bCT();
            int n = (int)Math.ceil(d2 * d3 * (double)C05125_db.minecraft.UP().abV());
            double d4 = d2 * d3 * (double)C05125_db.minecraft.UP().abV() / (double)n;
            C06920_aF.glScaled(1.0 / d3 * d4, 1.0 / d3 * d4, 1.0);
            C05125_db.customFontManager.a(null, C01953_MT.OPEN_SANS_SEMIBOLD, (float)((double)f2 * d3 / d4), (float)((double)f3 * d3 / d4), (float)n, C06942_ab.mp(this.apQ.get()), C01948_MO.ASCENT, C01948_MO.ASCENT, this.apR.get(), this.apm.get());
        } else {
            C06920_aF.glScaled(d2, d2, 1.0);
            if (C05125_db.jn.Mm() && C02573_YD.aRM) {
                C05125_db.jn.a(C07004_bk.N08588_b.GUI_INGAME, this.apT, C06942_ab.mp(this.apQ.get()), (int)Math.round((double)f2 / d2), (int)Math.round((double)f3 / d2), this.apm.get(), (boolean)this.apR.get());
            } else {
                C05125_db.minecraft.UP().a(this.apQ.get(), (int)Math.round((double)f2 / d2), (int)Math.round((double)f3 / d2), this.apm.get(), (boolean)this.apR.get(), false);
            }
        }
        C06920_aF.glPopMatrix();
    }

    @Override
    public void clearCache() {
        this.apI = null;
        this.apQ.clearCache();
        this.apm.clearCache();
        this.apR.clearCache();
        this.apv.clearCache();
        this.apS.clearCache();
    }

    @Override
    public float getWidth() {
        if (this.apQ.get().isEmpty()) {
            return 0.0f;
        }
        double d2 = this.apv.get();
        if (this.apI == null) {
            if (this.Lk()) {
                int n = (int)Math.ceil(d2 * this.apU * (double)C05125_db.minecraft.UP().abV());
                double d3 = d2 * this.apU * (double)C05125_db.minecraft.UP().abV() / (double)n;
                this.apI = Float.valueOf((float)((double)C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, (float)n, this.apQ.get()) * d3 / this.apU));
            } else {
                this.apI = Float.valueOf((float)((double)C05125_db.minecraft.UP().cq(this.apQ.get()) * d2));
            }
        }
        return this.apI.floatValue();
    }

    @Override
    public float getHeight() {
        if (this.Lk()) {
            return (float)(11.0 * this.apv.get());
        }
        return (float)((double)C05125_db.minecraft.UP().abV() * this.apv.get());
    }

    private boolean Lk() {
        return this.apS.get() == null ? apP : this.apS.get();
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableObject
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;
import net.badlion.a.C01828_KA;
import net.badlion.a.C01877_Kx;
import net.badlion.a.C01878_Ky;
import net.badlion.a.C04230_alh;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06943_ac;
import net.badlion.clientcommon.util.C07027_cb;
import org.apache.commons.lang3.mutable.MutableObject;

public class C01832_KE
extends C01877_Kx<C01832_KE> {
    private static final MutableObject<String> apn = new MutableObject();
    public static int apo = -1;
    private static int app;
    private final C01828_KA<String> apq = new C01828_KA<Object>(null, true, true);
    private final List<C06943_ac<Integer>> apr = new ArrayList<C06943_ac<Integer>>();
    private final List<Runnable> aps = new ArrayList<Runnable>();
    private final List<Runnable> apt = new ArrayList<Runnable>();
    private transient boolean apu;

    public C01832_KE() {
    }

    public C01832_KE(C01878_Ky c01878_Ky) {
        super(c01878_Ky);
    }

    public C01832_KE cI(String string) {
        this.apq.l(string);
        return this;
    }

    public C01832_KE h(Supplier<String> supplier) {
        this.apq.a(supplier);
        return this;
    }

    public C01832_KE b(C06943_ac<Integer> c06943_ac) {
        this.apr.add(c06943_ac);
        return this;
    }

    public C01832_KE h(Runnable runnable) {
        this.apr.add(n -> {
            if (n == 0) {
                runnable.run();
            }
        });
        return this;
    }

    public C01832_KE i(Runnable runnable) {
        this.apr.add(n -> {
            if (n == 1) {
                runnable.run();
            }
        });
        return this;
    }

    public C01832_KE j(Runnable runnable) {
        this.aps.add(runnable);
        return this;
    }

    public C01832_KE k(Runnable runnable) {
        this.apt.add(runnable);
        return this;
    }

    @Override
    public void r(float f2, float f3, float f4, float f5) {
        String string;
        boolean bl = this.apu;
        boolean bl2 = this.apu = f4 >= f2 && f5 >= f3 && f4 <= f2 + this.getWidth() && f5 <= f3 + this.getHeight();
        if (this.apu && !bl) {
            this.aps.forEach(Runnable::run);
        } else if (!this.apu && bl) {
            this.apt.forEach(Runnable::run);
        }
        if (this.apu && (string = this.apq.get()) != null && !string.isEmpty()) {
            apn.setValue((Object)string);
        }
        super.r(f2, f3, f4, f5);
        if (apo != -1 && this.apu && !this.apr.isEmpty()) {
            this.apr.forEach(c06943_ac -> c06943_ac.accept(apo));
            apo = -1;
        }
    }

    public boolean Ld() {
        return this.apu;
    }

    public static void Le() {
        if (C05125_db.minecraft.UT() == null || !C05125_db.minecraft.UT().afV() && !C05125_db.minecraft.UT().afS()) {
            app = -1;
            return;
        }
        int n = -1;
        if (C05125_db.minecraft.cG(2)) {
            n = 2;
        } else if (C05125_db.minecraft.cG(1)) {
            n = 1;
        } else if (C05125_db.minecraft.cG(0)) {
            n = 0;
        }
        if (n != -1 && app == -1) {
            apo = n;
        }
        app = n;
    }

    public static void Lf() {
        if (apn.getValue() == null) {
            return;
        }
        C05125_db.iW.adY();
        C05125_db.iW.dM(false);
        String[] stringArray = ((String)apn.getValue()).split("\n");
        apn.setValue(null);
        float f2 = (float)C05125_db.minecraft.kY() / (float)C07027_cb.bCU();
        float f3 = (float)C05125_db.minecraft.UL() - (float)C05125_db.minecraft.kZ() / (float)C07027_cb.bCU();
        int n = 0;
        for (String string : stringArray) {
            int n2 = C05125_db.minecraft.UP().cq(string);
            if (n2 <= n) continue;
            n = n2;
        }
        int n3 = 8;
        if (stringArray.length > 1) {
            n3 = stringArray.length * 10;
        }
        if ((f3 = Math.max(12.0f, f3)) + (float)n3 - 12.0f > (float)C05125_db.minecraft.UL()) {
            f3 = Math.max(0, C05125_db.minecraft.UL() - n3 + 12);
        }
        if (f2 + (float)n + 12.0f > (float)C05125_db.minecraft.UK()) {
            C04230_alh.a(f2 - (float)n - 24.0f, f3, Arrays.asList(stringArray));
        } else {
            C04230_alh.a(f2, f3, Arrays.asList(stringArray));
        }
        C05125_db.iW.adZ();
        C05125_db.iW.dM(true);
    }

    @Override
    public void clearCache() {
        this.apq.clearCache();
        super.clearCache();
    }
}


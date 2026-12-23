/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import net.badlion.a.C02414_VD;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02540_XX;
import net.badlion.a.C02553_Xk;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C03214_aKH;
import net.badlion.a.C03215_aKI;
import net.badlion.a.C03216_aKJ;
import net.badlion.a.C03217_aKK;
import net.badlion.a.C03218_aKL;
import net.badlion.a.C03219_aKM;
import net.badlion.a.C03220_aKN;
import net.badlion.a.C03341_aMc;
import net.badlion.a.C03343_aMe;
import net.badlion.a.C03344_aMf;
import net.badlion.a.C03355_aMq;
import net.badlion.a.C05125_db;
import net.badlion.a.RenderDirection;

public class C03213_aKG
extends C03343_aMe {
    private static final C03213_aKG cLf = new C03213_aKG();
    private static volatile int cLg = 3;
    private static C03213_aKG cLh = null;
    public final C03344_aMf<Boolean> cLi = new C03344_aMf<Boolean>().Y(true);
    public final C03344_aMf<Boolean> cLj = new C03344_aMf<Boolean>().Y(true);
    public final C03344_aMf<Boolean> cLk = new C03344_aMf<Boolean>().Y(true);
    public final C03344_aMf<Boolean> cLl = new C03344_aMf<Boolean>().Y(true);
    public final C03344_aMf<Boolean> cLm = new C03344_aMf<Boolean>().Y(true);
    public final C03344_aMf<Boolean> cLn = new C03344_aMf<Boolean>().Y(true);
    public final C03344_aMf<Boolean> cLo = new C03344_aMf<Boolean>().Y(true);
    public final C03344_aMf<Boolean> cLp = new C03344_aMf<Boolean>().Y(true);
    public final C03344_aMf<Boolean> cLq = new C03344_aMf<Boolean>().Y(true);
    public final C03344_aMf<C02474_WK> cLr = new C03344_aMf<C02474_WK>().Y(C03341_aMc.ak("minecraft", "block/grass_block_top"));
    public final C03344_aMf<C02474_WK> cLs = new C03344_aMf<C02474_WK>().Y(C03341_aMc.ak("minecraft", "block/dirt_path_top"));
    public final C03344_aMf<C02474_WK> cLt = new C03344_aMf<C02474_WK>().Y(C03341_aMc.ak("minecraft", "block/mycelium_top"));
    public final C03344_aMf<C02474_WK> cLu = new C03344_aMf<C02474_WK>().Y(C03341_aMc.ak("minecraft", "block/podzol_top"));
    public final C03344_aMf<C02474_WK> cLv = new C03344_aMf<C02474_WK>().Y(C03341_aMc.ak("minecraft", "block/crimson_nylium"));
    public final C03344_aMf<C02474_WK> cLw = new C03344_aMf<C02474_WK>().Y(C03341_aMc.ak("minecraft", "block/warped_nylium"));
    public final C03344_aMf<C02474_WK> cLx = new C03344_aMf<C02474_WK>().Y(C03341_aMc.ak("minecraft", "block/snow"));
    private final Map<N04237_a, C02414_VD> cLy = new ConcurrentHashMap<N04237_a, C02414_VD>();
    private final AtomicBoolean cLz = new AtomicBoolean(false);

    @Override
    protected void bED() {
        this.a("grass", this.cLi, C03355_aMq.cQo);
        this.a("dirt_path", this.cLj, C03355_aMq.cQo);
        this.a("mycelium", this.cLk, C03355_aMq.cQo);
        this.a("podzol", this.cLl, C03355_aMq.cQo);
        this.a("crimson_nylium", this.cLm, C03355_aMq.cQo);
        this.a("warped_nylium", this.cLn, C03355_aMq.cQo);
        this.a("grass.snow", this.cLo, C03355_aMq.cQo);
        this.a("mycelium.snow", this.cLp, C03355_aMq.cQo);
        this.a("podzol.snow", this.cLq, C03355_aMq.cQo);
        this.a("texture.grass", this.cLr, C03355_aMq.cQt);
        this.a("texture.dirt_path", this.cLs, C03355_aMq.cQt);
        this.a("texture.mycelium", this.cLt, C03355_aMq.cQt);
        this.a("texture.podzol", this.cLu, C03355_aMq.cQt);
        this.a("texture.crimson_nylium", this.cLv, C03355_aMq.cQt);
        this.a("texture.warped_nylium", this.cLw, C03355_aMq.cQt);
        this.a("texture.snow", this.cLx, C03355_aMq.cQt);
    }

    public static void update(int n) {
        cLg = n;
    }

    public static void clearCache() {
        C05125_db.minecraft.q(() -> {
            if (cLh != null) {
                C03213_aKG.cLh.cLy.clear();
            }
            cLh = C03213_aKG.bEE();
        });
    }

    private static C03213_aKG bEE() {
        C03213_aKG c03213_aKG = C03341_aMc.b("bettergrass.properties", C03213_aKG.class);
        if (c03213_aKG == null) {
            return cLf;
        }
        return c03213_aKG;
    }

    public C02414_VD a(N04237_a n04237_a, C02554_Xl c02554_Xl, RenderDirection renderDirection, C02553_Xk c02553_Xk) {
        if (n04237_a == null) {
            return null;
        }
        if (renderDirection == RenderDirection.DOWN || renderDirection == RenderDirection.UP) {
            return null;
        }
        if (this.cLz.get()) {
            return null;
        }
        if (this.cLy.isEmpty()) {
            this.a(c02553_Xk);
            return null;
        }
        C03214_aKH c03214_aKH = n04237_a.strategyInstance;
        if (c03214_aKH == null) {
            return null;
        }
        boolean bl = this.a(c02554_Xl, RenderDirection.UP, c02553_Xk).alu();
        return c03214_aKH.a(c02554_Xl, c02553_Xk, renderDirection, bl, this);
    }

    private void a(C02553_Xk c02553_Xk) {
        if (!this.cLy.isEmpty()) {
            return;
        }
        if (!this.cLz.compareAndSet(false, true)) {
            return;
        }
        try {
            this.cLy.put(N04237_a.GRASS_BLOCK, c02553_Xk.a(this.cLr.get(), 0));
            this.cLy.put(N04237_a.DIRT_PATH_BLOCK, c02553_Xk.a(this.cLs.get(), -1));
            this.cLy.put(N04237_a.MYCELIUM_BLOCK, c02553_Xk.a(this.cLt.get(), -1));
            this.cLy.put(N04237_a.PODZOL_BLOCK, c02553_Xk.a(this.cLu.get(), 0));
            this.cLy.put(N04237_a.CRIMSON_NYLIUM_BLOCK, c02553_Xk.a(this.cLv.get(), -1));
            this.cLy.put(N04237_a.WARPED_NYLIUM_BLOCK, c02553_Xk.a(this.cLw.get(), -1));
            this.cLy.put(N04237_a.SNOW_BLOCK, c02553_Xk.a(this.cLx.get(), -1));
        }
        catch (Exception exception) {
            this.cLy.clear();
        }
        finally {
            this.cLz.set(false);
        }
    }

    C02540_XX a(C02554_Xl c02554_Xl, RenderDirection renderDirection, C02553_Xk c02553_Xk) {
        return c02553_Xk.d(renderDirection == null ? c02554_Xl : c02554_Xl.a(renderDirection, 1)).alX();
    }

    C02414_VD a(N04237_a n04237_a) {
        return this.cLy.get((Object)n04237_a);
    }

    public boolean bEF() {
        return cLg == 2;
    }

    public static C03213_aKG bEG() {
        C03213_aKG c03213_aKG = cLh;
        if (c03213_aKG == null) {
            return C03213_aKG.bEE();
        }
        return c03213_aKG;
    }

    public static boolean bEH() {
        int n = cLg;
        return n == 1 || n == 2;
    }

    public static int bEI() {
        return cLg;
    }

    public static enum N04237_a {
        GRASS_BLOCK(new C03217_aKK()),
        DIRT_PATH_BLOCK(new C03216_aKJ()),
        MYCELIUM_BLOCK(new C03218_aKL()),
        PODZOL_BLOCK(new C03219_aKM()),
        CRIMSON_NYLIUM_BLOCK(new C03215_aKI()),
        WARPED_NYLIUM_BLOCK(new C03220_aKN()),
        SNOW_BLOCK(null);

        private final C03214_aKH strategyInstance;

        private N04237_a(C03214_aKH c03214_aKH) {
            this.strategyInstance = c03214_aKH;
        }
    }
}


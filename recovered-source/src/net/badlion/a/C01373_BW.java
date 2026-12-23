/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01857_Kd;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02942_aFA;
import net.badlion.a.C02991_aFx;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C05125_db;
import net.badlion.a.C06310_zu;

public class C01373_BW
extends C06310_zu<C01373_BW> {
    private final C02942_aFA aab;
    private List<C02804_aCV> aac = new ArrayList<C02804_aCV>();
    private C02474_WK aad;
    private final float aae;
    private boolean aaf;

    public C01373_BW() {
        this(0.0f);
    }

    public C01373_BW(float f2, boolean bl) {
        this(f2, bl, false);
    }

    public C01373_BW(float f2, boolean bl, boolean bl2) {
        this(f2);
        this.aab.hq(bl);
        this.aaf = bl2;
    }

    public C01373_BW(float f2) {
        this.aab = new C02942_aFA(true);
        this.aae = f2;
        this.a(C01856_Kc.RENDER, C01856_Kc.MOUSE_MOVE, C01856_Kc.MOUSE_ACTION, C01856_Kc.TICK);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        super.a(c01739_IR);
        this.aab.setWidth((int)Math.floor(this.width));
        this.aab.setHeight((int)Math.floor(this.height));
        C02474_WK c02474_WK = C05125_db.getInstance().fa().G(C05125_db.minecraft.lT().getPlayerUUID());
        if (this.aad != null) {
            c02474_WK = this.aad;
        }
        boolean bl = false;
        for (C02804_aCV c02804_aCV : this.aac) {
            C03374_aNI c03374_aNI = c02804_aCV.brw();
            if (c03374_aNI != C03374_aNI.SWORD && c03374_aNI != C03374_aNI.BOW) continue;
            bl = true;
            break;
        }
        this.aab.a((int)Math.floor(this.x), (int)Math.floor(this.y), this.aae, C02991_aFx.N03944_a.SKIN, c02474_WK, this.aac, bl, this.aaf);
    }

    @Override
    public void tick() {
        super.tick();
        this.aab.tick();
    }

    @Override
    public boolean a(int n, int n2, int n3, C01857_Kd.N02652_a n02652_a) {
        if (n02652_a == C01857_Kd.N02652_a.PRESS && this.aab.bR(n, n2)) {
            return true;
        }
        return super.a(n, n2, n3, n02652_a);
    }

    @Override
    public void G(int n, int n2) {
        this.aab.bS(n, n2);
        super.G(n, n2);
    }

    public void o(List<C02804_aCV> list) {
        this.aac = list;
    }

    public void h(C02474_WK c02474_WK) {
        this.aad = c02474_WK;
    }

    public C01373_BW bO(boolean bl) {
        this.aab.hp(bl);
        return this;
    }

    public C01373_BW bP(boolean bl) {
        this.aab.cT(bl);
        return this;
    }

    public C01373_BW ay(float f2) {
        this.aab.ai(f2);
        return this;
    }

    public C01373_BW bQ(boolean bl) {
        this.aab.hr(bl);
        return this;
    }

    public C01373_BW ce(String string) {
        this.aab.lG(string);
        return this;
    }

    public boolean isPaused() {
        return this.aab.isPaused();
    }

    public C02942_aFA CK() {
        return this.aab;
    }
}


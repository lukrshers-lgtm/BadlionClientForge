/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import java.util.concurrent.ThreadLocalRandom;
import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C01994_NH;
import net.badlion.a.C02366_UI;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02446_Vj;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C05125_db;
import org.joml.Vector3fc;

public abstract class C02000_NN
extends C01994_NH {
    protected final C02366_UI aCO;
    protected final C02804_aCV aCM;

    public C02000_NN(C02366_UI c02366_UI, C02804_aCV c02804_aCV) {
        super(false);
        this.aCO = c02366_UI;
        this.aCM = c02804_aCV;
    }

    @Override
    public boolean QK() {
        BetterFramesConfig betterFramesConfig = C05125_db.getInstance().getActiveModProfile().getBetterframesConfig();
        boolean bl = !betterFramesConfig.getShowOwnParticlesFP().booleanValue();
        boolean bl2 = C05125_db.minecraft.getGameSettings().ahg() == 0;
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        return bl && bl2 && c02374_UQ != null && c02374_UQ.equals(this.aCO);
    }

    @Override
    public void a(Vector3fc vector3fc) {
        switch (this.aCM.brw()) {
            case BOOTS: {
                this.e(vector3fc);
                return;
            }
            case SHIELD: {
                this.c(vector3fc);
                return;
            }
            case HAT: {
                this.d(vector3fc);
                return;
            }
            case BANDANA: {
                this.f(vector3fc);
                return;
            }
            case WINGS: {
                this.g(vector3fc);
                return;
            }
        }
    }

    protected void c(Vector3fc vector3fc) {
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        this.k(vector3fc.x(), vector3fc.y() + 0.1f, vector3fc.z());
        this.l((threadLocalRandom.nextFloat() - 0.5f) * 0.03f, (threadLocalRandom.nextFloat() - 0.5f) * 0.03f, (threadLocalRandom.nextFloat() - 0.5f) * 0.03f);
        this.size = threadLocalRandom.nextFloat() * 0.15f + 0.1f;
    }

    protected void d(Vector3fc vector3fc) {
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        float f2 = (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.3f;
        float f3 = (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.1f;
        float f4 = (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.3f;
        this.k(vector3fc.x() + f2, vector3fc.y() + f3, vector3fc.z() + f4);
        this.l((threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.01f, (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.01f, (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.01f);
        this.size = threadLocalRandom.nextFloat() * 0.15f + 0.1f;
    }

    protected void e(Vector3fc vector3fc) {
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        float f2 = (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.15f;
        float f3 = (threadLocalRandom.nextFloat() * 2.0f - 0.5f) * 0.15f;
        float f4 = (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.15f;
        this.k(vector3fc.x() + f2, vector3fc.y() + f3, vector3fc.z() + f4);
        this.l((threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.01f, 0.0f, (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.01f);
        this.size = threadLocalRandom.nextFloat() * 0.15f + 0.1f;
    }

    protected void f(Vector3fc vector3fc) {
        float f2;
        float f3;
        C02446_Vj c02446_Vj;
        float f4 = 0.6f;
        float f5 = 0.6f;
        C03379_aNN c03379_aNN = C05125_db.getInstance().eY().a(this.aCM.brL());
        if (c03379_aNN != null && !c03379_aNN.bHH()) {
            f4 = 0.5f;
            f5 = 0.5f;
        }
        C02446_Vj c02446_Vj2 = c02446_Vj = this.aCO instanceof C02374_UQ ? ((C02374_UQ)this.aCO).YN() : null;
        if (c02446_Vj != null && !c02446_Vj.cS(3).isEmpty()) {
            f4 = 0.625f;
            f5 = 0.625f;
        }
        float f6 = -f4 / 2.0f;
        float f7 = -f5 / 2.0f;
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        float f8 = (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.01f;
        if (threadLocalRandom.nextFloat() < f4 / (f4 + f5)) {
            f3 = threadLocalRandom.nextFloat() * f4 + f6;
            f2 = (double)threadLocalRandom.nextFloat() < 0.5 ? f7 : f5 + f7;
        } else {
            f2 = threadLocalRandom.nextFloat() * f5 + f7;
            f3 = (double)threadLocalRandom.nextFloat() < 0.5 ? f6 : f4 + f6;
        }
        this.k(vector3fc.x() + f3, vector3fc.y() + (f8 += f2 * 0.25f - 0.075f), vector3fc.z() + f2);
        this.l((threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.0025f, (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.0025f, (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.0025f);
        this.size = threadLocalRandom.nextFloat() * 0.15f + 0.075f;
    }

    protected void g(Vector3fc vector3fc) {
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        float f2 = (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.2f;
        float f3 = (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.5f;
        float f4 = (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.2f;
        this.k(vector3fc.x() + f2, vector3fc.y() + f3, vector3fc.z() + f4);
        this.l((threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.01f, (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.01f, (threadLocalRandom.nextFloat() * 2.0f - 1.0f) * 0.01f);
        this.size = threadLocalRandom.nextFloat() * 0.15f + 0.1f;
    }

    public C02366_UI Rc() {
        return this.aCO;
    }
}


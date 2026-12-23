/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 *  org.joml.Vector3dc
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.badlion.a.C01994_NH;
import net.badlion.a.C01996_NJ;
import net.badlion.a.C02105_PM;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02991_aFx;
import net.badlion.a.C03453_aOi;
import net.badlion.a.C03454_aOj;
import net.badlion.a.C03455_aOk;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06910_W;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3dc;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class C01998_NL
extends C01994_NH {
    private final C02105_PM aCH;
    private final C03453_aOi aCI;
    private int aCJ;
    private int aCK;
    private Vector3f aCL;
    private C02804_aCV aCM;

    public C01998_NL(C03453_aOi c03453_aOi) {
        super(c03453_aOi.bIW());
        this.aCI = c03453_aOi;
        this.aCl = this.aCI.bIY();
        this.aCH = this.Ra();
        this.aCj.set(this.aCI.bIX() ? 0.0f : ThreadLocalRandom.current().nextFloat() * 0.02f - 0.01f, this.aCI.bIX() ? -0.1f : -0.01f, this.aCI.bIX() ? 0.0f : ThreadLocalRandom.current().nextFloat() * 0.02f - 0.01f);
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        List<C03454_aOj> list = this.aCI.bJb();
        if (list.size() > 0) {
            int n = threadLocalRandom.nextInt(0, list.size());
            C03454_aOj c03454_aOj = list.get(n);
            this.aCo.set((float)c03454_aOj.getRed() / 255.0f, (float)c03454_aOj.getGreen() / 255.0f, (float)c03454_aOj.getBlue() / 255.0f, 1.0f);
        }
        if (this.aCI.bIT() == C03455_aOk.LEAF) {
            this.aCK = threadLocalRandom.nextInt(0, 40);
            Vector3dc vector3dc = C02524_XH.M(0.0f, this.QV() + 90.0f);
            this.aCL = new Vector3f((float)vector3dc.x(), (float)vector3dc.y(), (float)vector3dc.z());
        }
    }

    @Override
    public void bL(float f2) {
        float f3 = this.co(this.aCk);
        float f4 = this.co(this.aCk + 1);
        this.size = C02524_XH.e(f2, f3, f4) * 0.2f;
        if (this.aCI.bJa() && this.aCM != null) {
            C06908_U c06908_U;
            C02797_aCO c02797_aCO = this.aCM.getModColor();
            C06908_U c06908_U2 = c06908_U = c02797_aCO.Ay();
            if (c02797_aCO.brk()) {
                c06908_U2 = new C06908_U(C06910_W.getChromaColor(c02797_aCO.bre(), this.position.x, this.position.y, this.position.z));
                c06908_U2.setAlpha(c06908_U.getAlpha());
            }
            this.aCo.set((float)c06908_U2.getRed() / 255.0f, (float)c06908_U2.getGreen() / 255.0f, (float)c06908_U2.getBlue() / 255.0f, (float)c06908_U2.getAlpha() / 255.0f);
        }
        super.bL(f2);
        C01994_NH.a(this.aCH, this.QR());
    }

    @Override
    public void a(Vector3fc vector3fc) {
        float f2 = vector3fc.y();
        if (C02991_aFx.cyo != null) {
            f2 -= 0.1f;
        }
        this.k(vector3fc.x(), f2, vector3fc.z());
    }

    @Override
    public void tick() {
        switch (this.aCI.bIT()) {
            case LEAF: {
                if (this.aCJ++ > 40) {
                    this.aCJ = 0;
                }
                float f2 = (float)(Math.sin((double)(this.aCJ + this.aCK) / 20.0 * Math.PI) * 0.01);
                this.aCL.mul(f2, this.aCj);
                this.aCj.y = -0.005f;
                break;
            }
            case NORMAL: {
                if (this.aCI.bIX()) {
                    this.aCj.mul(0.8f, 0.7f, 0.8f);
                    break;
                }
                this.aCj.mul(0.9f, 0.95f, 0.9f);
            }
        }
        super.tick();
    }

    private float co(int n) {
        float f2;
        if ((float)(n = Math.min(n, this.aCl)) <= (f2 = 7.5f)) {
            return Math.min(0.8f, (float)n / f2);
        }
        return Math.min(0.8f, (float)this.aCl - (float)n / f2);
    }

    @Nullable
    private C02105_PM Ra() {
        List<String> list = this.aCI.bIV();
        String string = list.get(0);
        if (list.size() > 1) {
            string = list.get(ThreadLocalRandom.current().nextInt(0, list.size()));
        }
        return C01996_NJ.dk(string);
    }

    public C03453_aOi Rb() {
        return this.aCI;
    }

    public C01998_NL K(C02804_aCV c02804_aCV) {
        this.aCM = c02804_aCV;
        return this;
    }
}


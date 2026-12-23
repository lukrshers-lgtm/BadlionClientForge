/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.badlion.a.C01994_NH;
import net.badlion.a.C02524_XH;
import net.badlion.a.C03453_aOi;
import net.badlion.a.C03456_aOl;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class C02003_NQ
extends C01994_NH {
    private final C03453_aOi aCI;
    private final boolean aCR;
    private final C03456_aOl aCS;

    public C02003_NQ(C03453_aOi c03453_aOi) {
        super(false);
        this.aCI = c03453_aOi;
        this.aCl = this.aCI.bIY();
        this.aCj.set(0.0f, this.aCI.bIX() ? -0.01f : 0.01f, 0.0f);
        this.aCS = this.Re();
        this.aCR = this.aCS.shouldCycle();
        if (this.aCS.isColored()) {
            this.aCo.set(this.Rg(), 1.0f);
        }
    }

    @Override
    public void a(Vector3fc vector3fc) {
        this.b(vector3fc);
    }

    @Override
    public void tick() {
        if (this.aCR) {
            this.Rd();
        }
        super.tick();
    }

    public void Rd() {
        int n = this.aCS == C03456_aOl.ENCHANT_GLYPHS ? 13 : 6;
        int n2 = this.aCS == C03456_aOl.ENCHANT_GLYPHS ? 3 : 0;
        int n3 = ThreadLocalRandom.current().nextInt(n2, n);
        this.aC(n3, this.aCS.getTextureIndexY());
    }

    private C03456_aOl Re() {
        List<C03456_aOl> list = this.aCI.bJc();
        C03456_aOl c03456_aOl = list.get(0);
        if (list.size() > 1) {
            c03456_aOl = list.get(ThreadLocalRandom.current().nextInt(0, list.size()));
        }
        this.aC(c03456_aOl.getTextureIndexX(), c03456_aOl.getTextureIndexY());
        return c03456_aOl;
    }

    private void aC(int n, int n2) {
        float f2 = (float)n / 16.0f;
        float f3 = f2 + 0.0625f;
        float f4 = (float)n2 / 16.0f;
        float f5 = f4 + 0.0625f;
        this.aCn.set(f2, f4, f3, f5);
    }

    public boolean Rf() {
        return this.aCR;
    }

    public Vector3fc Rg() {
        float f2;
        float f3;
        float f4;
        switch (this.aCS) {
            case SMOKE: {
                f3 = f4 = (float)(Math.random() * (double)0.3f);
                f2 = f4;
                break;
            }
            case CLOUD: {
                f3 = f4 = 1.0f - (float)(Math.random() * (double)0.3f);
                f2 = f4;
                break;
            }
            case CRIT: {
                f3 = f4 = (float)(Math.random() * (double)0.3f + (double)0.6f);
                f2 = f4;
                break;
            }
            case CRIT_ENCHANT: {
                f3 = f4 = (float)(Math.random() * (double)0.3f + (double)0.6f);
                f2 = f4;
                f2 *= 0.3f;
                f3 *= 0.8f;
                break;
            }
            case NOTE: {
                f2 = (float)C02524_XH.sin(0.0) * 0.65f + 0.35f;
                f3 = (float)C02524_XH.sin(2.094395160675049) * 0.65f + 0.35f;
                f4 = (float)C02524_XH.sin(4.188790321350098) * 0.65f + 0.35f;
                break;
            }
            case SPELL_MOB: {
                f4 = 1.0f;
                f3 = 1.0f;
                f2 = 1.0f;
                break;
            }
            case ENCHANT_GLYPHS: {
                float f5;
                f3 = f4 = (f5 = ThreadLocalRandom.current().nextFloat() * 0.6f + 0.4f);
                f2 = f4;
                f3 *= 0.9f;
                f2 *= 0.9f;
                break;
            }
            default: {
                f4 = 1.0f;
                f3 = 1.0f;
                f2 = 1.0f;
            }
        }
        return new Vector3f(f2, f3, f4);
    }
}


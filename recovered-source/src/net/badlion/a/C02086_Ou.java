/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import java.util.concurrent.ThreadLocalRandom;
import net.badlion.a.C01994_NH;
import net.badlion.a.C01996_NJ;
import net.badlion.a.C02083_Or;
import net.badlion.a.C02105_PM;
import net.badlion.a.C03374_aNI;
import org.joml.Vector3fc;

public class C02086_Ou
extends C02083_Or {
    private static final C02105_PM aDr = C01996_NJ.dk("snowflake");

    public C02086_Ou(C03374_aNI c03374_aNI) {
        super(c03374_aNI);
        float f2 = 0.7f + ThreadLocalRandom.current().nextFloat() * 0.3f;
        this.aCo.set(f2, 1.0f, 1.0f, 1.0f);
        this.aCl = 30;
    }

    @Override
    public void bL(float f2) {
        super.bL(f2);
        C01994_NH.a(aDr, this.aCn);
    }

    @Override
    public void a(Vector3fc vector3fc) {
        super.a(vector3fc);
        this.size *= 0.8f;
    }

    @Override
    public void tick() {
        super.tick();
        this.aCj.mul(0.995f);
        this.aCj.add(0.0f, -0.001f, 0.0f);
        this.aCj.y = Math.max(this.aCj.y, -0.01f);
        if (this.aCk > 20) {
            this.aCo.w *= 0.9f;
        }
    }
}


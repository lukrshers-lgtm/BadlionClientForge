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
import net.badlion.a.C02080_Oo;
import net.badlion.a.C02105_PM;
import net.badlion.a.C02797_aCO;
import org.joml.Vector3fc;

public class C02078_Om
extends C02080_Oo {
    private static final C02105_PM aDb = C01996_NJ.dk("lightning_boots_bolt");

    public C02078_Om(C02797_aCO c02797_aCO) {
        super(c02797_aCO);
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        this.aCp = 0xF000F0;
        this.aCl = threadLocalRandom.nextInt(1, 6);
    }

    @Override
    public void bL(float f2) {
        super.bL(f2);
        C01994_NH.a(aDb, this.aCn);
    }

    @Override
    public void a(Vector3fc vector3fc) {
        super.a(vector3fc);
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        this.size = threadLocalRandom.nextFloat() * 0.5f;
    }
}


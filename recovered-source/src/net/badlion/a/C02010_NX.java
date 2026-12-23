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
import net.badlion.a.C02012_NZ;
import net.badlion.a.C02105_PM;
import net.badlion.a.C02366_UI;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02804_aCV;
import org.joml.Vector3fc;

public class C02010_NX
extends C02012_NZ {
    private static final C02105_PM aDb = C01996_NJ.dk("lightning_boots_bolt");

    public C02010_NX(C02366_UI c02366_UI, C02804_aCV c02804_aCV, C02797_aCO c02797_aCO) {
        super(c02366_UI, c02804_aCV, c02797_aCO);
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


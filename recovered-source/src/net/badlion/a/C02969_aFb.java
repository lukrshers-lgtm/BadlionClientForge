/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.a;

import java.util.concurrent.ThreadLocalRandom;
import net.badlion.a.C01994_NH;
import net.badlion.a.C02000_NN;
import net.badlion.a.C02074_Oi;
import net.badlion.a.C02075_Oj;
import net.badlion.a.C02366_UI;
import net.badlion.a.C02899_aEK;
import net.badlion.a.C02978_aFk;
import org.joml.Vector4f;

final class C02969_aFb
extends C02899_aEK.N03840_a<C02000_NN> {
    C02969_aFb(Class clazz) {
        super(clazz);
    }

    public C02000_NN d(C02978_aFk c02978_aFk) {
        C02366_UI c02366_UI = c02978_aFk.cyc.Rc();
        float f = ThreadLocalRandom.current().nextFloat();
        return (double)f < 0.9 ? new C02074_Oi(c02366_UI, c02978_aFk.Cf) : new C02075_Oj(c02366_UI, c02978_aFk.Cf, new Vector4f(1.0f, 1.0f, 1.0f, 1.0f));
    }

    @Override
    public /* synthetic */ C01994_NH b(C02978_aFk c02978_aFk) {
        return this.d(c02978_aFk);
    }
}


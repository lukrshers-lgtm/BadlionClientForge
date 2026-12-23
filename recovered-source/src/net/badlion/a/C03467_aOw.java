/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C02568_Xz;
import net.badlion.a.C03526_aQB;
import net.minecraft.potion.PotionEffect;

final class C03467_aOw
implements Function<PotionEffect, C02568_Xz> {
    C03467_aOw() {
    }

    public C02568_Xz e(PotionEffect potionEffect) {
        return new C03526_aQB(potionEffect);
    }

    public /* synthetic */ Object apply(Object object) {
        return this.e((PotionEffect)object);
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  javax.annotation.Nullable
 */
package net.badlion.a;

import com.google.common.base.Function;
import javax.annotation.Nullable;
import net.badlion.a.C02568_Xz;
import net.badlion.a.C03526_aQB;
import net.minecraft.potion.PotionEffect;

final class C03429_aOK
implements Function<PotionEffect, C02568_Xz> {
    C03429_aOK() {
    }

    @Nullable
    public C02568_Xz e(@Nullable PotionEffect potionEffect) {
        return new C03526_aQB(potionEffect);
    }

    @Nullable
    public /* synthetic */ Object apply(@Nullable Object object) {
        return this.e((PotionEffect)object);
    }
}


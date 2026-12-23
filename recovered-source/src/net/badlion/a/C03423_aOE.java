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
import net.badlion.a.C02444_Vh;
import net.badlion.a.C03422_aOD;
import net.badlion.a.C03424_aOF;
import net.minecraft.item.ItemStack;

class C03423_aOE
implements Function<ItemStack, C02444_Vh> {
    final /* synthetic */ C03422_aOD cUp;

    C03423_aOE(C03422_aOD c03422_aOD) {
        this.cUp = c03422_aOD;
    }

    public C02444_Vh n(@Nullable ItemStack itemStack) {
        return itemStack == null ? C03424_aOF.cUq : itemStack.getBadlionItemStack();
    }

    public /* synthetic */ Object apply(@Nullable Object object) {
        return this.n((ItemStack)object);
    }
}


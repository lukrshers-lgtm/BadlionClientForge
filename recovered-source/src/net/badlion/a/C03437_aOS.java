/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  javax.annotation.Nullable
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import com.google.common.base.Function;
import javax.annotation.Nullable;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C03424_aOF;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;

final class C03437_aOS
implements Function<ItemStack, C02444_Vh> {
    C03437_aOS() {
    }

    @NotNull
    public C02444_Vh n(@Nullable ItemStack itemStack) {
        return itemStack == null ? C03424_aOF.cUq : itemStack.getBadlionItemStack();
    }

    @NotNull
    public /* synthetic */ Object apply(@Nullable Object object) {
        return this.n((ItemStack)object);
    }
}


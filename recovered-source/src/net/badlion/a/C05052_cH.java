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
import net.minecraft.block.properties.IProperty;

final class C05052_cH
implements Function<IProperty, Iterable<Comparable>> {
    C05052_cH() {
    }

    @Nullable
    public Iterable<Comparable> c(@Nullable IProperty iProperty) {
        return iProperty.getAllowedValues();
    }

    @Nullable
    public /* synthetic */ Object apply(@Nullable Object object) {
        return this.c((IProperty)object);
    }
}


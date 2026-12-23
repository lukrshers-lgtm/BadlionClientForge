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
import net.badlion.a.C02367_UJ;
import net.minecraft.entity.Entity;

final class C03533_aQI
implements Function<Entity, C02367_UJ> {
    C03533_aQI() {
    }

    @Nullable
    public C02367_UJ A(@Nullable Entity entity) {
        return entity.getBadlionEntity();
    }

    @Nullable
    public /* synthetic */ Object apply(@Nullable Object object) {
        return this.A((Entity)object);
    }
}


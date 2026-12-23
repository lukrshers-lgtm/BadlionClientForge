/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C03572_aQv;
import net.minecraft.util.IChatComponent;

final class C03573_aQw
implements Function<IChatComponent, C02555_Xm> {
    C03573_aQw() {
    }

    public C02555_Xm c(IChatComponent iChatComponent) {
        return new C03572_aQv(iChatComponent);
    }

    public /* synthetic */ Object apply(Object object) {
        return this.c((IChatComponent)object);
    }
}


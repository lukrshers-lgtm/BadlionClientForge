/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01492_Dj;
import net.badlion.clientcommon.util.C07040_co;

class C01493_Dk
implements C07040_co<Boolean> {
    final /* synthetic */ Object YG;
    final /* synthetic */ C01492_Dj acA;

    C01493_Dk(C01492_Dj c01492_Dj, Object object) {
        this.acA = c01492_Dj;
        this.YG = object;
    }

    public Boolean oX() {
        return this.YG == this.acA.getSelectedValue();
    }

    @Override
    public /* synthetic */ Object get() {
        return this.oX();
    }
}


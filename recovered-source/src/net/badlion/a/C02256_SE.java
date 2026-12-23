/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02117_PY;
import net.badlion.a.C02175_Qd;
import net.badlion.a.C02283_Sf;
import net.badlion.a.C02392_Ui;
import org.jetbrains.annotations.Nullable;

class C02256_SE
implements C02392_Ui<Integer> {
    final /* synthetic */ C02117_PY aJy;
    final /* synthetic */ C02392_Ui aJz;
    final /* synthetic */ C02283_Sf aJs;

    C02256_SE(C02283_Sf c02283_Sf, C02117_PY c02117_PY, C02392_Ui c02392_Ui) {
        this.aJs = c02283_Sf;
        this.aJy = c02117_PY;
        this.aJz = c02392_Ui;
    }

    public void j(@Nullable Integer n) {
        ((C02175_Qd)this.aJy).TN();
        Integer n2 = (Integer)((C02175_Qd)this.aJy).TL();
        this.aJz.onChange(n2);
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.j((Integer)object);
    }
}


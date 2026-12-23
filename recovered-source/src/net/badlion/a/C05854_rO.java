/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02581_YL;
import net.badlion.a.C05852_rM;
import net.badlion.clientcommon.util.C07040_co;

class C05854_rO
implements C07040_co<Boolean> {
    final /* synthetic */ C02581_YL Mn;
    final /* synthetic */ C05852_rM MC;

    C05854_rO(C05852_rM c05852_rM, C02581_YL c02581_YL) {
        this.MC = c05852_rM;
        this.Mn = c02581_YL;
    }

    public Boolean oX() {
        return C05852_rM.a(this.MC).contains(this.Mn.getInternalName());
    }

    @Override
    public /* synthetic */ Object get() {
        return this.oX();
    }
}


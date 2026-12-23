/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;

public abstract class C03647_aah
extends C02615_Yt {
    public C03647_aah() {
        super(C01883_LC.cW("AntiXray"), "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
    }

    @Override
    public void setForceDisabled(boolean bl) {
        super.setForceDisabled(bl);
        this.set(!bl);
    }

    protected abstract void set(boolean var1);
}


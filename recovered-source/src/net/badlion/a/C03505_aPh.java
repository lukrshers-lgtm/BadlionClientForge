/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02510_Wu;
import net.badlion.a.C03504_aPg;
import net.minecraft.client.gui.GuiYesNoCallback;

class C03505_aPh
implements GuiYesNoCallback {
    final /* synthetic */ C02510_Wu cUV;
    final /* synthetic */ C03504_aPg cUW;

    C03505_aPh(C03504_aPg c03504_aPg, C02510_Wu c02510_Wu) {
        this.cUW = c03504_aPg;
        this.cUV = c02510_Wu;
    }

    @Override
    public void confirmClicked(boolean bl, int n) {
        this.cUV.e(bl, n);
    }
}


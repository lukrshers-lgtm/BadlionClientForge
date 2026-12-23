/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02468_WE;
import net.badlion.a.C03554_aQd;
import net.badlion.clientcommon.util.C07049_cx;
import net.minecraft.client.settings.KeyBinding;

class C03555_aQe
implements C07049_cx<Boolean> {
    final /* synthetic */ C02468_WE cWW;
    final /* synthetic */ C03554_aQd cWX;

    C03555_aQe(C03554_aQd c03554_aQd, C02468_WE c02468_WE) {
        this.cWX = c03554_aQd;
        this.cWW = c02468_WE;
    }

    public void f(Boolean bl) {
        if (!bl.booleanValue()) {
            return;
        }
        this.cWW.aia();
        KeyBinding.resetKeyBindingArrayAndHash();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}


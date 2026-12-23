/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03554_aQd;
import net.badlion.clientcommon.util.C07049_cx;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;

class C03556_aQf
implements C07049_cx<Boolean> {
    final /* synthetic */ KeyBinding cWY;
    final /* synthetic */ C03554_aQd cWX;

    C03556_aQf(C03554_aQd c03554_aQd, KeyBinding keyBinding) {
        this.cWX = c03554_aQd;
        this.cWY = keyBinding;
    }

    public void f(Boolean bl) {
        if (!bl.booleanValue()) {
            return;
        }
        Minecraft.getMinecraft().gameSettings.setOptionKeyBinding(this.cWY, this.cWY.getKeyCodeDefault());
        KeyBinding.resetKeyBindingArrayAndHash();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}


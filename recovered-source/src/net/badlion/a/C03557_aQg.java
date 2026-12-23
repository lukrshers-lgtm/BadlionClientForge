/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03554_aQd;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07049_cx;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;

class C03557_aQg
implements C07049_cx<Boolean> {
    final /* synthetic */ C03554_aQd cWX;

    C03557_aQg(C03554_aQd c03554_aQd) {
        this.cWX = c03554_aQd;
    }

    public void f(Boolean bl) {
        if (!bl.booleanValue()) {
            return;
        }
        C05125_db.jI.md();
        for (KeyBinding keyBinding : Minecraft.getMinecraft().gameSettings.keyBindings) {
            keyBinding.setKeyCode(keyBinding.getKeyCodeDefault());
        }
        KeyBinding.resetKeyBindingArrayAndHash();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}


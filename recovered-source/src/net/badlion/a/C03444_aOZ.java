/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C03443_aOY;
import net.minecraft.client.multiplayer.GuiConnecting;

class C03444_aOZ
implements C01343_At.N02094_a {
    final /* synthetic */ GuiConnecting cUM;
    final /* synthetic */ C03443_aOY cUN;

    C03444_aOZ(C03443_aOY c03443_aOY, GuiConnecting guiConnecting) {
        this.cUN = c03443_aOY;
        this.cUM = guiConnecting;
    }

    @Override
    public void onClick() {
        this.cUM.cancel = true;
        this.cUM.cancel();
    }
}


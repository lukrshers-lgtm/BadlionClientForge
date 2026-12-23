/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02304_T;
import net.badlion.a.C05125_db;
import net.minecraft.client.gui.GuiDisconnected;

final class C02251_S
implements Runnable {
    final /* synthetic */ GuiDisconnected dW;

    C02251_S(GuiDisconnected guiDisconnected) {
        this.dW = guiDisconnected;
    }

    @Override
    public void run() {
        while (this.dW.reconnectCounter.get() > 0) {
            if (this.dW.cancelled) {
                return;
            }
            this.dW.reconnectButton.displayString = this.dW.getButtonText();
            this.dW.reconnectCounter.decrementAndGet();
            try {
                Thread.sleep(1000L);
            }
            catch (InterruptedException interruptedException) {
                this.dW.cancelled = true;
                interruptedException.printStackTrace();
            }
        }
        if (!this.dW.cancelled) {
            C05125_db.minecraft.q(new C02304_T(this));
        }
    }
}


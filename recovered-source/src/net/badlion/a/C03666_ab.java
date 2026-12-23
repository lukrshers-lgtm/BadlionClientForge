/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.Callable;
import net.badlion.a.C02622_Z;

class C03666_ab
implements Callable<String> {
    final /* synthetic */ C02622_Z el;

    C03666_ab(C02622_Z c02622_Z) {
        this.el = c02622_Z;
    }

    @Override
    public String call() {
        return this.el.ei.getIconWidth() + " x " + this.el.ei.getIconHeight();
    }
}


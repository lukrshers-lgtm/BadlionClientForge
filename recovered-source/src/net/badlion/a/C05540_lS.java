/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05538_lQ;

class C05540_lS
implements Runnable {
    final /* synthetic */ C05538_lQ Ed;

    C05540_lS(C05538_lQ c05538_lQ) {
        this.Ed = c05538_lQ;
    }

    @Override
    public void run() {
        try {
            C05538_lQ.a(C05538_lQ.a(this.Ed), C05538_lQ.b(this.Ed));
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}


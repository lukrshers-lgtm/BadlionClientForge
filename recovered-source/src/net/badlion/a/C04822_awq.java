/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayDeque;
import java.util.Queue;
import net.badlion.a.C04821_awp;

public class C04822_awq {
    private final Queue<C04821_awp> ckl = new ArrayDeque<C04821_awp>();

    public C04821_awp bkc() {
        if (!this.ckl.isEmpty()) {
            return this.ckl.poll();
        }
        return new C04821_awp(this);
    }

    public void cleanUp() {
        for (C04821_awp c04821_awp : this.ckl) {
            c04821_awp.cleanUp();
        }
        this.ckl.clear();
    }

    void a(C04821_awp c04821_awp) {
        this.ckl.add(c04821_awp);
    }
}


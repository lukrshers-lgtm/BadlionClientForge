/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01630_GO;
import net.badlion.a.C05125_db;

class C01631_GP
implements Runnable {
    final /* synthetic */ C01630_GO aiz;

    C01631_GP(C01630_GO c01630_GO) {
        this.aiz = c01630_GO;
    }

    @Override
    public void run() {
        C05125_db.getInstance().fl().Ry().a(this.aiz.aiw, false);
    }
}


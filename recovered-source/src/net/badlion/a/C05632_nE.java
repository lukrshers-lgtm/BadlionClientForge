/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import net.badlion.a.C03849_aeX;
import net.badlion.a.C05125_db;
import net.badlion.a.C05629_nB;
import net.badlion.a.C05633_nF;

class C05632_nE
implements Runnable {
    final /* synthetic */ String Hj;
    final /* synthetic */ C05629_nB Hi;

    C05632_nE(C05629_nB c05629_nB, String string) {
        this.Hi = c05629_nB;
        this.Hj = string;
    }

    @Override
    public void run() {
        ArrayList<C03849_aeX> arrayList = C05125_db.getInstance().fd().fJ(this.Hj);
        C05125_db.minecraft.q(new C05633_nF(this, arrayList));
    }
}


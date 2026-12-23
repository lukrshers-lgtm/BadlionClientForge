/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C06000_uB;

class C06005_uG
implements C01343_At.N02094_a {
    final /* synthetic */ C06000_uB Pq;

    C06005_uG(C06000_uB c06000_uB) {
        this.Pq = c06000_uB;
    }

    @Override
    public void onClick() {
        if (C05125_db.minecraft.kA() != null) {
            boolean bl = C05125_db.getInstance().fu().hD();
            C05125_db.getInstance().fu().y(!bl);
            this.Pq.aN(bl);
            this.Pq.zJ();
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashSet;
import net.badlion.a.C01343_At;
import net.badlion.a.C01670_HB;
import net.badlion.a.C05125_db;
import net.badlion.a.C06018_uT;

class C01671_HC
implements C01343_At.N02094_a {
    final /* synthetic */ C06018_uT ajw;
    final /* synthetic */ C01670_HB ajx;

    C01671_HC(C01670_HB c01670_HB, C06018_uT c06018_uT) {
        this.ajx = c01670_HB;
        this.ajw = c06018_uT;
    }

    @Override
    public void onClick() {
        String string = C01670_HB.a(this.ajx).aiy();
        HashSet<String> hashSet = C05125_db.getInstance().fu().hf();
        if (!hashSet.remove(string)) {
            hashSet.add(string);
        }
        C05125_db.getInstance().fB();
        this.ajw.xf();
    }
}


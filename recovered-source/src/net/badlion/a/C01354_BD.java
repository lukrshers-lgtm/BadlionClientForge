/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashSet;
import net.badlion.a.C01343_At;
import net.badlion.a.C01402_Bz;
import net.badlion.a.C05125_db;

class C01354_BD
implements C01343_At.N02094_a {
    final /* synthetic */ C01402_Bz ZY;

    C01354_BD(C01402_Bz c01402_Bz) {
        this.ZY = c01402_Bz;
    }

    @Override
    public void onClick() {
        String string = this.ZY.Cf.brK();
        HashSet<String> hashSet = C05125_db.getInstance().fu().hi();
        HashSet<String> hashSet2 = C05125_db.getInstance().fu().hj();
        if (hashSet2.contains(string)) {
            hashSet2.remove(string);
            hashSet.remove(this.ZY.Cf.getName());
        } else {
            hashSet2.add(string);
            hashSet.add(this.ZY.Cf.getName());
        }
        this.ZY.ZH = !this.ZY.ZH;
        this.ZY.ZF.pS();
        C05125_db.getInstance().fB();
    }
}


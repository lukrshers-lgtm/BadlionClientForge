/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02043_OD;
import net.badlion.a.C05125_db;

class C02044_OE
implements Runnable {
    final /* synthetic */ String aqX;
    final /* synthetic */ C02043_OD aDO;

    C02044_OE(C02043_OD c02043_OD, String string) {
        this.aDO = c02043_OD;
        this.aqX = string;
    }

    @Override
    public void run() {
        C05125_db.getInstance().getWrapper().sendStreamsMessage(this.aqX);
    }
}


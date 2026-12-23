/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C05125_db;
import net.badlion.a.C05687_oG;

class C04117_aja
implements Runnable {
    final /* synthetic */ UUID biY;
    final /* synthetic */ String biZ;

    C04117_aja(UUID uUID, String string) {
        this.biY = uUID;
        this.biZ = string;
    }

    @Override
    public void run() {
        C05125_db.minecraft.k((C02508_Ws)null);
        C05125_db.getInstance().fI().d(new C05687_oG(this.biY, this.biZ), true);
    }
}


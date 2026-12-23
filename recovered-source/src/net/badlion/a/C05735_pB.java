/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C05784_py;

class C05735_pB
implements C01343_At.N02094_a {
    final /* synthetic */ C05784_py Kq;

    C05735_pB(C05784_py c05784_py) {
        this.Kq = c05784_py;
    }

    @Override
    public void onClick() {
        String string = C05784_py.a(this.Kq).Eg().DU();
        if (string.isEmpty()) {
            return;
        }
        if (C05125_db.minecraft.kA() != null) {
            C05125_db.minecraft.VC();
        }
        C05125_db.minecraft.getGameSettings().eu(C05784_py.a(this.Kq).Eg().DU());
        C05125_db.minecraft.getGameSettings().agp();
        this.Kq.close();
        C05125_db.jf.o(string, string).connect();
    }
}


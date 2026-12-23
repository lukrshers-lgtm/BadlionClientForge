/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02421_VK;
import net.badlion.a.C05125_db;
import net.badlion.a.C05784_py;
import net.badlion.clientcommon.util.C07049_cx;

class C05785_pz
implements C07049_cx<String> {
    final /* synthetic */ C05784_py Kq;

    C05785_pz(C05784_py c05784_py) {
        this.Kq = c05784_py;
    }

    public void av(String string) {
        C05784_py.a(this.Kq, System.currentTimeMillis());
        C02421_VK c02421_VK = null;
        for (C02421_VK c02421_VK2 : C05125_db.jf.adr()) {
            if (!string.equals(c02421_VK2.Vz())) continue;
            c02421_VK = c02421_VK2;
            break;
        }
        if (c02421_VK != null) {
            C05784_py.a(this.Kq, System.currentTimeMillis() - 1000L);
            C05784_py.a(this.Kq, c02421_VK);
            C05125_db.jf.c(c02421_VK);
        } else {
            C05784_py.a(this.Kq, C05125_db.jf.o("Server", string));
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}


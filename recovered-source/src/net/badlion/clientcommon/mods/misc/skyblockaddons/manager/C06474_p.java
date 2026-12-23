/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import com.google.common.base.Function;
import net.badlion.a.C02504_Wo;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C03919_afo;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06473_o;

class C06474_p
implements Runnable {
    final /* synthetic */ C06473_o bll;

    C06474_p(C06473_o c06473_o) {
        this.bll = c06473_o;
    }

    @Override
    public void run() {
        try {
            if (C05125_db.minecraft.UQ() != null) {
                C02504_Wo c02504_Wo = C05125_db.minecraft.UU().afu();
                if (C06473_o.a(this.bll).getAndSet(false) && c02504_Wo != null) {
                    c02504_Wo.afA().a((Function<C02555_Xm, C02555_Xm>)((Function)c02555_Xm -> c02555_Xm.b(C06473_o.c(this.bll))), 25);
                    C03919_afo.nickManager.axq();
                    c02504_Wo.afy();
                }
            }
        }
        finally {
            C05125_db.jp.b(C06473_o.b(this.bll), 1000L);
        }
    }
}


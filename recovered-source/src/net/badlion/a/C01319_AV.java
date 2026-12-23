/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01482_DZ;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01813_Jm;
import net.badlion.a.C01849_KV;
import net.badlion.a.C02821_aCm;
import net.badlion.a.C03022_aGb;
import net.badlion.a.C05125_db;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.util.C07045_ct;

public class C01319_AV
extends C06309_zt {
    public C01319_AV(C02821_aCm c02821_aCm) {
        C03022_aGb c03022_aGb;
        C01849_KV c01849_KV = C05125_db.getInstance().eZ();
        UUID uUID = UUID.fromString(c02821_aCm.getUuid());
        if (Launch.BADLION_UUID.equals(uUID)) {
            c03022_aGb = c01849_KV.LD();
        } else {
            c03022_aGb = c01849_KV.e(uUID);
            if (c03022_aGb == null) {
                c03022_aGb = new C03022_aGb(c02821_aCm.getUsername(), uUID, false, false);
                c03022_aGb.bxm();
            }
        }
        ((C06309_zt)this.bT("chat-dm-menu-chat-user-line")).d(new C06310_zu[]{new C01482_DZ(c03022_aGb.getUuid(), c03022_aGb.bxp().getIconColor()).bT("chat-dm-menu-chat-head"), (C06310_zu)((C01331_Ah)new C01331_Ah(c03022_aGb.getUsername()).bT("chat-dm-menu-chat-user")).a(new C01813_Jm(C01739_IR.N02514_a.NORMAL, c03022_aGb.bxp().getTextColor())), new C01331_Ah(C07045_ct.aP(c02821_aCm.getDate())).bT("chat-dm-menu-chat-date")});
    }
}


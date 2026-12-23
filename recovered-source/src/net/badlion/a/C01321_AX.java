/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01482_DZ;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01813_Jm;
import net.badlion.a.C01849_KV;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02812_aCd;
import net.badlion.a.C02821_aCm;
import net.badlion.a.C03022_aGb;
import net.badlion.a.C03026_aGf;
import net.badlion.a.C05125_db;
import net.badlion.a.C05367_iE;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.util.C07045_ct;

public class C01321_AX
extends C06309_zt {
    private final C02821_aCm YR;

    public C01321_AX(C02821_aCm c02821_aCm) {
        Object object;
        this.YR = c02821_aCm;
        C02812_aCd c02812_aCd = c02821_aCm.bqn();
        if (c02812_aCd == null) {
            c02812_aCd = C02812_aCd.NONE;
        }
        this.bT("chat-dm-menu-chat-user-line");
        C03026_aGf c03026_aGf = C03026_aGf.OFFLINE;
        C01849_KV c01849_KV = C05125_db.getInstance().eZ();
        if (c02821_aCm.getUuid().equals(Launch.BADLION_UUID.toString())) {
            c03026_aGf = c01849_KV.LD().bxp();
        } else {
            object = c01849_KV.e(UUID.fromString(c02821_aCm.getUuid()));
            if (object != null) {
                c03026_aGf = ((C03022_aGb)object).bxp();
            }
        }
        this.y((C06310_zu<?>)new C01482_DZ(UUID.fromString(c02821_aCm.getUuid()), c03026_aGf.getIconColor()).bT("chat-dm-menu-chat-head"));
        object = (C01331_Ah)((C01331_Ah)new C01331_Ah(c02821_aCm.getUsername()).bT("chat-dm-menu-chat-user")).a(new C01813_Jm(C01739_IR.N02514_a.NORMAL, new C02797_aCO(c02812_aCd.getTagColor())));
        this.y((C06310_zu<?>)object);
        if (c02812_aCd != C02812_aCd.NONE) {
            C01328_Ae c01328_Ae = (C01328_Ae)new C01328_Ae(c02812_aCd.getTextureKey()).bT("chat-dm-menu-chat-icon");
            if (c02812_aCd == C02812_aCd.INSIDER) {
                c01328_Ae.bT("chat-dm-menu-chat-icon-insider");
            }
            this.y(c01328_Ae);
        }
        this.y((C06310_zu<?>)new C01331_Ah(C07045_ct.aP(c02821_aCm.getDate())).bT("chat-dm-menu-chat-date"));
        this.c(C01856_Kc.MOUSE_CLICK);
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (n3 != 1 || !this.H(n, n2)) {
            return false;
        }
        boolean bl = false;
        for (C06310_zu<?> c06310_zu : this.getChildren()) {
            if (!c06310_zu.H(n, n2)) continue;
            bl = true;
            break;
        }
        if (bl) {
            ((C05367_iE)this.Hv).a(this.YR, false, n, n2);
        }
        return bl;
    }
}


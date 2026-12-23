/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02027_No;
import net.badlion.a.C02031_Ns;
import net.badlion.a.C02752_aBW;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C05106_dI;
import net.badlion.a.C05125_db;
import net.badlion.a.C05512_kr;
import net.badlion.a.C05516_kv;
import net.badlion.clientcommon.emotes.emotes.C06353_a;

public class C05517_kw
extends C05512_kr {
    @C02752_aBW
    public static final String CP = C01883_LC.b("Emote Wheel", new Object[0]);

    public C05517_kw() {
        super(true, C03374_aNI.EMOTE);
    }

    @Override
    protected void qA() {
        this.CL.f(() -> C05125_db.getInstance().fI().o(C05517_kw.class));
    }

    @Override
    protected void qB() {
        this.CM.f(() -> C05125_db.getInstance().fI().l(C05516_kv.class));
    }

    @Override
    public String aH(String string) {
        C05106_dI c05106_dI = C05125_db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings();
        C06353_a c06353_a = c05106_dI.U(string);
        if (c06353_a == null) {
            return "";
        }
        return c06353_a.kr();
    }

    @Override
    public void am(int n) {
        C05106_dI c05106_dI = C05125_db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings();
        String string = c05106_dI.U(n);
        int n2 = C05125_db.getInstance().fk().ac(string);
        boolean bl = C05125_db.getInstance().eY().bsd().i(C03374_aNI.EMOTE).stream().anyMatch(c02804_aCV -> c02804_aCV.brv() == n2 && !c02804_aCV.isLocked());
        if (bl) {
            C05125_db.ji.r(c05106_dI.U(n));
        }
    }

    @Override
    protected void open() {
        super.open();
        C05125_db.getInstance().fn().a(C02027_No.CLIENT_OPEN_MENU, new C02031_Ns("Emotes").d("wheelMenu", true).Qr());
    }
}


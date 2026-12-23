/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01344_Au;
import net.badlion.a.C01796_JV;
import net.badlion.a.C01813_Jm;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01953_MT;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C04966_azb;
import net.badlion.a.C04967_azc;
import net.badlion.a.C04977_azm;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06218_yH;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06258_yv;
import net.badlion.a.C06260_yx;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.a.C06312_zw;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06217_yG
extends C06258_yv {
    private static final Logger LOGGER = LogManager.getLogger(C06217_yG.class);
    private C04977_azm TC = null;

    public C06217_yG(C04967_azc c04967_azc) {
        if (!c04967_azc.bnF().isPresent()) {
            LOGGER.warn("No peer data for user {}", (Object)c04967_azc.bnE());
            return;
        }
        int n = 355;
        int n2 = 355;
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)((C01325_Ab)((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("voice-main-container")).a(new C01796_JV(C06312_zw.N07716_b.COLUMN, C06312_zw.N07717_c.FLEX_START))).s(355.0f, 355.0f)).nx()).d(new C06310_zu[]{((C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.COLUMN, C06312_zw.N07717_c.FLEX_START))).s(355.0f, 0.0f)).Q(12.0f)).d(new C06310_zu[]{((C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.FLEX_END))).s(355.0f, 0.0f)).v(8.0f, 8.0f)).y((C06310_zu)((C01300_AC)((C01300_AC)((C01300_AC)new C01300_AC(C05272_gP.vq).bT("voice-rounded-element-dark-style")).f(() -> this.close(false))).oc()).nx()), ((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.CENTER))).s(355.0f, 0.0f)).y((C06310_zu)((C01331_Ah)((C01331_Ah)new C01331_Ah(C01883_LC.b("Ban {0} from your room", c04967_azc.bnF().get().getUsername())).bT("voice-text-content-style")).R(16.0f)).P(16.0f))}), ((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.COLUMN, C06312_zw.N07717_c.FLEX_START))).s(355.0f, 0.0f)).Z(21.0f)).X(21.0f)).Q(16.0f)).y((C06310_zu)((C01331_Ah)((C01331_Ah)new C01331_Ah(C01883_LC.b("Choose a reason:", new Object[0])).a(new C01813_Jm(C06260_yx.Tp, C01953_MT.ROBOTO_REGULAR, 12))).Q(8.0f)).oA())).l(this.zn()), ((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.CENTER))).s(355.0f, 0.0f)).Z(21.0f)).X(21.0f)).d((C06310_zu)((C01312_AO)((C01312_AO)((C01312_AO)((C01312_AO)((C01312_AO)new C01312_AO(C01883_LC.b("Submit", new Object[0])).bT("voice-rounded-element-style")).f(() -> {
            if (this.TC == null) {
                C04966_azb.bnB().a(C03056_aHI.N04018_a.ERROR, C01883_LC.b("Please select a ban reason", new Object[0]));
                return;
            }
            C04966_azb.bnz().a(c04967_azc, this.TC);
            this.close();
            C05125_db.getInstance().fI().a((C06223_yM)new C06218_yH(C01883_LC.b("{0} has been banned{1}from your room", c04967_azc.bnF().get().getUsername(), "\n")), true);
        })).p(149.0f, 33.0f)).b(C06260_yx.Tm)).a(C06260_yx.Tl)).nx())});
        this.p(c01325_Ab);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    private List<C06309_zt> zn() {
        ArrayList<C06309_zt> arrayList = new ArrayList<C06309_zt>();
        ArrayList<C01344_Au> arrayList2 = new ArrayList<C01344_Au>();
        for (C04977_azm c04977_azm : C04977_azm.values()) {
            C01344_Au c01344_Au = new C01344_Au();
            ((C01344_Au)((C01344_Au)((C01344_Au)c01344_Au.p(22.0f, 22.0f)).a(C06260_yx.Tr)).P(8.0f)).f(mutableBoolean -> {
                this.TC = mutableBoolean.isTrue() ? c04977_azm : null;
                for (C01344_Au c01344_Au2 : arrayList2) {
                    if (c01344_Au == c01344_Au2) continue;
                    c01344_Au2.L(new MutableBoolean(false));
                }
            });
            arrayList2.add(c01344_Au);
            arrayList.add((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.FLEX_START))).s(0.0f, 0.0f)).O(8.0f)).Q(8.0f)).d(new C06310_zu[]{c01344_Au, new C01331_Ah(c04977_azm.getLocalizedName()).bT("voice-text-content-style")}));
        }
        return arrayList;
    }
}


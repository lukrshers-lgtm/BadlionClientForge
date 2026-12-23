/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collections;
import java.util.List;
import net.badlion.a.C01299_AB;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05794_qH;
import net.badlion.a.C05824_ql;
import net.badlion.a.C05825_qm;
import net.badlion.a.C05826_qn;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public class C05823_qk
extends C05794_qH {
    private C07049_cx<Boolean> Ln;
    private boolean Lo = false;

    public C05823_qk(String string, String string2, String string3, String string4, C07049_cx<Boolean> c07049_cx) {
        this(string, string2, string3, string4, N07207_a.CONFIRM, c07049_cx);
    }

    public C05823_qk(String string, String string2, String string3, String string4, N07207_a n07207_a, C07049_cx<Boolean> c07049_cx) {
        this.Ln = c07049_cx;
        String string5 = "";
        if (C05125_db.eX()) {
            string5 = "lite";
        }
        C01348_Ay c01348_Ay = null;
        Object t = ((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("popup-menu")).bT(string5 + "-popup-menu")).d(new C06310_zu[]{((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("popup-menu-header")).bT(string5 + "-popup-menu-header")).d(new C06310_zu[]{n07207_a == N07207_a.INSIDER ? new C01328_Ae(C05272_gP.wo).bT("popup-menu-header-icon") : null, ((C01331_Ah)new C01331_Ah(string).bT("popup-menu-header-title")).bT(string5 + "-popup-menu-header-title"), new C01299_AB(string5.isEmpty() ? "popup-menu" : string5 + "-popup-menu").f(new C05824_ql(this))}), ((C06309_zt)((C06309_zt)new C06309_zt().bT("popup-menu-anchor")).bT(string5 + "-popup-menu-anchor")).l(this.h(string5, string2)), ((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("popup-menu-footer")).bT(string5 + "-popup-menu-footer")).d(string3 != null ? (c01348_Ay = (C01348_Ay)((C01312_AO)new C01312_AO(C01883_LC.translate(string3, new Object[0])).f(new C05825_qm(this))).c("popup-menu-btn", string5 + "-popup-menu-btn")) : null, string4 != null ? ((C01312_AO)new C01312_AO(C01883_LC.translate(string4, new Object[0])).f(new C05826_qn(this))).c("popup-menu-btn", string5 + "-popup-menu-btn") : null)});
        if (c01348_Ay != null) {
            switch (n07207_a) {
                case CONFIRM: 
                case INSIDER: {
                    c01348_Ay.c("popup-confirm", string5 + "-popup-menu-confirm");
                    break;
                }
                case DELETE: {
                    c01348_Ay.c("popup-delete", string5 + "-popup-menu-delete");
                }
            }
        }
        this.p((C06310_zu<?>)t);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    @Override
    public void close(boolean bl) {
        super.close(bl);
        if (this.Ln != null) {
            this.Ln.update(this.Lo);
        }
    }

    protected List<C06310_zu<?>> h(String string, String string2) {
        return Collections.singletonList(((C01331_Ah)new C01331_Ah(string2).bT("popup-menu-label")).bT(string + "-popup-menu-label"));
    }

    public void c(C07049_cx<Boolean> c07049_cx) {
        this.Ln = c07049_cx;
    }

    static /* synthetic */ boolean a(C05823_qk c05823_qk, boolean bl) {
        c05823_qk.Lo = bl;
        return c05823_qk.Lo;
    }

    public static enum N07207_a {
        CONFIRM,
        DELETE,
        INSIDER;

    }
}


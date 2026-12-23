/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.badlion.a;

import com.google.common.collect.Lists;
import java.util.Collection;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01310_AM;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02572_YC;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C03417_aNz;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05797_qK;
import net.badlion.a.C05809_qW;
import net.badlion.a.C05823_qk;
import net.badlion.a.C05882_rq;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C01697_Hc<T extends C01697_Hc<?>>
extends C01310_AM<T> {
    protected final C02572_YC Mi;
    private final C01328_Ae<?> Mj;
    private boolean insider = false;

    public C01697_Hc(C02572_YC c02572_YC) {
        this(c02572_YC, "profile-menu-profile");
    }

    public C01697_Hc(C02572_YC c02572_YC, String string) {
        this.Mi = c02572_YC;
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = this.Fn();
        this.Mj = (C01328_Ae)new C01328_Ae(c02572_YC.kr()).bT("profile-menu-profile-icon");
        c06310_zuArray[1] = this.Mj;
        c06310_zuArray[2] = ((C06309_zt)new C06309_zt().bT("profile-menu-profile-line")).l(this.Fs());
        ((C01697_Hc)((C01697_Hc)((C01697_Hc)this.bT(string)).j(() -> C05125_db.getInstance().getWrapper().getActiveModProfile().getModProfileInfo().getName().equals(this.Mi.getName()))).f(() -> {
            if (C05125_db.getInstance().fu().hN().equals(this.Mi.getName())) {
                C05125_db.getInstance().fJ().a(new C03057_aHJ().a(C03056_aHI.N04018_a.INFO).lM(C01883_LC.b("Mod Profile", new Object[0])).lN(C01883_LC.b("This profile is already active", new Object[0])).byT());
                return;
            }
            boolean bl = C05125_db.getInstance().getWrapper().getModProfileManager().j(this.Mi);
            if (bl) {
                this.Hv.close();
                C06223_yM c06223_yM = C05125_db.getInstance().fI().k(C05809_qW.rb());
                c06223_yM.b(this.Hv.zH());
            } else {
                C05125_db.getInstance().fJ().a(new C03057_aHJ().a(C03056_aHI.N04018_a.ERROR).lM(C01883_LC.b("Mod Profile", new Object[0])).lN(C01883_LC.b("Failed to load or activate this profile", new Object[0])).byT());
            }
            C05125_db.getInstance().fI().bb(false);
        })).d(c06310_zuArray);
        this.c(C01856_Kc.MOUSE_CLICK);
    }

    protected C01331_Ah<?> Fn() {
        return (C01331_Ah)new C01331_Ah(this.Mi.getName()).bT("profile-menu-profile-text");
    }

    protected Collection<C06310_zu<?>> Fs() {
        return Lists.newArrayList((Object[])new C06310_zu[]{((C06310_zu)((C01300_AC)new C01300_AC("profile-menu-profile", C05272_gP.wJ).f(() -> {
            C06223_yM c06223_yM = C05125_db.getInstance().fI().d(new C05882_rq(this, this.Mi), true);
            c06223_yM.b(this.Hv);
        })).b(C01328_Ae.N02077_a.BOTH)).d(new C06310_zu[]{new C01730_II(C01883_LC.b("Edit", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.UP)}), ((C06310_zu)((C01300_AC)new C01300_AC("profile-menu-profile", C05272_gP.wF).f(() -> {
            C05125_db.getInstance().getWrapper().getModProfileManager().b(this.Mi, (C02608_Ym)null);
            C06223_yM c06223_yM = C05125_db.getInstance().fI().j(C05809_qW.rb());
            c06223_yM.b(this.Hv.zH());
        })).b(C01328_Ae.N02077_a.BOTH)).d(new C06310_zu[]{new C01730_II(C01883_LC.b("Clone", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.UP)}), ((C06310_zu)((C01300_AC)new C01300_AC("profile-menu-profile", C05272_gP.vk).f(() -> {
            C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Delete Mod Profile", new Object[0]), C01883_LC.b("Are you sure you want to delete {0}", this.Mi.getName()), C01883_LC.b("Delete", new Object[0]), C01883_LC.b("Cancel", new Object[0]), C05823_qk.N07207_a.DELETE, bl -> {
                if (bl.booleanValue()) {
                    C05125_db.getInstance().getWrapper().getModProfileManager().l(this.Mi);
                    C06223_yM c06223_yM = C05125_db.getInstance().fI().j(C05809_qW.rb());
                    c06223_yM.b(this.Hv.zH());
                }
            });
            C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
        })).b(C01328_Ae.N02077_a.BOTH)).d(new C06310_zu[]{new C01730_II(C01883_LC.b("Delete", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.UP)}), ((C01300_AC)((C01348_Ay)new C01300_AC("profile-menu-profile", C05272_gP.wG).b(C01328_Ae.N02077_a.BOTH)).f(() -> {
            if (!this.insider) {
                if (C05125_db.getInstance().fe().a(C03417_aNz.INSIDER)) {
                    this.insider = true;
                }
                if (!this.insider) {
                    C06223_yM c06223_yM = C05125_db.getInstance().fI().f(new C05797_qK());
                    if (c06223_yM != null) {
                        c06223_yM.focus();
                    }
                    return;
                }
            }
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Mod Profile Upload", new Object[0])).lN(C01883_LC.b("Uploading mod profile...", new Object[0])).a(C03056_aHI.N04018_a.INFO).byT());
            C05125_db.getInstance().fU().p(this.Mi);
        })).d(new C06310_zu[]{new C01730_II(C01883_LC.b("Share", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.UP)})});
    }

    public C01328_Ae<?> Ft() {
        return this.Mj;
    }
}


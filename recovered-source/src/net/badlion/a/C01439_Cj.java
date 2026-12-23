/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01307_AJ;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01343_At;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C03786_adN;
import net.badlion.a.C05106_dI;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.emotes.emotes.Emote;
import net.badlion.clientcommon.util.C07049_cx;

public class C01439_Cj
extends C01348_Ay<C01439_Cj> {
    private final String aao;
    private final String name;
    private boolean favorite;
    private C07049_cx<Boolean> aap;
    private C01307_AJ<?> aaq;
    private final C05106_dI emoteSettings;

    public C01439_Cj(C03374_aNI c03374_aNI, String string, String string2, String string3, boolean bl, C01343_At.N02094_a n02094_a, C03786_adN<Void> c03786_adN, boolean bl2) {
        this.aao = string;
        this.name = string2;
        this.favorite = bl;
        this.emoteSettings = C05125_db.getInstance().getActiveModProfile().getEmoteSettings();
        Emote emote = null;
        if (c03374_aNI == C03374_aNI.EMOTE) {
            emote = C05125_db.getInstance().fk().ad(string);
        }
        Emote emote2 = emote;
        ((C01439_Cj)((C01439_Cj)this.bT("abstract-cosmetic-menu-emote-list-element-container")).f(n02094_a)).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("abstract-cosmetic-menu-emote-list-element-header-container")).d(new C06310_zu[]{((C01307_AJ)new C01307_AJ(C05272_gP.vy, C05272_gP.vx, this.favorite, () -> {
            boolean bl = this.favorite = !this.favorite;
            if (this.aap != null) {
                this.aap.update(this.favorite);
            }
        }).bT("abstract-cosmetic-menu-emote-list-element-favorite")).bx(true), c03374_aNI == C03374_aNI.EMOTE && emote2 != null ? (this.aaq = (C01307_AJ)((C01307_AJ)((C01307_AJ)new C01307_AJ(C05272_gP.vF, C05272_gP.vF, this.emoteSettings.W(emote2.id), () -> {
            if (this.emoteSettings.W(emote.id)) {
                this.emoteSettings.Y(emote.id);
                this.aaq.bU("tab-active");
            } else {
                this.emoteSettings.X(emote.id);
                this.aaq.bT("tab-active");
            }
            C01730_II c01730_II = (C01730_II)this.aaq.getChildren().get(0);
            c01730_II.cA(this.c(emote2));
            C05125_db.getInstance().getModProfileManager().aof();
        }).bT("abstract-cosmetic-menu-emote-list-element-repeat")).bx(true)).y((C06310_zu<?>)new C01730_II(this.c(emote2), new String[0]).a(C01731_IJ.N02504_a.DOWN))) : null, c03374_aNI == C03374_aNI.EMOTE && emote2 != null && bl2 ? ((C06310_zu)((C01328_Ae)new C01328_Ae(C05272_gP.zF).bT("abstract-cosmetic-menu-emote-list-element-locked")).bx(true)).y((C06310_zu<?>)new C01730_II(C01883_LC.b("Locked to Premium Users", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.DOWN)) : null}), ((C06309_zt)new C06309_zt().bT("abstract-cosmetic-menu-emote-list-element-image-container")).d(new C06310_zu[]{((C01328_Ae)new C01328_Ae(string3).bT("abstract-cosmetic-menu-emote-list-element-image")).d(c03786_adN)}), ((C06309_zt)new C06309_zt().bT("abstract-cosmetic-menu-emote-list-footer-container")).d(new C06310_zu[]{new C01331_Ah(string2).bT("abstract-cosmetic-menu-emote-list-element-name")})});
        if (emote2 != null && this.emoteSettings.W(emote2.id)) {
            this.aaq.bT("tab-active");
        }
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        if (bl && this.aaq != null) {
            this.Yl = this.aaq.H(n, n2);
            return false;
        }
        return super.d(n, n2, false);
    }

    public String c(Emote emote) {
        return this.emoteSettings.W(emote.id) ? C01883_LC.b("Disable Infinite Emote", emote.title) : C01883_LC.b("Enable Infinite Emote", emote.title);
    }

    public String CM() {
        return this.aao;
    }

    public String getName() {
        return this.name;
    }

    public boolean isFavorite() {
        return this.favorite;
    }

    public void setSelected(boolean bl) {
        if (bl) {
            this.bT("transparent-select-button-selected");
        } else {
            this.bU("transparent-select-button-selected");
        }
    }

    public void l(C07049_cx<Boolean> c07049_cx) {
        this.aap = c07049_cx;
    }
}


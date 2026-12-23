/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01326_Ac;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01471_DO;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05333_hX;
import net.badlion.a.C06173_xP;
import net.badlion.a.C06174_xQ;
import net.badlion.a.C06175_xR;
import net.badlion.a.C06176_xS;
import net.badlion.a.C06177_xT;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C06172_xO
extends C06223_yM {
    public C06172_xO() {
        this.g(C06227_yQ.Aj());
        this.aN(true);
        this.aM(true);
        Object t = ((C06309_zt)new C06309_zt().bT("simple-theme-main-container")).d(new C06310_zu[]{new C01326_Ac(C01883_LC.b("Theme Selector", new Object[0])).e(new C06173_xP(this)), new C01331_Ah(C01883_LC.b("Select your menu theme", new Object[0])).bT("simple-theme-title-text"), ((C06309_zt)new C06309_zt().bT("simple-theme-content-container")).d(new C06310_zu[]{((C01471_DO)((C01471_DO)new C01471_DO(new C02797_aCO(-855051), C01883_LC.b("Transparent Theme", new Object[0]), C05333_hX.Ay).bT("simple-theme-selector")).f(new C06175_xR(this))).j(new C06174_xQ(this)), ((C01471_DO)((C01471_DO)new C01471_DO(new C02797_aCO(-14737633), C01883_LC.b("Dark Theme", new Object[0]), C05333_hX.Az).bT("simple-theme-selector")).f(new C06177_xT(this))).j(new C06176_xS(this))}), new C01331_Ah(C01883_LC.b("Full Theme Customization will return in Badlion Client 3.5 for Insiders. Thanks for your patience and understanding.", new Object[0])).bT("simple-theme-description-text")});
        this.c(new C06310_zu[]{t});
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    @Override
    public void close(boolean bl) {
        super.close(bl);
        C05125_db.getInstance().fB();
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01324_Aa;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05958_tM;
import net.badlion.a.C05959_tN;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.mods.misc.replay.effects.impl.Shake;
import net.badlion.clientcommon.mods.misc.replay.effects.impl.Zoom;

public class C05957_tL
extends C05959_tN {
    public C05957_tL() {
        this.p(this.wH());
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    @Override
    protected C06310_zu<?> wH() {
        C01325_Ab c01325_Ab = (C01325_Ab)new C01325_Ab().bT("replay-effects-menu-center-container");
        Shake shake = new Shake(0L, 500L);
        Zoom zoom = new Zoom(0L, 500L);
        c01325_Ab.d(shake.getSettings(false));
        c01325_Ab.d(zoom.getSettings(false));
        return ((C06309_zt)new C06309_zt().bT("replay-effects-menu-container")).d(new C06310_zu[]{new C01324_Aa(C01883_LC.b("Effects", new Object[0]), new C06310_zu[0]).d(new C05958_tM(this)), c01325_Ab});
    }
}


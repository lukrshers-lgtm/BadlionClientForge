/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C01994_NH;
import net.badlion.a.C02899_aEK;
import net.badlion.a.C02978_aFk;
import net.badlion.a.C02991_aFx;
import net.badlion.a.C05125_db;
import net.badlion.a.C06203_xt;

public abstract class C02975_aFh<D extends C02978_aFk> {
    public final void o(D d2) {
        Object object;
        if (d2 == null || ((C02978_aFk)d2).Cf == null || ((C02978_aFk)d2).cyc == null || !((C02978_aFk)d2).Cf.brJ()) {
            return;
        }
        BetterFramesConfig betterFramesConfig = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
        if (C06203_xt.Sb) {
            if (!C06203_xt.Sc) {
                return;
            }
        } else {
            if (C02991_aFx.cyo == null ? !((C02978_aFk)d2).cyc.dH() || !betterFramesConfig.getShowCloakParticles().isTrue() || !C05125_db.getInstance().eY().bsH() : !C05125_db.getInstance().eY().bsI()) {
                return;
            }
            object = C05125_db.minecraft.UQ();
            if (!betterFramesConfig.getShowOwnParticlesFP().booleanValue() && object != null && object.WM().equals(((C02978_aFk)d2).cyc.bsW()) && C05125_db.minecraft.getGameSettings().ahg() == 0) {
                return;
            }
        }
        if ((object = C05125_db.getInstance().eY().bsN().ar(((C02978_aFk)d2).Cf)) == null) {
            return;
        }
        this.a(d2, (C02899_aEK.N03840_a<?>)object);
    }

    protected abstract void a(D var1, C02899_aEK.N03840_a<?> var2);

    protected final void a(C01994_NH c01994_NH) {
        if (C02991_aFx.cyo != null) {
            C02991_aFx.cyo.c(c01994_NH);
        } else {
            C05125_db.jt.b(c01994_NH);
        }
    }
}


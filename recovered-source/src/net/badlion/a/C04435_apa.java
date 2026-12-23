/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02374_UQ;
import net.badlion.a.C04436_apb;
import net.badlion.a.C04610_asq;
import net.badlion.a.C05125_db;

public class C04435_apa
extends C04436_apb {
    public C04435_apa() {
        super("game.neutral.swim.splash", "entity.generic.splash");
    }

    @Override
    protected boolean isEnabled() {
        return C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().muteFishHat.isTrue();
    }

    @Override
    public boolean m(C02374_UQ c02374_UQ) {
        return "FISH_HAT".equals(C04610_asq.ad(c02374_UQ.cI(4)));
    }
}


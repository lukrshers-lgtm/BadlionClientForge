/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.replay.effects.impl;

import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03951_agT;
import net.badlion.a.C05125_db;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.mods.render.C06615_T;

@C02746_aBQ
public class Saturation
extends C03951_agT {
    private transient boolean changedState = false;

    public Saturation(long l, long l2) {
        super(l, l2);
    }

    @Override
    public C06310_zu<?> getSettings(boolean bl) {
        return new C06309_zt().bT("replay-effects-effect-entry");
    }

    @Override
    public void applyEffect(long l) {
        C06615_T c06615_T = C05125_db.getInstance().getWrapper().getActiveModProfile().getColorSaturation();
        if (l < this.start.longValue()) {
            return;
        }
        if (l > this.end.longValue()) {
            c06615_T.setEnabled(false);
            return;
        }
        if (!this.changedState) {
            this.changedState = true;
            c06615_T.setEnabled(true);
        }
    }
}


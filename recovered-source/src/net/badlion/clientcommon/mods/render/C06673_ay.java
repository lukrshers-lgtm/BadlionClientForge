/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineListener;
import net.badlion.clientcommon.mods.render.C06671_aw;
import net.badlion.clientcommon.mods.render.C06672_ax;

class C06673_ay
implements LineListener {
    final /* synthetic */ C06672_ax cbv;

    C06673_ay(C06672_ax c06672_ax) {
        this.cbv = c06672_ax;
    }

    @Override
    public void update(LineEvent lineEvent) {
        if (lineEvent.getType() == LineEvent.Type.STOP) {
            C06671_aw.bes();
        }
    }
}


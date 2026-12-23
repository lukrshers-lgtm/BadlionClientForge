/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Set;
import net.badlion.a.C01409_CF;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.crosshair.Preset;
import net.badlion.clientcommon.util.C07049_cx;

class C01411_CH
implements C07049_cx<Preset> {
    final /* synthetic */ Set abo;
    final /* synthetic */ C01409_CF abp;

    C01411_CH(C01409_CF c01409_CF, Set set) {
        this.abp = c01409_CF;
        this.abo = set;
    }

    public void a(Preset preset) {
        boolean bl = this.abo.contains(preset);
        if (bl) {
            this.abo.remove(preset);
        } else {
            this.abo.add(preset);
        }
        C05125_db.getInstance().fI().e(C01409_CF.a(this.abp));
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.a((Preset)object);
    }
}


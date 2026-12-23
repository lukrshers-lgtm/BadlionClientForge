/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import java.util.Set;
import net.badlion.a.C01409_CF;
import net.badlion.clientcommon.mods.render.C06665_aq;
import net.badlion.clientcommon.mods.render.crosshair.Preset;

class C01410_CG
implements Comparator<Preset> {
    final /* synthetic */ C06665_aq abn;
    final /* synthetic */ Set abo;
    final /* synthetic */ C01409_CF abp;

    C01410_CG(C01409_CF c01409_CF, C06665_aq c06665_aq, Set set) {
        this.abp = c01409_CF;
        this.abn = c06665_aq;
        this.abo = set;
    }

    public int a(Preset preset, Preset preset2) {
        if (this.abn.bee().equals(preset) || this.abn.bee().equals(preset2)) {
            return -Boolean.compare(this.abn.bee().equals(preset), this.abn.bee().equals(preset2));
        }
        return -Boolean.compare(this.abo.contains(preset), this.abo.contains(preset2));
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((Preset)object, (Preset)object2);
    }
}


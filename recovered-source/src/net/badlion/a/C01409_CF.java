/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import net.badlion.a.C01404_CA;
import net.badlion.a.C01410_CG;
import net.badlion.a.C01411_CH;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.clientcommon.mods.render.C06665_aq;
import net.badlion.clientcommon.mods.render.crosshair.Preset;
import net.badlion.clientcommon.util.C07049_cx;

public class C01409_CF
extends C06309_zt {
    public C01409_CF(C06665_aq c06665_aq, float f2, Set<Preset> set, List<Preset> list, C07049_cx<Preset> c07049_cx) {
        ((C06309_zt)this.bT("preset-container-element")).h(f2 - 20.0f, 1.0f, f2, Float.MAX_VALUE);
        ArrayList<Preset> arrayList = new ArrayList<Preset>(list);
        Collections.sort(arrayList, new C01410_CG(this, c06665_aq, set));
        for (Preset preset : arrayList) {
            C01404_CA c01404_CA = new C01404_CA(preset, c06665_aq, c07049_cx);
            c01404_CA.p(new C01411_CH(this, set));
            if (c06665_aq.bee().equals(preset)) {
                c01404_CA.bT("preset-active");
            } else if (set.contains(preset)) {
                c01404_CA.bT("preset-favourite");
            }
            this.y(c01404_CA);
        }
    }

    static /* synthetic */ C06223_yM a(C01409_CF c01409_CF) {
        return c01409_CF.Hv;
    }
}


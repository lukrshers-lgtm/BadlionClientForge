/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01569_FG;
import net.badlion.a.C05284_gb;
import net.badlion.a.C06309_zt;
import net.badlion.clientcommon.util.C07049_cx;

public class C01568_FF
extends C06309_zt {
    public C01568_FF(float f2, List<C05284_gb> list, C05284_gb c05284_gb, C07049_cx<C05284_gb> c07049_cx) {
        ((C06309_zt)this.bT("mod-options-render-mode")).h(f2 - 40.0f, 1.0f, f2 - 40.0f, Float.MAX_VALUE);
        int n = 0;
        for (C05284_gb c05284_gb2 : list) {
            C01312_AO c01312_AO = new C01312_AO("mod-options-render-mode", c05284_gb2.getNiceName());
            if (c05284_gb == c05284_gb2) {
                c01312_AO.bT("mod-options-render-mode-active");
            }
            if (n == 0) {
                c01312_AO.bT("mod-options-render-mode-first");
            } else if (n == list.size() - 1) {
                c01312_AO.bT("mod-options-render-mode-last");
            }
            c01312_AO.f(new C01569_FG(this, c05284_gb2, c05284_gb, c07049_cx));
            this.y(c01312_AO);
            ++n;
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01454_Cy;
import net.badlion.a.C01729_IH;
import net.badlion.a.C06309_zt;
import net.badlion.clientcommon.mods.render.crosshair.C06775_a;
import net.badlion.clientcommon.util.C07032_cg;
import net.badlion.clientcommon.util.C07049_cx;

public class C01453_Cx
extends C06309_zt {
    public C01453_Cx(float f2, C06775_a c06775_a, C07049_cx<C06775_a> c07049_cx) {
        ((C06309_zt)this.bT("mod-options-render-mode")).h(f2 - 40.0f, 1.0f, f2 - 40.0f, Float.MAX_VALUE);
        C06775_a[] c06775_aArray = C06775_a.values();
        for (int i = 0; i < c06775_aArray.length; ++i) {
            C06775_a c06775_a2 = c06775_aArray[i];
            C01729_IH c01729_IH = (C01729_IH)new C01729_IH(c06775_a2.toString()).bT("mod-options-render-mode-btn");
            c01729_IH.s(new C07032_cg<Boolean>(c06775_a == c06775_a2));
            if (i == 0) {
                c01729_IH.bT("mod-options-render-mode-first");
            } else if (i == c06775_aArray.length - 1) {
                c01729_IH.bT("mod-options-render-mode-last");
            }
            c01729_IH.f(new C01454_Cy(this, c06775_a2, c06775_a, c07049_cx));
            this.y(c01729_IH);
        }
    }
}


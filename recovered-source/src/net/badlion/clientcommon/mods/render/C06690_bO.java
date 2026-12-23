/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C05284_gb;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C07049_cx;

class C06690_bO
implements C07049_cx<C05284_gb> {
    final /* synthetic */ C06681_bF[] cdn;
    final /* synthetic */ C06681_bF cdh;

    C06690_bO(C06681_bF c06681_bF, C06681_bF[] c06681_bFArray) {
        this.cdh = c06681_bF;
        this.cdn = c06681_bFArray;
    }

    public void c(C05284_gb c05284_gb) {
        for (C06681_bF c06681_bF : this.cdn) {
            c06681_bF.selectedRenderMode = c05284_gb;
            c06681_bF.aSx();
            c06681_bF.aSy();
        }
        this.cdh.selectedRenderMode = c05284_gb;
        this.cdh.aSx();
        this.cdh.aSy();
        this.cdh.refreshSettingsPage();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.c((C05284_gb)((Object)object));
    }
}


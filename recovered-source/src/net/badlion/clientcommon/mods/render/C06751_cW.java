/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C05284_gb;
import net.badlion.clientcommon.mods.render.C06750_cV;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C06751_cW
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C06750_cV ceL;

    C06751_cW(C06750_cV c06750_cV) {
        this.ceL = c06750_cV;
    }

    public void g(MutableBoolean mutableBoolean) {
        if (this.ceL.aSw() == C05284_gb.TEXT) {
            this.ceL.bC(180, C06750_cV.a(this.ceL).booleanValue() ? 2 : 1);
            this.ceL.mz().setSize(180.0f, C06750_cV.a(this.ceL).booleanValue() ? 46.0f : 23.0f);
        } else {
            this.ceL.mz().setSize(130.0f, C06750_cV.a(this.ceL).booleanValue() ? 60.0f : 30.0f);
            this.ceL.getGraphicModeSettings().js().setValue(Float.valueOf(C06750_cV.a(this.ceL).booleanValue() ? 0.5f : 1.0f));
        }
        if (mutableBoolean != null) {
            this.ceL.refreshSettingsPage();
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}


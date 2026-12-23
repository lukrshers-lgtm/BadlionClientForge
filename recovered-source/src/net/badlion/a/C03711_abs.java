/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C03710_abr;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C03711_abs
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C03710_abr aUU;

    C03711_abs(C03710_abr c03710_abr) {
        this.aUU = c03710_abr;
    }

    public void g(MutableBoolean mutableBoolean) {
        this.aUU.reloadTextures();
        C05125_db.minecraft.Vh();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}


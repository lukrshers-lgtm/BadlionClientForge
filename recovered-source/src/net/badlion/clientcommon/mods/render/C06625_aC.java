/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C01343_At;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.C06624_aB;
import net.badlion.clientcommon.util.C06942_ab;

class C06625_aC
implements C01343_At.N02094_a {
    final /* synthetic */ C06624_aB cbz;

    C06625_aC(C06624_aB c06624_aB) {
        this.cbz = c06624_aB;
    }

    @Override
    public void onClick() {
        C05125_db.minecraft.UQ().f(C06942_ab.b("Test", C02489_WZ.BLUE, 2));
    }
}


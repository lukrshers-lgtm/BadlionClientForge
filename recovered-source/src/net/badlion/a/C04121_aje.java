/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07049_cx;

class C04121_aje
implements C07049_cx<String[]> {
    C04121_aje() {
    }

    public void o(String[] stringArray) {
        C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aCx();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.o((String[])object);
    }
}


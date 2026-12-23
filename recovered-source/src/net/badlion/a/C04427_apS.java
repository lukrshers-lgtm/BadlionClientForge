/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04086_aiw;
import net.badlion.a.C04087_aix;
import net.badlion.a.C04426_apR;
import net.badlion.a.C05125_db;

final class C04427_apS
implements Runnable {
    C04427_apS() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        try {
            String string = C05125_db.iR.toJson((Object)new C04086_aiw(C05125_db.minecraft.lT().getPlayerUUID()));
            C04426_apR.access$000().info("Checking bingo request: '" + string + "'");
            String string2 = C05125_db.getInstance().getWrapper().getHypixelData(string);
            C04426_apR.access$000().info("Checking bingo response: '" + string2 + "'");
            C04087_aix c04087_aix = (C04087_aix)C05125_db.iR.fromJson(string2, C04087_aix.class);
            if (!c04087_aix.success) {
                C04426_apR.access$000().warn("Error checking skyblock item prices");
            } else {
                C04426_apR.aVC().set(c04087_aix);
            }
        }
        finally {
            C04426_apR.fU(false);
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02374_UQ;
import net.badlion.a.C02525_XI;
import net.badlion.a.C02540_XX;
import net.badlion.a.C04865_axg;
import net.badlion.a.C04875_axq;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C04876_axr
extends C04875_axq {
    private final C02525_XI bVM = new C02525_XI();

    public C04876_axr(C04865_axg c04865_axg) {
        super(c04865_axg, "Find Stronghold", C06391_a.TICK_EVENT);
    }

    @Override
    protected void f(Event event) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        this.bVM.Q((int)Math.floor(c02374_UQ.lO()), (int)Math.floor(c02374_UQ.lP() - 0.5), (int)Math.floor(c02374_UQ.lQ()));
        C02540_XX c02540_XX = c02374_UQ.kA().k(this.bVM).alX();
        if (c02540_XX == null) {
            return;
        }
        String string = c02540_XX.akZ().substring(10);
        if (string.equals("stonebrick") || string.equals("stone_brick_stairs") || string.equals("monster_egg") || string.equals("end_portal_frame")) {
            this.complete();
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02444_Vh;
import net.badlion.a.C04865_axg;
import net.badlion.a.C04875_axq;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C04874_axp
extends C04875_axq {
    private final String itemName;
    private final int count;

    public C04874_axp(C04865_axg c04865_axg, String string, String string2, int n) {
        super(c04865_axg, string, C06391_a.TICK_EVENT);
        this.itemName = string2;
        this.count = n;
    }

    @Override
    protected void f(Event event) {
        for (C02444_Vh c02444_Vh : C05125_db.minecraft.UQ().YN().getContents()) {
            if (c02444_Vh.getStackSize() < this.count || !this.itemName.equals(c02444_Vh.aaG())) continue;
            this.complete();
            return;
        }
    }
}


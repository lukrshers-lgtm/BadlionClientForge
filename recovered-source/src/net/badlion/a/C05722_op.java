/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.C01343_At;
import net.badlion.a.C03891_afM;
import net.badlion.a.C05125_db;
import net.badlion.a.C05720_on;

class C05722_op
implements C01343_At.N02094_a {
    final /* synthetic */ Map.Entry HQ;
    final /* synthetic */ C05720_on HP;

    C05722_op(C05720_on c05720_on, Map.Entry entry) {
        this.HP = c05720_on;
        this.HQ = entry;
    }

    @Override
    public void onClick() {
        this.HP.close();
        C05125_db.getInstance().getWrapper().getActiveModProfile().getQuickPlay().eQ(true);
        C05125_db.minecraft.UQ().dP(((C03891_afM)this.HQ.getValue()).ayd());
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06935_aU;

public class C03682_abP
extends C02615_Yt {
    public C03682_abP() {
        super(C01883_LC.cW("TcpNoDelay"), C01883_LC.cW("Send packets to servers faster (1.7 only)"), true, new C02618_Yw[0]);
        this.setForceEnabled(true);
        this.setForceReason(C01883_LC.cW("Optimized TCP delay is always enabled by default!"));
        this.forceAddMod = C05125_db.getInstance().fr().is1_7();
        this.forceNoLiteIcon = true;
    }

    @Override
    public void init() {
        this.iconDimension = new C06935_aU(92, 90);
        this.offsetX = -1;
        super.init();
    }
}


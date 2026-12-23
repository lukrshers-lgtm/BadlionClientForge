/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06935_aU;

public class C04642_atV
extends C02615_Yt {
    public C04642_atV() {
        super(C01883_LC.cW("Clan Wars"), C01883_LC.cW("Toggles the GommeHD Clan Wars overlay"), false, new C02618_Yw[0]);
        this.iconDimension = new C06935_aU(118, 119);
        this.hasModOptions = false;
    }

    @Override
    public void init() {
        this.offsetX = -2;
        super.init();
    }

    @Override
    public void reset() {
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
        super.onEvent(event);
    }
}


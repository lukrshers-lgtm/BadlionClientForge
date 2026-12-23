/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05162_eL
extends Event {
    private final C02554_Xl qx;
    private final C02541_XY qy;
    private final C02541_XY qz;

    public C05162_eL(C02554_Xl c02554_Xl, C02541_XY c02541_XY, C02541_XY c02541_XY2) {
        super(C06391_a.BLOCK_CHANGE);
        this.qx = c02554_Xl;
        this.qy = c02541_XY;
        this.qz = c02541_XY2;
    }

    public C02554_Xl kx() {
        return this.qx;
    }

    public C02541_XY ky() {
        return this.qy;
    }

    public C02541_XY kz() {
        return this.qz;
    }
}


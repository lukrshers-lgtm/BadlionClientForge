/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02515_Wz;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05210_fG
extends Event {
    private final C02515_Wz rr;

    public C05210_fG(C02515_Wz c02515_Wz) {
        super(C06391_a.SCORE_BOARD_UPDATE_EVENT);
        this.rr = c02515_Wz;
    }

    public C02515_Wz ly() {
        return this.rr;
    }
}


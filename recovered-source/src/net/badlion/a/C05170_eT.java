/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02554_Xl;
import net.badlion.a.RenderDirection;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05170_eT
extends Event {
    private final C02554_Xl blockPos;
    private final RenderDirection facing;

    public C05170_eT(C02554_Xl c02554_Xl, RenderDirection renderDirection) {
        super(C06391_a.DAMAGE_BLOCK);
        this.blockPos = c02554_Xl;
        this.facing = renderDirection;
    }

    public C02554_Xl kx() {
        return this.blockPos;
    }

    public RenderDirection kJ() {
        return this.facing;
    }
}


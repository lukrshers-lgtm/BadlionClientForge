/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02442_Vf;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02599_Yd;
import net.badlion.a.RenderDirection;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05163_eM
extends Event {
    private final C02599_Yd qA;
    private final C02554_Xl qB;
    private final C02442_Vf qC;
    private final int qD;

    public C05163_eM(C02599_Yd c02599_Yd, C02554_Xl c02554_Xl, C02442_Vf c02442_Vf, int n) {
        super(C06391_a.BLOCK_PLACE);
        this.qA = c02599_Yd;
        this.qB = c02554_Xl;
        this.qC = c02442_Vf;
        this.qD = n;
    }

    public C02599_Yd kA() {
        return this.qA;
    }

    public C02554_Xl kB() {
        return this.qB;
    }

    public C02442_Vf kC() {
        return this.qC;
    }

    public RenderDirection kD() {
        return RenderDirection.values()[this.qD];
    }
}


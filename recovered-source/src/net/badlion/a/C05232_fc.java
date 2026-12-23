/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05232_fc
extends Event {
    private int qO;
    private char character;

    public C05232_fc(char c2, int n) {
        super(C06391_a.GUI_KEY_PRESS);
        this.qO = n;
        this.character = c2;
    }

    public char kN() {
        return this.character;
    }

    public int kO() {
        return this.qO;
    }
}


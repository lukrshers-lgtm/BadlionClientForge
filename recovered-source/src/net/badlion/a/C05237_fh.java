/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05237_fh
extends Event {
    private final String gameType;

    public C05237_fh(String string) {
        super(C06391_a.HYPIXEL_GAME_START);
        this.gameType = string;
    }

    public String kP() {
        return this.gameType;
    }
}


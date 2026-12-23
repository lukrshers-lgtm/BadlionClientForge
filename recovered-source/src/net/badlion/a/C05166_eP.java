/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05166_eP
extends Event {
    private String qH;

    public C05166_eP(String string) {
        super(C06391_a.CHAT_SENT);
        this.qH = string;
    }

    public String kH() {
        return this.qH;
    }

    public void am(String string) {
        this.qH = string;
    }

    public boolean ku() {
        return this.isCancelled() || this.qH == null || this.qH.trim().isEmpty();
    }
}


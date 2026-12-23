/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02418_VH;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05211_fH
extends Event {
    private final C02418_VH rs;

    public C05211_fH(C02418_VH c02418_VH) {
        super(C06391_a.SERVER_CONNECT);
        this.rs = c02418_VH;
    }

    public C02418_VH lz() {
        return this.rs;
    }
}


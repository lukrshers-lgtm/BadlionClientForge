/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05213_fJ
extends Event {
    private String serverName;
    private int port;

    public C05213_fJ(String string, int n) {
        super(C06391_a.SERVER_JOIN);
        this.serverName = string;
        this.port = n;
    }

    public String getServerName() {
        return this.serverName;
    }

    public int getPort() {
        return this.port;
    }

    public void setPort(int n) {
        this.port = n;
    }
}


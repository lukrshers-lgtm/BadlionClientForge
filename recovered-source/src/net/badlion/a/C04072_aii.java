/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03958_aga;

public class C04072_aii {
    private final long timestamp;
    private final C03958_aga bgL;

    public C04072_aii(long l, C03958_aga c03958_aga) {
        this.timestamp = l;
        this.bgL = c03958_aga;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public C03958_aga aCk() {
        return this.bgL;
    }

    public String toString() {
        return "ReplayPacket(timestamp=" + this.timestamp + ", packet=" + this.bgL + ')';
    }
}


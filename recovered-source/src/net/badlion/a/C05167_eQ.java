/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05167_eQ
extends Event {
    private final int x;
    private final int z;

    public C05167_eQ(int n, int n2) {
        super(C06391_a.CHUNK_LOAD);
        this.x = n;
        this.z = n2;
    }

    public int getX() {
        return this.x;
    }

    public int getZ() {
        return this.z;
    }
}


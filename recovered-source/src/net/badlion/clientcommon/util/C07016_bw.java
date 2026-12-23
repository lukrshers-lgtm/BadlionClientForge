/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.TreeMap;

final class C07016_bw
extends TreeMap<Long, String> {
    C07016_bw() {
        this.put(1000L, "k");
        this.put(1000000L, "M");
        this.put(1000000000L, "B");
        this.put(1000000000000L, "T");
        this.put(1000000000000000L, "Q");
    }
}


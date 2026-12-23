/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.clientcommon.util.C07038_cm;

public enum C04244_alv {
    LEGAL_MAP,
    HYPIXEL,
    CUSTOM;


    public String toString() {
        return C07038_cm.toTitleCase(this.name().replace("_", " "));
    }
}


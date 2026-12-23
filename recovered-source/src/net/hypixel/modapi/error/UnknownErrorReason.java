/*
 * Decompiled with CFR 0.152.
 */
package net.hypixel.modapi.error;

import net.hypixel.modapi.error.ErrorReason;

public class UnknownErrorReason
implements ErrorReason {
    private final int id;

    UnknownErrorReason(int n) {
        this.id = n;
    }

    @Override
    public int getId() {
        return this.id;
    }

    public String toString() {
        return "UnknownErrorReason{id=" + this.id + '}';
    }
}


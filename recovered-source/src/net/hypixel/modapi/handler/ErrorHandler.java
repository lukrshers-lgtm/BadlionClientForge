/*
 * Decompiled with CFR 0.152.
 */
package net.hypixel.modapi.handler;

import net.hypixel.modapi.error.ErrorReason;

@FunctionalInterface
public interface ErrorHandler {
    public void onError(ErrorReason var1);
}


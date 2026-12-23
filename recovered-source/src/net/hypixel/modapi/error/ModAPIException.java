/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 */
package net.hypixel.modapi.error;

import net.hypixel.modapi.error.ErrorReason;
import org.jetbrains.annotations.ApiStatus;

public class ModAPIException
extends RuntimeException {
    private final String identifier;
    private final ErrorReason reason;

    @ApiStatus.Internal
    public ModAPIException(String string, ErrorReason errorReason) {
        super(String.format("Received error response '%s' from packet '%s'", errorReason, string));
        this.identifier = string;
        this.reason = errorReason;
    }

    public String getIdentifier() {
        return this.identifier;
    }

    public ErrorReason getReason() {
        return this.reason;
    }

    @Override
    public String toString() {
        return "ModAPIException{identifier='" + this.identifier + '\'' + ", reason=" + this.reason + "} " + super.toString();
    }
}


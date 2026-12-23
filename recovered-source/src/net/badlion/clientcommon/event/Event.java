/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.event;

import net.badlion.a.C02746_aBQ;
import net.badlion.clientcommon.event.C06391_a;

@C02746_aBQ
public class Event {
    private final C06391_a eventType;
    private boolean cancelled;

    public Event(C06391_a c06391_a) {
        this.eventType = c06391_a;
    }

    public C06391_a getEventType() {
        return this.eventType;
    }

    public boolean isCancelled() {
        return this.cancelled;
    }

    public void setCancelled(boolean bl) {
        this.cancelled = bl;
    }
}


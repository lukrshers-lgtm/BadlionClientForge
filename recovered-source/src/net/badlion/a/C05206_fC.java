/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05125_db;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05206_fC
extends Event {
    public C05206_fC() {
        super(C06391_a.RENDER_GAME);
    }

    public boolean lw() {
        return C05125_db.getInstance().fD().isOpen();
    }
}


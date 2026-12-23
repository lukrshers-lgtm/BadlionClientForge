/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05125_db;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05228_fY
extends Event {
    private final float rO = C05125_db.minecraft.US().akf();

    public C05228_fY() {
        super(C06391_a.WORLD_RENDER);
    }

    public float lY() {
        return this.rO;
    }
}


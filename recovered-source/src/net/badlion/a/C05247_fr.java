/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05125_db;
import net.badlion.a.C06227_yQ;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05247_fr
extends Event {
    private int hn = C06227_yQ.aD(C05125_db.minecraft.kY());
    private int ho = C06227_yQ.aE(C05125_db.minecraft.UH() - C05125_db.minecraft.kZ());

    public C05247_fr() {
        super(C06391_a.MOUSE_EVENT);
    }

    public int kY() {
        return this.hn;
    }

    public int kZ() {
        return this.ho;
    }
}


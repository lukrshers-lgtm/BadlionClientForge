/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C05125_db;
import net.badlion.a.C05966_tU;

public abstract class C06031_ug<T>
extends C05966_tU {
    protected T value;

    public C06031_ug(String string, T t) {
        super(string, C01883_LC.b("Cancel", new Object[0]), C01883_LC.b("Save", new Object[0]));
        this.value = t;
        this.setup();
    }

    @Override
    public void close(boolean bl) {
        super.close(bl);
        C05125_db.minecraft.k((C02508_Ws)null);
    }

    @Override
    public void wL() {
        super.wL();
        this.save();
    }

    public abstract void save();
}


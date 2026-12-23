/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.util.Recycler
 *  io.netty.util.Recycler$Handle
 */
package net.badlion.a;

import io.netty.util.Recycler;
import net.badlion.a.C05082_cl;
import net.badlion.clientcommon.util.C06980_bM;
import net.minecraft.entity.DataWatcher;

public class C05081_ck
extends DataWatcher.WatchableObject
implements C06980_bM {
    private static final Recycler<C05081_ck> gX = new C05082_cl();
    private final Recycler.Handle gY;

    public C05081_ck(Recycler.Handle handle) {
        super(-1, -1, null);
        this.gY = handle;
    }

    @Override
    public void recycle() {
        gX.recycle((Object)this, this.gY);
    }

    public static C05081_ck a(int n, int n2, Object object) {
        C05081_ck c05081_ck = (C05081_ck)gX.get();
        c05081_ck.objectType = n;
        c05081_ck.dataValueId = n2;
        c05081_ck.watchedObject = object;
        c05081_ck.watched = true;
        return c05081_ck;
    }
}


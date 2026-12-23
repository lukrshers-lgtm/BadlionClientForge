/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.util.Recycler
 *  io.netty.util.Recycler$Handle
 */
package net.badlion.a;

import io.netty.util.Recycler;
import net.badlion.a.C05081_ck;

final class C05082_cl
extends Recycler<C05081_ck> {
    C05082_cl() {
    }

    protected C05081_ck a(Recycler.Handle handle) {
        return new C05081_ck(handle);
    }

    protected /* synthetic */ Object newObject(Recycler.Handle handle) {
        return this.a(handle);
    }
}


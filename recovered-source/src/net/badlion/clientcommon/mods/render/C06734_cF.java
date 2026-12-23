/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.clientcommon.mods.render.C06731_cC;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C06734_cF
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C06731_cC cel;

    C06734_cF(C06731_cC c06731_cC) {
        this.cel = c06731_cC;
    }

    public void g(MutableBoolean mutableBoolean) {
        C06731_cC.a(this.cel, mutableBoolean.booleanValue());
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}


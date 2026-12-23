/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.badlion.a;

import com.google.common.collect.Lists;
import java.util.List;
import net.badlion.a.C05010_bS;
import net.minecraft.client.renderer.ChunkRenderContainer;

public abstract class C05005_bN
extends ChunkRenderContainer {
    protected List<C05010_bS> gD = Lists.newArrayListWithCapacity((int)17424);

    @Override
    public void initialize(double d2, double d3, double d4) {
        super.initialize(d2, d3, d4);
        this.gD.clear();
    }

    public void a(C05010_bS c05010_bS) {
        this.gD.add(c05010_bS);
    }

    public abstract void ee();
}


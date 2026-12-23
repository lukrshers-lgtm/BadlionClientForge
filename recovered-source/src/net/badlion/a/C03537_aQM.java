/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03535_aQK;
import net.minecraft.world.WorldProvider;

class C03537_aQM
extends WorldProvider {
    final /* synthetic */ C03535_aQK cXG;

    C03537_aQM(C03535_aQK c03535_aQK) {
        this.cXG = c03535_aQK;
    }

    @Override
    public String getDimensionName() {
        return "Schematic";
    }

    @Override
    public String getInternalNameSuffix() {
        return "_schematic";
    }
}


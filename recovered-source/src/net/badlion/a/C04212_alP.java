/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04205_alI;
import net.badlion.a.C04214_alR;
import net.badlion.a.C04277_amb;

public class C04212_alP
extends C04214_alR {
    private final C04277_amb bwB;

    public C04212_alP(C04277_amb c04277_amb) {
        this.bwB = c04277_amb;
    }

    @Override
    public void g(C04205_alI c04205_alI) {
        c04205_alI.getComponents().add(this.bwB);
    }

    @Override
    public void h(C04205_alI c04205_alI) {
        c04205_alI.getComponents().remove(this.bwB);
    }
}


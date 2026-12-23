/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import net.badlion.a.C01712_Hr;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03935_agD;
import net.badlion.a.C03989_ahE;
import net.badlion.a.C03990_ahF;
import net.badlion.a.C06031_ug;
import net.badlion.a.C06310_zu;

public class C06032_uh
extends C06031_ug<C03989_ahE> {
    protected float Ow;
    protected C03935_agD OL;
    protected C03990_ahF OM;
    protected C01712_Hr Ox;
    protected C01712_Hr Oy;

    public C06032_uh(String string, float f2, C03935_agD c03935_agD, C03990_ahF c03990_ahF, C03989_ahE c03989_ahE) {
        super(string, c03989_ahE);
        this.Ow = f2;
        this.OL = c03935_agD;
        this.OM = c03990_ahF;
    }

    @Override
    public Collection<C06310_zu<?>> wI() {
        this.Ox = ((C01712_Hr)((C01712_Hr)((C01712_Hr)((C01712_Hr)new C01712_Hr(C01883_LC.b("Minutes", new Object[0]), null).bT("replay-edit-popup-entry")).aM(1.0f)).D(0.0f, (float)((int)this.Ow) / 60.0f)).aN((int)(((C03989_ahE)this.value).getTime() / 60000L))).a(new DecimalFormat("0"));
        return new ArrayList(Arrays.asList(this.Ox, this.Oy = ((C01712_Hr)((C01712_Hr)((C01712_Hr)((C01712_Hr)new C01712_Hr(C01883_LC.b("Seconds", new Object[0]), null).bT("replay-edit-popup-entry")).aM(0.1f)).D(0.0f, 60.0f)).aN((float)((C03989_ahE)this.value).getTime() / 1000.0f % 60.0f)).a(new DecimalFormat("0.0"))));
    }

    @Override
    public void save() {
        long l = (int)this.Ox.getValue() * 60000 + (int)(this.Oy.getValue() * 1000.0f);
        this.OL.a(this.OM, (C03989_ahE)this.value, l);
    }
}


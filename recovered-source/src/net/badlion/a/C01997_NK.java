/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01994_NH;
import net.badlion.a.C02105_PM;

public abstract class C01997_NK
extends C01994_NH {
    protected final List<C02105_PM> aCF = new ArrayList<C02105_PM>();
    protected final int animationSpeed;
    protected int aCG;

    public C01997_NK(int n) {
        super(false);
        this.animationSpeed = n;
    }

    @Override
    public void tick() {
        if (this.aCk > 0 && this.aCk % this.animationSpeed == 0) {
            ++this.aCG;
            if (this.aCG >= this.aCF.size()) {
                this.aCG = 0;
            }
        }
        C02105_PM c02105_PM = this.aCF.get(this.aCG);
        C01994_NH.a(c02105_PM, this.aCn);
        super.tick();
    }
}


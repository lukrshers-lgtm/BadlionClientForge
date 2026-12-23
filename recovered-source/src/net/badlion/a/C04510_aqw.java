/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04495_aqh;
import net.badlion.a.C04496_aqi;
import net.badlion.a.C05125_db;

public class C04510_aqw
extends C04496_aqi {
    private List<String> bOz = null;
    private boolean bOA = false;

    public C04510_aqw(C04495_aqh c04495_aqh) {
        super(c04495_aqh);
    }

    @Override
    public void end() {
        if (this.bOz != null) {
            C05125_db.iW.y(1.0 / this.aWe().bOb, 1.0 / this.aWe().bOc, 1.0 / this.aWe().bOd);
            this.bNT.aWg().a((int)((double)this.aWs().kY() * this.aWe().bOb), (int)((double)this.aWs().kZ() * this.aWe().bOc), this.bOz);
            C05125_db.iW.y(this.aWe().bOb, this.aWe().bOc, this.aWe().bOd);
            this.bOz = null;
            if (this.bOA) {
                this.bOA = false;
                C04083_ait.bhn.aHg();
            }
        }
    }

    public void au(List<String> list) {
        this.bOz = list;
    }

    public void c(List<String> list, boolean bl) {
        this.bOz = list;
        this.bOA = bl;
    }
}


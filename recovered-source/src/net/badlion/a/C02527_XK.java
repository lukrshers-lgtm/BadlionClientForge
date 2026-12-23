/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.AbstractIterator
 */
package net.badlion.a;

import com.google.common.collect.AbstractIterator;
import net.badlion.a.C02525_XI;
import net.badlion.a.C02526_XJ;

class C02527_XK
extends AbstractIterator<C02525_XI> {
    private boolean first = true;
    private int aPH;
    private int aPI;
    private int aPJ;
    final /* synthetic */ C02526_XJ aPK;

    C02527_XK(C02526_XJ c02526_XJ) {
        this.aPK = c02526_XJ;
    }

    protected C02525_XI aki() {
        if (this.first) {
            this.first = false;
            this.aPH = this.aPK.aPB;
            this.aPI = this.aPK.aPC;
            this.aPJ = this.aPK.aPD;
            return new C02525_XI(this.aPK.aPB, this.aPK.aPC, this.aPK.aPD);
        }
        if (this.aPH == this.aPK.aPE && this.aPI == this.aPK.aPF && this.aPJ == this.aPK.aPG) {
            return (C02525_XI)this.endOfData();
        }
        if (this.aPH < this.aPK.aPE) {
            ++this.aPH;
        } else if (this.aPI < this.aPK.aPF) {
            this.aPH = this.aPK.aPB;
            ++this.aPI;
        } else if (this.aPJ < this.aPK.aPG) {
            this.aPH = this.aPK.aPB;
            this.aPI = this.aPK.aPC;
            ++this.aPJ;
        }
        return new C02525_XI(this.aPH, this.aPI, this.aPJ);
    }

    protected /* synthetic */ Object computeNext() {
        return this.aki();
    }
}


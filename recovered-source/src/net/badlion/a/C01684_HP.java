/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01729_IH;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06067_vP;

public class C01684_HP
extends C01729_IH<C01684_HP> {
    private final C06067_vP ajS;
    private final C06067_vP.N07457_a ajT;

    public C01684_HP(C06067_vP c06067_vP) {
        super(C05272_gP.xq, "- " + C01883_LC.b("No Schematic", new Object[0]) + " -");
        this.ajS = c06067_vP;
        this.ajT = null;
        this.bT("schematica-menu-schematica-element-container");
    }

    public C01684_HP(C06067_vP c06067_vP, C06067_vP.N07457_a n07457_a) {
        super(C05272_gP.xq, n07457_a.getDisplayName());
        this.ajS = c06067_vP;
        this.ajT = n07457_a;
        this.bT("schematica-menu-schematica-element-container");
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (this.H(n, n2)) {
            this.ajS.QA = this.ajT;
            return true;
        }
        return false;
    }
}


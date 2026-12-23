/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04112_ajV;
import net.badlion.a.C04114_ajX;
import net.badlion.a.C04617_asx;

public abstract class C04417_apI
extends C04112_ajV {
    protected C04417_apI(String string, C04114_ajX c04114_ajX) {
        super(string, c04114_ajX);
    }

    @Override
    protected boolean f(C04083_ait c04083_ait) {
        C04617_asx c04617_asx = C04617_asx.getCurrentLocation();
        if (c04617_asx == C04617_asx.OUBLIETTE || c04617_asx == C04617_asx.STILLGORE_CHATEAU || c04617_asx == C04617_asx.FAIRYLOSPHER_TOWER) {
            return true;
        }
        return !c04083_ait.hideHealthBarInRift.isTrue() || !C04617_asx.isInTheRift();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Health Bar", new Object[0]);
    }
}


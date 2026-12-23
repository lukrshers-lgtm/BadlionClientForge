/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05125_db;
import net.badlion.a.C05333_hX;
import net.badlion.clientcommon.util.C07040_co;

class C05394_if
implements C07040_co<Boolean> {
    final /* synthetic */ C05333_hX AL;

    C05394_if(C05333_hX c05333_hX) {
        this.AL = c05333_hX;
    }

    public Boolean oX() {
        return this.AL.pk() == C05125_db.getInstance().fI().zX().cD("Transparent");
    }

    @Override
    public /* synthetic */ Object get() {
        return this.oX();
    }
}


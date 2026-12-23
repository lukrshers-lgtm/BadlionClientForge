/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05125_db;
import net.badlion.a.C06172_xO;
import net.badlion.clientcommon.util.C07040_co;

class C06174_xQ
implements C07040_co<Boolean> {
    final /* synthetic */ C06172_xO So;

    C06174_xQ(C06172_xO c06172_xO) {
        this.So = c06172_xO;
    }

    public Boolean oX() {
        return this.So.zs() == C05125_db.getInstance().fI().zX().cD("Transparent");
    }

    @Override
    public /* synthetic */ Object get() {
        return this.oX();
    }
}


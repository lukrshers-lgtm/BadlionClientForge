/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01554_Es;
import net.badlion.a.C05125_db;
import net.badlion.a.C05691_oK;
import net.badlion.a.C05698_oR;
import net.badlion.a.C06108_wD;

public class C05704_oX
extends C06108_wD {
    public C05704_oX() {
        this.aT(false);
    }

    @Override
    protected C01554_Es<?> sM() {
        return new C05698_oR(false);
    }

    @Override
    protected void open() {
        if (C05125_db.getInstance().fu().hz().isTrue()) {
            C05125_db.getInstance().fI().a(C05691_oK.class, false);
        }
        super.open();
    }

    @Override
    public void close(boolean bl) {
        super.close(bl);
        C05125_db.getInstance().fI().o(C05691_oK.class);
    }
}


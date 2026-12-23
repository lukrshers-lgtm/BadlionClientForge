/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01554_Es;
import net.badlion.a.C05125_db;
import net.badlion.a.C05691_oK;
import net.badlion.a.C05698_oR;
import net.badlion.a.C05812_qZ;

public class C05703_oW
extends C05812_qZ {
    public C05703_oW() {
        this.aT(false);
    }

    @Override
    public C01554_Es<?> rJ() {
        return new C05698_oR(false);
    }

    @Override
    protected String sD() {
        return "skyblock-lite-profile-center-menu-center-main";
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


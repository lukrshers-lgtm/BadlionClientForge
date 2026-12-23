/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02027_No;
import net.badlion.a.C02028_Np;
import net.badlion.a.C05125_db;

public class C02033_Nu {
    private final String name;

    public C02033_Nu(String string) {
        this.name = string;
    }

    public void dn(boolean bl) {
        C05125_db.getInstance().fn().a(C02027_No.CLIENT_SKYBLOCK_EVENT, new C02028_Np().d("name", this.name).d("value", bl ? "enabled" : "disabled").Qr());
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02744_aBO;
import net.badlion.a.C05125_db;

@C02744_aBO
public class C05139_dp {
    private Integer fps1Minute = C05125_db.getInstance().fq().bBs();
    private Integer fps5Minutes = C05125_db.getInstance().fq().bBt();
    private Integer fps15Minutes = C05125_db.getInstance().fq().bBu();
    private boolean focused;

    public C05139_dp() {
    }

    public C05139_dp(boolean bl) {
        this();
        this.focused = bl;
    }
}


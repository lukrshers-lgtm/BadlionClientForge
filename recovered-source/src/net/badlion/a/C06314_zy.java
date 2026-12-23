/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01331_Ah;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01917_Lk;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;

public class C06314_zy
extends C01331_Ah<C06314_zy> {
    private C02797_aCO Wt = C01917_Lk.ard;

    public C06314_zy(String string) {
        super(string);
        this.bA(true);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        C05125_db.jv.LK();
        C05125_db.jv.LL();
        super.a(c01739_IR);
        C05125_db.jv.LM();
        C05125_db.jv.LN();
        C05125_db.jv.a(2.0f, 1.3f, this.Wt);
    }

    public C06314_zy g(C02797_aCO c02797_aCO) {
        this.Wt = c02797_aCO;
        return this;
    }
}


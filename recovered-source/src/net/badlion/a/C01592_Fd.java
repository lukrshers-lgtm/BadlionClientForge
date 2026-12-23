/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01325_Ab;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01888_LH;
import net.badlion.a.C02795_aCM;

public class C01592_Fd
extends C01325_Ab<C01592_Fd> {
    private final C02795_aCM borderStyle;

    public C01592_Fd(C02795_aCM c02795_aCM) {
        this.borderStyle = c02795_aCM;
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        super.a(c01739_IR);
        C01888_LH.a(Math.round(this.x), Math.round(this.x + this.width), Math.round(this.y), Math.round(this.y + this.height), this.borderStyle);
    }
}


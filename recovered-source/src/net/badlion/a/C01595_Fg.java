/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01593_Fe;
import net.badlion.a.C05295_gm;
import net.badlion.a.C06310_zu;

public class C01595_Fg<T extends C01595_Fg<?>>
extends C01325_Ab<T> {
    private final C01593_Fe afK;

    public C01595_Fg(String string, C05295_gm c05295_gm, String string2) {
        this("", string, c05295_gm, string2);
    }

    public C01595_Fg(String string, String string2, C05295_gm c05295_gm, String string3) {
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = ((C01331_Ah)new C01331_Ah(string2).bT("transparent-text-keybind-element-text")).bT(string + "-text");
        this.afK = (C01593_Fe)((C01593_Fe)new C01593_Fe(c05295_gm, string3).bT("transparent-text-keybind-element-input")).bT(string + "-input");
        c06310_zuArray[1] = this.afK;
        ((C01595_Fg)this.bT("transparent-text-keybind-element")).d(c06310_zuArray);
    }

    public C01593_Fe Ex() {
        return this.afK;
    }
}


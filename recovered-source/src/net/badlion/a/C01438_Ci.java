/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C06310_zu;

public class C01438_Ci
extends C06310_zu<C01438_Ci> {
    private final boolean aan;
    private boolean selected = false;
    private boolean Hx = false;
    private final C01328_Ae<?> CF;
    private final C01331_Ah<?> CG;

    public C01438_Ci(boolean bl, String string, String string2) {
        this.aan = bl;
        this.c(C01856_Kc.RENDER);
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        this.CF = ((C01328_Ae)new C01328_Ae(string2).bT("cosmetic-wheel-icon")).bx(true);
        c06310_zuArray[0] = this.CF;
        this.CG = (C01331_Ah)((C01331_Ah)new C01331_Ah(string).bT("cosmetic-wheel-name")).P(true);
        c06310_zuArray[1] = this.CG;
        ((C01438_Ci)this.bT("cosmetic-wheel-element")).d(c06310_zuArray);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        super.a(c01739_IR);
        if (this.Hx || this.selected) {
            if (!this.CG.getClasses().contains("cosmetic-wheel-hovered")) {
                if (this.aan) {
                    this.CF.bT("cosmetic-wheel-hovered");
                    this.CF.nx();
                }
                this.CG.bT("cosmetic-wheel-hovered");
                this.CG.nx();
            }
        } else if (this.CG.getClasses().contains("cosmetic-wheel-hovered")) {
            if (this.aan) {
                this.CF.bU("cosmetic-wheel-hovered");
                this.CF.nx();
            }
            this.CG.bU("cosmetic-wheel-hovered");
            this.CG.nx();
        }
    }

    public C01328_Ae<?> Ca() {
        return this.CF;
    }

    public C01331_Ah<?> Ce() {
        return this.CG;
    }

    public void bv(boolean bl) {
        this.Hx = bl;
    }

    public void setSelected(boolean bl) {
        this.selected = bl;
    }
}


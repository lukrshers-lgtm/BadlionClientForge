/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01311_AN;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01739_IR;
import net.badlion.clientcommon.util.C07040_co;

public class C01310_AM<T extends C01310_AM<?>>
extends C01348_Ay<T> {
    private final String ED;
    private boolean selected = false;
    private C07040_co<Boolean> YL = new C01311_AN(this);

    public C01310_AM() {
        this("");
    }

    public C01310_AM(String string) {
        this.ED = string;
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        boolean bl = this.isSelected();
        if (bl != this.selected) {
            this.selected = bl;
            if (this.selected) {
                this.bT("transparent-select-button-selected");
                this.bT(this.ED + "-selected");
            } else {
                this.bU("transparent-select-button-selected");
                this.bU(this.ED + "-selected");
            }
        }
        super.a(c01739_IR);
    }

    public T j(C07040_co<Boolean> c07040_co) {
        this.YL = c07040_co;
        return (T)this;
    }

    public boolean isSelected() {
        return this.YL.get();
    }
}


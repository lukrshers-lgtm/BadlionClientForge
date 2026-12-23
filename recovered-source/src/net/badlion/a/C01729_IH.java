/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01306_AI;
import net.badlion.a.C01739_IR;
import net.badlion.a.C05270_gN;
import net.badlion.clientcommon.util.C07040_co;

public class C01729_IH<T extends C01729_IH<?>>
extends C01306_AI<T> {
    private C07040_co<Boolean> akS = null;
    private boolean selected = false;

    public C01729_IH(String string) {
        this("", (String)null, string);
    }

    public C01729_IH(String string, String string2) {
        this("", string, string2);
    }

    public C01729_IH(C05270_gN c05270_gN, String string) {
        super("", c05270_gN, string);
    }

    public C01729_IH(String string, String string2, String string3) {
        super(string, string2, string3);
    }

    public C01729_IH(String string, C05270_gN c05270_gN, String string2) {
        super(string, c05270_gN, string2);
    }

    public C01729_IH<?> s(C07040_co<Boolean> c07040_co) {
        this.akS = c07040_co;
        return this;
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        boolean bl = this.isSelected();
        if (bl != this.selected) {
            this.selected = bl;
            if (this.selected) {
                this.bT("tab-active");
            } else {
                this.bU("tab-active");
            }
        }
        super.a(c01739_IR);
    }

    private boolean isSelected() {
        if (this.akS == null) {
            return false;
        }
        return this.akS.get();
    }
}


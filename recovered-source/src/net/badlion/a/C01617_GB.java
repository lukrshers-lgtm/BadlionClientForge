/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01328_Ae;
import net.badlion.a.C01343_At;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01618_GC;
import net.badlion.a.C01739_IR;
import net.badlion.a.C05270_gN;
import net.badlion.a.C05272_gP;
import net.badlion.clientcommon.util.C07040_co;

public class C01617_GB
extends C01348_Ay<C01617_GB> {
    private C01328_Ae<?> CF;
    private N02386_a aim;
    private C01343_At.N02094_a Yw;
    private C07040_co<Boolean> ain;

    public C01617_GB(N02386_a n02386_a) {
        C05270_gN c05270_gN;
        this.aim = n02386_a;
        this.ain = new C01618_GC(this);
        this.bT("page-button-element-page");
        switch (this.aim) {
            case BACKWARDS: {
                this.bT("page-button-element-prev");
                c05270_gN = C05272_gP.vg;
                break;
            }
            case FORWARDS: {
                this.bT("page-button-element-next");
                c05270_gN = C05272_gP.vh;
                break;
            }
            default: {
                return;
            }
        }
        this.CF = ((C01328_Ae)((C01328_Ae)new C01328_Ae(c05270_gN).bT("page-button-element-icon")).bx(true)).a(C01328_Ae.N02077_a.BOTH);
        this.y(this.CF);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        if (this.ain.get().booleanValue()) {
            if (!this.CF.getClasses().contains("page-button-element-clickable")) {
                this.CF.bU("page-button-element-unclickable");
                this.CF.bT("page-button-element-clickable");
                this.CF.nx();
            }
        } else if (!this.CF.getClasses().contains("page-button-element-unclickable")) {
            this.CF.bU("page-button-element-clickable");
            this.CF.bT("page-button-element-unclickable");
            this.CF.nx();
        }
        super.a(c01739_IR);
    }

    @Override
    public void onClick() {
        if (this.Yw != null) {
            this.Yw.onClick();
        }
    }

    public C01617_GB k(C01343_At.N02094_a n02094_a) {
        this.Yw = n02094_a;
        return this;
    }

    public C01617_GB a(N02386_a n02386_a) {
        this.aim = n02386_a;
        return this;
    }

    public C01617_GB o(C07040_co<Boolean> c07040_co) {
        this.ain = c07040_co;
        return this;
    }

    @Override
    public /* synthetic */ C01348_Ay f(C01343_At.N02094_a n02094_a) {
        return this.k(n02094_a);
    }

    public static enum N02386_a {
        FORWARDS,
        BACKWARDS;

    }
}


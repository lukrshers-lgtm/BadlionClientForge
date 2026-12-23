/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01328_Ae;
import net.badlion.a.C01343_At;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05263_gG;
import net.badlion.a.C05269_gM;
import net.badlion.a.C05270_gN;

public class C01307_AJ<T extends C01307_AJ<?>>
extends C01328_Ae<T>
implements C01343_At {
    private final C01343_At.N02094_a Yw;
    private boolean toggled;
    private boolean Yl;
    private final String YH;
    private final String YI;

    public C01307_AJ(String string, String string2, C01343_At.N02094_a n02094_a) {
        this(string, string2, false, n02094_a);
    }

    public C01307_AJ(C05270_gN c05270_gN, C05270_gN c05270_gN2, C01343_At.N02094_a n02094_a) {
        this(c05270_gN, c05270_gN2, false, n02094_a);
    }

    public C01307_AJ(String string, String string2, boolean bl, C01343_At.N02094_a n02094_a) {
        super(bl ? string2 : string);
        this.toggled = bl;
        this.YH = string;
        this.YI = string2;
        this.a(C01856_Kc.MOUSE_CLICK, C01856_Kc.MOUSE_HOVER, C01856_Kc.CURSOR_TYPE);
        this.Yw = n02094_a;
    }

    public C01307_AJ(C05270_gN c05270_gN, C05270_gN c05270_gN2, boolean bl, C01343_At.N02094_a n02094_a) {
        this(c05270_gN.nz(), c05270_gN2.nz(), bl, n02094_a);
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        if (bl) {
            this.Yl = false;
            return false;
        }
        this.Yl = this.H(n, n2);
        return this.Yl;
    }

    @Override
    protected C02797_aCO e(C01739_IR c01739_IR) {
        C05269_gM<?> c05269_gM = this.nv();
        if (this.Yl && c05269_gM.oh() != null) {
            return c05269_gM.oh();
        }
        return super.e(c01739_IR);
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (n3 == 0 && this.H(n, n2)) {
            this.onClick();
            return true;
        }
        return false;
    }

    @Override
    public void onClick() {
        this.toggled = !this.toggled;
        this.Cc();
        if (this.Yw != null) {
            this.Yw.onClick();
        }
    }

    @Override
    public C05263_gG.N06624_a B(int n, int n2) {
        if (this.H(n, n2)) {
            return C05263_gG.N06624_a.HAND;
        }
        return null;
    }

    public T bH(boolean bl) {
        this.toggled = bl;
        this.Cc();
        return (T)this;
    }

    private void Cc() {
        this.textureKey = this.toggled ? this.YI : this.YH;
    }

    public boolean BY() {
        return this.toggled;
    }
}


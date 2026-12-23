/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C01340_Aq;
import net.badlion.a.C01342_As;
import net.badlion.a.C01739_IR;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05269_gM;
import net.badlion.a.C05272_gP;
import net.badlion.clientcommon.util.C07040_co;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C01341_Ar
extends C01340_Aq<C01341_Ar> {
    private final Function<Boolean, Boolean> Ye;
    private C07040_co<Boolean> Yf;
    public boolean value;
    private final boolean Yg;
    private C07049_cx<Boolean> Ln;

    public C01341_Ar(MutableBoolean mutableBoolean) {
        this(mutableBoolean, false);
    }

    public C01341_Ar(MutableBoolean mutableBoolean, boolean bl) {
        this(new C01342_As(mutableBoolean), mutableBoolean.isTrue(), bl);
        this.bT("checkbox");
    }

    public C01341_Ar(Function<Boolean, Boolean> function, boolean bl) {
        this(function, bl, false);
    }

    public C01341_Ar(Function<Boolean, Boolean> function, boolean bl, boolean bl2) {
        this.Ye = function;
        this.value = bl;
        this.bT("checkbox");
        this.Yg = bl2;
    }

    @Override
    public void onClick() {
        boolean bl = !this.value;
        Boolean bl2 = (Boolean)this.Ye.apply((Object)bl);
        if (bl2 != null) {
            bl = bl2;
        }
        this.value = bl;
        if (this.Ln != null) {
            this.Ln.update(this.value);
        }
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        String string;
        boolean bl = this.value;
        if (this.Yf != null) {
            bl = this.Yf.get();
        }
        C05269_gM<?> c05269_gM = this.nv();
        if (!bl || this.Yg) {
            String string2 = string = this.Yg ? C05272_gP.vb.nz() : C05272_gP.uZ.nz();
            if (C05125_db.jl.md(string)) {
                C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                C05265_gI.a(this.x, this.y, this.width, this.height, string);
            }
        }
        if (bl) {
            C05265_gI.b(this.x, this.y, this.width, this.height, 5.0f, c05269_gM.getColor());
            String string3 = string = this.Yg ? C05272_gP.vc.nz() : C05272_gP.va.nz();
            if (C05125_db.jl.md(string)) {
                C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                C05265_gI.a(this.x, this.y, this.width, this.height, string);
            }
        }
    }

    public boolean getValue() {
        return this.value;
    }

    public C01341_Ar f(C07040_co<Boolean> c07040_co) {
        this.Yf = c07040_co;
        return this;
    }

    public C01341_Ar e(C07049_cx<Boolean> c07049_cx) {
        this.Ln = c07049_cx;
        return this;
    }
}


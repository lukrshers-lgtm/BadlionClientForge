/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C01512_EC;
import net.badlion.a.C01570_FH;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02588_YS;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07040_co;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C02667_Zs
extends C02584_YO<C02667_Zs, String> {
    private final String text;
    private final C07049_cx<String> Ln;
    private MutableBoolean aSo;
    private C07049_cx<Boolean> ago;
    private C07049_cx<String> aeC;
    private C07040_co<C01512_EC> aSD;

    public C02667_Zs(String string, String string2, String string3, C07049_cx<String> c07049_cx) {
        super(string, string2);
        this.text = string3;
        this.Ln = c07049_cx;
    }

    public C02667_Zs(String string, String string2, C07049_cx<String> c07049_cx) {
        super(string);
        this.text = string2;
        this.Ln = c07049_cx;
    }

    public String getText() {
        return this.text;
    }

    public C07049_cx<String> Dw() {
        return this.Ln;
    }

    @Override
    public C06310_zu<C01570_FH> a(C02588_YS c02588_YS, C02613_Yr c02613_Yr, float f2) {
        return c02588_YS.a(this, c02613_Yr, f2);
    }

    public C02667_Zs R(MutableBoolean mutableBoolean) {
        this.aSo = mutableBoolean;
        return this;
    }

    public C02667_Zs O(C07049_cx<Boolean> c07049_cx) {
        this.ago = c07049_cx;
        return this;
    }

    public MutableBoolean aoD() {
        return this.aSo;
    }

    public C07049_cx<Boolean> aoP() {
        return this.ago;
    }

    public C02667_Zs P(C07049_cx<String> c07049_cx) {
        this.aeC = c07049_cx;
        return this;
    }

    public C07049_cx<String> aoW() {
        return this.aeC;
    }

    public void u(C07040_co<C01512_EC> c07040_co) {
        this.aSD = c07040_co;
    }

    public C07040_co<C01512_EC> aoX() {
        return this.aSD;
    }
}


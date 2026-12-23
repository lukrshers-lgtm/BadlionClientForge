/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C01570_FH;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02588_YS;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02655_Zg;
import net.badlion.a.C02656_Zh;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C02654_Zf<V>
extends C02584_YO<C02654_Zf<V>, V> {
    private final V[] values;
    private final C07049_cx<V> Ln;
    private final Function<V, String> ali;
    private final V aFC;
    private MutableBoolean aSo;
    private boolean aSp = false;
    private Float aSq = null;

    public C02654_Zf(String string, V v, V[] VArray, C07049_cx<V> c07049_cx) {
        this(string, v, VArray, c07049_cx, new C02655_Zg());
    }

    public C02654_Zf(String string, V v, V[] VArray, C07049_cx<V> c07049_cx, String string2) {
        this(string, v, VArray, c07049_cx, new C02656_Zh(), string2);
    }

    public C02654_Zf(String string, V v, V[] VArray, C07049_cx<V> c07049_cx, Function<V, String> function) {
        this(string, v, VArray, c07049_cx, function, null);
    }

    public C02654_Zf(String string, V v, V[] VArray, C07049_cx<V> c07049_cx, Function<V, String> function, String string2) {
        super(string, string2);
        this.values = VArray;
        this.Ln = c07049_cx;
        this.aFC = v;
        this.ali = function;
    }

    public Function<V, String> aoC() {
        return this.ali;
    }

    public C07049_cx<V> Dw() {
        return this.Ln;
    }

    public V TL() {
        return this.aFC;
    }

    public V[] getValues() {
        return this.values;
    }

    @Override
    public C06310_zu<C01570_FH> a(C02588_YS c02588_YS, C02613_Yr c02613_Yr, float f2) {
        return c02588_YS.a(this, c02613_Yr, f2);
    }

    public C02654_Zf<V> N(MutableBoolean mutableBoolean) {
        this.aSo = mutableBoolean;
        return this;
    }

    public MutableBoolean aoD() {
        return this.aSo;
    }

    public C02654_Zf<V> aoE() {
        this.aSp = true;
        return this;
    }

    public boolean aoF() {
        return this.aSp;
    }

    public Float aoG() {
        return this.aSq;
    }

    public C02654_Zf<V> cE(float f2) {
        this.aSq = Float.valueOf(f2);
        return this;
    }
}


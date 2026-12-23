/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C01570_FH;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02588_YS;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C02657_Zi
extends C02584_YO<C02657_Zi, MutableBoolean> {
    private final MutableBoolean aSr;
    private final C07049_cx<MutableBoolean> Ln;

    public C02657_Zi(String string, MutableBoolean mutableBoolean) {
        this(string, mutableBoolean, null);
    }

    public C02657_Zi(String string, String string2, MutableBoolean mutableBoolean) {
        super(string, string2);
        this.aSr = mutableBoolean;
        this.Ln = null;
    }

    public C02657_Zi(String string, String string2, MutableBoolean mutableBoolean, C07049_cx<MutableBoolean> c07049_cx) {
        super(string, string2);
        this.aSr = mutableBoolean;
        this.Ln = c07049_cx;
    }

    public C02657_Zi(String string, MutableBoolean mutableBoolean, C07049_cx<MutableBoolean> c07049_cx) {
        super(string);
        this.aSr = mutableBoolean;
        this.Ln = c07049_cx;
    }

    @Override
    public C06310_zu<C01570_FH> a(C02588_YS c02588_YS, C02613_Yr c02613_Yr, float f2) {
        return c02588_YS.a(this, c02613_Yr, f2);
    }

    public MutableBoolean aoH() {
        return this.aSr;
    }

    public C07049_cx<MutableBoolean> Dw() {
        return this.Ln;
    }
}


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
import net.badlion.a.C02797_aCO;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C02659_Zk
extends C02584_YO<C02659_Zk, C02797_aCO> {
    private final C02797_aCO color;
    private final boolean Zb;
    private boolean Zc = true;
    private boolean Zd = false;
    private final C07049_cx<C02797_aCO> Pk;
    protected C07049_cx<Boolean> ago;
    private MutableBoolean aSo;

    public C02659_Zk(String string, C02797_aCO c02797_aCO) {
        this(string, c02797_aCO, true);
    }

    public C02659_Zk(String string, C02797_aCO c02797_aCO, C07049_cx<C02797_aCO> c07049_cx) {
        this(string, c02797_aCO, true, c07049_cx);
    }

    public C02659_Zk(String string, String string2, C02797_aCO c02797_aCO) {
        this(string, string2, c02797_aCO, true);
    }

    public C02659_Zk(String string, C02797_aCO c02797_aCO, boolean bl) {
        super(string);
        this.color = c02797_aCO;
        this.Zb = bl;
        this.Pk = null;
    }

    public C02659_Zk(String string, C02797_aCO c02797_aCO, boolean bl, C07049_cx<C02797_aCO> c07049_cx) {
        super(string);
        this.color = c02797_aCO;
        this.Zb = bl;
        this.Pk = c07049_cx;
    }

    public C02659_Zk(String string, String string2, C02797_aCO c02797_aCO, boolean bl) {
        super(string, string2);
        this.color = c02797_aCO;
        this.Zb = bl;
        this.Pk = null;
    }

    public C02659_Zk(String string, String string2, C02797_aCO c02797_aCO, C07049_cx<C02797_aCO> c07049_cx) {
        super(string, string2);
        this.color = c02797_aCO;
        this.Zb = true;
        this.Pk = c07049_cx;
    }

    public C02659_Zk eA(boolean bl) {
        this.a(bl, null);
        return this;
    }

    public C02659_Zk a(boolean bl, C07049_cx<Boolean> c07049_cx) {
        this.aSo = bl ? new MutableBoolean(this.color.isEnabled()) : null;
        if (c07049_cx != null) {
            this.ago = c07049_cx;
        }
        return this;
    }

    public C02659_Zk O(MutableBoolean mutableBoolean) {
        this.aSo = mutableBoolean;
        return this;
    }

    public C02659_Zk a(MutableBoolean mutableBoolean, C07049_cx<Boolean> c07049_cx) {
        this.aSo = mutableBoolean;
        this.ago = c07049_cx;
        return this;
    }

    @Override
    public C06310_zu<C01570_FH> a(C02588_YS c02588_YS, C02613_Yr c02613_Yr, float f2) {
        return c02588_YS.a(this, c02613_Yr, f2);
    }

    public MutableBoolean aoD() {
        return this.aSo;
    }

    public C02797_aCO getColor() {
        return this.color;
    }

    public boolean aoK() {
        return this.Zb;
    }

    public C02659_Zk aoL() {
        this.Zc = false;
        return this;
    }

    public C02659_Zk aoM() {
        this.Zd = true;
        return this;
    }

    public boolean aoN() {
        return this.Zc;
    }

    public boolean aoO() {
        return this.Zd;
    }

    public C07049_cx<C02797_aCO> aoJ() {
        return this.Pk;
    }

    public C07049_cx<Boolean> aoP() {
        return this.ago;
    }
}


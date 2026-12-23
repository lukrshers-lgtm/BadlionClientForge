/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.util;

import net.badlion.a.C02555_Xm;
import net.badlion.a.C02797_aCO;
import net.badlion.clientcommon.util.C06942_ab;
import org.apache.commons.lang3.mutable.MutableInt;

public class C07042_cq {
    private final MutableInt cJo;
    private final C02555_Xm cJp;
    private final float size;
    private final C02797_aCO color;

    public C07042_cq(MutableInt mutableInt, C02555_Xm c02555_Xm) {
        this(mutableInt, c02555_Xm, 1.0f);
    }

    public C07042_cq(MutableInt mutableInt, C02555_Xm c02555_Xm, C02797_aCO c02797_aCO) {
        this(mutableInt, c02555_Xm, 1.0f, c02797_aCO);
    }

    public C07042_cq(MutableInt mutableInt, C02555_Xm c02555_Xm, float f2) {
        this(mutableInt, c02555_Xm, f2, null);
    }

    public C07042_cq(MutableInt mutableInt, C02555_Xm c02555_Xm, float f2, C02797_aCO c02797_aCO) {
        this.cJo = mutableInt;
        this.cJp = c02555_Xm;
        this.size = f2;
        this.color = c02797_aCO;
    }

    public C07042_cq(MutableInt mutableInt, String string) {
        this(mutableInt, string, 1.0f);
    }

    public C07042_cq(MutableInt mutableInt, String string, C02797_aCO c02797_aCO) {
        this(mutableInt, string, 1.0f, c02797_aCO);
    }

    public C07042_cq(MutableInt mutableInt, String string, float f2) {
        this(mutableInt, string, f2, null);
    }

    public C07042_cq(MutableInt mutableInt, String string, float f2, C02797_aCO c02797_aCO) {
        this.cJo = mutableInt;
        this.cJp = C06942_ab.mp(string);
        this.size = f2;
        this.color = c02797_aCO;
    }

    public float getSize() {
        return this.size;
    }

    public MutableInt bDj() {
        return this.cJo;
    }

    public C02555_Xm bDk() {
        return this.cJp;
    }

    public C02797_aCO getColor() {
        return this.color;
    }
}


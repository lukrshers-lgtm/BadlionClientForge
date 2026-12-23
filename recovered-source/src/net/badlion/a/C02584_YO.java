/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.tuple.Pair
 */
package net.badlion.a;

import net.badlion.a.C02583_YN;
import net.badlion.a.C02588_YS;
import net.badlion.a.C02589_YT;
import net.badlion.a.C02595_YZ;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C05125_db;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.tuple.Pair;

public abstract class C02584_YO<T extends C02584_YO<T, V>, V>
implements C02583_YN {
    protected final String name;
    protected final String description;
    private String fieldName = "";
    private boolean aSc;
    private C07049_cx<V> Fb;

    public C02584_YO(String string, String string2) {
        this.name = string;
        this.description = string2;
    }

    private C02588_YS aov() {
        return C05125_db.eX() ? new C02589_YT() : new C02595_YZ();
    }

    public C02584_YO(String string) {
        this(string, null);
    }

    public String getName() {
        return this.name;
    }

    public String getDescription() {
        return this.description;
    }

    public String getFieldName() {
        return this.fieldName;
    }

    public abstract C06310_zu<?> a(C02588_YS var1, C02613_Yr var2, float var3);

    public T aow() {
        this.aSc = true;
        return (T)this;
    }

    public T K(C07049_cx<V> c07049_cx) {
        this.Fb = c07049_cx;
        return (T)this;
    }

    public T ff(String string) {
        this.fieldName = string;
        return (T)this;
    }

    public boolean EG() {
        return this.aSc;
    }

    public C07049_cx<V> aox() {
        return this.Fb;
    }

    @Override
    public Pair<String, C06310_zu<?>> a(C02613_Yr c02613_Yr, float f2) {
        return Pair.of((Object)this.name, this.a(this.aov(), c02613_Yr, f2));
    }
}


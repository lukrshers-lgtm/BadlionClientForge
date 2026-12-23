/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03997_ahM;
import net.badlion.a.C03998_ahN;

public abstract class C03994_ahJ<T>
implements C03997_ahM<T> {
    private final String id;
    private final String bfM;
    private final C03998_ahN bfN;
    private final T initialValue;

    public C03994_ahJ(String string, String string2, C03998_ahN c03998_ahN, T t) {
        this.id = string;
        this.bfM = string2;
        this.bfN = c03998_ahN;
        this.initialValue = t;
        if (c03998_ahN != null) {
            c03998_ahN.getProperties().add(this);
        }
    }

    @Override
    public String getLocalizedName() {
        return "";
    }

    @Override
    public C03998_ahN aBv() {
        return this.bfN;
    }

    @Override
    public String getId() {
        return this.id;
    }

    @Override
    public T getNewValue() {
        return this.initialValue;
    }
}


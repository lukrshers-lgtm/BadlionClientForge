/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C03997_ahM;
import net.badlion.a.C03998_ahN;

public abstract class C03995_ahK
implements C03998_ahN {
    private final String id;
    private final String bfM;
    private final List<C03997_ahM> properties = new ArrayList<C03997_ahM>();

    public C03995_ahK(String string, String string2) {
        this.id = string;
        this.bfM = string2;
    }

    @Override
    public String getLocalizedName() {
        return "";
    }

    @Override
    public String getId() {
        return this.id;
    }

    @Override
    public List<C03997_ahM> getProperties() {
        return this.properties;
    }
}


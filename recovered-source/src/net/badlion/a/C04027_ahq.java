/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C03989_ahE;
import net.badlion.a.C03997_ahM;
import net.badlion.a.C04077_ain;

public class C04027_ahq
implements C03989_ahE {
    private long time;
    private final Map<C03997_ahM, Object> properties = new HashMap<C03997_ahM, Object>();

    public C04027_ahq(long l) {
        this.time = l;
    }

    @Override
    public long getTime() {
        return this.time;
    }

    @Override
    public void setTime(long l) {
        throw new IllegalStateException("Keyframes can not have their time set after they have been created!");
    }

    @Override
    public <T> C04077_ain<T> d(C03997_ahM<T> c03997_ahM) {
        return this.properties.containsKey(c03997_ahM) ? C04077_ain.F(this.properties.get(c03997_ahM)) : C04077_ain.aCn();
    }

    @Override
    public <T> void b(C03997_ahM<T> c03997_ahM, T t) {
        this.properties.put(c03997_ahM, t);
    }

    @Override
    public void e(C03997_ahM c03997_ahM) {
        this.properties.remove(c03997_ahM);
    }

    @Override
    public Set<C03997_ahM> aAW() {
        return Collections.unmodifiableSet(this.properties.keySet());
    }
}


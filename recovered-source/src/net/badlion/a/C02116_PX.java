/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.badlion.a.C02115_PW;
import net.badlion.a.C02117_PY;
import net.badlion.clientcommon.util.C06943_ac;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class C02116_PX
implements Iterable<C02117_PY> {
    private static final Logger LOGGER = LogManager.getLogger(C02116_PX.class);
    private final Map<Integer, C02117_PY> aHb = new HashMap<Integer, C02117_PY>();
    private final List<C02115_PW> aHc = new ArrayList<C02115_PW>();

    public void b(C02117_PY c02117_PY) {
        c02117_PY.cz(this.aHb.size());
        this.aHb.put(c02117_PY.getId(), c02117_PY);
    }

    @Override
    @NotNull
    public Iterator<C02117_PY> iterator() {
        return this.aHb.values().iterator();
    }

    public <T> T a(int n, Class<T> clazz) {
        C02117_PY c02117_PY = this.aHb.get(n);
        if (!clazz.isInstance(c02117_PY)) {
            LOGGER.warn("BuildableGuiElement with id {} and type {} doesn't have a valid parent in element list", (Object)n, (Object)clazz.getSimpleName());
            return null;
        }
        return (T)this.aHb.get(n);
    }

    public C02117_PY cy(int n) {
        return this.aHb.get(n);
    }

    public <T extends C02117_PY> void a(Class<T> clazz, C06943_ac<T> c06943_ac) {
        for (C02117_PY c02117_PY : this) {
            if (!clazz.isInstance(c02117_PY)) continue;
            c06943_ac.accept(c02117_PY);
        }
    }

    public C02117_PY Tu() {
        if (this.aHb.size() == 0) {
            return null;
        }
        return this.aHb.get(this.aHb.size() - 1);
    }

    public void b(C02115_PW c02115_PW) {
        this.aHc.add(c02115_PW);
    }

    public void d(C06943_ac<C02115_PW> c06943_ac) {
        for (C02115_PW c02115_PW : this.aHc) {
            c06943_ac.accept(c02115_PW);
        }
    }
}


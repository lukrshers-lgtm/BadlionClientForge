/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C03341_aMc;
import net.badlion.a.C03344_aMf;
import net.badlion.a.C03354_aMp;
import net.badlion.a.C03355_aMq;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class C03343_aMe {
    private static final Logger LOGGER = LogManager.getLogger(C03343_aMe.class);
    private C03341_aMc.N04384_a cQf;
    private final Map<String, C03344_aMf<?>> cQg = new HashMap();

    protected abstract void bED();

    protected final <V> void a(String string, C03344_aMf<V> c03344_aMf, C03354_aMp<V> c03354_aMp) {
        if (c03354_aMp == C03355_aMq.cQB) {
            string = "nbt.";
        }
        this.cQg.put(string, c03344_aMf);
        c03344_aMf.cQj = c03354_aMp;
    }

    public <T extends C03343_aMe> T c(C03341_aMc.N04384_a n04384_a) {
        this.cQf = n04384_a;
        return (T)this;
    }

    protected void bGn() {
        if (this.cQf == null) {
            throw new IllegalStateException("Can't load wrapper fields before setting the parent properties!");
        }
        for (Map.Entry<String, C03344_aMf<?>> entry : this.cQg.entrySet()) {
            String string = entry.getKey();
            C03344_aMf<?> c03344_aMf = entry.getValue();
            Map<String, String> map = this.cQf.getProperties();
            String string2 = map.get(string);
            try {
                if (string.endsWith(".")) {
                    string2 = string;
                } else if (!map.containsKey(string)) continue;
                c03344_aMf.j(string2, this.cQf);
            }
            catch (Exception exception) {
                String string3 = String.format("Error while parsing Optifine properties '%s' value '%s' (%s)", this.cQf.bGq() + this.cQf.getFileName(), string, string2 == null ? "value doesn't exist" : "invalid value '" + string2 + "'");
                LOGGER.error(string3, (Throwable)exception);
            }
        }
    }

    public Map<String, C03344_aMf<?>> bGr() {
        return this.cQg;
    }

    public final C03341_aMc.N04384_a bGs() {
        return this.cQf;
    }
}


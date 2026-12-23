/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import net.badlion.a.C04791_awL;
import net.badlion.a.C04792_awM;
import net.badlion.a.C04793_awN;
import net.badlion.a.C04794_awO;
import net.badlion.a.C04795_awP;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public enum C04790_awK {
    NAME_ASC("Name Asc", true, new C04791_awL()),
    NAME_DESC("Name Desc", false, new C04792_awM()),
    SIZE_ASC("Amount Asc", true, new C04793_awN()),
    SIZE_DESC("Amount Desc", false, new C04794_awO());

    private static final Logger LOGGER;
    private final Comparator<C04795_awP> comparator;
    public final String label;
    public final boolean up;

    private C04790_awK(String string2, boolean bl, Comparator<C04795_awP> comparator) {
        this.label = string2;
        this.up = bl;
        this.comparator = comparator;
    }

    public void sort(List<C04795_awP> list) {
        try {
            Collections.sort(list, this.comparator);
        }
        catch (Exception exception) {
            LOGGER.error("Could not sort the block list!", (Throwable)exception);
        }
    }

    public C04790_awK next() {
        C04790_awK[] c04790_awKArray = C04790_awK.values();
        return c04790_awKArray[(this.ordinal() + 1) % c04790_awKArray.length];
    }

    public static C04790_awK fromString(String string) {
        try {
            return C04790_awK.valueOf(string);
        }
        catch (Exception exception) {
            return NAME_ASC;
        }
    }

    static {
        LOGGER = LogManager.getLogger(C04790_awK.class);
    }
}


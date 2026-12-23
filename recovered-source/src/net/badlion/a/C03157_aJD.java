/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C03155_aJB;
import net.badlion.a.C03156_aJC;
import net.badlion.a.C03159_aJF;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class C03157_aJD {
    private static final Logger LOGGER = LogManager.getLogger(C03157_aJD.class);
    private static final List<C03156_aJC> cJT = new ArrayList<C03156_aJC>();
    private static C03155_aJB cJU = C03159_aJF.cJX;
    private static C03155_aJB cJV;

    private C03157_aJD() {
    }

    public static void a(C03155_aJB c03155_aJB) {
        if (cJV != null) {
            throw new IllegalStateException("Can only set local allocator once!");
        }
        cJV = c03155_aJB;
    }

    public static void b(C03155_aJB c03155_aJB) {
        cJU = c03155_aJB;
    }

    public static C03155_aJB bDC() {
        return cJU;
    }

    public static C03155_aJB bDD() {
        return cJV;
    }

    public static void a(C03156_aJC c03156_aJC) {
        cJT.add(c03156_aJC);
    }

    public static void reload() {
        for (C03156_aJC c03156_aJC : cJT) {
            c03156_aJC.reload();
        }
        LOGGER.info("Reloaded memory buffers - allocator: {}", (Object)cJU);
    }
}


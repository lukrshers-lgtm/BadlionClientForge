/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C02016_Nd;
import net.badlion.a.C02057_OR;
import net.badlion.a.C02059_OT;
import net.badlion.a.C02129_Pk;
import net.badlion.a.C02136_Pr;
import net.badlion.a.C02139_Pu;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL30;

public final class C02058_OS {
    private static final Logger LOGGER = LogManager.getLogger(C02058_OS.class);
    private static Map<String, C02129_Pk<?>> aEu = new HashMap();
    private static Collection<C02016_Nd> aEv = new ArrayList<C02016_Nd>();
    public static C02136_Pr aEw = C02058_OS.p(new C02136_Pr("glProjectionMatrix"));
    public static C02136_Pr aEx = C02058_OS.p(new C02136_Pr("glModelViewMatrix"));
    public static C02136_Pr aEy = C02058_OS.p(new C02136_Pr("glModelViewMatrixInverse"));
    public static C02136_Pr aEz = C02058_OS.p(new C02136_Pr("glProjectionMatrixInverse"));
    public static C02139_Pu aEA = C02058_OS.p(new C02139_Pu("glCameraPosition"));
    public static C02136_Pr aEB = C02058_OS.p(new C02136_Pr("shadowSpace"));
    public static C02016_Nd aEC = C02058_OS.p(C05125_db.jm.a(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ(), new C02059_OT()));
    public static long aED = -1L;
    public static float aEE = 0.0f;

    public static <T> T p(T t) {
        Object object;
        if (t instanceof C02129_Pk) {
            object = (C02129_Pk)t;
            aEu.put(((C02129_Pk)object).getName(), (C02129_Pk<?>)object);
        }
        if (t instanceof C02016_Nd) {
            object = (C02016_Nd)t;
            aEv.add((C02016_Nd)object);
        }
        return t;
    }

    public static <T> C02129_Pk<T> dr(String string) {
        return aEu.get(string);
    }

    public static void a(C02057_OR c02057_OR) {
        for (C02129_Pk<?> c02129_Pk : aEu.values()) {
            c02129_Pk.b(c02057_OR);
        }
    }

    public static void aD(int n, int n2) {
        for (C02016_Nd c02016_Nd : aEv) {
            c02016_Nd.as(n, n2);
        }
    }

    public static void RL() {
        long l = System.nanoTime();
        if (aED == -1L) {
            aED = l;
        }
        long l2 = l - aED;
        aEE += (float)l2 / 1.0E9f;
        aED = l;
    }

    public static void RM() {
        int n = C05125_db.minecraft.UI();
        int n2 = C05125_db.minecraft.UJ();
        GL30.glBindFramebuffer((int)36009, (int)aEC.getId());
        GL30.glBlitFramebuffer((int)0, (int)0, (int)n, (int)n2, (int)0, (int)0, (int)n, (int)n2, (int)16640, (int)9728);
        GL30.glBindFramebuffer((int)36009, (int)C05125_db.minecraft.Vw().getId());
    }
}


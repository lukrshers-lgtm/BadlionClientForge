/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01940_MG;

public abstract class C03372_aNG {
    private static C03372_aNG cTp = null;

    public abstract void bHr();

    public abstract void bHs();

    public abstract String bHt();

    public abstract void bHu();

    public abstract void bHv();

    public abstract boolean bHw();

    public static C03372_aNG bHx() {
        if (!C01940_MG.dh("world_host")) {
            return null;
        }
        return cTp;
    }

    public static boolean isAvailable() {
        return cTp != null && C01940_MG.dh("world_host");
    }

    static {
        try {
            cTp = (C03372_aNG)Class.forName("net.badlion.worldhosting.WorldHostingBootstrapImpl").getConstructor(new Class[0]).newInstance(new Object[0]);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }
}


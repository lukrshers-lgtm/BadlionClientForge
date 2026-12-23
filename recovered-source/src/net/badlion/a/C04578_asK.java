/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;

public enum C04578_asK {
    CREEPER_PRIMED("mob.creeper.primed", "creeper.primed");

    public static final Map<String, C04578_asK> FIXED_SOUND_MAPPING;
    protected final String oldResourceName;
    protected final String fixedResourceName;

    private C04578_asK(String string2, String string3) {
        this.oldResourceName = string2;
        this.fixedResourceName = string3;
    }

    public static String getCorrectMapping(String string) {
        C04578_asK c04578_asK = FIXED_SOUND_MAPPING.get(string);
        if (c04578_asK != null) {
            return c04578_asK.fixedResourceName;
        }
        return string;
    }

    static {
        FIXED_SOUND_MAPPING = new HashMap<String, C04578_asK>();
        for (C04578_asK c04578_asK : C04578_asK.values()) {
            FIXED_SOUND_MAPPING.put(c04578_asK.oldResourceName, c04578_asK);
        }
    }
}


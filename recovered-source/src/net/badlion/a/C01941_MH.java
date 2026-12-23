/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02535_XS;

public enum C01941_MH {
    WINDOWS,
    MACOS,
    LINUX,
    UNKNOWN;


    public static C01941_MH getCurrentOperatingSystem() {
        switch (C02535_XS.akl()) {
            case OSX: {
                return MACOS;
            }
            case WINDOWS: {
                return WINDOWS;
            }
            case LINUX: {
                return LINUX;
            }
        }
        return UNKNOWN;
    }
}


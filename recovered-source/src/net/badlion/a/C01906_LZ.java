/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3i
 */
package net.badlion.a;

import net.badlion.a.C05125_db;
import org.joml.Vector3i;

public enum C01906_LZ {
    SOLID,
    CUTOUT_MIPPED,
    CUTOUT,
    TRANSLUCENT,
    TRIPWIRE;

    public static final C01906_LZ[] VALUES;

    public static int getSizeForLayer(C01906_LZ c01906_LZ, Vector3i vector3i) {
        switch (c01906_LZ) {
            case SOLID: {
                if (vector3i.y == 0) {
                    if (!C05125_db.minecraft.getGameSettings().agu()) {
                        return 5000000;
                    }
                    return 1000000;
                }
                return vector3i.y < 0 ? 700000 : 100000;
            }
            case CUTOUT: {
                return 100000;
            }
            case CUTOUT_MIPPED: {
                if (!C05125_db.minecraft.getGameSettings().agu()) {
                    return 100000;
                }
                return 1000000;
            }
            case TRANSLUCENT: {
                if (vector3i.y == 0) {
                    return 500000;
                }
                return vector3i.y < 0 ? 100000 : 10000;
            }
            case TRIPWIRE: {
                return 10000;
            }
        }
        throw new UnsupportedOperationException("RenderType :" + (Object)((Object)c01906_LZ) + " unsupported");
    }

    static {
        VALUES = C01906_LZ.values();
    }
}


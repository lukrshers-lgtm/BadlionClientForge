/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 */
package net.badlion.a;

import org.joml.Vector3i;
import org.joml.Vector3ic;

public enum C02358_UA {
    DOWN((Vector3ic)new Vector3i(0, -1, 0)),
    UP((Vector3ic)new Vector3i(0, 1, 0)),
    NORTH((Vector3ic)new Vector3i(0, 0, -1)),
    SOUTH((Vector3ic)new Vector3i(0, 0, 1)),
    WEST((Vector3ic)new Vector3i(-1, 0, 0)),
    EAST((Vector3ic)new Vector3i(1, 0, 0));

    public static final C02358_UA[] VALUES;
    private final Vector3ic normal;

    private C02358_UA(Vector3ic vector3ic) {
        this.normal = vector3ic;
    }

    public static C02358_UA fromOrdinal(int n) {
        return VALUES[n];
    }

    public static float sleepDirectionToRotation(C02358_UA c02358_UA) {
        switch (c02358_UA) {
            case SOUTH: {
                return 90.0f;
            }
            case WEST: {
                return 0.0f;
            }
            case NORTH: {
                return 270.0f;
            }
            case EAST: {
                return 180.0f;
            }
        }
        return 0.0f;
    }

    public static C02358_UA rotationToSleepDirection(float f2) {
        if (f2 == 90.0f) {
            return SOUTH;
        }
        if (f2 == 270.0f) {
            return WEST;
        }
        if (f2 == 0.0f) {
            return NORTH;
        }
        if (f2 == 180.0f) {
            return EAST;
        }
        return UP;
    }

    public int getStepX() {
        return this.normal.x();
    }

    public int getStepY() {
        return this.normal.y();
    }

    public int getStepZ() {
        return this.normal.z();
    }

    static {
        VALUES = C02358_UA.values();
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2i
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 */
package net.badlion.a;

import net.badlion.a.C02679_aAC;
import org.joml.Vector2i;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public enum C02680_aAD {
    UP(new Vector3i(1, 0, 0), new Vector3i(0, 0, -1), new Vector3i(0, -1, 0)),
    DOWN(new Vector3i(1, 0, 0), new Vector3i(0, 0, -1), new Vector3i(0, 1, 0)),
    NORTH(new Vector3i(1, 0, 0), new Vector3i(0, 1, 0), new Vector3i(0, 0, -1)),
    SOUTH(new Vector3i(-1, 0, 0), new Vector3i(0, 1, 0), new Vector3i(0, 0, 1)),
    WEST(new Vector3i(0, 0, -1), new Vector3i(0, 1, 0), new Vector3i(-1, 0, 0)),
    EAST(new Vector3i(0, 0, 1), new Vector3i(0, 1, 0), new Vector3i(1, 0, 0));

    public static final C02680_aAD[] SKIN_FACE_TYPES;
    private final Vector3i dirX;
    private final Vector3i dirY;
    private final Vector3i normal;

    private C02680_aAD(Vector3i vector3i, Vector3i vector3i2, Vector3i vector3i3) {
        this.dirX = vector3i;
        this.dirY = vector3i2;
        this.normal = vector3i3;
    }

    public Vector3i getDirX() {
        return this.dirX;
    }

    public Vector3i getDirY() {
        return this.dirY;
    }

    public Vector3i getNormal() {
        return this.normal;
    }

    public C02680_aAD getRelativeFace(C02679_aAC c02679_aAC) {
        Vector3i vector3i = this.dirX.mul(c02679_aAC.getVector().x, new Vector3i());
        Vector3i vector3i2 = this.dirY.mul(c02679_aAC.getVector().y, new Vector3i());
        Vector3i vector3i3 = vector3i.add((Vector3ic)vector3i2);
        return C02680_aAD.byNormal(vector3i3);
    }

    public C02680_aAD getOpposite() {
        return C02680_aAD.byNormal(this.normal.negate(new Vector3i()));
    }

    public Vector3i toWorldCoordinates(Vector2i vector2i, Vector3i vector3i) {
        Vector3i vector3i2 = this.dirX.mul(vector2i.x, new Vector3i()).add((Vector3ic)this.dirY.mul(vector2i.y, new Vector3i()));
        switch (this) {
            default: {
                return vector3i2.add(0, 0, vector3i.z - 1);
            }
            case DOWN: {
                return vector3i2.add(0, vector3i.y - 1, vector3i.z - 1);
            }
            case NORTH: {
                return vector3i2;
            }
            case SOUTH: {
                return vector3i2.add(vector3i.x - 1, 0, vector3i.z - 1);
            }
            case WEST: {
                return vector3i2.add(0, 0, vector3i.z - 1);
            }
            case EAST: 
        }
        return vector3i2.add(vector3i.x - 1, 0, 0);
    }

    public Vector2i fromWorldCoordinates(Vector3i vector3i, Vector3i vector3i2) {
        int n = this.getResolution(this.dirX, vector3i);
        int n2 = this.getResolution(this.dirY, vector3i);
        Vector2i vector2i = new Vector2i(n, n2);
        switch (this) {
            default: {
                return vector2i.add(0, vector3i2.z - 1);
            }
            case DOWN: {
                return vector2i.add(0, vector3i2.z - 1);
            }
            case NORTH: {
                return vector2i;
            }
            case SOUTH: {
                return vector2i.add(vector3i2.x - 1, 0);
            }
            case WEST: {
                return vector2i.add(vector3i2.z - 1, 0);
            }
            case EAST: 
        }
        return vector2i;
    }

    private int getResolution(Vector3i vector3i, Vector3i vector3i2) {
        Vector3i vector3i3 = vector3i2.mul((Vector3ic)vector3i, new Vector3i());
        return vector3i3.x + vector3i3.y + vector3i3.z;
    }

    public static C02680_aAD byNormal(Vector3i vector3i) {
        for (C02680_aAD c02680_aAD : SKIN_FACE_TYPES) {
            if (!c02680_aAD.normal.equals((Object)vector3i)) continue;
            return c02680_aAD;
        }
        throw new IllegalArgumentException("Invalid normal for face type: " + vector3i);
    }

    static {
        SKIN_FACE_TYPES = C02680_aAD.values();
    }
}


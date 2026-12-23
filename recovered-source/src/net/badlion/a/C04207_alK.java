/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public enum C04207_alK {
    NORTH_WEST(-1, 0, -1),
    NORTH_EAST(1, 0, -1),
    SOUTH_WEST(-1, 0, 1),
    SOUTH_EAST(1, 0, 1);

    public final int x;
    public final int y;
    public final int z;

    private C04207_alK(int n2, int n3, int n4) {
        this.x = n2;
        this.y = n3;
        this.z = n4;
    }
}


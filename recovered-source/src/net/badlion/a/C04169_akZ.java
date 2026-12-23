/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2i
 *  org.joml.Vector3i
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.C02474_WK;
import net.badlion.a.C05125_db;
import org.joml.Vector2i;
import org.joml.Vector3i;

public enum C04169_akZ {
    F1(1, new Vector3i(-65, 70, -3), new Vector3i(-19, 90, 45), 46, 48, new Vector2i(-65, -3), null, 480, 480),
    F2(2, new Vector3i(-34, 54, -35), new Vector3i(18, 100, 15), 52, 50, new Vector2i(-34, -35), null, 499, 480),
    F3(3, new Vector3i(-33, 64, -34), new Vector3i(35, 118, 37), 68, 73, new Vector2i(-33, -34), null, 480, 501),
    F4(4, new Vector3i(-37, 53, -37), new Vector3i(47, 114, 47), 84, 84, new Vector2i(-33, -34), null, 480, 480),
    F5(5, new Vector3i(-35, 53, -5), new Vector3i(45, 112, 82), 80, 80, new Vector2i(-35, 2), null, 480, 480),
    F6(6, new Vector3i(-31, 51, -5), new Vector3i(13, 110, 135), 44, 99, new Vector2i(-31, -5), null, 388, 854),
    F7_0(7, new Vector3i(14, 161, 115), new Vector3i(42, 189, 153), 28, 38, new Vector2i(14, 115), null, 480, 480),
    F7_1(7, new Vector3i(33, 213, 11), new Vector3i(113, 255, 86), 100, 75, new Vector2i(33, 11), null, 505, 480),
    F7_2(7, new Vector3i(19, 160, -1), new Vector3i(127, 212, 107), 108, 108, new Vector2i(19, -1), null, 480, 480),
    F7_3(7, new Vector3i(-3, 103, 29), new Vector3i(111, 159, 143), 114, 114, new Vector2i(-3, 29), 64.0, 480, 480),
    F7_4(7, new Vector3i(-3, 54, 19), new Vector3i(111, 102, 133), 114, 94, new Vector2i(-3, 19), null, 480, 480),
    F7_5(7, new Vector3i(-5, 0, -5), new Vector3i(131, 53, 142), 136, 147, new Vector2i(-5, -5), null, 480, 523);

    public final int dungeonFloor;
    public final Vector3i topLeftBound;
    public final Vector3i bottomRightBound;
    public final int widthInWorld;
    public final int heightInWorld;
    public final Vector2i topLeft;
    public final Double renderSize;
    private final int imgWidth;
    private final int imgHeight;
    private final C02474_WK image;

    private C04169_akZ(int n2, Vector3i vector3i, Vector3i vector3i2, int n3, int n4, Vector2i vector2i, Double d2, int n5, int n6) {
        this.dungeonFloor = n2;
        this.topLeftBound = vector3i;
        this.bottomRightBound = vector3i2;
        this.widthInWorld = n3;
        this.heightInWorld = n4;
        this.topLeft = vector2i;
        this.renderSize = d2;
        this.imgWidth = n5;
        this.imgHeight = n6;
        this.image = C05125_db.jd.n("skyblockaddons", "dungeon/boss_minimap/" + this.name().toLowerCase(Locale.ROOT) + ".png");
    }

    public C02474_WK getImage() {
        return this.image;
    }

    public int getTextureWidth() {
        return this.imgWidth;
    }

    public int getTextureHeight() {
        return this.imgHeight;
    }
}


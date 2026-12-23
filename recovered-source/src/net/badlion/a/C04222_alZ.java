/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02744_aBO;
import net.badlion.a.C04207_alK;
import net.badlion.a.C04209_alM;

@C02744_aBO
public class C04222_alZ {
    private final int x;
    private final int y;
    private final String roomId;
    private final C04207_alK rot;
    private final C04209_alM type;

    public C04222_alZ(int n, int n2, String string, C04207_alK c04207_alK, C04209_alM c04209_alM) {
        this.x = n;
        this.y = n2;
        this.roomId = string;
        this.rot = c04207_alK;
        this.type = c04209_alM;
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public String getId() {
        return this.roomId;
    }

    public C04207_alK aLZ() {
        return this.rot;
    }

    public C04209_alM aLB() {
        return this.type;
    }
}


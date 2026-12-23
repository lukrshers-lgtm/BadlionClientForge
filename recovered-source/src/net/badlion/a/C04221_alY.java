/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C04221_alY {
    private final UUID uuid;
    private final double x;
    private final double y;
    private final double z;
    private final double yaw;

    public C04221_alY(UUID uUID, double d2, double d3, double d4, double d5) {
        this.uuid = uUID;
        this.x = d2;
        this.y = d3;
        this.z = d4;
        this.yaw = d5;
    }

    public UUID getUuid() {
        return this.uuid;
    }

    public double getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }

    public double lg() {
        return this.z;
    }

    public double aLY() {
        return this.yaw;
    }
}


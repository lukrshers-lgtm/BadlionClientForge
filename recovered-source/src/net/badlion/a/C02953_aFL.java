/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02554_Xl;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C05125_db;
import net.badlion.a.RenderDirection;

@C02744_aBO
public class C02953_aFL {
    private static int nextId = 0;
    private Double xCoord;
    private Double yCoord;
    private Double zCoord;
    private RenderDirection sideOfBlock;
    private Integer centerBlockX;
    private Integer centerBlockY;
    private Integer centerBlockZ;
    private Integer sprayId;
    private transient int index;
    private transient long ticksToLive = 200L;
    private transient C02554_Xl centerBlockPos;

    public static int bwo() {
        return nextId;
    }

    public static int bwp() {
        return nextId - C05125_db.getInstance().eY().bsF().bwA();
    }

    public C02953_aFL(double d2, double d3, double d4, RenderDirection renderDirection, int n, int n2, int n3, int n4) {
        this.xCoord = d2;
        this.yCoord = d3;
        this.zCoord = d4;
        this.sideOfBlock = renderDirection;
        this.centerBlockX = n;
        this.centerBlockY = n2;
        this.centerBlockZ = n3;
        this.sprayId = n4;
        this.index = -1;
    }

    public void L(C02554_Xl c02554_Xl) {
        this.centerBlockPos = c02554_Xl;
    }

    public C02554_Xl bwq() {
        return this.centerBlockPos;
    }

    public double bwr() {
        return this.xCoord;
    }

    public double bws() {
        return this.yCoord;
    }

    public double bwt() {
        return this.zCoord;
    }

    public RenderDirection bwu() {
        return this.sideOfBlock;
    }

    public int bwv() {
        return this.centerBlockX;
    }

    public int bww() {
        return this.centerBlockY;
    }

    public int bwx() {
        return this.centerBlockZ;
    }

    public int bwy() {
        return this.sprayId;
    }

    public int getIndex() {
        if (this.index == -1) {
            this.index = nextId++;
        }
        return this.index;
    }

    public boolean isComplete() {
        if (this.sideOfBlock == null || this.sprayId == null) {
            return false;
        }
        if (this.xCoord == null || this.yCoord == null || this.zCoord == null) {
            return false;
        }
        return this.centerBlockX != null && this.centerBlockY != null && this.centerBlockZ != null;
    }

    public void az(long l) {
        this.ticksToLive = l;
    }

    public long bwz() {
        return this.ticksToLive;
    }
}


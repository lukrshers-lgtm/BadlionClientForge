/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Locale;
import net.badlion.a.C05125_db;

public class C04848_axP {
    public static final double cne = Double.MIN_VALUE;
    public static final double cnf = Double.MAX_VALUE;
    private static final DecimalFormat cng = new DecimalFormat("###.##");
    private double x = Double.MIN_VALUE;
    private double y = Double.MIN_VALUE;
    private double z = Double.MIN_VALUE;
    private final int start;
    private int cnh = -1;

    C04848_axP(int n) {
        this.start = n;
    }

    C04848_axP(int n, int n2) {
        this.start = n;
        this.cnh = n2;
    }

    boolean aa(String string, String string2) {
        double d2;
        try {
            d2 = Double.parseDouble(string2);
        }
        catch (Exception exception) {
            d2 = Double.MAX_VALUE;
        }
        switch (string.toLowerCase(Locale.ROOT)) {
            case "x": {
                if (this.x != Double.MIN_VALUE) {
                    return false;
                }
                this.x = d2;
                break;
            }
            case "y": {
                if (this.y != Double.MIN_VALUE) {
                    return false;
                }
                this.y = d2;
                break;
            }
            case "z": {
                if (this.z != Double.MIN_VALUE) {
                    return false;
                }
                this.z = d2;
                break;
            }
        }
        return true;
    }

    boolean isComplete() {
        return this.x != Double.MIN_VALUE && this.y != Double.MIN_VALUE && this.z != Double.MIN_VALUE;
    }

    boolean validate() {
        if (this.y == Double.MIN_VALUE) {
            this.y = (int)C05125_db.minecraft.UQ().lP();
        }
        return this.x != Double.MAX_VALUE && this.y != Double.MAX_VALUE && this.z != Double.MAX_VALUE && this.x != Double.MIN_VALUE && this.z != Double.MIN_VALUE;
    }

    public String toString() {
        String string = this.x == Double.MIN_VALUE || this.x == Double.MAX_VALUE ? "" : "x: " + cng.format(this.x) + ", ";
        String string2 = this.y == Double.MIN_VALUE || this.y == Double.MAX_VALUE ? "" : "y: " + cng.format(this.y) + ", ";
        String string3 = this.z == Double.MIN_VALUE || this.z == Double.MAX_VALUE ? "" : "z: " + cng.format(this.z) + ", ";
        String string4 = string + string2 + string3;
        return string4.substring(0, string4.length() - 2);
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

    int blX() {
        return this.start;
    }

    int blY() {
        return this.cnh;
    }

    void hu(int n) {
        this.cnh = n;
    }

    static {
        cng.setRoundingMode(RoundingMode.HALF_UP);
    }
}


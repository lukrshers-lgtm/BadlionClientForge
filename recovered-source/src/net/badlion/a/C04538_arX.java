/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02525_XI;
import net.badlion.a.C04537_arW;
import net.badlion.a.C05125_db;

class C04538_arX
extends C04537_arW.N05751_b {
    final /* synthetic */ int LC;
    final /* synthetic */ C04537_arW bVJ;

    C04538_arX(C04537_arW c04537_arW, int n, int n2) {
        this.bVJ = c04537_arW;
        this.LC = n2;
        super(n);
    }

    @Override
    public boolean b(C02525_XI c02525_XI) {
        switch (this.LC) {
            case 1: {
                return C05125_db.minecraft.kA().k(C05125_db.minecraft.Vs().T(c02525_XI.getX(), c02525_XI.getY() + 4, c02525_XI.getZ())).amf();
            }
            case 2: {
                return C05125_db.minecraft.kA().k(C05125_db.minecraft.Vs().T(c02525_XI.getX(), c02525_XI.getY() + 4, c02525_XI.getZ())).alX().akL();
            }
            case 3: {
                return C05125_db.minecraft.kA().k(C05125_db.minecraft.Vs().T(c02525_XI.getX(), c02525_XI.getY() + 3, c02525_XI.getZ())).ame();
            }
            case 4: {
                return C05125_db.minecraft.kA().k(C05125_db.minecraft.Vs().T(c02525_XI.getX(), c02525_XI.getY() + 3, c02525_XI.getZ())).amd();
            }
        }
        return false;
    }
}


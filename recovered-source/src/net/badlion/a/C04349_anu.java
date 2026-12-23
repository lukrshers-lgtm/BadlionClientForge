/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2d
 */
package net.badlion.a;

import net.badlion.a.C02524_XH;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04350_anv;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05249_ft;
import net.badlion.clientcommon.util.C06908_U;
import org.joml.Vector2d;

public class C04349_anu
extends C04350_anv {
    public C04349_anu() {
        super(new Vector2d(0.4, 0.4), true);
    }

    @Override
    protected C06908_U aPS() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.glowingMushroomColor.Ay();
    }

    @Override
    protected boolean aPT() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.highlightGlowingMushrooms.isTrue();
    }

    @Override
    protected void b(C05249_ft c05249_ft) {
        if (!c05249_ft.lq().XX()) {
            return;
        }
        if (!C02524_XH.F(Math.abs(c05249_ft.lk() % 1.0), 0.5, 0.01)) {
            return;
        }
        if (!C02524_XH.F(Math.abs(c05249_ft.lm() % 1.0), 0.5, 0.01)) {
            return;
        }
        if (!C02524_XH.F(Math.abs(c05249_ft.ll() % 1.0), 0.0999, 0.01)) {
            return;
        }
        if (C04617_asx.getCurrentLocation() != C04617_asx.GLOWING_MUSHROOM_CAVE) {
            return;
        }
        C02554_Xl c02554_Xl = C05125_db.minecraft.Vs().T((int)Math.floor(c05249_ft.lk()), (int)Math.floor(c05249_ft.ll()), (int)Math.floor(c05249_ft.lm()));
        if (!C05125_db.minecraft.kA().k(c02554_Xl).alX().alj()) {
            return;
        }
        this.A(c02554_Xl);
    }

    @Override
    protected boolean z(C02554_Xl c02554_Xl) {
        if (C04617_asx.getCurrentLocation() != C04617_asx.GLOWING_MUSHROOM_CAVE) {
            return false;
        }
        if (C05125_db.minecraft.UQ().a(c02554_Xl) > 2500.0) {
            return false;
        }
        return C05125_db.minecraft.kA().k(c02554_Xl).alX().alj();
    }
}


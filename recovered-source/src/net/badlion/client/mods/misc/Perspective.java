/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.client.mods.misc;

import net.badlion.a.C02367_UJ;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03658_aas;
import net.badlion.a.C04006_ahV;
import net.badlion.a.C05125_db;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.util.C06920_aF;

@C02746_aBQ
public class Perspective
extends C03658_aas {
    @C02746_aBQ
    public static float getPitch() {
        if (unlocked && Wrapper.getInstance().getActiveModProfile().getPerspective().isEnabled()) {
            return unlockedPitch;
        }
        C02367_UJ c02367_UJ = C05125_db.minecraft.Vk();
        return c02367_UJ == null ? 0.0f : c02367_UJ.WL();
    }

    @C02746_aBQ
    public static float getYaw() {
        if (unlocked && Wrapper.getInstance().getActiveModProfile().getPerspective().isEnabled()) {
            return unlockedYaw;
        }
        C02367_UJ c02367_UJ = C05125_db.minecraft.Vk();
        return c02367_UJ == null ? 0.0f : c02367_UJ.WK();
    }

    @C02746_aBQ
    public static void rotatePitch(float f2, float f3, float f4, float f5) {
        C04006_ahV.aBK();
        if (unlocked && Wrapper.getInstance().getActiveModProfile().getPerspective().isEnabled()) {
            C05125_db.iW.A(unlockedPitch, f3, f4, f5);
            C06920_aF.glRotatef(unlockedPitch, f3, f4, f5, false);
        } else {
            C05125_db.iW.A(f2, f3, f4, f5);
            C06920_aF.glRotatef(f2, f3, f4, f5, false);
        }
    }

    @C02746_aBQ
    public static void rotateYaw(float f2, float f3, float f4, float f5) {
        if (unlocked && Wrapper.getInstance().getActiveModProfile().getPerspective().isEnabled()) {
            C05125_db.iW.A(unlockedYaw + 180.0f, f3, f4, f5);
            C06920_aF.glRotatef(unlockedYaw + 180.0f, f3, f4, f5, false);
        } else {
            C05125_db.iW.A(f2, f3, f4, f5);
            C06920_aF.glRotatef(f2, f3, f4, f5, false);
        }
    }

    @C02746_aBQ
    public static void setAngles(float f2, float f3) {
        if (unlocked && Wrapper.getInstance().getActiveModProfile().getPerspective().isEnabled()) {
            prevUnlockedYaw = unlockedYaw;
            prevUnlockedPitch = unlockedPitch;
            unlockedYaw = (float)((double)unlockedYaw + (double)f2 * 0.15);
            unlockedPitch = (float)((double)unlockedPitch - (double)f3 * 0.15);
            unlockedPitch = C02524_XH.v(unlockedPitch, -90.0f, 90.0f);
            if (unlockedYaw != prevUnlockedYaw || unlockedPitch != prevUnlockedPitch) {
                C05125_db.minecraft.Vl();
            }
        } else if (C05125_db.minecraft.UQ() != null) {
            C05125_db.minecraft.UQ().setAngles(f2, f3);
        }
    }
}


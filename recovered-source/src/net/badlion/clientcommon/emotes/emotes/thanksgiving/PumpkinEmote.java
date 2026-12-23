/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.thanksgiving;

import net.badlion.a.C02382_UY;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C05125_db;
import net.badlion.a.C05151_eA;
import net.badlion.a.C05158_eH;
import net.badlion.clientcommon.emotes.emotes.Emote;
import org.joml.Vector4f;

@C02746_aBQ
public class PumpkinEmote
extends Emote {
    private transient C02444_Vh shears;
    private transient C02444_Vh pumpkin;
    private transient C02444_Vh pumpkinLit;

    public PumpkinEmote() {
        if (C05125_db.getInstance() != null) {
            this.shears = C05125_db.minecraft.UX().b(C02449_Vm.SHEARS);
            this.pumpkin = C05125_db.minecraft.UX().b(C02382_UY.PUMPKIN);
            this.pumpkinLit = C05125_db.minecraft.UX().j(C05125_db.getInstance().fr().is1_14AndUp() ? "jack_o_lantern" : "lit_pumpkin", true);
        }
    }

    @Override
    public void startAnimation(C05158_eH c05158_eH) {
        super.startAnimation(c05158_eH);
        c05158_eH.a(this.shears);
        c05158_eH.o(0.0f);
        c05158_eH.l(false);
    }

    @Override
    public void stopAnimation(C05158_eH c05158_eH) {
        super.stopAnimation(c05158_eH);
        c05158_eH.a((C02444_Vh)null);
        c05158_eH.o(0.0f);
        c05158_eH.l(true);
    }

    @Override
    public void progressAnimation(C05158_eH c05158_eH, C05151_eA c05151_eA, int n, float f2) {
        int n2 = 14;
        int n3 = 115;
        int n4 = 21;
        int n5 = 105;
        C05125_db.iW.aet();
        c05158_eH.a(c05151_eA.pF.get("misc_bone_1"));
        C05125_db.iW.r(0.475f, 0.475f, 0.475f);
        if (C05125_db.getInstance().fr().is1_15AndUp()) {
            C05125_db.iW.A(180.0f, 0.0f, 1.0f, 0.0f);
            C05125_db.iW.s(-0.5f, 0.0f, -0.5f);
        } else {
            C05125_db.iW.A(90.0f, 0.0f, 1.0f, 0.0f);
            C05125_db.iW.s(-0.5f, 0.0f, 0.5f);
        }
        c05158_eH.b(n > 117 ? this.pumpkinLit : this.pumpkin);
        C05125_db.iW.aeu();
        float f3 = 0.0f;
        if (n >= 14 && n < 115) {
            f3 = n < 21 ? ((float)(n - 14) + f2) / 7.0f : (n >= 105 ? 1.0f - ((float)(n - 105) + f2) / 10.0f : 1.0f);
        }
        c05158_eH.o(f3);
        if (n == 29 || n == 36 || n == 44 || n == 51 || n == 64 || n == 82) {
            Vector4f vector4f = this.position(c05158_eH, c05151_eA, "misc_bone_1", 0.0f, 0.125f, 0.0f, f2);
            int n6 = 10;
            for (int i = 0; i < n6; ++i) {
                c05158_eH.a(this.pumpkin, (double)vector4f.x, (double)vector4f.y, (double)vector4f.z, Emote.rand.nextDouble() * (double)0.05f, Emote.rand.nextDouble() * (double)0.05f, Emote.rand.nextDouble() * (double)0.05f);
            }
        }
    }
}


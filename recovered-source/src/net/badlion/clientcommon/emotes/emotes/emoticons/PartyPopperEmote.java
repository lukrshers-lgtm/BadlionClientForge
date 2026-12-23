/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.emoticons;

import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C05125_db;
import net.badlion.a.C05151_eA;
import net.badlion.a.C05152_eB;
import net.badlion.a.C05158_eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@C02746_aBQ
public class PartyPopperEmote
extends PropEmote {
    private transient C02444_Vh redDye;
    private transient C02444_Vh orangeDye;
    private transient C02444_Vh yellowDye;
    private transient C02444_Vh greenDye;
    private transient C02444_Vh blueDye;

    public PartyPopperEmote() {
        if (C05125_db.getInstance() != null) {
            if (this.version().is1_14AndUp()) {
                this.redDye = C05125_db.minecraft.UX().j("red_dye", false);
                this.orangeDye = C05125_db.minecraft.UX().j("orange_dye", false);
                this.yellowDye = C05125_db.minecraft.UX().j("yellow_dye", false);
                this.greenDye = C05125_db.minecraft.UX().j("green_dye", false);
                this.blueDye = C05125_db.minecraft.UX().j("blue_dye", false);
            } else {
                this.redDye = C05125_db.minecraft.UX().a(C02449_Vm.DYE, 1, 1);
                this.orangeDye = C05125_db.minecraft.UX().a(C02449_Vm.DYE, 1, 14);
                this.yellowDye = C05125_db.minecraft.UX().a(C02449_Vm.DYE, 1, 11);
                this.greenDye = C05125_db.minecraft.UX().a(C02449_Vm.DYE, 1, 2);
                this.blueDye = C05125_db.minecraft.UX().a(C02449_Vm.DYE, 1, 4);
            }
        }
        this.props("prop_party_popper", "prop_party_popper_top");
    }

    @Override
    public void progressAnimation(C05158_eH c05158_eH, C05151_eA c05151_eA, int n, float f2) {
        super.progressAnimation(c05158_eH, c05151_eA, n, f2);
        if (n >= this.tick(19) && n <= this.tick(27)) {
            for (int i = 0; i < 3; ++i) {
                C05152_eB c05152_eB = c05151_eA.pF.get("misc_bone_2");
                Vector4f vector4f = this.direction(c05158_eH, c05152_eB, f2);
                float f3 = vector4f.x * 3.25f;
                float f4 = vector4f.y * 3.25f + this.rand(0.1f);
                float f5 = vector4f.z * 3.25f;
                Vector4f vector4f2 = c05158_eH.a(c05152_eB, 0.0f, 0.125f, 0.25f, f2);
                c05158_eH.a(this.redDye, (double)(vector4f2.x + this.rand(0.1f)), (double)vector4f2.y, (double)(vector4f2.z + this.rand(0.1f)), (double)(f3 + this.rand(0.2f)), (double)f4, (double)(f5 + this.rand(0.2f)));
                c05158_eH.a(this.orangeDye, (double)(vector4f2.x + this.rand(0.1f)), (double)vector4f2.y, (double)(vector4f2.z + this.rand(0.1f)), (double)(f3 + this.rand(0.2f)), (double)f4, (double)(f5 + this.rand(0.2f)));
                c05158_eH.a(this.yellowDye, (double)(vector4f2.x + this.rand(0.1f)), (double)vector4f2.y, (double)(vector4f2.z + this.rand(0.1f)), (double)(f3 + this.rand(0.2f)), (double)f4, (double)(f5 + this.rand(0.2f)));
                c05158_eH.a(this.greenDye, (double)(vector4f2.x + this.rand(0.1f)), (double)vector4f2.y, (double)(vector4f2.z + this.rand(0.1f)), (double)(f3 + this.rand(0.2f)), (double)f4, (double)(f5 + this.rand(0.2f)));
                c05158_eH.a(this.blueDye, (double)(vector4f2.x + this.rand(0.1f)), (double)vector4f2.y, (double)(vector4f2.z + this.rand(0.1f)), (double)(f3 + this.rand(0.2f)), (double)f4, (double)(f5 + this.rand(0.2f)));
            }
        }
    }
}


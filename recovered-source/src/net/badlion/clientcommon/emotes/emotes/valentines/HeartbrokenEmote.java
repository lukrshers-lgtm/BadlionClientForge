/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.valentines;

import net.badlion.a.C02444_Vh;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03456_aOl;
import net.badlion.a.C05125_db;
import net.badlion.a.C05151_eA;
import net.badlion.a.C05158_eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@C02746_aBQ
public class HeartbrokenEmote
extends PropEmote {
    public HeartbrokenEmote() {
        this.props("prop_heart_1", "prop_heart_2");
    }

    @Override
    public void progressAnimation(C05158_eH c05158_eH, C05151_eA c05151_eA, int n, float f2) {
        int n2;
        C02444_Vh c02444_Vh;
        if (n == this.tick(75)) {
            c02444_Vh = C05125_db.minecraft.UX().j("redstone", false);
            for (n2 = 0; n2 < 10; ++n2) {
                Vector4f vector4f = this.direction(c05158_eH, c05151_eA.pF.get("low_body"), 0.0f, 0.0f, -0.125f, f2).mul(1.0f + this.rand(0.1f));
                float f3 = vector4f.x + this.rand(0.1f);
                float f4 = vector4f.y + this.rand(0.1f);
                float f5 = vector4f.z + this.rand(0.1f);
                Vector4f vector4f2 = this.position(c05158_eH, c05151_eA, "low_body", this.rand(0.05f), 0.125f + this.rand(0.05f), -0.25f, f2);
                c05158_eH.a(c02444_Vh, (double)vector4f2.x, (double)vector4f2.y, (double)vector4f2.z, (double)f3, (double)f4, (double)f5);
            }
        }
        if (n == this.tick(123) || n == this.tick(143) || n == this.tick(157) || n == this.tick(173) || n == this.tick(192)) {
            c02444_Vh = this.position(c05158_eH, c05151_eA, "misc_bone_2", 0.0f, 0.0f, 0.0f, f2);
            for (n2 = 0; n2 < 10; ++n2) {
                this.spawnParticle(c05158_eH, C03456_aOl.SMOKE, ((Vector4f)c02444_Vh).x, ((Vector4f)c02444_Vh).y, ((Vector4f)c02444_Vh).z, 0.1f);
            }
        }
        if (n == this.tick(208)) {
            c02444_Vh = this.position(c05158_eH, c05151_eA, "misc_bone_2", 0.0f, 0.0f, 0.0f, f2);
            for (n2 = 0; n2 < 10; ++n2) {
                this.spawnParticle(c05158_eH, C03456_aOl.SMOKE, ((Vector4f)c02444_Vh).x, ((Vector4f)c02444_Vh).y, ((Vector4f)c02444_Vh).z, 0.1f);
            }
            c02444_Vh = this.position(c05158_eH, c05151_eA, "misc_bone_3", 0.0f, 0.0f, 0.0f, f2);
            for (n2 = 0; n2 < 10; ++n2) {
                this.spawnParticle(c05158_eH, C03456_aOl.SMOKE, ((Vector4f)c02444_Vh).x, ((Vector4f)c02444_Vh).y, ((Vector4f)c02444_Vh).z, 0.1f);
            }
        }
    }
}


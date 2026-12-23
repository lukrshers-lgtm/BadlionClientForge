/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.valentines;

import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03456_aOl;
import net.badlion.a.C05151_eA;
import net.badlion.a.C05158_eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@C02746_aBQ
public class BlowKissEmote
extends PropEmote {
    public BlowKissEmote() {
        this.props("prop_heart");
    }

    @Override
    public void progressAnimation(C05158_eH c05158_eH, C05151_eA c05151_eA, int n, float f2) {
        int n2;
        Vector4f vector4f;
        if (n > this.tick(17) && n < this.tick(55)) {
            vector4f = this.position(c05158_eH, c05151_eA, "low_right_arm.end", 0.0f, 0.15f, 0.0f, f2);
            int n3 = 7;
            for (n2 = 0; n2 < n3; ++n2) {
                c05158_eH.a(C03456_aOl.FLAME, (double)vector4f.x, (double)vector4f.y, (double)vector4f.z, 0.0, 0.0, 0.0);
            }
            vector4f = this.position(c05158_eH, c05151_eA, "low_left_arm.end", 0.0f, 0.15f, 0.0f, f2);
            n3 = 7;
            for (n2 = 0; n2 < n3; ++n2) {
                c05158_eH.a(C03456_aOl.FLAME, (double)vector4f.x, (double)vector4f.y, (double)vector4f.z, 0.0, 0.0, 0.0);
            }
        }
        if (n == this.tick(152)) {
            vector4f = this.position(c05158_eH, c05151_eA, "misc_bone_2", 0.0f, 0.0f, -0.125f, f2);
            for (n2 = 0; n2 < 10; ++n2) {
                this.spawnParticle(c05158_eH, C03456_aOl.SMOKE, vector4f.x, vector4f.y, vector4f.z, 0.05f);
            }
        }
    }
}


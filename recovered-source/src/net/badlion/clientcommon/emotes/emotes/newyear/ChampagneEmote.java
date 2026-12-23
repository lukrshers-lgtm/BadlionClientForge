/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.newyear;

import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03456_aOl;
import net.badlion.a.C05151_eA;
import net.badlion.a.C05152_eB;
import net.badlion.a.C05158_eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@C02746_aBQ
public class ChampagneEmote
extends PropEmote {
    public ChampagneEmote() {
        this.props("prop_champagne_bottle", "prop_champagne_flying_cork");
    }

    @Override
    public void stopAnimation(C05158_eH c05158_eH) {
        super.stopAnimation(c05158_eH);
        c05158_eH.q((String)"prop_champagne_cork").visible = false;
    }

    @Override
    public void progressAnimation(C05158_eH c05158_eH, C05151_eA c05151_eA, int n, float f2) {
        C05152_eB c05152_eB;
        boolean bl = c05158_eH.q((String)"prop_champagne_cork").visible = n < this.tick(75);
        if (n > this.tick(80) && n < this.tick(160)) {
            c05152_eB = c05151_eA.pF.get("low_right_arm.item");
            Vector4f vector4f = this.direction(c05158_eH, c05152_eB, 0.0f, 0.0f, -1.0f, f2);
            float f3 = vector4f.x * 0.1f + this.rand(0.05f);
            float f4 = vector4f.y * 0.1f + this.rand(0.05f);
            float f5 = vector4f.z * 0.1f + this.rand(0.05f);
            Vector4f vector4f2 = c05158_eH.a(c05152_eB, 0.0f, 0.0f, -0.625f, f2);
            c05158_eH.a(C03456_aOl.END_ROD, (double)vector4f2.x, (double)vector4f2.y, (double)vector4f2.z, (double)f3, (double)f4, (double)f5);
        }
        if (n == this.tick(83)) {
            c05152_eB = c05158_eH.a(c05151_eA.pF.get("misc_bone_2"), 0.0f, 0.0f, 0.0f, f2);
            for (int i = 0; i < 15; ++i) {
                this.spawnParticle(c05158_eH, C03456_aOl.EXPLODE, ((Vector4f)c05152_eB).x, ((Vector4f)c05152_eB).y, ((Vector4f)c05152_eB).z, 0.01f);
            }
        }
    }
}


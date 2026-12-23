/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.emoticons;

import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03456_aOl;
import net.badlion.a.C05151_eA;
import net.badlion.a.C05158_eH;
import net.badlion.clientcommon.emotes.emotes.Emote;
import org.joml.Vector4f;

@C02746_aBQ
public class StarPowerEmote
extends Emote {
    @Override
    public void progressAnimation(C05158_eH c05158_eH, C05151_eA c05151_eA, int n, float f2) {
        Vector4f vector4f;
        if (n == 30) {
            vector4f = this.position(c05158_eH, c05151_eA, "low_right_arm.end", 0.0f, 0.15f, 0.0f, f2);
            int n2 = 15;
            for (int i = 0; i < n2; ++i) {
                this.spawnParticle(c05158_eH, C03456_aOl.END_ROD, vector4f.x, vector4f.y, vector4f.z, 0.025f);
            }
        }
        if (n >= 33 && n < 43) {
            vector4f = this.position(c05158_eH, c05151_eA, "low_right_arm.end", 0.0f, 0.15f, 0.0f, f2);
            float f3 = 1.0f;
            float f4 = 0.0f;
            float f5 = 0.0f;
            float f6 = (float)(n - 33) / 10.0f;
            if (!((double)f6 < 0.2)) {
                if ((double)f6 < 0.35) {
                    f4 = 0.5f;
                } else if ((double)f6 < 0.45) {
                    f4 = 1.0f;
                } else if ((double)f6 < 0.65) {
                    f3 = 0.25f;
                    f4 = 1.0f;
                } else if ((double)f6 < 0.85) {
                    f3 = 0.0f;
                    f4 = 0.75f;
                    f5 = 1.0f;
                } else {
                    f3 = 0.0f;
                    f4 = 0.0f;
                    f5 = 1.0f;
                }
            }
            int n3 = 7;
            for (int i = 0; i < n3; ++i) {
                c05158_eH.a(C03456_aOl.SPELL_MOB, (double)vector4f.x + rand.nextDouble() * 0.05 - 0.025, (double)vector4f.y + rand.nextDouble() * 0.05 - 0.025, (double)vector4f.z + rand.nextDouble() * 0.05 - 0.025, (double)f3, (double)f4, (double)f5);
            }
        }
    }
}


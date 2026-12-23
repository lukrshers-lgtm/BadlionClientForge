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
public class PureSaltEmote
extends Emote {
    @Override
    public void progressAnimation(C05158_eH c05158_eH, C05151_eA c05151_eA, int n, float f2) {
        if (n > 18 && n <= 78 && n % 2 == 0) {
            int n2;
            Vector4f vector4f = this.position(c05158_eH, c05151_eA, "low_right_arm.end", 0.0f, 0.15f, 0.0f, f2);
            int n3 = n2 = n == 78 ? 12 : 1;
            for (int i = 0; i < n2; ++i) {
                c05158_eH.a(C03456_aOl.SALT, (double)vector4f.x, (double)vector4f.y, (double)vector4f.z, (double)this.rand(0.05f), (double)this.rand(0.05f), (double)0.1f);
            }
        }
    }
}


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
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@C02746_aBQ
public class PopcornEmote
extends PropEmote {
    public PopcornEmote() {
        this.props("prop_popcorn");
    }

    @Override
    public void progressAnimation(C05158_eH c05158_eH, C05151_eA c05151_eA, int n, float f2) {
        if (n == 8 || n == 32 || n == 56 || n == 86) {
            Vector4f vector4f = this.position(c05158_eH, c05151_eA, "low_right_arm.end", 0.0f, 0.15f, 0.0f, f2);
            int n2 = 15;
            for (int i = 0; i < n2; ++i) {
                c05158_eH.a(C03456_aOl.POPCORN, (double)vector4f.x, (double)vector4f.y, (double)vector4f.z, 0.0, 0.1, 0.0);
            }
        }
    }
}


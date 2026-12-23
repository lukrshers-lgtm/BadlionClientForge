/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.halloween;

import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03456_aOl;
import net.badlion.a.C05151_eA;
import net.badlion.a.C05158_eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@C02746_aBQ
public class TrickOrTreatEmote
extends PropEmote {
    public TrickOrTreatEmote() {
        this.props("prop_candy_bag");
    }

    @Override
    public void progressAnimation(C05158_eH c05158_eH, C05151_eA c05151_eA, int n, float f2) {
        if (n == 14 || n == 144) {
            Vector4f vector4f = this.position(c05158_eH, c05151_eA, "low_right_arm.end", 0.0f, 0.15f, 0.0f, f2);
            int n2 = 15;
            for (int i = 0; i < n2; ++i) {
                this.spawnParticle(c05158_eH, C03456_aOl.EXPLODE, vector4f.x, vector4f.y, vector4f.z, 0.025f);
            }
        }
    }
}


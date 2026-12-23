/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.christmas;

import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03456_aOl;
import net.badlion.a.C05151_eA;
import net.badlion.a.C05158_eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@C02746_aBQ
public class ChimneyEmote
extends PropEmote {
    public ChimneyEmote() {
        this.props("prop_chimney");
    }

    @Override
    public void progressAnimation(C05158_eH c05158_eH, C05151_eA c05151_eA, int n, float f2) {
        int n2 = rand.nextInt(6) + 4;
        if (n % n2 == 0 && n > 10 && n < 143) {
            Vector4f vector4f = this.position(c05158_eH, c05151_eA, "misc_bone_1", 0.0f, 0.4f, 0.0f, f2);
            for (int i = 0; i < 25; ++i) {
                float f3 = vector4f.x + this.rand(0.3f);
                float f4 = vector4f.z + this.rand(0.3f);
                c05158_eH.a(C03456_aOl.SMOKE, (double)f3, (double)vector4f.y, (double)f4, (double)this.rand(0.05f), (double)(0.025f + this.rand(0.01f)), (double)this.rand(0.05f));
            }
        }
    }
}


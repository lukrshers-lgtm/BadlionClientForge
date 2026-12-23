/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.autumn;

import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03456_aOl;
import net.badlion.a.C05151_eA;
import net.badlion.a.C05158_eH;
import net.badlion.clientcommon.emotes.emotes.Emote;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@C02746_aBQ
public class RainEmote
extends PropEmote {
    public RainEmote() {
        this.props("prop_umbrella_2");
    }

    @Override
    public void progressAnimation(C05158_eH c05158_eH, C05151_eA c05151_eA, int n, float f2) {
        if (n > 20 && n < 105) {
            Vector4f vector4f = this.position(c05158_eH, c05151_eA, "anchor", 0.0f, 0.0f, 0.0f, f2);
            vector4f.add(0.0f, 4.0f, 0.0f, 0.0f);
            int n2 = Emote.rand.nextInt(12);
            for (int i = 0; i < n2; ++i) {
                c05158_eH.a(C03456_aOl.WATER_DROP, (double)vector4f.x + Math.max(Emote.rand.nextDouble(), 0.25) * (double)(Emote.rand.nextBoolean() ? -1 : 1) * 2.5, (double)vector4f.y, (double)vector4f.z + Math.max(Emote.rand.nextDouble(), 0.25) * (double)(Emote.rand.nextBoolean() ? -1 : 1) * 2.5, 0.0, 0.0, 0.0);
            }
        }
    }
}


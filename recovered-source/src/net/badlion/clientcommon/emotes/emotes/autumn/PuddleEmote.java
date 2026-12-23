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
public class PuddleEmote
extends PropEmote {
    public PuddleEmote() {
        this.props("prop_umbrella");
    }

    @Override
    public void progressAnimation(C05158_eH c05158_eH, C05151_eA c05151_eA, int n, float f2) {
        if (n == 18 || n == 24 || n == 30 || n == 36) {
            Vector4f vector4f = this.position(c05158_eH, c05151_eA, "anchor", 0.0f, 0.0f, 0.0f, f2);
            vector4f.sub(0.0f, 0.5f, 0.0f, 0.0f);
            int n2 = 10;
            for (int i = 0; i < n2; ++i) {
                c05158_eH.a(C03456_aOl.WATER_DROP, (double)vector4f.x + (Emote.rand.nextDouble() - 0.5), (double)vector4f.y, (double)vector4f.z + (Emote.rand.nextDouble() - 0.5), Emote.rand.nextDouble() * (double)0.05f, Emote.rand.nextDouble() * (double)0.05f, Emote.rand.nextDouble() * (double)0.05f);
            }
        }
    }
}


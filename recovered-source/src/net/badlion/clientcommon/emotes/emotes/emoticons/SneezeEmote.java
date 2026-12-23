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
public class SneezeEmote
extends Emote {
    @Override
    public void progressAnimation(C05158_eH c05158_eH, C05151_eA c05151_eA, int n, float f2) {
        super.progressAnimation(c05158_eH, c05151_eA, n, f2);
        if (n == this.tick(121) - 1) {
            Vector4f vector4f = c05158_eH.a(c05151_eA.pF.get("head"), 0.0f, 0.125f, 0.25f, f2);
            for (int i = 0; i < 10; ++i) {
                c05158_eH.a(C03456_aOl.CLOUD, (double)vector4f.x, (double)vector4f.y, (double)vector4f.z, (double)this.rand(0.05f), (double)-0.025f, (double)this.rand(0.05f));
            }
        }
    }
}


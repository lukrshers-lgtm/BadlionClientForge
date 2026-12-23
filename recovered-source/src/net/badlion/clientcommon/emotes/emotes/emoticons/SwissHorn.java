/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.emoticons;

import java.util.Random;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03456_aOl;
import net.badlion.a.C05151_eA;
import net.badlion.a.C05158_eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@C02746_aBQ
public class SwissHorn
extends PropEmote {
    private transient int lastTick = 0;

    public SwissHorn() {
        this.props("prop_swiss_horn");
    }

    @Override
    public void progressAnimation(C05158_eH c05158_eH, C05151_eA c05151_eA, int n, float f2) {
        if (n > this.tick(61) && n < this.tick(94) && this.lastTick != n) {
            this.lastTick = n;
            Random random = new Random();
            Vector4f vector4f = this.position(c05158_eH, c05151_eA, "misc_bone_2", random.nextFloat() / 6.0f, 0.15f, random.nextFloat() / 6.0f, f2);
            c05158_eH.a(C03456_aOl.NOTE, (double)vector4f.x, (double)vector4f.y, (double)vector4f.z, (double)random.nextFloat(), 1.6, 0.0);
        }
    }
}


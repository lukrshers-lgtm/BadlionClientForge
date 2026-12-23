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
public class SmokeBombEmote
extends PropEmote {
    @Override
    public void progressAnimation(C05158_eH c05158_eH, C05151_eA c05151_eA, int n, float f2) {
        if (n >= this.tick(23) && n < this.tick(33)) {
            Vector4f vector4f = this.position(c05158_eH, c05151_eA, "low_left_arm.item", 0.0f, 0.15f, 0.0f, f2);
            Random random = new Random();
            for (int i = 0; i < 25; ++i) {
                this.spawnParticle(c05158_eH, C03456_aOl.SMOKE, vector4f.x + (1.0f - random.nextFloat() * 2.0f), vector4f.y + random.nextFloat() * 2.0f, vector4f.z + (1.0f - random.nextFloat() * 2.0f), 0.05f);
            }
        }
    }
}


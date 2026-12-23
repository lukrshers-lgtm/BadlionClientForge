/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.valentines;

import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03456_aOl;
import net.badlion.a.C05151_eA;
import net.badlion.a.C05158_eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@C02746_aBQ
public class RoseEmote
extends PropEmote {
    public RoseEmote() {
        this.props("prop_rose");
    }

    @Override
    public void progressAnimation(C05158_eH c05158_eH, C05151_eA c05151_eA, int n, float f2) {
        if (n == this.tick(91)) {
            Vector4f vector4f = this.position(c05158_eH, c05151_eA, "body", 0.375f, 0.25f, -0.25f, f2);
            for (int i = 0; i < 10; ++i) {
                this.spawnParticle(c05158_eH, C03456_aOl.EXPLODE, vector4f.x, vector4f.y, vector4f.z, 0.01f);
            }
        }
    }
}


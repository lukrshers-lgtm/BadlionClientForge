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
public class IceSkatingEmote
extends PropEmote {
    public IceSkatingEmote() {
        this.props("prop_skates");
    }

    @Override
    public void progressAnimation(C05158_eH c05158_eH, C05151_eA c05151_eA, int n, float f2) {
        boolean bl;
        boolean bl2 = this.tick(40) < n && n < this.tick(90);
        boolean bl3 = bl = this.tick(95) < n && n < this.tick(140);
        if ((bl2 || bl) && n % 5 == 0) {
            String string = bl2 ? "low_leg_right" : "low_left_leg";
            Vector4f vector4f = this.position(c05158_eH, c05151_eA, string, 0.0f, 0.3125f, 0.0f, 0.1f);
            for (int i = 0; i < 2; ++i) {
                this.spawnParticle(c05158_eH, C03456_aOl.END_ROD, vector4f.x, vector4f.y, vector4f.z, 0.05f);
            }
        }
    }
}


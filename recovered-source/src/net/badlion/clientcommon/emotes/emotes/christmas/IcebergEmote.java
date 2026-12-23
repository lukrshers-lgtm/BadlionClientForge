/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.christmas;

import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C03456_aOl;
import net.badlion.a.C05151_eA;
import net.badlion.a.C05158_eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@C02746_aBQ
public class IcebergEmote
extends PropEmote {
    public IcebergEmote() {
        this.props("prop_iceberg");
    }

    @Override
    public void progressAnimation(C05158_eH c05158_eH, C05151_eA c05151_eA, int n, float f2) {
        super.progressAnimation(c05158_eH, c05151_eA, n, f2);
        if (n <= 60 && n >= 40 && n % 2 == 0) {
            int n2 = (n - 40) / 2;
            Vector4f vector4f = this.position(c05158_eH, c05151_eA, "anchor", 0.0f, 0.0f, 0.0f, f2);
            float f3 = this.version().ordinal() >= C02749_aBT.v1_12.ordinal() ? 0.9f : 0.6f;
            float f4 = 1.0f - Math.abs((float)(n - 40) / 20.0f - 0.5f) * 2.0f;
            f3 *= f4 * f4 * f4 * 0.5f + 0.5f;
            for (int i = 0; i < 64; ++i) {
                float f5 = (float)Math.cos((double)((float)i / 64.0f) * Math.PI * 2.0) * f3 + this.rand(0.1f);
                float f6 = (float)Math.sin((double)((float)i / 64.0f) * Math.PI * 2.0) * f3 + this.rand(0.1f);
                this.spawnParticle(c05158_eH, C03456_aOl.END_ROD, vector4f.x + f5, (double)vector4f.y + ((double)((float)n2 / 9.0f) * 1.8 - 0.5) + (double)this.rand(0.1f), vector4f.z + f6, 0.025f);
            }
        }
    }
}


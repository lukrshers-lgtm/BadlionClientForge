/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.anime;

import net.badlion.a.C02382_UY;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03456_aOl;
import net.badlion.a.C05125_db;
import net.badlion.a.C05151_eA;
import net.badlion.a.C05158_eH;
import net.badlion.clientcommon.emotes.emotes.Emote;
import org.joml.Vector4f;

@C02746_aBQ
public class AvatarV2Emote
extends Emote {
    private static final int PARTICLES = 50;
    private transient C02444_Vh stone;
    private transient float radius = 0.0f;

    public AvatarV2Emote() {
        if (C05125_db.getInstance() != null) {
            this.stone = this.version().is1_14AndUp() ? C05125_db.minecraft.UX().j("stone", true) : C05125_db.minecraft.UX().a(C02382_UY.STONE, 1, 0);
        }
    }

    @Override
    public void startAnimation(C05158_eH c05158_eH) {
        this.radius = 0.0f;
        super.startAnimation(c05158_eH);
    }

    @Override
    public void progressAnimation(C05158_eH c05158_eH, C05151_eA c05151_eA, int n, float f2) {
        Vector4f vector4f;
        double d2;
        int n2;
        if (n < 115) {
            Vector4f vector4f2 = this.position(c05158_eH, c05151_eA, "anchor", 0.0f, 0.0f, 0.0f, f2).sub(0.1f, 0.5f, 0.1f, 0.0f);
            vector4f2.add(Emote.rand.nextFloat() / 4.0f, Emote.rand.nextBoolean() ? 0.0f : Emote.rand.nextFloat(), Emote.rand.nextFloat() / 4.0f, 0.0f);
            c05158_eH.a(C03456_aOl.SMOKE, (double)vector4f2.x, (double)vector4f2.y, (double)vector4f2.z, 0.0, 0.025, 0.0);
        }
        if (n == 15) {
            double d3 = 0.12566370614359174;
            for (n2 = 0; n2 < 50; ++n2) {
                d2 = d3 * (double)n2;
                vector4f = this.position(c05158_eH, c05151_eA, "anchor", 0.0f, 0.0f, 0.0f, f2).sub(0.1f, 0.5f, 0.1f, 0.0f).add(0.5f * (float)Math.cos(d2), 0.5f, 0.5f * (float)Math.sin(d2), 0.0f);
                c05158_eH.a(C03456_aOl.CLOUD, (double)vector4f.x, (double)vector4f.y, (double)vector4f.z, (double)(0.5f * (float)Math.cos(d2)), 0.0, (double)(0.5f * (float)Math.sin(d2)));
            }
        }
        if (n == 45) {
            double d4 = 0.12566370614359174;
            for (n2 = 0; n2 < 50; ++n2) {
                d2 = d4 * (double)n2;
                vector4f = this.position(c05158_eH, c05151_eA, "anchor", 0.0f, 0.0f, 0.0f, f2).sub(0.1f, 0.5f, 0.1f, 0.0f).add(0.5f * (float)Math.cos(d2), 0.5f, 0.5f * (float)Math.sin(d2), 0.0f);
                c05158_eH.a(C03456_aOl.FLAME, (double)vector4f.x, (double)vector4f.y, (double)vector4f.z, (double)(0.5f * (float)Math.cos(d2)), 0.0, (double)(0.5f * (float)Math.sin(d2)));
            }
        }
        if (n >= 70 && n <= 85 && n % 2 == 0) {
            if (n == 70) {
                this.radius = 0.0f;
            }
            double d5 = 0.25132741228718347;
            for (n2 = 0; n2 < 25; ++n2) {
                d2 = d5 * (double)n2;
                vector4f = this.position(c05158_eH, c05151_eA, "anchor", 0.0f, 0.0f, 0.0f, f2).sub(0.1f, 0.5f, 0.1f, 0.0f).add(this.radius * (float)Math.cos(d2), 0.5f, this.radius * (float)Math.sin(d2), 0.0f);
                c05158_eH.a(C03456_aOl.WATER_DROP, (double)vector4f.x, (double)vector4f.y, (double)vector4f.z, (double)((float)Math.cos(d2)), 0.0, (double)((float)Math.sin(d2)));
            }
            this.radius = (float)((double)this.radius + 0.5);
        }
        if (n > 95 && n <= 108 && n % 2 == 0) {
            if (n == 96) {
                this.radius = 0.0f;
            }
            double d6 = 0.25132741228718347;
            for (n2 = 0; n2 < 25; ++n2) {
                d2 = d6 * (double)n2;
                vector4f = this.position(c05158_eH, c05151_eA, "anchor", 0.0f, 0.0f, 0.0f, f2).sub(0.1f, 0.5f, 0.1f, 0.0f).add(this.radius * (float)Math.cos(d2), 0.5f, this.radius * (float)Math.sin(d2), 0.0f);
                c05158_eH.a(this.stone, (double)vector4f.x, (double)vector4f.y, (double)vector4f.z, (double)((float)Math.cos(d2)), 0.0, (double)(this.radius * (float)Math.sin(d2)));
            }
            this.radius = (float)((double)this.radius + 0.4);
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.christmas;

import net.badlion.a.C02474_WK;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03456_aOl;
import net.badlion.a.C03980_agw;
import net.badlion.a.C05125_db;
import net.badlion.a.C05151_eA;
import net.badlion.a.C05158_eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@C02746_aBQ
public class SnowingEmote
extends PropEmote {
    private transient C02474_WK particles;

    public SnowingEmote() {
        if (C05125_db.getInstance() != null) {
            this.particles = C05125_db.jd.dY("blc/textures/slideout/emotes/mc-particles.png");
        }
        this.props("prop_cloud");
    }

    @Override
    public void progressAnimation(C05158_eH c05158_eH, C05151_eA c05151_eA, int n, float f2) {
        int n2;
        float f3;
        super.progressAnimation(c05158_eH, c05151_eA, n, f2);
        int n3 = 15 + rand.nextInt(10);
        if (n > 25 && n <= 170 && n % n3 == 0) {
            Vector4f vector4f = this.position(c05158_eH, c05151_eA, "misc_bone_2", 0.0f, 0.25f, 0.0f, f2);
            f3 = 0.25f + rand.nextFloat() * 0.625f;
            for (n2 = 0; n2 < 15; ++n2) {
                if (!(rand.nextFloat() > 0.75f)) continue;
                float f4 = (float)Math.cos((double)((float)n2 / 15.0f) * Math.PI * 2.0) * f3;
                float f5 = (float)Math.sin((double)((float)n2 / 15.0f) * Math.PI * 2.0) * f3;
                c05158_eH.a(C03456_aOl.END_ROD, (double)(vector4f.x + f4 + this.rand(0.2f)), (double)(vector4f.y + this.rand(0.05f)), (double)(vector4f.z + f5 + this.rand(0.2f)), 0.0, (double)(-(0.075f + this.rand(0.025f))), 0.0);
            }
        }
        float f6 = 0.1f;
        f3 = C03980_agw.f((float)n + f2, 76.0f, 113.0f, 115.0f, 162.0f);
        C05125_db.minecraft.UN().q(this.particles);
        C05125_db.iW.adU();
        C05125_db.iW.aen();
        C05125_db.iW.adX();
        C05125_db.iW.aet();
        c05158_eH.a(c05151_eA.pF.get("misc_bone_1"));
        C05125_db.iW.r(f6, f6, f6);
        n2 = 1 + (int)(Math.floor(f3 * 7.0f) * 8.0);
        C05125_db.iY.b(-1, -1, n2, 89.0f, 7, 7, 2, 2, 128.0f, 128.0f);
        C05125_db.iW.aeu();
        C05125_db.iW.adW();
    }
}


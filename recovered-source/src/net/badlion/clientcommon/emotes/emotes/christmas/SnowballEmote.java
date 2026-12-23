/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.christmas;

import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03456_aOl;
import net.badlion.a.C03980_agw;
import net.badlion.a.C05125_db;
import net.badlion.a.C05151_eA;
import net.badlion.a.C05158_eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@C02746_aBQ
public class SnowballEmote
extends PropEmote {
    public SnowballEmote() {
        this.props("prop_grave_base");
    }

    @Override
    public void startAnimation(C05158_eH c05158_eH) {
        super.startAnimation(c05158_eH);
        c05158_eH.q((String)"prop_grave_base").texture = C05125_db.jd.dY(this.version().is1_14AndUp() ? "textures/block/snow.png" : "textures/blocks/snow.png");
    }

    @Override
    public void progressAnimation(C05158_eH c05158_eH, C05151_eA c05151_eA, int n, float f2) {
        float f3;
        Vector4f vector4f;
        boolean bl;
        super.progressAnimation(c05158_eH, c05151_eA, n, f2);
        boolean bl2 = bl = n == this.tick(47) || n == this.tick(91) || n == this.tick(65) || n == this.tick(74) || n == this.tick(103) || n == this.tick(152);
        if (bl) {
            vector4f = this.position(c05158_eH, c05151_eA, "misc_bone_2", 0.0f, 0.2f, 0.0f, f2);
            for (int i = 0; i < 30; ++i) {
                this.spawnParticle(c05158_eH, C03456_aOl.SNOW_PUFF, vector4f.x, vector4f.y, vector4f.z, 0.005f);
            }
        }
        if (this.tick(153) == n) {
            vector4f = this.direction(c05158_eH, c05151_eA.pF.get("low_right_arm.end"), f2);
            double d2 = vector4f.x;
            double d3 = vector4f.y;
            double d4 = vector4f.z;
            vector4f = this.position(c05158_eH, c05151_eA, "low_right_arm.end", 0.0f, 0.0f, 0.0f, f2);
            c05158_eH.b(vector4f.x, vector4f.y, vector4f.z, d2, d3 + (double)0.01f, d4);
        }
        if ((f3 = C03980_agw.f((float)n + f2, this.tick(24), this.tick(27), this.tick(144), this.tick(154))) > 0.0f) {
            C05125_db.iW.aep();
            C05125_db.iW.adU();
            C05125_db.iW.aek();
            if (this.version().is1_15()) {
                C05125_db.iW.adZ();
            }
            C05125_db.iW.aet();
            c05158_eH.a(c05151_eA.pF.get("misc_bone_2"));
            C05125_db.iW.s(0.0f, 0.3f, 0.0f);
            C05125_db.iW.r(0.25f, 0.25f, 0.25f);
            C05125_db.minecraft.UN().q(C05125_db.jd.dY(this.version().is1_14AndUp() ? "textures/item/snowball.png" : "textures/items/snowball.png"));
            C05125_db.iY.b(-1, -1, 0.0f, 0.0f, 16, 16, 2, 2, 16.0f, 16.0f);
            C05125_db.iW.aeu();
            if (this.version().is1_15()) {
                C05125_db.iW.adY();
            }
            C05125_db.iW.aeq();
            C05125_db.iW.aej();
        }
    }
}


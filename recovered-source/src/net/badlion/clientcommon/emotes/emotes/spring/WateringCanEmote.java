/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.spring;

import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03456_aOl;
import net.badlion.a.C05125_db;
import net.badlion.a.C05151_eA;
import net.badlion.a.C05158_eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@C02746_aBQ
public class WateringCanEmote
extends PropEmote {
    public WateringCanEmote() {
        this.props("prop_flower_dirt", "prop_watering_can", "prop_flowers");
    }

    @Override
    public void startAnimation(C05158_eH c05158_eH) {
        super.startAnimation(c05158_eH);
        c05158_eH.q((String)"prop_flower_dirt").texture = C05125_db.jd.dY(this.version().is1_14AndUp() ? "textures/block/dirt.png" : "textures/blocks/dirt.png");
    }

    @Override
    public void progressAnimation(C05158_eH c05158_eH, C05151_eA c05151_eA, int n, float f2) {
        if (n > 10 && n < 50 && n % 5 == 0) {
            Vector4f vector4f = this.position(c05158_eH, c05151_eA, "misc_bone_2", 0.0f, 0.0f, 0.0f, f2);
            c05158_eH.a(C03456_aOl.WATER_DROP, (double)vector4f.x, (double)vector4f.y + 0.2, (double)vector4f.z, 0.0, 0.0, 0.0);
        }
    }
}


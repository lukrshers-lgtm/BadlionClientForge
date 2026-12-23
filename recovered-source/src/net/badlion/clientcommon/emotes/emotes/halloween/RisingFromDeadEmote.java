/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.halloween;

import net.badlion.a.C02382_UY;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C05125_db;
import net.badlion.a.C05151_eA;
import net.badlion.a.C05158_eH;
import net.badlion.clientcommon.emotes.emotes.Emote;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@C02746_aBQ
public class RisingFromDeadEmote
extends PropEmote {
    private transient C02444_Vh dirt;

    public RisingFromDeadEmote() {
        if (C05125_db.getInstance() != null) {
            this.dirt = C05125_db.minecraft.UX().b(C02382_UY.DIRT);
        }
        this.props("prop_grave", "prop_grave_base");
    }

    @Override
    public void startAnimation(C05158_eH c05158_eH) {
        super.startAnimation(c05158_eH);
        c05158_eH.q((String)"prop_grave_base").texture = C05125_db.jd.dY(this.version().is1_14AndUp() ? "textures/block/dirt.png" : "textures/blocks/dirt.png");
    }

    @Override
    public void progressAnimation(C05158_eH c05158_eH, C05151_eA c05151_eA, int n, float f2) {
        int n2;
        int n3;
        Vector4f vector4f;
        if (n == 1 || n == 21 || n == 48 || n == 88 || n == 104) {
            vector4f = this.position(c05158_eH, c05151_eA, "misc_bone_1", 0.0f, 0.0f, 0.0f, f2);
            n3 = 10;
            if (n == 1 || n == 21) {
                n3 = 20;
            }
            for (n2 = 0; n2 < n3; ++n2) {
                c05158_eH.a(this.dirt, (double)vector4f.x, (double)vector4f.y, (double)vector4f.z, Emote.rand.nextDouble() * (double)0.05f, Emote.rand.nextDouble() * (double)0.05f, Emote.rand.nextDouble() * (double)0.05f);
            }
        }
        if (n == 83) {
            vector4f = this.position(c05158_eH, c05151_eA, "low_right_arm.end", 0.0f, 0.0f, 0.0f, f2);
            n3 = 10;
            for (n2 = 0; n2 < n3; ++n2) {
                c05158_eH.a(this.dirt, (double)vector4f.x, (double)vector4f.y, (double)vector4f.z, Emote.rand.nextDouble() * (double)0.05f, Emote.rand.nextDouble() * (double)0.05f, Emote.rand.nextDouble() * (double)0.05f);
            }
        }
    }
}


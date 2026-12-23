/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.christmas;

import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C05125_db;
import net.badlion.a.C05151_eA;
import net.badlion.a.C05152_eB;
import net.badlion.a.C05158_eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@C02746_aBQ
public class CoalEmote
extends PropEmote {
    private transient C02444_Vh coal;

    public CoalEmote() {
        if (C05125_db.getInstance() != null) {
            this.coal = C05125_db.minecraft.UX().b(C02449_Vm.COAL);
        }
        this.props("prop_grave_base");
    }

    @Override
    public void startAnimation(C05158_eH c05158_eH) {
        super.startAnimation(c05158_eH);
        c05158_eH.q((String)"prop_grave_base").texture = C05125_db.jd.dY(this.version().is1_14AndUp() ? "textures/block/coal_block.png" : "textures/blocks/coal_block.png");
    }

    @Override
    public void progressAnimation(C05158_eH c05158_eH, C05151_eA c05151_eA, int n, float f2) {
        boolean bl;
        boolean bl2 = n == this.tick(116) || n == this.tick(137) || n == this.tick(157) || n == this.tick(179);
        boolean bl3 = bl = n == this.tick(128) || n == this.tick(148) || n == this.tick(168) || n == this.tick(193);
        if (bl2 || bl) {
            C05152_eB c05152_eB = c05151_eA.pF.get(bl ? "low_left_arm.end" : "low_right_arm.end");
            Vector4f vector4f = this.direction(c05158_eH, c05152_eB, f2);
            float f3 = vector4f.x * 3.5f + this.rand(0.1f);
            float f4 = vector4f.y * 3.5f + this.rand(0.1f);
            float f5 = vector4f.z * 3.5f + this.rand(0.1f);
            Vector4f vector4f2 = c05158_eH.a(c05152_eB, 0.0f, 0.25f, 0.0f, f2);
            for (int i = 0; i < 15; ++i) {
                c05158_eH.a(this.coal, (double)(vector4f2.x + this.rand(0.2f)), (double)vector4f2.y, (double)(vector4f2.z + this.rand(0.2f)), (double)f3, (double)f4, (double)f5);
            }
        }
    }
}


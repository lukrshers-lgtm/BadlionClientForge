/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.thanksgiving;

import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C05125_db;
import net.badlion.a.C05151_eA;
import net.badlion.a.C05158_eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@C02746_aBQ
public class TurkeyEmote
extends PropEmote {
    private transient C02444_Vh chicken;

    public TurkeyEmote() {
        if (C05125_db.getInstance() != null) {
            this.chicken = C05125_db.minecraft.UX().b(C02449_Vm.COOKED_CHICKEN);
        }
        this.props("prop_turkey");
    }

    @Override
    public void progressAnimation(C05158_eH c05158_eH, C05151_eA c05151_eA, int n, float f2) {
        if (n == 82) {
            Vector4f vector4f = this.position(c05158_eH, c05151_eA, "misc_bone_1", 0.0f, 0.125f, 0.0f, f2);
            for (int i = 0; i < 20; ++i) {
                c05158_eH.a(this.chicken, (double)vector4f.x, (double)vector4f.y, (double)vector4f.z, (double)this.rand(0.25f), rand.nextDouble() * 0.2 + 0.1, (double)this.rand(0.25f));
            }
        }
    }
}


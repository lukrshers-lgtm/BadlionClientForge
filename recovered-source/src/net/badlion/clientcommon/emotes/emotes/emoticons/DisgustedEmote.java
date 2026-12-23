/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.emoticons;

import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C05125_db;
import net.badlion.a.C05151_eA;
import net.badlion.a.C05158_eH;
import net.badlion.clientcommon.emotes.emotes.Emote;
import org.joml.Vector4f;

@C02746_aBQ
public class DisgustedEmote
extends Emote {
    private transient C02444_Vh greenDye;

    public DisgustedEmote() {
        if (C05125_db.getInstance() != null) {
            this.greenDye = this.version().is1_14AndUp() ? C05125_db.minecraft.UX().j("green_dye", false) : C05125_db.minecraft.UX().a(C02449_Vm.DYE, 1, 2);
        }
    }

    @Override
    public void progressAnimation(C05158_eH c05158_eH, C05151_eA c05151_eA, int n, float f2) {
        super.progressAnimation(c05158_eH, c05151_eA, n, f2);
        if (n >= this.tick(117) && n < this.tick(140)) {
            for (int i = 0; i < 10; ++i) {
                Vector4f vector4f = c05158_eH.a(c05151_eA.pF.get("head"), 0.0f, 0.125f, 0.25f, f2);
                c05158_eH.a(this.greenDye, (double)(vector4f.x + this.rand(0.1f)), (double)vector4f.y, (double)(vector4f.z + this.rand(0.1f)), (double)this.rand(0.05f), -0.125, (double)this.rand(0.05f));
            }
        }
    }
}


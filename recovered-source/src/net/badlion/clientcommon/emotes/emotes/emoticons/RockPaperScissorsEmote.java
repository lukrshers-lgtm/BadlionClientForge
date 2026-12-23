/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.emotes.emotes.emoticons;

import net.badlion.a.C02382_UY;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03980_agw;
import net.badlion.a.C05125_db;
import net.badlion.a.C05151_eA;
import net.badlion.a.C05158_eH;
import net.badlion.clientcommon.emotes.emotes.Emote;

@C02746_aBQ
public class RockPaperScissorsEmote
extends Emote {
    @C02746_aBQ
    public String suffix = "";

    @Override
    public void startAnimation(C05158_eH c05158_eH) {
        super.startAnimation(c05158_eH);
        int n = Emote.rand.nextInt(3);
        C02444_Vh c02444_Vh = n == 0 ? C05125_db.minecraft.UX().b(C02382_UY.STONE) : (n == 1 ? C05125_db.minecraft.UX().b(C02449_Vm.PAPER) : C05125_db.minecraft.UX().b(C02449_Vm.SHEARS));
        c05158_eH.a(c02444_Vh);
        c05158_eH.o(0.0f);
    }

    @Override
    public void stopAnimation(C05158_eH c05158_eH) {
        super.stopAnimation(c05158_eH);
        c05158_eH.a((C02444_Vh)null);
        c05158_eH.o(0.0f);
    }

    @Override
    public void progressAnimation(C05158_eH c05158_eH, C05151_eA c05151_eA, int n, float f2) {
        c05158_eH.o(C03980_agw.f((float)n + f2, 25.0f, 30.0f, 50.0f, 55.0f));
    }
}


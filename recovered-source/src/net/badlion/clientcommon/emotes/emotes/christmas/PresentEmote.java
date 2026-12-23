/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.emotes.emotes.christmas;

import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03980_agw;
import net.badlion.a.C05125_db;
import net.badlion.a.C05151_eA;
import net.badlion.a.C05158_eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;

@C02746_aBQ
public class PresentEmote
extends PropEmote {
    @C02746_aBQ
    public int item = -1;

    public PresentEmote() {
        this.props("prop_present");
    }

    public PresentEmote(int n) {
        this.item = n;
    }

    @Override
    public String getActionName() {
        return super.getActionName() + (this.item <= 3 ? ":bad" : ":good");
    }

    @Override
    public void startAnimation(C05158_eH c05158_eH) {
        super.startAnimation(c05158_eH);
        C02449_Vm c02449_Vm = C02449_Vm.COAL;
        if (this.item == 1) {
            c02449_Vm = C02449_Vm.FISH;
        } else if (this.item == 2) {
            c02449_Vm = C02449_Vm.STICK;
        } else if (this.item == 4) {
            c02449_Vm = C02449_Vm.DIAMOND;
        } else if (this.item == 5) {
            c02449_Vm = C02449_Vm.ENCHANTED_BOOK;
        } else if (this.item == 6) {
            c02449_Vm = C02449_Vm.NETHER_STAR;
        }
        C02444_Vh c02444_Vh = C05125_db.minecraft.UX().b(c02449_Vm);
        if (this.item == 1) {
            c02444_Vh = C05125_db.minecraft.UX().j(this.version().is1_14AndUp() ? "cod" : "fish", false);
        }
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
        c05158_eH.o(C03980_agw.f((float)n + f2, 105.0f, 110.0f, 134.0f, 139.0f));
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C04585_asR;
import net.badlion.a.C04590_asW;
import net.badlion.a.C05125_db;

class C04588_asU
implements Function<Boolean, Boolean> {
    final /* synthetic */ C04585_asR bYh;

    C04588_asU(C04585_asR c04585_asR) {
        this.bYh = c04585_asR;
    }

    public Boolean d(Boolean bl) {
        if (!bl.booleanValue() || !this.bYh.a(C04590_asW.DEATH_COUNTER)) {
            return bl;
        }
        if (!C05125_db.minecraft.Vu()) {
            return bl;
        }
        String string = C05125_db.minecraft.VL();
        if (string == null) {
            return bl;
        }
        C04585_asR.b(this.bYh).bbP().remove(string);
        C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Survival", new Object[0])).lN(C01883_LC.b("Reset the deaths counter for this world", new Object[0])).a(C03056_aHI.N04018_a.INFO).aC(2500L).byT());
        return true;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}


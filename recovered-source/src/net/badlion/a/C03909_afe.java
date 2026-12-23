/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C03906_afb;
import net.badlion.a.C05125_db;

class C03909_afe
implements Function<Boolean, Boolean> {
    final /* synthetic */ C03906_afb baY;

    C03909_afe(C03906_afb c03906_afb) {
        this.baY = c03906_afb;
    }

    public Boolean d(Boolean bl) {
        if (bl.booleanValue() && C05125_db.minecraft.UT() == null && this.baY.isEnabled()) {
            C03906_afb.b(this.baY, !C03906_afb.b(this.baY));
            String string = C03906_afb.b(this.baY) ? C01883_LC.b("Player Name Tags are now hidden", new Object[0]) : C01883_LC.b("Player Name Tags are no longer hidden", new Object[0]);
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lO(this.baY.getIconTextureKey()).lM(C01883_LC.b("Name Tags", new Object[0])).lN(string).byT());
            return true;
        }
        return false;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.clientcommon.mods.render;

import com.google.common.base.Function;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.C06805_g;
import net.badlion.clientcommon.mods.render.C06805_g$N08352_c;
import net.badlion.clientcommon.mods.render.C06805_g$N08353_d;
import net.badlion.clientcommon.util.C06942_ab;

class C06834_v
implements Function<Boolean, Boolean> {
    final /* synthetic */ C06805_g$N08352_c bZC;

    C06834_v(C06805_g$N08352_c c06805_g$N08352_c) {
        this.bZC = c06805_g$N08352_c;
    }

    public Boolean d(Boolean bl) {
        C06805_g c06805_g = C05125_db.getInstance().getWrapper().getActiveModProfile().getAutoText();
        if (bl.booleanValue() && c06805_g.isEnabled() && this.bZC.isEnabled() && C06805_g$N08352_c.e(this.bZC) != null && !C06805_g$N08352_c.e(this.bZC).isEmpty() && C05125_db.minecraft.UQ() != null) {
            boolean bl2 = true;
            if (C06805_g.c(c06805_g) != null) {
                bl2 = false;
                for (C06805_g$N08353_d c06805_g$N08353_d : C06805_g.c(c06805_g)) {
                    if (!C06805_g$N08353_d.a(c06805_g$N08353_d, C06805_g$N08352_c.e(this.bZC))) continue;
                    bl2 = true;
                    break;
                }
                if (!bl2) {
                    C02555_Xm c02555_Xm = C06942_ab.a(C01883_LC.translate("You can't use this command on that server. Check the mod settings for more information.", new Object[0]), C02489_WZ.RED);
                    C05125_db.minecraft.UQ().f(c02555_Xm);
                }
            }
            if (bl2) {
                C05125_db.minecraft.UQ().dP(C06805_g$N08352_c.e(this.bZC));
            }
            return true;
        }
        return false;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}


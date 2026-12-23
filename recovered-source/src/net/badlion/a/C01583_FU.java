/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01582_FT;
import net.badlion.a.C01584_FV;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02573_YD;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C05125_db;
import net.badlion.a.C05656_nc;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.mods.render.C06624_aB;
import net.badlion.clientcommon.util.C07008_bo;

public class C01583_FU
extends C01582_FT<C01583_FU> {
    private boolean agS;

    public C01583_FU(C05656_nc c05656_nc, C02613_Yr c02613_Yr, C07008_bo c07008_bo, String string) {
        super(c05656_nc, c02613_Yr, c07008_bo, string);
        C02573_YD c02573_YD = C05125_db.getInstance().getModProfileManager();
        boolean bl = false;
        boolean bl2 = false;
        if (!C05125_db.getInstance().fu().a(c02613_Yr)) {
            if (c02613_Yr instanceof C06624_aB || c02573_YD.aol().containsKey(c02613_Yr.getClass())) {
                bl = true;
            } else if (c02573_YD.v(c02613_Yr.getClass()) && !C05125_db.getInstance().fu().c(c02613_Yr)) {
                bl2 = true;
            }
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = ((C01328_Ae)((C01328_Ae)new C01328_Ae(c02613_Yr.getIconTextureKey()).bT(string + "-mods-container-mod-icon")).bx(true)).a(C01328_Ae.N02077_a.BOTH);
        c06310_zuArray[1] = new C01331_Ah(c02613_Yr.getDisplayName()).bT(string + "-mods-container-mod-text");
        this.agY = (C01346_Aw)new C01346_Aw(this.enabled, new C01584_FV(this, c02613_Yr, c05656_nc)).bT(string + "-mods-container-mod-toggle");
        c06310_zuArray[2] = this.agY;
        this.d(c06310_zuArray);
        if (bl || bl2) {
            this.bT("row-mods-container-mod-outline");
            this.c(C01856_Kc.TICK);
        }
        this.a(C01856_Kc.MOUSE_CLICK, C01856_Kc.MOUSE_HOVER);
    }

    @Override
    public void tick() {
        if (!this.agS && C05125_db.getInstance().fu().a(this.GR)) {
            this.agS = true;
            this.bU("row-mods-container-mod-outline");
            this.nx();
        }
    }
}


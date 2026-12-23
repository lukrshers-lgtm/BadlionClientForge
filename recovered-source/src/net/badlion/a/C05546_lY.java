/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.net.URISyntaxException;
import net.badlion.a.C01299_AB;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02535_XS;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05794_qH;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C05546_lY
extends C05794_qH {
    private static final Logger LOGGER = LogManager.getLogger(C05546_lY.class);

    public C05546_lY(String string) {
        Object t = ((C01325_Ab)new C01325_Ab().bT("popup-menu")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("popup-menu-header")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Upgrade Today!", new Object[0])).bT("popup-menu-header-title"), new C01299_AB("popup-menu").f(() -> this.close(true))}), ((C06309_zt)((C06309_zt)new C06309_zt().bT("popup-menu-anchor")).bT("popup-insider-anchor")).d(new C06310_zu[]{new C01328_Ae(C05272_gP.wp).bT("popup-insider-image")}), ((C06309_zt)new C06309_zt().bT("popup-menu-anchor")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Come check out the store and see what being a member of Badlion's Premium is all about!", new Object[0])).bT("popup-menu-label")}), ((C01325_Ab)new C01325_Ab().bT("popup-menu-footer")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Close", new Object[0])).bT("popup-menu-btn")).f(this::close), ((C01312_AO)((C01312_AO)new C01312_AO(C01883_LC.b("Purchase", new Object[0])).f(() -> {
            try {
                C05125_db.minecraft.dI(C02535_XS.a("https://store.badlion.net/category/premium", "premium-sales", "minecraft-client", string));
            }
            catch (URISyntaxException uRISyntaxException) {
                LOGGER.error((Object)uRISyntaxException);
                C05125_db.minecraft.dI("https://store.badlion.net/category/premium");
            }
            this.close();
        })).bT("popup-confirm")).bT("popup-menu-btn")})});
        this.p((C06310_zu<?>)t);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }
}


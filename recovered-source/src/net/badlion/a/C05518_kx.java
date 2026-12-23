/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.net.URISyntaxException;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02535_XS;
import net.badlion.a.C02752_aBW;
import net.badlion.a.C02952_aFK;
import net.badlion.a.C02954_aFM;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C05125_db;
import net.badlion.a.C05180_ed;
import net.badlion.a.C05504_kj;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C05518_kx
extends C05504_kj {
    private static final Logger LOGGER = LogManager.getLogger(C05518_kx.class);
    @C02752_aBW
    public static final String CQ = C01883_LC.b("Spray Menu", new Object[0]);

    public C05518_kx() {
        super(C03374_aNI.SPRAY);
    }

    @Override
    public boolean aG(String string) {
        return C02954_aFM.X(Integer.parseInt(string));
    }

    @Override
    public String aH(String string) {
        C05180_ed c05180_ed = C05125_db.getInstance().getWrapper().getActiveModProfile().getSpraySettings();
        C02952_aFK c02952_aFK = c05180_ed.Z(string);
        if (c02952_aFK != null) {
            return c02952_aFK.hs(false);
        }
        return null;
    }

    @Override
    public void aI(String string) {
        C05180_ed c05180_ed = C05125_db.getInstance().getWrapper().getActiveModProfile().getSpraySettings();
        C02952_aFK c02952_aFK = c05180_ed.Z(string);
        if (c02952_aFK != null) {
            c02952_aFK.getKey();
        }
    }

    @Override
    public String qz() {
        try {
            return C02535_XS.a("https://store.badlion.net/category/spray/badlion", "store", "minecraft", "sprays");
        }
        catch (URISyntaxException uRISyntaxException) {
            LOGGER.error((Object)uRISyntaxException);
            return "https://store.badlion.net/category/spray/badlion";
        }
    }
}


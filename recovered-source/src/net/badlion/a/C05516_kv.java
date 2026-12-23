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
import net.badlion.a.C02027_No;
import net.badlion.a.C02031_Ns;
import net.badlion.a.C02535_XS;
import net.badlion.a.C02752_aBW;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C05106_dI;
import net.badlion.a.C05125_db;
import net.badlion.a.C05186_ej;
import net.badlion.a.C05504_kj;
import net.badlion.clientcommon.emotes.emotes.C06353_a;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C05516_kv
extends C05504_kj {
    private static final Logger LOGGER = LogManager.getLogger(C05516_kv.class);
    @C02752_aBW
    public static final String CO = C01883_LC.b("Emote Menu", new Object[0]);

    public C05516_kv() {
        super(C03374_aNI.EMOTE);
    }

    @Override
    public boolean aG(String string) {
        return C05186_ej.V(string);
    }

    @Override
    public String aH(String string) {
        C05106_dI c05106_dI = C05125_db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings();
        C06353_a c06353_a = c05106_dI.U(string);
        if (c06353_a == null) {
            return "";
        }
        return c06353_a.ks();
    }

    @Override
    public void aI(String string) {
        C05106_dI c05106_dI = C05125_db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings();
        C06353_a c06353_a = c05106_dI.U(string);
        if (c06353_a != null) {
            c06353_a.jI();
        }
    }

    @Override
    public String qz() {
        try {
            return C02535_XS.a("https://store.badlion.net/category/emote/badlion", "store", "minecraft", "emotes");
        }
        catch (URISyntaxException uRISyntaxException) {
            LOGGER.error((Object)uRISyntaxException);
            return "https://store.badlion.net/category/emote/badlion";
        }
    }

    @Override
    protected void open() {
        super.open();
        C05125_db.getInstance().fn().a(C02027_No.CLIENT_OPEN_MENU, new C02031_Ns("Emotes").d("wheelMenu", false).Qr());
    }
}


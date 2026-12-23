/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01669_HA;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C06018_uT;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.hooks.C06407_o;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C01714_Ht
extends C01669_HA {
    private static final Logger LOGGER = LogManager.getLogger(C01714_Ht.class);

    public C01714_Ht(C06018_uT c06018_uT, String string) {
        super(c06018_uT);
        BufferedImage bufferedImage = null;
        try {
            bufferedImage = C06407_o.readBufferedImage(C07072_x.getResourceAsStream("pack.png"));
        }
        catch (Throwable throwable) {
            LOGGER.error("Failed to get pack.png", throwable);
        }
        ((C01669_HA)this.bT("resource-pack-menu-column-resource-pack-container")).d(new C06310_zu[]{((C06310_zu)new C01328_Ae(bufferedImage).by(true)).bT("resource-pack-menu-column-resource-pack-image"), ((C06309_zt)new C06309_zt().bT("resource-pack-menu-column-resource-pack-info")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah("Default Pack").bT("resource-pack-menu-column-resource-pack-title")).bT(string), ((C01331_Ah)new C01331_Ah(C05125_db.getInstance().fr().is1_16AndUp() ? C01883_LC.b("The default look and feel of Minecraft", new Object[0]) : C01883_LC.b("The default look of Minecraft", new Object[0])).bT("resource-pack-menu-column-resource-pack-description")).bT(string)})});
    }
}


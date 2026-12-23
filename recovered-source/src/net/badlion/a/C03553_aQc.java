/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.C02466_WC;
import net.badlion.a.C02599_Yd;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.server.integrated.IntegratedServer;

public class C03553_aQc
implements C02466_WC {
    public static C03553_aQc cWq = new C03553_aQc();

    @Override
    public C02599_Yd p(UUID uUID) {
        IntegratedServer integratedServer = Minecraft.getMinecraft().getIntegratedServer();
        if (integratedServer == null) {
            return null;
        }
        Entity entity = integratedServer.getEntityFromUuid(uUID);
        if (entity == null) {
            return null;
        }
        return entity.worldObj.getBadlionWorld();
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02596_Ya;
import net.badlion.a.C02600_Ye;
import net.badlion.a.C03531_aQG;
import net.minecraft.client.Minecraft;
import net.minecraft.world.storage.ISaveFormat;
import net.minecraft.world.storage.SaveFormatComparator;
import org.apache.logging.log4j.LogManager;

public class C03534_aQJ
implements C02600_Ye {
    @Override
    public List<C02596_Ya> ano() {
        try {
            ISaveFormat iSaveFormat = Minecraft.getMinecraft().getSaveLoader();
            List<SaveFormatComparator> list = iSaveFormat.getSaveList();
            ArrayList<C02596_Ya> arrayList = new ArrayList<C02596_Ya>();
            int n = 0;
            for (SaveFormatComparator saveFormatComparator : list) {
                arrayList.add(new C03531_aQG(saveFormatComparator, n));
                ++n;
            }
            return arrayList;
        }
        catch (Exception exception) {
            LogManager.getLogger().error("Something went wrong getting saved worlds!", (Throwable)exception);
            return null;
        }
    }
}


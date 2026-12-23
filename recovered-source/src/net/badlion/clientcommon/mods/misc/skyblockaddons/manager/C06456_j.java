/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import net.badlion.a.C02438_Vb;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02450_Vn;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04180_akk;
import net.badlion.a.C04181_akl;
import net.badlion.a.C04182_akm;
import net.badlion.a.C04252_amC;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;

public class C06456_j {
    private long bkv;

    public void b(String string, int n, int n2, int n3, boolean bl) {
        int n4;
        if (!C04617_asx.isOnSkyblock()) {
            return;
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.isEnabled() && c04083_ait.craftingPatterns.isTrue() && string.equals("Craft Item") && C04182_akm.bre != C04180_akk.FREE && (n4 = C04180_akk.slotToCraftingGridIndex(n)) >= 0) {
            int n5 = n2 + 16;
            int n6 = n3 + 16;
            if (C04182_akm.bre.isSlotInPattern(n4)) {
                if (!bl) {
                    C05125_db.iY.f(n2, n3, n5, n6, 0x7F55FF55);
                }
            } else if (bl) {
                C05125_db.iY.f(n2, n3, n5, n6, 0x7FFF5555);
            }
        }
    }

    public boolean a(C02438_Vb c02438_Vb, C02444_Vh c02444_Vh, boolean bl, int n, boolean bl2) {
        C04180_akk c04180_akk;
        if (C04252_amC.getCurrentInventoryType() == C04252_amC.CRAFTING_TABLE && (c04180_akk = C04182_akm.bre) != C04180_akk.FREE && c02444_Vh != null) {
            C02444_Vh[] c02444_VhArray = C02450_Vn.cT(9);
            for (int i = 0; i < C04180_akk.CRAFTING_GRID_SLOTS.size(); ++i) {
                int n2 = C04180_akk.CRAFTING_GRID_SLOTS.get(i);
                c02444_VhArray[i] = c02438_Vb.cJ(n2);
            }
            C04181_akl c04181_akl = c04180_akk.checkAgainstGrid(c02444_VhArray);
            if (bl) {
                if (c04181_akl.aIn() && !c04181_akl.N(c02444_Vh) && bl2) {
                    long l = System.currentTimeMillis();
                    if (l > this.bkv + 400L) {
                        C05125_db.minecraft.UQ().b("note.bass", 1.0f, 0.5f);
                        this.bkv = l;
                    }
                    return true;
                }
            } else if (n == 24 && !c04181_akl.isSatisfied() && C04182_akm.brf) {
                long l = System.currentTimeMillis();
                if (l > this.bkv + 400L) {
                    C05125_db.minecraft.UQ().b("note.bass", 1.0f, 0.5f);
                    this.bkv = l;
                }
                return true;
            }
        }
        return false;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining;

import net.badlion.a.C02367_UJ;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04175_akf;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06479_u;

public class C06471_k
extends C04054_aiQ {
    private long bAp = 0L;
    @C04045_aiH
    private C04170_aka.N05315_a bAq = new C04170_aka.N05315_a().a(C04175_akf.EQUALS, "You hear the sound of something approaching...").a((c04171_akb, matcher) -> this.aPm());

    private void aPm() {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        this.bAp = System.currentTimeMillis();
        if (c04083_ait.wormSpawnWarning.isTrue() && C05125_db.minecraft.UQ() != null) {
            C04083_ait.bhb.a(C06479_u.N07948_a.WORM_SPAWNING, this.bAp);
            C05125_db.minecraft.UQ().b("note.pling", 1.0f, 0.5f);
        }
        c04083_ait.aCQ().aUG();
    }

    @C04049_aiL(aDU=5)
    private void NL() {
        if (!C04617_asx.isOnSkyblock() || C04617_asx.getCurrentLocation() == null || !C04617_asx.getCurrentLocation().isCrystalHollows() || this.bAp == 0L || System.currentTimeMillis() - this.bAp > 10000L) {
            this.bAp = 0L;
            return;
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        boolean bl = c04083_ait.wormSpawnWarning.isTrue() && C05125_db.minecraft.UQ() != null;
        for (C02367_UJ c02367_UJ : C05125_db.minecraft.kA().getEntities()) {
            if (c02367_UJ.getName() == null) continue;
            String string = C02489_WZ.getTextWithoutFormattingCodes(c02367_UJ.getName());
            if (string.startsWith("[Lv5] Worm")) {
                if (bl) {
                    C04083_ait.bhb.a(C06479_u.N07948_a.WORM_SPAWNED, System.currentTimeMillis());
                }
                c04083_ait.aCQ().fQ(false);
                this.bAp = 0L;
                break;
            }
            if (!string.startsWith("[Lv10] Scatha")) continue;
            if (bl) {
                C04083_ait.bhb.a(C06479_u.N07948_a.SCATHA_SPAWNED, System.currentTimeMillis());
            }
            c04083_ait.aCQ().fQ(true);
            this.bAp = 0L;
            break;
        }
    }
}


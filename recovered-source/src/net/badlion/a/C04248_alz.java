/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import java.util.Optional;
import net.badlion.a.C02788_aCF;
import net.badlion.a.C02789_aCG;
import net.badlion.a.C04199_alC;
import net.badlion.a.C04202_alF;
import net.badlion.a.C04204_alH;
import net.badlion.a.C04205_alI;
import net.badlion.a.C04208_alL;
import net.badlion.a.C04209_alM;
import net.badlion.a.C04218_alV;
import net.badlion.a.C04219_alW;
import net.badlion.a.C04220_alX;
import net.badlion.a.C04221_alY;
import net.badlion.a.C04222_alZ;
import net.badlion.a.C04246_alx;
import net.badlion.a.C04276_ama;
import net.badlion.a.C04277_amb;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06454_h;

public class C04248_alz {
    private final C04246_alx btH;

    public C04248_alz(C04246_alx c04246_alx) {
        this.btH = c04246_alx;
    }

    public void a(C02788_aCF c02788_aCF) {
        if (c02788_aCF.aQM().equals(C05125_db.minecraft.UQ().WM())) {
            return;
        }
        C05125_db.jp.m(() -> {
            if (!this.btH.B(c02788_aCF.aQM()).isPresent()) {
                return;
            }
            switch (c02788_aCF.getType()) {
                case "PLAYER_LOCATION": {
                    C04221_alY c04221_alY = (C04221_alY)C05125_db.iR.fromJson((JsonElement)c02788_aCF.bqJ(), C04221_alY.class);
                    Optional<C04199_alC> optional = this.btH.B(c04221_alY.getUuid());
                    if (!optional.isPresent()) {
                        return;
                    }
                    C04199_alC c04199_alC = optional.get();
                    if (c04199_alC.aLz().isPresent()) {
                        return;
                    }
                    c04199_alC.h(c04221_alY.getX(), c04221_alY.getY(), c04221_alY.lg(), c04221_alY.aLY());
                    break;
                }
                case "ROOM_SECRETS": {
                    C04276_ama c04276_ama = (C04276_ama)C05125_db.iR.fromJson((JsonElement)c02788_aCF.bqJ(), C04276_ama.class);
                    C04205_alI c04205_alI = this.btH.br(c04276_ama.getX(), c04276_ama.getY());
                    if (c04205_alI == null) {
                        return;
                    }
                    c04205_alI.fz(c04276_ama.aMa());
                    c04205_alI.fA(c04276_ama.getMax());
                    break;
                }
                case "ROOMID_ROT": {
                    C04222_alZ c04222_alZ = (C04222_alZ)C05125_db.iR.fromJson((JsonElement)c02788_aCF.bqJ(), C04222_alZ.class);
                    C04205_alI c04205_alI = this.btH.br(c04222_alZ.getX(), c04222_alZ.getY());
                    if (c04205_alI == null || c04205_alI.aLT()) {
                        return;
                    }
                    c04205_alI.hF(c04222_alZ.getId());
                    c04205_alI.a(c04205_alI.aLQ());
                    if (this.btH.bvj != null) break;
                    c04205_alI.a(c04222_alZ.aLB());
                    if (c04205_alI.aLI() != C04208_alL.ONE_BY_ONE || c04205_alI.aLF().isEmpty()) break;
                    c04205_alI.aLF().get(0).a(c04222_alZ.aLB());
                    break;
                }
                case "EARLYIN_ROOM": {
                    if (this.btH.bvj != null) {
                        return;
                    }
                    C04219_alW c04219_alW = (C04219_alW)C05125_db.iR.fromJson((JsonElement)c02788_aCF.bqJ(), C04219_alW.class);
                    C04205_alI c04205_alI = new C04205_alI(this.btH, c04219_alW.aLB());
                    for (int[] nArray : c04219_alW.getComponents()) {
                        C04205_alI c04205_alI2 = this.btH.br(nArray[0], nArray[1]);
                        if (c04205_alI2 == null) continue;
                        c04205_alI = c04205_alI2;
                        c04205_alI.aLO();
                        c04205_alI.a(c04219_alW.aLB());
                        break;
                    }
                    c04205_alI.b(C04202_alF.ADJACENT);
                    for (int[] nArray : c04219_alW.getComponents()) {
                        c04205_alI.c(C04277_amb.a(nArray[0], nArray[1], this.btH));
                    }
                    break;
                }
                case "EARLYIN_UNKNOWN": {
                    if (this.btH.bvj != null) {
                        return;
                    }
                    C04220_alX c04220_alX = (C04220_alX)C05125_db.iR.fromJson((JsonElement)c02788_aCF.bqJ(), C04220_alX.class);
                    C04205_alI c04205_alI = this.btH.br(c04220_alX.getX(), c04220_alX.getY());
                    if (c04205_alI != null) {
                        return;
                    }
                    C04205_alI c04205_alI3 = new C04205_alI(this.btH, C04209_alM.UNKNOWN);
                    c04205_alI3.b(C04202_alF.ADJACENT);
                    c04205_alI3.c(C04277_amb.a(c04220_alX.getX(), c04220_alX.getY(), this.btH));
                    break;
                }
                case "EARLYIN_DOOR": {
                    if (this.btH.bvj != null) {
                        return;
                    }
                    C04218_alV c04218_alV = (C04218_alV)C05125_db.iR.fromJson((JsonElement)c02788_aCF.bqJ(), C04218_alV.class);
                    this.btH.c(new C04204_alH(this.btH, C04209_alM.NORMAL, C04277_amb.a(c04218_alV.aLU(), c04218_alV.aLV(), this.btH), C04277_amb.a(c04218_alV.aLW(), c04218_alV.aLX(), this.btH)));
                    break;
                }
            }
        });
    }

    public void i(String string, Object object) {
        C02789_aCG c02789_aCG = new C02789_aCG(string, C05125_db.iR.toJsonTree(object).getAsJsonObject());
        C06454_h.g("BETTERMAP_BROADCAST_DATA_SERVERBOUND", c02789_aCG);
    }
}


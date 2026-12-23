/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.UUID;
import net.badlion.a.C02046_OG;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02564_Xv;
import net.badlion.a.C03073_aHZ;
import net.badlion.a.C05125_db;
import net.badlion.a.C05239_fj;

public class C02045_OF {
    private static final String[] aDP = new String[]{"_DOUBLES", "_THREES", "_FOUR", "_2V2V2V2"};
    private final C02046_OG kq;
    private boolean aDQ = false;

    public C02045_OF(C02046_OG c02046_OG) {
        this.kq = c02046_OG;
    }

    public void a(C05239_fj c05239_fj) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        if (c05239_fj.kQ() == null) {
            this.aDQ = false;
            return;
        }
        boolean bl = false;
        String string = c05239_fj.kQ().getMode();
        if (string != null && string.startsWith("DUELS_")) {
            for (String string2 : aDP) {
                if (!string.endsWith(string2)) continue;
                bl = true;
                break;
            }
        }
        this.aDQ = bl;
    }

    public void dn(String string) {
        if (string.contains("Opponents:")) {
            this.Rr();
        }
    }

    private void Rr() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        String string = null;
        C02555_Xm c02555_Xm = c02374_UQ.Zb();
        for (C02555_Xm c02555_Xm2 : c02555_Xm.er(true)) {
            C02489_WZ c02489_WZ;
            if (c02555_Xm2.getString().isEmpty()) continue;
            C02564_Xv c02564_Xv = c02555_Xm2.ajx();
            if (!c02564_Xv.hasColor() || (c02489_WZ = C02489_WZ.getValueByColor(c02564_Xv.getColor())) == null) break;
            string = c02489_WZ.name();
            break;
        }
        if (string != null) {
            this.kq.Ry().dm("PF|" + string);
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("teamName", string);
            this.kq.Ry().a("", new C03073_aHZ("party-fights", jsonObject.toString()));
        }
    }

    public void a(UUID uUID, C03073_aHZ c03073_aHZ) {
        if (!this.aDQ) {
            return;
        }
    }

    public boolean Rs() {
        return this.aDQ;
    }
}


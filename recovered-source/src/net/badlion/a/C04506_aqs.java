/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.Locale;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04495_aqh;
import net.badlion.a.C04496_aqi;
import net.badlion.a.C04573_asF;
import net.badlion.a.C05125_db;

public class C04506_aqs
extends C04496_aqi {
    private C02444_Vh bOw;

    public C04506_aqs(C04495_aqh c04495_aqh) {
        super(c04495_aqh);
    }

    public int a(C02444_Vh c02444_Vh, int n, int n2, boolean bl) {
        List<String> list;
        if (this.aWk().G(n, n2, 16, 16)) {
            return -1;
        }
        int n3 = 16;
        int n4 = n;
        int n5 = n2;
        if (bl) {
            ++n3;
            --n4;
            --n5;
            if (!c02444_Vh.isEmpty() && this.aWe().bNZ) {
                C04573_asF.b(n, n2, c02444_Vh);
            }
        }
        if (this.aWe().bNZ) {
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.aet();
            C05125_db.iW.s(0.0f, 0.0f, 35.0f);
        }
        if (!c02444_Vh.isEmpty()) {
            if (this.aWe().bNZ) {
                C05125_db.iW.aej();
                C05125_db.minecraft.UW().a(c02444_Vh, n, n2, false, false);
                C05125_db.iW.aek();
                C05125_db.iW.aeb();
                C05125_db.iW.adY();
            }
            if (this.aWe().bNU && this.bNT.D(n4, n5, n3, n3)) {
                list = c02444_Vh.dB(C05125_db.minecraft.getGameSettings().ahr());
                if (!(list.isEmpty() || list.size() == 1 && C02489_WZ.getTextWithoutFormattingCodes((String)list.get(0)).trim().equals(""))) {
                    C04083_ait.bhn.a(c02444_Vh, list);
                    this.bNT.c(list, true);
                }
                if (this.bOw != c02444_Vh) {
                    C05125_db.jK.bA(-1);
                }
                this.bOw = c02444_Vh;
            }
        }
        if (this.aWe().bNZ) {
            C05125_db.iW.aeu();
            if (c02444_Vh.getStackSize() > 1) {
                list = C02489_WZ.WHITE.toString() + c02444_Vh.getStackSize();
                int n6 = n + 17 - this.bNT.cq((String)((Object)list));
                int n7 = n2 + 9;
                C05125_db.iW.s(0.0f, 0.0f, 60.0f);
                this.bNT.b((String)((Object)list), n6, n7, true);
                C05125_db.iW.s(0.0f, 0.0f, -60.0f);
            }
            if (!this.aWp().aWA() && bl && this.bNT.D(n, n2, 16, 16) && this.aWe().bNW) {
                this.bNT.f(n, n2, 16, 16, -2130706433);
            }
            boolean bl2 = true;
            if (this.aWe().bNY != null) {
                if (c02444_Vh.isEmpty()) {
                    bl2 = false;
                } else if (!C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName()).toLowerCase(Locale.ROOT).contains(this.aWe().bNY)) {
                    bl2 = false;
                }
            }
            if (!bl2) {
                this.bNT.f(n, n2, 16, 16, this.aWu().searchNoMatchOverlay);
            }
        }
        return this.bNT.C(n4, n5, n3, n3);
    }

    public void aWh() {
        C02444_Vh c02444_Vh = C05125_db.minecraft.UQ().YN().abk();
        this.bNT.pushState();
        this.bNT.fY(false);
        this.bNT.fV(false);
        C05125_db.iW.s(0.0f, 0.0f, 100.0f);
        String string = null;
        int n = this.aWp().aWz();
        if (n != -1) {
            c02444_Vh = c02444_Vh.aaM();
            c02444_Vh.cQ(n);
            if (c02444_Vh.getStackSize() == 0) {
                c02444_Vh.cQ(1);
                string = "" + (Object)((Object)C02489_WZ.YELLOW) + "0";
            }
        }
        this.bNT.d(c02444_Vh, this.aWs().kY() - 8, this.aWs().kZ() - 8);
        if (string != null) {
            int n2 = this.aWs().kY() + 9 - this.bNT.cq(string);
            int n3 = this.aWs().kZ() + 1;
            C05125_db.iW.s(0.0f, 0.0f, 60.0f);
            this.bNT.b(string, n2, n3, true);
            C05125_db.iW.s(0.0f, 0.0f, -60.0f);
        }
        this.bNT.aWf();
    }
}


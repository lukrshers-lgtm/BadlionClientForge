/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02457_Vu;
import net.badlion.a.C02460_Vx;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04146_akC;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05228_fY;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C07015_bv;

public class C04154_akK
extends C02615_Yt {
    private transient ArrayList<C02367_UJ> btn = new ArrayList();

    public C04154_akK() {
        super("Mob health display", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.WORLD_RENDER);
        this.registerEvent(C06391_a.TICK_EVENT);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05228_fY) {
            this.aJW();
        } else if (event instanceof C05223_fT) {
            this.aJX();
        }
    }

    private void aJW() {
        float f2 = C05125_db.minecraft.US().akf();
        C02460_Vx c02460_Vx = C05125_db.minecraft.getRenderManager();
        C02457_Vu c02457_Vu = C05125_db.minecraft.UP();
        for (C02367_UJ c02367_UJ : this.btn) {
            String string = (Object)((Object)C02489_WZ.YELLOW) + C07015_bv.ax(c02367_UJ.Xw()) + (Object)((Object)C02489_WZ.RED) + " \u2764";
            double d2 = Math.sqrt(c02367_UJ.f(C05125_db.minecraft.UQ())) / 100.0;
            double d3 = c02367_UJ.Xy() + (c02367_UJ.lO() - c02367_UJ.Xy()) * (double)f2;
            double d4 = c02367_UJ.Xz() + (c02367_UJ.lP() - c02367_UJ.Xz()) * (double)f2;
            double d5 = c02367_UJ.XA() + (c02367_UJ.lQ() - c02367_UJ.XA()) * (double)f2;
            int n = c02457_Vu.cq(string) / 2;
            double d6 = d3 - c02460_Vx.act();
            double d7 = d4 - c02460_Vx.acu();
            double d8 = d5 - c02460_Vx.acv();
            float f3 = -c02460_Vx.getPlayerViewY();
            float f4 = c02460_Vx.getPlayerViewX();
            float f5 = 180.0f;
            C05125_db.iW.aet();
            C05125_db.iW.aen();
            C05125_db.iW.z(d6, d7 + 1.0, d8);
            C05125_db.iW.A(f3, 0.0f, 1.0f, 0.0f);
            C05125_db.iW.A(f4, 1.0f, 0.0f, 0.0f);
            C05125_db.iW.A(f5, 0.0f, 0.0f, 1.0f);
            C05125_db.iW.y(d2, d2, d2);
            C05125_db.iW.adY();
            c02457_Vu.a(string, -n, 0, C02797_aCO.afV, true, false);
            C05125_db.iW.adZ();
            C05125_db.iW.dM(true);
            C05125_db.iW.aeb();
            C05125_db.iW.aeu();
        }
    }

    private void aJX() {
        this.btn.clear();
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd == null) {
            return;
        }
        if (!C04617_asx.isInDungeon()) {
            return;
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        for (C02367_UJ c02367_UJ : c02599_Yd.getEntities()) {
            if (c02367_UJ.zM()) continue;
            if (c02367_UJ.getName().equals("Ender Dragon") && c02367_UJ.Xw() > 1.0f && C04083_ait.bhE.aJf() == C04146_akC.FLOOR_VII && c04083_ait.showM7DragonHp.isTrue()) {
                this.btn.add(c02367_UJ);
            }
            if (!c02367_UJ.getName().equals("Guardian") || !(c02367_UJ.Xw() > 1.0f) || C04083_ait.bhE.aJf() != C04146_akC.FLOOR_III || !c04083_ait.showM3GuardianHp.isTrue()) continue;
            this.btn.add(c02367_UJ);
        }
    }
}


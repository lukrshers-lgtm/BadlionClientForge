/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02437_Va;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04465_aqD;
import net.badlion.a.C04490_aqc;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;

public class C04466_aqE
extends C04490_aqc {
    private C04465_aqD bOS = null;
    private String bOQ = null;

    @Override
    public boolean p(C02508_Ws c02508_Ws) {
        if (!(c02508_Ws.afO() && C04617_asx.isOnSkyblock() && C04617_asx.isInDungeon())) {
            return false;
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.aCK().enableSpiritLeapOverlay.isFalse()) {
            return false;
        }
        C02437_Va c02437_Va = (C02437_Va)C05125_db.minecraft.UQ().Zi();
        if (c02437_Va.ZR() != null) {
            String string = C02489_WZ.getTextWithoutFormattingCodes(c02437_Va.ZR());
            if (string.equals("Spirit Leap")) {
                return true;
            }
            if (string.equals("Teleport to Player")) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void KO() {
        if (this.bOS != null) {
            this.bOS.KO();
        }
        super.KO();
    }

    @Override
    public void a(C02508_Ws c02508_Ws, int n, int n2, float f2) {
        this.aVT();
    }

    @Override
    public boolean C(Class<?> clazz) {
        return false;
    }

    @Override
    public void uY() {
        C05125_db.getInstance().fI().o(C04465_aqD.class);
        this.bOS = null;
    }

    @Override
    public void aVP() {
        this.bOS = new C04465_aqD(this.bOQ);
        C05125_db.getInstance().fI().d(this.bOS);
    }

    public void js(String string) {
        this.bOQ = string;
        if (this.bOS != null) {
            this.bOS.js(string);
        }
    }
}


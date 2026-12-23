/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2d
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04350_anv;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05249_ft;
import net.badlion.clientcommon.util.C06908_U;
import org.joml.Vector2d;

public class C04348_ant
extends C04350_anv {
    private transient HashMap<C02554_Xl, Long> bBn = new HashMap();
    private transient int adj = 0;

    public C04348_ant() {
        super(new Vector2d(1.0, 1.0), false);
    }

    @Override
    protected C06908_U aPS() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.endNodeColor.Ay();
    }

    @Override
    protected boolean aPT() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.highlightEnderNodes.isTrue();
    }

    @Override
    protected void KO() {
        ++this.adj;
        if (this.adj > 20) {
            this.adj = 0;
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<C02554_Xl, Long> entry : this.bBn.entrySet()) {
                if (entry.getValue() >= System.currentTimeMillis() - 2000L) continue;
                arrayList.add(entry.getKey());
            }
            for (Map.Entry<C02554_Xl, Long> entry : arrayList) {
                this.bBn.remove(entry);
            }
        }
        if (this.adj % 5 == 0) {
            super.KO();
        }
    }

    @Override
    protected void b(C05249_ft c05249_ft) {
        if (C04617_asx.getCurrentLocation() == null || !C04617_asx.getCurrentLocation().isInEnd()) {
            return;
        }
        C02554_Xl c02554_Xl = null;
        if (C02524_XH.F(c05249_ft.ll() % 1.0, 0.25, 0.01) && C02524_XH.F(Math.abs(c05249_ft.lk() - 0.5) % 1.0, 0.0, 0.2) && C02524_XH.F(Math.abs(c05249_ft.lm() - 0.5) % 1.0, 0.0, 0.2)) {
            c02554_Xl = C05125_db.minecraft.Vs().T((int)Math.floor(c05249_ft.lk()), (int)Math.floor(c05249_ft.ll() - 1.0), (int)Math.floor(c05249_ft.lm()));
        }
        if (C02524_XH.F(c05249_ft.ll() % 1.0, 0.75, 0.01) && C02524_XH.F(Math.abs(c05249_ft.lk() - 0.5) % 1.0, 0.0, 0.2) && C02524_XH.F(Math.abs(c05249_ft.lm() - 0.5) % 1.0, 0.0, 0.2)) {
            c02554_Xl = C05125_db.minecraft.Vs().T((int)Math.floor(c05249_ft.lk()), (int)Math.floor(c05249_ft.ll() + 1.0), (int)Math.floor(c05249_ft.lm()));
        }
        if (C02524_XH.F(Math.abs(c05249_ft.lk()) % 1.0, 0.25, 0.01) && C02524_XH.F(Math.abs(c05249_ft.ll() - 0.5) % 1.0, 0.0, 0.2) && C02524_XH.F(Math.abs(c05249_ft.lm() - 0.5) % 1.0, 0.0, 0.2)) {
            c02554_Xl = C05125_db.minecraft.Vs().T((int)Math.floor(c05249_ft.lk() + 1.0), (int)Math.floor(c05249_ft.ll()), (int)Math.floor(c05249_ft.lm()));
        }
        if (C02524_XH.F(Math.abs(c05249_ft.lk()) % 1.0, 0.75, 0.01) && C02524_XH.F(Math.abs(c05249_ft.ll() - 0.5) % 1.0, 0.0, 0.2) && C02524_XH.F(Math.abs(c05249_ft.lm() - 0.5) % 1.0, 0.0, 0.2)) {
            c02554_Xl = C05125_db.minecraft.Vs().T((int)Math.floor(c05249_ft.lk() - 1.0), (int)Math.floor(c05249_ft.ll()), (int)Math.floor(c05249_ft.lm()));
        }
        if (C02524_XH.F(Math.abs(c05249_ft.lm()) % 1.0, 0.25, 0.01) && C02524_XH.F(Math.abs(c05249_ft.lk() - 0.5) % 1.0, 0.0, 0.2) && C02524_XH.F(Math.abs(c05249_ft.ll() - 0.5) % 1.0, 0.0, 0.2)) {
            c02554_Xl = C05125_db.minecraft.Vs().T((int)Math.floor(c05249_ft.lk()), (int)Math.floor(c05249_ft.ll()), (int)Math.floor(c05249_ft.lm() + 1.0));
        }
        if (C02524_XH.F(Math.abs(c05249_ft.lm()) % 1.0, 0.75, 0.01) && C02524_XH.F(Math.abs(c05249_ft.lk() - 0.5) % 1.0, 0.0, 0.2) && C02524_XH.F(Math.abs(c05249_ft.ll() - 0.5) % 1.0, 0.0, 0.2)) {
            c02554_Xl = C05125_db.minecraft.Vs().T((int)Math.floor(c05249_ft.lk()), (int)Math.floor(c05249_ft.ll()), (int)Math.floor(c05249_ft.lm() - 1.0));
        }
        if (c02554_Xl != null) {
            if (!C05125_db.minecraft.kA().k(c02554_Xl).alX().ali()) {
                return;
            }
            if (this.bBn.get(c02554_Xl) != null && this.bBn.get(c02554_Xl) > System.currentTimeMillis() - 2000L) {
                this.A(c02554_Xl);
            }
            this.bBn.put(c02554_Xl, System.currentTimeMillis());
        }
    }

    @Override
    protected boolean z(C02554_Xl c02554_Xl) {
        if (C04617_asx.getCurrentLocation() == null || !C04617_asx.getCurrentLocation().isInEnd()) {
            return false;
        }
        if (C05125_db.minecraft.UQ().a(c02554_Xl) > 2500.0) {
            return false;
        }
        if (!C05125_db.minecraft.kA().k(c02554_Xl).alX().ali()) {
            return false;
        }
        return this.bBn.get(c02554_Xl) != null && this.bBn.get(c02554_Xl) > System.currentTimeMillis() - 2000L;
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2d
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashSet;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05228_fY;
import net.badlion.a.C05249_ft;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C07002_bi;
import org.joml.Vector2d;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class C04350_anv
extends C02615_Yt {
    private transient HashSet<C02554_Xl> bBo;
    private transient Vector2d bBp;
    private transient boolean border;

    public C04350_anv(Vector2d vector2d, boolean bl) {
        super("ParticleBlockHighlight", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.bBo = new HashSet();
        this.bBp = vector2d;
        this.border = bl;
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.TICK_EVENT);
        this.registerEvent(C06391_a.WORLD_RENDER);
        this.registerEvent(C06391_a.PARTICLE_EVENT);
    }

    @Override
    public void onEvent(Event event) {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (!(c04083_ait.isEnabled() && C04617_asx.isOnSkyblock() && C05125_db.minecraft.kA() != null && this.aPT())) {
            this.bBo.clear();
            return;
        }
        if (event instanceof C05228_fY) {
            this.aPU();
        }
        if (event instanceof C05223_fT) {
            this.KO();
        }
        if (event instanceof C05249_ft) {
            this.b((C05249_ft)event);
        }
    }

    protected void b(C05249_ft c05249_ft) {
    }

    protected boolean aPT() {
        return false;
    }

    protected boolean z(C02554_Xl c02554_Xl) {
        return true;
    }

    protected C06908_U aPS() {
        return C06908_U.cEg;
    }

    protected void KO() {
        ArrayList<C02554_Xl> arrayList = new ArrayList<C02554_Xl>();
        for (C02554_Xl c02554_Xl : this.bBo) {
            if (this.z(c02554_Xl)) continue;
            arrayList.add(c02554_Xl);
        }
        for (C02554_Xl c02554_Xl : arrayList) {
            this.bBo.remove(c02554_Xl);
        }
    }

    public void A(C02554_Xl c02554_Xl) {
        this.bBo.add(c02554_Xl);
    }

    protected void aPU() {
        C06908_U c06908_U = this.aPS();
        C05125_db.iW.aea();
        C05125_db.iW.aeo();
        C05125_db.iW.adU();
        C05125_db.iW.aea();
        C05125_db.iW.n(770, 771, 1, 0);
        C05125_db.iW.aet();
        Vector3d vector3d = C07002_bi.l(C05125_db.ja.aff());
        C05125_db.iW.b((Vector3dc)vector3d.negate());
        C02496_Wg c02496_Wg = C05125_db.ja;
        C06910_W.a(c06908_U);
        for (C02554_Xl c02554_Xl : this.bBo) {
            c02496_Wg.a(this.border ? 3 : 7, C02496_Wg.N03373_a.POSITION);
            double d2 = c02554_Xl.getX();
            double d3 = c02554_Xl.getY();
            double d4 = c02554_Xl.getZ();
            double d5 = this.bBp.get(0);
            double d6 = this.bBp.get(1);
            d2 += 0.5 - d5 / 2.0;
            d4 += 0.5 - d5 / 2.0;
            if (this.border) {
                c02496_Wg.A(d2 + 0.005 + d5, d3 + 0.005 + d6, d4 + 0.005 + d5).endVertex();
                c02496_Wg.A(d2 + 0.005 + d5, d3 + 0.005 + d6, d4 - 0.005).endVertex();
                c02496_Wg.A(d2 - 0.005, d3 + 0.005 + d6, d4 - 0.005).endVertex();
                c02496_Wg.A(d2 - 0.005, d3 + 0.005 + d6, d4 + 0.005 + d5).endVertex();
                c02496_Wg.A(d2 + 0.005 + d5, d3 + 0.005 + d6, d4 + 0.005 + d5).endVertex();
                c02496_Wg.A(d2 + 0.005 + d5, d3 - 0.005, d4 + 0.005 + d5).endVertex();
                c02496_Wg.A(d2 - 0.005, d3 - 0.005, d4 + 0.005 + d6).endVertex();
                c02496_Wg.A(d2 - 0.005, d3 - 0.005, d4 - 0.005).endVertex();
                c02496_Wg.A(d2 + 0.005 + d5, d3 - 0.005, d4 - 0.005).endVertex();
                c02496_Wg.A(d2 + 0.005 + d5, d3 - 0.005, d4 + 0.005 + d5).endVertex();
                c02496_Wg.A(d2 - 0.005, d3 - 0.005, d4 - 0.005).endVertex();
                c02496_Wg.A(d2 - 0.005, d3 + 0.005 + d6, d4 - 0.005).endVertex();
                c02496_Wg.A(d2 + 0.005 + d5, d3 + 0.005 + d6, d4 - 0.005).endVertex();
                c02496_Wg.A(d2 + 0.005 + d5, d3 - 0.005, d4 - 0.005).endVertex();
                c02496_Wg.A(d2 - 0.005, d3 - 0.005, d4 - 0.005).endVertex();
                c02496_Wg.A(d2 + 0.005 + d5, d3 - 0.005, d4 + 0.005 + d5).endVertex();
                c02496_Wg.A(d2 + 0.005 + d5, d3 - 0.005, d4 - 0.005).endVertex();
                c02496_Wg.A(d2 + 0.005 + d5, d3 + 0.005 + d6, d4 - 0.005).endVertex();
                c02496_Wg.A(d2 + 0.005 + d5, d3 + 0.005 + d6, d4 + 0.005 + d5).endVertex();
                c02496_Wg.A(d2 + 0.005 + d5, d3 - 0.005, d4 + 0.005 + d5).endVertex();
                c02496_Wg.A(d2 + 0.005 + d5, d3 - 0.005, d4 + 0.005 + d5).endVertex();
                c02496_Wg.A(d2 + 0.005 + d5, d3 + 0.005 + d6, d4 + 0.005 + d5).endVertex();
                c02496_Wg.A(d2 - 0.005, d3 + 0.005 + d6, d4 + 0.005 + d6).endVertex();
                c02496_Wg.A(d2 - 0.005, d3 - 0.005, d4 + 0.005 + d6).endVertex();
                c02496_Wg.A(d2 + 0.005 + d5, d3 - 0.005, d4 + 0.005 + d5).endVertex();
                c02496_Wg.A(d2 - 0.005, d3 - 0.005, d4 - 0.005).endVertex();
                c02496_Wg.A(d2 - 0.005, d3 - 0.005, d4 + 0.005 + d5).endVertex();
                c02496_Wg.A(d2 - 0.005, d3 + 0.005 + d6, d4 + 0.005 + d5).endVertex();
                c02496_Wg.A(d2 - 0.005, d3 + 0.005 + d6, d4 - 0.005).endVertex();
                c02496_Wg.A(d2 - 0.005, d3 - 0.005, d4 - 0.005).endVertex();
            } else {
                c02496_Wg.A(d2 - 0.01, d3 - 0.01, d4 - 0.01).endVertex();
                c02496_Wg.A(d2 - 0.01, d3 - 0.01, d4 + 0.01 + d5).endVertex();
                c02496_Wg.A(d2 - 0.01, d3 + 0.01 + d6, d4 + 0.01 + d5).endVertex();
                c02496_Wg.A(d2 - 0.01, d3 + 0.01 + d6, d4 - 0.01).endVertex();
                c02496_Wg.A(d2 - 0.01, d3 - 0.01, d4 + 0.01 + d6).endVertex();
                c02496_Wg.A(d2 - 0.01, d3 - 0.01, d4 - 0.01).endVertex();
                c02496_Wg.A(d2 + 0.01 + d5, d3 - 0.01, d4 - 0.01).endVertex();
                c02496_Wg.A(d2 + 0.01 + d5, d3 - 0.01, d4 + 0.01 + d5).endVertex();
                c02496_Wg.A(d2 - 0.01, d3 - 0.01, d4 - 0.01).endVertex();
                c02496_Wg.A(d2 - 0.01, d3 + 0.01 + d6, d4 - 0.01).endVertex();
                c02496_Wg.A(d2 + 0.01 + d5, d3 + 0.01 + d6, d4 - 0.01).endVertex();
                c02496_Wg.A(d2 + 0.01 + d5, d3 - 0.01, d4 - 0.01).endVertex();
                c02496_Wg.A(d2 + 0.01 + d5, d3 - 0.01, d4 + 0.01 + d5).endVertex();
                c02496_Wg.A(d2 + 0.01 + d5, d3 - 0.01, d4 - 0.01).endVertex();
                c02496_Wg.A(d2 + 0.01 + d5, d3 + 0.01 + d6, d4 - 0.01).endVertex();
                c02496_Wg.A(d2 + 0.01 + d5, d3 + 0.01 + d6, d4 + 0.01 + d5).endVertex();
                c02496_Wg.A(d2 + 0.01 + d5, d3 + 0.01 + d6, d4 + 0.01 + d5).endVertex();
                c02496_Wg.A(d2 + 0.01 + d5, d3 + 0.01 + d6, d4 - 0.01).endVertex();
                c02496_Wg.A(d2 - 0.01, d3 + 0.01 + d6, d4 - 0.01).endVertex();
                c02496_Wg.A(d2 - 0.01, d3 + 0.01 + d6, d4 + 0.01 + d5).endVertex();
                c02496_Wg.A(d2 + 0.01 + d5, d3 - 0.01, d4 + 0.01 + d5).endVertex();
                c02496_Wg.A(d2 + 0.01 + d5, d3 + 0.01 + d6, d4 + 0.01 + d5).endVertex();
                c02496_Wg.A(d2 - 0.01, d3 + 0.01 + d6, d4 + 0.01 + d6).endVertex();
                c02496_Wg.A(d2 - 0.01, d3 - 0.01, d4 + 0.01 + d6).endVertex();
            }
            c02496_Wg.RI();
        }
        C05125_db.iW.aeu();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.aeb();
        C05125_db.iW.adU();
        C05125_db.iW.aen();
    }
}


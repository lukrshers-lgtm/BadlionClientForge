/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04613_ast;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05228_fY;
import net.badlion.a.C05246_fq;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C07002_bi;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;

public class C06575_g
extends C04084_aiu {
    private transient List<N08079_a> bGc;
    private transient C02374_UQ ri;
    private transient Vector3d bGd;
    private transient int adj = 0;
    private transient C02599_Yd qA;
    private transient C04083_ait skyblockAddons;

    public C06575_g() {
        super("Breadcrumbs", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.TICK_EVENT);
        this.registerEvent(C06391_a.WORLD_RENDER);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.enableBreadCrumbs.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.enableBreadCrumbs.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Enable Breadcrumbs", new Object[0]);
    }

    private boolean aTb() {
        if (C04617_asx.getCurrentLocation() == null) {
            return false;
        }
        boolean bl = C04617_asx.getCurrentLocation().isDwarvenMines() || C04617_asx.getCurrentLocation() == C04617_asx.GLACITE_MINESHAFT;
        boolean bl2 = C04617_asx.getCurrentLocation().isCrystalHollows();
        if (this.skyblockAddons != null && (this.skyblockAddons.enableBreadCrumbsOnlyDwarvenMines.isTrue() || this.skyblockAddons.enableBreadCrumbsOnlyCrystalHollows.isTrue())) {
            if (this.skyblockAddons.enableBreadCrumbsOnlyDwarvenMines.isTrue() && bl && !bl2) {
                return true;
            }
            return this.skyblockAddons.enableBreadCrumbsOnlyCrystalHollows.isTrue() && bl2;
        }
        return true;
    }

    @Override
    public void onEvent(Event event) {
        if (!this.aTb()) {
            return;
        }
        if (event instanceof C05228_fY) {
            this.aTc();
        }
        if (event instanceof C05246_fq) {
            if (this.qA == null) {
                this.qA = C05125_db.minecraft.kA();
            } else if (this.qA != C05125_db.minecraft.kA()) {
                if (this.bGc != null) {
                    this.bGc.clear();
                }
                this.qA = C05125_db.minecraft.kA();
                this.ri = null;
            }
            if (this.ri == null) {
                this.ri = C05125_db.minecraft.UQ();
            }
            Vector3d vector3d = new Vector3d(this.ri.lO(), this.ri.lP(), this.ri.lQ());
            if (this.bGd == null) {
                this.bGd = vector3d;
            } else if (((C05246_fq)event).lh() && this.bGd.distance((Vector3dc)vector3d) >= 1.0) {
                this.bGd = vector3d;
                this.aTd();
            }
        }
        if (event instanceof C05223_fT) {
            if (this.skyblockAddons == null) {
                this.skyblockAddons = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            }
            ++this.adj;
        }
        super.onEvent(event);
    }

    private void aTc() {
        if (this.bGc == null) {
            return;
        }
        C05125_db.iW.aet();
        C05125_db.iW.aeo();
        C05125_db.iW.dM(false);
        C05125_db.iW.adU();
        C05125_db.iW.aea();
        C05125_db.iW.aW(770, 771);
        Vector3d vector3d = C07002_bi.l(C05125_db.ja.aff());
        C05125_db.iW.b((Vector3dc)vector3d.negate());
        C02496_Wg c02496_Wg = C05125_db.ja;
        C02797_aCO c02797_aCO = this.skyblockAddons.breadCrumbsColor;
        double d2 = this.skyblockAddons.breadCrumbsSize.doubleValue();
        Iterator<N08079_a> iterator = this.bGc.iterator();
        N08079_a n08079_a = null;
        while (iterator.hasNext()) {
            N08079_a n08079_a2 = iterator.next();
            if (n08079_a2.bGf <= this.adj) {
                iterator.remove();
                continue;
            }
            if (this.skyblockAddons.breadCrumbsLine.isTrue() && n08079_a != null) {
                this.a(n08079_a.bGe, n08079_a2.bGe);
            }
            Vector3d vector3d2 = n08079_a2.bGe;
            C04613_ast c04613_ast = new C04613_ast(vector3d2.x, vector3d2.y, vector3d2.z, vector3d2.x + d2, vector3d2.y + 0.5 * d2, vector3d2.z + d2);
            c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_COLOR);
            c02496_Wg.A(c04613_ast.maxX, c04613_ast.minY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
            c02496_Wg.A(c04613_ast.maxX, c04613_ast.maxY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
            c02496_Wg.A(c04613_ast.minX, c04613_ast.maxY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
            c02496_Wg.A(c04613_ast.minX, c04613_ast.minY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
            c02496_Wg.A(c04613_ast.minX, c04613_ast.minY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
            c02496_Wg.A(c04613_ast.minX, c04613_ast.maxY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
            c02496_Wg.A(c04613_ast.maxX, c04613_ast.maxY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
            c02496_Wg.A(c04613_ast.maxX, c04613_ast.minY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
            c02496_Wg.A(c04613_ast.minX, c04613_ast.maxY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
            c02496_Wg.A(c04613_ast.minX, c04613_ast.maxY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
            c02496_Wg.A(c04613_ast.maxX, c04613_ast.maxY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
            c02496_Wg.A(c04613_ast.maxX, c04613_ast.maxY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
            c02496_Wg.A(c04613_ast.minX, c04613_ast.minY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
            c02496_Wg.A(c04613_ast.minX, c04613_ast.minY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
            c02496_Wg.A(c04613_ast.maxX, c04613_ast.minY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
            c02496_Wg.A(c04613_ast.maxX, c04613_ast.minY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
            c02496_Wg.A(c04613_ast.maxX, c04613_ast.minY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
            c02496_Wg.A(c04613_ast.maxX, c04613_ast.minY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
            c02496_Wg.A(c04613_ast.maxX, c04613_ast.maxY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
            c02496_Wg.A(c04613_ast.maxX, c04613_ast.maxY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
            c02496_Wg.A(c04613_ast.minX, c04613_ast.minY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
            c02496_Wg.A(c04613_ast.minX, c04613_ast.minY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
            c02496_Wg.A(c04613_ast.minX, c04613_ast.maxY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
            c02496_Wg.A(c04613_ast.minX, c04613_ast.maxY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
            c02496_Wg.RI();
            n08079_a = n08079_a2;
        }
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.aeb();
        C05125_db.iW.adU();
        C05125_db.iW.aen();
        C05125_db.iW.dM(true);
        C05125_db.iW.adZ();
        C05125_db.iW.aeu();
    }

    private void a(Vector3d vector3d, Vector3d vector3d2) {
        C06908_U c06908_U = this.skyblockAddons.breadCrumbsLineColor.Ay();
        C02496_Wg c02496_Wg = C05125_db.ja;
        double d2 = this.skyblockAddons.breadCrumbsSize.doubleValue();
        GL11.glLineWidth((float)this.skyblockAddons.breadCrumbsLineThickness.intValue());
        C05125_db.iW.color((float)c06908_U.getRed() / 255.0f, (float)c06908_U.getGreen() / 255.0f, (float)c06908_U.getBlue() / 255.0f, (float)c06908_U.getAlpha() / 255.0f);
        c02496_Wg.a(3, C02496_Wg.N03373_a.POSITION);
        c02496_Wg.A(vector3d.x + d2 / 2.0, vector3d.y + 0.25 * d2, vector3d.z + d2 / 2.0).endVertex();
        c02496_Wg.A(vector3d2.x + d2 / 2.0, vector3d2.y + 0.25 * d2, vector3d2.z + d2 / 2.0).endVertex();
        c02496_Wg.RI();
    }

    private void aTd() {
        if (this.bGc == null) {
            this.bGc = new ArrayList<N08079_a>();
        }
        if (!this.bGc.isEmpty()) {
            if (this.bGc.get((int)(this.bGc.size() - 1)).bGe.distance((Vector3dc)this.bGd) >= (double)this.skyblockAddons.breadCrumbsDistance.intValue()) {
                this.bGc.add(new N08079_a(this.bGd, this.adj + this.skyblockAddons.breadCrumbsDuration.intValue() * 20));
            }
        } else {
            this.bGc.add(new N08079_a(this.bGd, this.adj + this.skyblockAddons.breadCrumbsDuration.intValue() * 20));
        }
    }

    private static class N08079_a {
        public Vector3d bGe;
        public int bGf;

        public N08079_a(Vector3d vector3d, int n) {
            this.bGe = vector3d;
            this.bGf = n;
        }
    }
}


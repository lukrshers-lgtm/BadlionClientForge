/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04359_aoD;
import net.badlion.a.C04613_ast;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.PersistentValuesManager;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06494_I;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06496_K;
import net.badlion.clientcommon.util.C07002_bi;
import net.badlion.clientcommon.util.C07068_t;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class FairySoulWaypoints
extends C02615_Yt {
    private static final Logger LOGGER = LogManager.getLogger(FairySoulWaypoints.class);
    private static final C02474_WK bnK = C05125_db.jd.dY("textures/entity/beacon_beam.png");
    private static final String bHP = "https://assets.badlion.net/mods/fairysouls.json";
    private static final String bHQ = "blc/skyblock/fairysouls.json";
    private static String bHR;
    private final transient Map<C04617_asx, List<FairySoul>> bHS = new HashMap<C04617_asx, List<FairySoul>>();
    private transient Map<C04617_asx, List<FairySoul>> bHT = new HashMap<C04617_asx, List<FairySoul>>();
    private transient C04083_ait skyblockAddons;
    private transient C04617_asx bHU;

    public FairySoulWaypoints() {
        super("Fairy Soul Waypoints", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
    }

    @Override
    public void init() {
        this.skyblockAddons = this.getActiveModProfile().getSkyblockAddons();
        this.aTS();
        if (bHR != null) {
            this.iO(bHR);
        }
    }

    @Override
    public boolean isEnabled() {
        return this.skyblockAddons.isEnabled() && this.skyblockAddons.findFairySouls.isTrue();
    }

    public void gR(String string) {
        if (bHR != null) {
            this.save();
        }
        bHR = string;
        this.iO(string);
    }

    public void A(C02555_Xm c02555_Xm) {
        String string = c02555_Xm.ajr();
        String string2 = C02489_WZ.getTextWithoutFormattingCodes(string);
        if (string.contains("\u00a7d") && (string2.contains("SOUL! You found a") || string2.contains("You have already found that Fairy Soul!"))) {
            C04617_asx c04617_asx = this.g(C04617_asx.getCurrentLocation());
            if (c04617_asx == null || !this.bHT.containsKey((Object)c04617_asx)) {
                return;
            }
            FairySoul fairySoul = this.c(c04617_asx);
            if (fairySoul == null || this.a(this.f(c04617_asx), fairySoul)) {
                return;
            }
            this.a(c04617_asx, Collections.singletonList(fairySoul));
            this.save();
        }
    }

    private FairySoul c(C04617_asx c04617_asx) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        FairySoul fairySoul = null;
        double d2 = Double.MAX_VALUE;
        for (FairySoul fairySoul2 : this.bHT.get((Object)c04617_asx)) {
            C02554_Xl c02554_Xl = C05125_db.minecraft.Vs().T(fairySoul2.getX(), fairySoul2.getY(), fairySoul2.getZ());
            double d3 = c02374_UQ.b(c02554_Xl);
            if (!(d3 < d2)) continue;
            d2 = d3;
            fairySoul = fairySoul2;
        }
        return fairySoul;
    }

    public C04359_aoD aTP() {
        PersistentValuesManager persistentValuesManager = C04083_ait.bhr;
        PersistentValuesManager.a a2 = persistentValuesManager.aFf();
        return a2.y(C05125_db.minecraft.lT().getPlayerUUID());
    }

    public void a(C04617_asx c04617_asx, List<FairySoul> list) {
        if (!this.bHS.containsKey((Object)c04617_asx)) {
            this.bHS.put(c04617_asx, new ArrayList());
        }
        this.bHS.get((Object)c04617_asx).addAll(list);
    }

    public List<FairySoul> d(C04617_asx c04617_asx) {
        ArrayList<FairySoul> arrayList = new ArrayList<FairySoul>();
        for (FairySoul fairySoul : this.bHT.get((Object)c04617_asx)) {
            if (this.a(this.f(c04617_asx), fairySoul)) continue;
            arrayList.add(fairySoul);
        }
        return arrayList;
    }

    public void aTQ() {
        this.bHS.clear();
    }

    public void e(C04617_asx c04617_asx) {
        List<FairySoul> list = this.bHS.get((Object)c04617_asx);
        if (list != null) {
            list.clear();
        }
    }

    public Map<C04617_asx, List<FairySoul>> aTR() {
        return this.bHS;
    }

    public boolean a(List<FairySoul> list, FairySoul fairySoul) {
        for (FairySoul fairySoul2 : list) {
            if (fairySoul2.getX() != fairySoul.getX() || fairySoul2.getY() != fairySoul.getY() || fairySoul2.getZ() != fairySoul.getZ()) continue;
            return true;
        }
        return false;
    }

    public List<FairySoul> f(C04617_asx c04617_asx) {
        List<FairySoul> list = this.bHS.get((Object)c04617_asx);
        if (list == null) {
            return new ArrayList<FairySoul>();
        }
        return list;
    }

    public void save() {
        C04359_aoD c04359_aoD = this.aTP();
        if (bHR == null) {
            if (C04083_ait.bhB.getProfileName() != null) {
                FairySoulWaypoints.iP(C04083_ait.bhB.getProfileName());
            } else {
                LOGGER.error("Current profile is null not saving!");
                return;
            }
        }
        c04359_aoD.aRE().put(bHR, new HashMap<C04617_asx, List<FairySoul>>(this.bHS));
        C04083_ait.bhr.save();
    }

    public void render() {
        if (!this.isEnabled() || !C04617_asx.isOnSkyblock()) {
            return;
        }
        if (bHR == null) {
            if (C04083_ait.bhB.getProfileName() != null) {
                FairySoulWaypoints.iP(C04083_ait.bhB.getProfileName());
            }
            return;
        }
        C04617_asx c04617_asx = this.g(C04617_asx.getCurrentLocation());
        if (c04617_asx == null || !this.bHT.containsKey((Object)c04617_asx)) {
            return;
        }
        if (C04083_ait.bhE.aJf() != null) {
            return;
        }
        C05125_db.iW.aet();
        C05125_db.iW.aeo();
        C05125_db.iW.dM(false);
        C05125_db.iW.adY();
        C05125_db.iW.adU();
        C05125_db.iW.aea();
        C05125_db.iW.aW(770, 771);
        Vector3d vector3d = C07002_bi.l(C05125_db.ja.aff());
        C05125_db.iW.b((Vector3dc)vector3d.negate());
        C02496_Wg c02496_Wg = C05125_db.ja;
        for (FairySoul fairySoul : this.d(c04617_asx)) {
            this.b(c02496_Wg, fairySoul);
            if (!this.skyblockAddons.renderFairySoulBeam.booleanValue()) continue;
            this.a(c02496_Wg, fairySoul);
        }
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.aeb();
        C05125_db.iW.adU();
        C05125_db.iW.aen();
        C05125_db.iW.dM(true);
        C05125_db.iW.adZ();
        C05125_db.iW.aeu();
    }

    private void a(C02496_Wg c02496_Wg, FairySoul fairySoul) {
        int n = 255 - (int)Math.ceil(fairySoul.getY());
        double d2 = (float)C05125_db.minecraft.kA().and() + C05125_db.minecraft.US().akf();
        double d3 = C02524_XH.x(-d2 * 0.2 - (double)C02524_XH.w(-d2 * 0.1));
        double d4 = -1.0 + d3;
        double d5 = (double)n + d4;
        C02797_aCO c02797_aCO = this.skyblockAddons.fairySoulWaypointColor;
        C05125_db.minecraft.UN().q(bnK);
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_TEX_COLOR);
        c02496_Wg.A((double)fairySoul.getX() + 0.2, fairySoul.getY() + 1, (double)fairySoul.getZ() + 0.2).b(1.0, d5).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A((double)fairySoul.getX() + 0.2, (double)(fairySoul.getY() + 1) + (double)n, (double)fairySoul.getZ() + 0.2).b(1.0, d4).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A((double)fairySoul.getX() + 0.8, (double)(fairySoul.getY() + 1) + (double)n, (double)fairySoul.getZ() + 0.2).b(0.0, d4).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A((double)fairySoul.getX() + 0.8, fairySoul.getY() + 1, (double)fairySoul.getZ() + 0.2).b(0.0, d5).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A((double)fairySoul.getX() + 0.8, fairySoul.getY() + 1, (double)fairySoul.getZ() + 0.8).b(1.0, d5).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A((double)fairySoul.getX() + 0.8, (double)(fairySoul.getY() + 1) + (double)n, (double)fairySoul.getZ() + 0.8).b(1.0, d4).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A((double)fairySoul.getX() + 0.2, (double)(fairySoul.getY() + 1) + (double)n, (double)fairySoul.getZ() + 0.8).b(0.0, d4).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A((double)fairySoul.getX() + 0.2, fairySoul.getY() + 1, (double)fairySoul.getZ() + 0.8).b(0.0, d5).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A((double)fairySoul.getX() + 0.8, fairySoul.getY() + 1, (double)fairySoul.getZ() + 0.2).b(1.0, d5).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A((double)fairySoul.getX() + 0.8, (double)(fairySoul.getY() + 1) + (double)n, (double)fairySoul.getZ() + 0.2).b(1.0, d4).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A((double)fairySoul.getX() + 0.8, (double)(fairySoul.getY() + 1) + (double)n, (double)fairySoul.getZ() + 0.8).b(0.0, d4).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A((double)fairySoul.getX() + 0.8, fairySoul.getY() + 1, (double)fairySoul.getZ() + 0.8).b(0.0, d5).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A((double)fairySoul.getX() + 0.2, fairySoul.getY() + 1, (double)fairySoul.getZ() + 0.8).b(1.0, d5).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A((double)fairySoul.getX() + 0.2, (double)(fairySoul.getY() + 1) + (double)n, (double)fairySoul.getZ() + 0.8).b(1.0, d4).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A((double)fairySoul.getX() + 0.2, (double)(fairySoul.getY() + 1) + (double)n, (double)fairySoul.getZ() + 0.2).b(0.0, d4).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A((double)fairySoul.getX() + 0.2, fairySoul.getY() + 1, (double)fairySoul.getZ() + 0.2).b(0.0, d5).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.RI();
    }

    private void b(C02496_Wg c02496_Wg, FairySoul fairySoul) {
        C02797_aCO c02797_aCO = this.skyblockAddons.fairySoulWaypointColor;
        C04613_ast c04613_ast = new C04613_ast(fairySoul.getX(), fairySoul.getY(), fairySoul.getZ(), fairySoul.getX() + 1, fairySoul.getY() + 1, fairySoul.getZ() + 1).W(0.002f, 0.002f, 0.002f);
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
    }

    public void aTS() {
        C07068_t.c(bHP, new C06494_I(this));
    }

    public void aTT() {
        InputStream inputStream = C07072_x.getResourceAsStream(bHQ);
        if (inputStream != null) {
            try (BufferedReader bufferedReader = C07072_x.j(inputStream);){
                this.bHT = (Map)C05125_db.iQ.fromJson((Reader)bufferedReader, new C06496_K(this).getType());
            }
            catch (Exception exception) {
                LOGGER.error("An error occurred while trying to load the fairy souls file!", (Throwable)exception);
            }
        } else {
            LOGGER.error("Unable to load the fairy souls file!");
        }
    }

    public void iO(String string) {
        this.aTQ();
        C04359_aoD c04359_aoD = this.aTP();
        Map<C04617_asx, List<FairySoul>> map = c04359_aoD.iq(string);
        if (map == null) {
            map = new HashMap<C04617_asx, List<FairySoul>>();
            c04359_aoD.aRE().put(string, map);
        }
        int n = 0;
        int n2 = 0;
        for (Map.Entry<C04617_asx, List<FairySoul>> entry : map.entrySet()) {
            ++n;
            n2 += entry.getValue().size();
            this.a(entry.getKey(), entry.getValue());
        }
        LOGGER.info(String.format(Locale.ROOT, "[FairySoulWaypoints] Loaded %d obtained fairy souls from %d different locations on profile \"%s\".", n2, n, string));
        this.save();
    }

    public C04617_asx g(C04617_asx c04617_asx) {
        C04617_asx c04617_asx2;
        if (c04617_asx == null || c04617_asx.equals((Object)C04617_asx.NONE)) {
            if (this.bHU != null && !C04617_asx.isGuesting()) {
                return this.bHU;
            }
            return null;
        }
        switch (c04617_asx) {
            case THE_BARN: 
            case MUSHROOM_DESERT: 
            case DESERT_SETTLEMENT: 
            case OASIS: 
            case TREASURE_HUNTER_CAMP: 
            case MUSHROOM_GORGE: 
            case GLOWING_MUSHROOM_CAVE: 
            case OVERGROWN_MUSHROOM_CAVE: 
            case JAKES_HOUSE: 
            case DESERT_MOUNTAINS: 
            case SHEPHERDS_KEEP: 
            case TRAPPERS_DEN: {
                c04617_asx2 = C04617_asx.THE_BARN;
                break;
            }
            case VILLAGE: 
            case ARCHERY_RANGE: 
            case AUCTION_HOUSE: 
            case BAZAAR: 
            case BANK: 
            case BLACKSMITH: 
            case CANVAS_ROOM: 
            case COAL_MINE: 
            case COLOSSEUM: 
            case COLOSSEUM_ARENA: 
            case COMMUNITY_CENTER: 
            case DUEL_ZONE: 
            case FARM: 
            case FARMHOUSE: 
            case FASHION_SHOP: 
            case FISHERMANS_HUT: 
            case FLOWER_HOUSE: 
            case FOREST: 
            case GRAVEYARD: 
            case HEXATORUM: 
            case UNINCORPORATED: 
            case LIBRARY: 
            case MOUNTAIN: 
            case MUSEUM: 
            case PLAYER_MUSEUM: 
            case REGALIA_ROOM: 
            case RUINS: 
            case SHENS_AUCTION: 
            case TAVERN: 
            case WILDERNESS: 
            case WIZARD_TOWER: 
            case THAUMATURGIST: 
            case WEAPONSMITH: 
            case ARTISTS_ABODE: {
                c04617_asx2 = C04617_asx.VILLAGE;
                break;
            }
            case BIRCH_PARK: 
            case SPRUCE_WOODS: 
            case SAVANNA_WOODLAND: 
            case DARK_THICKET: 
            case JUNGLE_ISLAND: 
            case MELODYS_PLATEAU: {
                c04617_asx2 = C04617_asx.BIRCH_PARK;
                break;
            }
            case DEEP_CAVERNS: 
            case GUNPOWDER_MINES: 
            case LAPIS_QUARRY: 
            case PIGMAN_DEN: 
            case SLIMEHILL: 
            case DIAMOND_RESERVE: 
            case OBSIDIAN_SANCTUARY: {
                c04617_asx2 = C04617_asx.DEEP_CAVERNS;
                break;
            }
            case SPIDERS_DEN: 
            case ARACHNES_BURROW: 
            case ARACHNES_SANCTUARY: 
            case GRANDMAS_HOUSE: 
            case GRAVEL_MINE: 
            case SPIDER_MOUND: 
            case ARCHAEOLOGISTS_CAMP: {
                c04617_asx2 = C04617_asx.SPIDERS_DEN;
                break;
            }
            case THE_END: 
            case DRAGONS_NEST: 
            case VOID_SEPULTURE: 
            case VOID_SLATE: 
            case ZEALOT_BRUISER_HIDEOUT: {
                c04617_asx2 = C04617_asx.THE_END;
                break;
            }
            case THE_LIFT: 
            case THE_FORGE: 
            case FORGE_BASIN: 
            case PALACE_BRIDGE: 
            case ROYAL_PALACE: 
            case ARISTOCRAT_PASSAGE: 
            case HANGING_COURT: 
            case DIVANS_GATEWAY: 
            case FAR_RESERVE: 
            case GOBLIN_BURROWS: 
            case MINERS_GUILD: 
            case GREAT_ICE_WALL: 
            case THE_MIST: 
            case C_AND_C_MINECARTS_CO: 
            case GRAND_LIBRARY: 
            case BARRACKS_OF_HEROES: 
            case DWARVEN_VILLAGE: 
            case DWARVEN_TAVERN: 
            case ROYAL_QUARTERS: 
            case LAVA_SPRINGS: 
            case CLIFFSIDE_VEINS: 
            case RAMPARTS_QUARRY: 
            case UPPER_MINES: 
            case ROYAL_MINES: 
            case DWARVEN_MINES: 
            case GATES_TO_MINES: 
            case JUNGLE: 
            case JUNGLE_TEMPLE: 
            case MITHRIL_DEPOSITS: 
            case MINES_OF_DIVAN: 
            case GOBLIN_HOLDOUT: 
            case GOBLIN_QUEEN_DEN: 
            case PRECURSOR_REMNANTS: 
            case LOST_PRECURSOR_CITY: 
            case CRYSTAL_NUCLEUS: 
            case MAGMA_FIELDS: 
            case KHAZAD_DUM: 
            case FAIRY_GROTTO: 
            case DRAGONS_LAIR: {
                c04617_asx2 = C04617_asx.DWARVEN_MINES;
                break;
            }
            case CRIMSON_ISLE: 
            case STRONGHOLD: 
            case CRIMSON_FIELDS: 
            case BLAZING_VOLCANO: 
            case MYSTIC_MARSH: 
            case CRIMSON_COMMUNITY_CENTER: 
            case SCARLETON: 
            case SCARLETON_BLACKSMITH: 
            case SCARLETON_PLAZA: 
            case SCARLETON_BANK: 
            case SCARLETON_MINION_SHOP: 
            case SCARLETON_AUCTION_HOUSE: 
            case SCARLETON_BAZAAR: 
            case THRONE_ROOM: 
            case MAGE_COUNCIL: 
            case CATHEDRAL: 
            case THE_WASTELAND: 
            case IGRUPANS_HOUSE: 
            case IGRUPANS_CHICKEN_COOP: 
            case MAGE_OUTPOST: 
            case DOJO: 
            case DOJO_ARENA: 
            case DRAGONTAIL: 
            case DRAGONTAIL_TOWNSQUARE: 
            case DRAGONTAIL_BAZAAR: 
            case DRAGONTAIL_AUCTION_HOUSE: 
            case DRAGONTAIL_BANK: 
            case DRAGONTAIL_BLACKSMITH: 
            case MINION_SHOP: 
            case THE_BASTION: 
            case RUINS_OF_ASHFANG: 
            case BARBARIAN_OUTPOST: 
            case BURNING_DESERT: 
            case CHIEFS_HUT: 
            case FORGOTTEN_SKULL: 
            case THE_DUKEDOM: 
            case PLHLEGBLAST_POOL: 
            case MAGMA_CHAMBER: 
            case ODGERS_HUT: 
            case COURTYARD: 
            case SMOLDERING_TOMB: 
            case AURAS_LAB: {
                c04617_asx2 = C04617_asx.CRIMSON_ISLE;
                break;
            }
            case JERRY_POND: 
            case JERRYS_WORKSHOP: 
            case EINARYS_EMPORIUM: 
            case SHERRYS_SHOWROOM: 
            case SUNKEN_JERRY_POND: 
            case REFLECTIVE_POND: 
            case MOUNT_JERRY: 
            case GLACIAL_CAVE: 
            case HOT_SPRINGS: 
            case TERRYS_SHACK: 
            case GARYS_SHACK: {
                c04617_asx2 = C04617_asx.JERRYS_WORKSHOP;
                break;
            }
            default: {
                c04617_asx2 = null;
            }
        }
        if (c04617_asx2 != null) {
            this.bHU = c04617_asx2;
            return c04617_asx2;
        }
        return c04617_asx;
    }

    public static void iP(String string) {
        if (bHR == null || !bHR.equals(string) && string != null) {
            C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aCY().gR(string);
        }
    }

    static /* synthetic */ Map a(FairySoulWaypoints fairySoulWaypoints, Map map) {
        fairySoulWaypoints.bHT = map;
        return fairySoulWaypoints.bHT;
    }

    @C02746_aBQ
    public static class FairySoul {
        @C02746_aBQ
        private final int x;
        @C02746_aBQ
        private final int y;
        @C02746_aBQ
        private final int z;

        public FairySoul(int n, int n2, int n3) {
            this.x = n;
            this.y = n2;
            this.z = n3;
        }

        public int getX() {
            return this.x;
        }

        public int getY() {
            return this.y;
        }

        public int getZ() {
            return this.z;
        }
    }
}


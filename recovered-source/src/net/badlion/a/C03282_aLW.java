/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 */
package net.badlion.a;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.badlion.a.C02363_UF;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02540_XX;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C03281_aLV;
import net.badlion.a.C03283_aLX;
import net.badlion.a.C03341_aMc;
import net.badlion.a.C03343_aMe;
import net.badlion.a.C03344_aMf;
import net.badlion.a.C03354_aMp;
import net.badlion.a.C03355_aMq;
import net.badlion.a.C05125_db;
import org.joml.Vector3d;

public class C03282_aLW
extends C03343_aMe {
    private static final C03282_aLW cPP = new C03282_aLW();
    private static final C03354_aMp<N04322_a> cPQ = new C03283_aLX();
    public static final Map<C02367_UJ, C03281_aLV> cPR = new ConcurrentHashMap<C02367_UJ, C03281_aLV>();
    private static long tL = -1L;
    private static volatile int cLg = 0;
    private final C03344_aMf<List<N04322_a>> cPS = new C03344_aMf();
    private final C03344_aMf<List<N04322_a>> cLE = new C03344_aMf();
    private final Map<String, Integer> cPT = new HashMap<String, Integer>();

    public C03282_aLW() {
        this.cPS.Y(Collections.emptyList());
        this.cLE.Y(Collections.emptyList());
    }

    @Override
    protected void bED() {
        this.a("entities", this.cPS, C03355_aMq.a(cPQ));
        this.a("items", this.cLE, C03355_aMq.a(cPQ));
    }

    public static void update(int n) {
        cLg = n;
    }

    private void bGi() {
        this.cPT.put("minecraft:lava_bucket", 15);
        this.cPT.put("minecraft:blaze_rod", 10);
        this.cPT.put("minecraft:blaze_powder", 10);
        this.cPT.put("minecraft:glowstone_dust", 8);
        this.cPT.put("minecraft:prismarine_crystals", 8);
        this.cPT.put("minecraft:magma_cream", 8);
        this.cPT.put("minecraft:glow_ink_sac", 8);
        this.cPT.put("minecraft:nether_star", 8);
        for (N04322_a n04322_a : this.cPS.get()) {
            this.cPT.put(n04322_a.cPU + ":" + n04322_a.name, n04322_a.cPV);
        }
        for (N04322_a n04322_a : this.cLE.get()) {
            this.cPT.put(n04322_a.cPU + ":" + n04322_a.name, n04322_a.cPV);
        }
    }

    private int mT(String string) {
        if (this.cPT.isEmpty()) {
            this.bGi();
        }
        if (string == null) {
            return 0;
        }
        Integer n = this.cPT.get(string);
        if (n == null) {
            n = 0;
        }
        return n;
    }

    public static void ao(C02367_UJ c02367_UJ) {
        Object object;
        int n;
        if (c02367_UJ == null || c02367_UJ.WD() && !c02367_UJ.lb()) {
            return;
        }
        if (c02367_UJ.Xa()) {
            n = C03282_aLW.h(c02367_UJ.Xb());
        } else if (c02367_UJ.lb()) {
            object = (C02374_UQ)c02367_UJ;
            C02444_Vh c02444_Vh = object.a(C02363_UF.MAINHAND);
            C02444_Vh c02444_Vh2 = object.a(C02363_UF.OFFHAND);
            n = Math.max(C03282_aLW.h(c02444_Vh.kC()), C03282_aLW.h(c02444_Vh2.kC()));
        } else {
            n = C03282_aLW.bGl().mT(c02367_UJ.XR());
        }
        object = cPR.get(c02367_UJ);
        if (n > 0) {
            if (object != null) {
                if (((C03281_aLV)object).jc(n)) {
                    ((C03281_aLV)object).forceUpdate();
                }
            } else {
                cPR.put(c02367_UJ, new C03281_aLV(c02367_UJ, n));
            }
        } else if (object != null) {
            ((C03281_aLV)object).kill();
        }
    }

    public static void bGj() {
        boolean bl;
        long l = System.currentTimeMillis();
        boolean bl2 = bl = cLg == 2;
        if (tL != -1L && l - tL < (long)(bl ? 50 : 500)) {
            return;
        }
        tL = l;
        Iterator<Map.Entry<C02367_UJ, C03281_aLV>> iterator = cPR.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<C02367_UJ, C03281_aLV> entry = iterator.next();
            if (!entry.getValue().isDead()) continue;
            iterator.remove();
        }
        C03282_aLW.ao(C05125_db.minecraft.UQ());
        for (C03281_aLV c03281_aLV : cPR.values()) {
            c03281_aLV.update(bl);
        }
    }

    public static int au(int n, int n2, int n3) {
        if (!C03282_aLW.bGk()) {
            return 0;
        }
        int n4 = 0;
        for (C03281_aLV c03281_aLV : cPR.values()) {
            Vector3d vector3d = c03281_aLV.bGh();
            double d2 = (double)c03281_aLV.bGg() / 2.0;
            double d3 = Math.abs(vector3d.x() - (double)n) + Math.abs(vector3d.z() - (double)n3) + Math.abs(vector3d.y() - (double)n2);
            if (d3 > d2) continue;
            n4 = (int)Math.max((double)n4, (d2 - d3) * 2.0);
        }
        return n4;
    }

    public static boolean bGk() {
        return cLg != 0;
    }

    private static int h(C02442_Vf c02442_Vf) {
        C02540_XX c02540_XX;
        C02599_Yd c02599_Yd;
        if (c02442_Vf == null) {
            return 0;
        }
        C03282_aLW c03282_aLW = C03282_aLW.bGl();
        int n = c03282_aLW.mT(c02442_Vf.XR());
        if (n == 0 && (c02599_Yd = C05125_db.minecraft.kA()) != null && (n = c03282_aLW.mT((c02540_XX = c02599_Yd.c(c02442_Vf)).akZ())) == 0) {
            n = c02540_XX.alm().amr();
        }
        return n;
    }

    private static C03282_aLW bGl() {
        C03282_aLW c03282_aLW = C03341_aMc.b("dynamic_lights.properties", C03282_aLW.class);
        if (c03282_aLW == null) {
            c03282_aLW = cPP;
        }
        return c03282_aLW;
    }

    private static class N04322_a {
        private final String cPU;
        private final String name;
        private final int cPV;

        public N04322_a(String string, String string2, int n) {
            this.cPU = string;
            this.name = string2;
            this.cPV = n;
        }
    }
}


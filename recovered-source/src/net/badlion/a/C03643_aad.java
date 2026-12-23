/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02642_ZT;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05309_h;
import net.badlion.a.C05362_i;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.mods.render.C06637_aO;
import net.badlion.clientcommon.mods.render.C06681_bF;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C03643_aad
implements C02642_ZT {
    private static final Logger LOGGER = LogManager.getLogger(C03643_aad.class);

    @Override
    public C02608_Ym r(C02608_Ym c02608_Ym) {
        Object object2;
        c02608_Ym.registerMods();
        c02608_Ym.clearBoxes();
        int n = c02608_Ym.getLastDisplayWidth();
        int n2 = c02608_Ym.getLastDisplayHeight();
        C05125_db.getInstance().getModProfileManager().aoo().j(n, n2);
        ArrayList<ArrayList<C06681_bF>> arrayList = new ArrayList<ArrayList<C06681_bF>>();
        ArrayList<Object> arrayList2 = new ArrayList<Object>();
        for (C02613_Yr object22 : c02608_Ym.getAllMods()) {
            if (object22.getName().isEmpty()) continue;
            if (object22 instanceof C06637_aO) {
                object2 = (C06637_aO)object22;
                if (((C06637_aO)object2).isLocked()) {
                    arrayList.add((ArrayList<C06681_bF>)object2);
                    continue;
                }
                arrayList2.addAll(((C06637_aO)object2).getChildMods());
                continue;
            }
            if (!(object22 instanceof C06681_bF)) continue;
            arrayList2.add((C06681_bF)object22);
        }
        for (C06637_aO c06637_aO : arrayList) {
            object2 = new ArrayList();
            try {
                Field c06681_bF = C02615_Yt.class.getDeclaredField("enabled");
                if (!c06681_bF.isAccessible()) {
                    c06681_bF.setAccessible(true);
                }
                for (C06681_bF c06681_bF2 : c06637_aO.getChildMods()) {
                    if (!c06681_bF.getBoolean(c06681_bF2)) continue;
                    object2.add(c06681_bF2);
                }
                if (object2.size() <= 0) continue;
                C05309_h c05309_h = this.a((List<? extends C06681_bF>)object2, (List<String>)new ArrayList<String>(), n, n2);
                c05309_h.setIdentifier(c06637_aO.getName());
                c05309_h.setEditable(false);
                c02608_Ym.addBox(c05309_h);
            }
            catch (Exception exception) {
                LOGGER.error((Object)exception);
            }
        }
        HashMap hashMap = new HashMap();
        for (Object object2 : arrayList2) {
            if (((C06681_bF)object2).mz() != null || ((C06681_bF)object2).bfv() == null || ((C06681_bF)object2).bfw() == null) continue;
            int n3 = (int)Math.round(((C06681_bF)object2).gW(n));
            int n4 = (int)Math.round(((C06681_bF)object2).gX(n2));
            int n5 = (int)Math.round(((C06681_bF)object2).gY(n));
            int n6 = (int)Math.round(((C06681_bF)object2).gZ(n2));
            if (n3 + n5 > c02608_Ym.getLastDisplayWidth() || n4 + n6 > c02608_Ym.getLastDisplayHeight()) continue;
            if (((C06681_bF)object2).bfx().nd().size() == 0 || !((C06681_bF)object2).apJ()) {
                this.a(c02608_Ym, (C06681_bF)object2, n, n2);
                continue;
            }
            hashMap.put(((C02615_Yt)object2).getName(), object2);
        }
        ArrayList<String> arrayList3 = new ArrayList<String>(hashMap.keySet());
        while (!arrayList3.isEmpty()) {
            object2 = new ArrayList<C06681_bF>();
            C06681_bF c06681_bF = (C06681_bF)hashMap.get(arrayList3.get(0));
            arrayList3.remove(c06681_bF.getName());
            this.a((List<C06681_bF>)object2, hashMap, c06681_bF);
            if (object2.size() > 1) {
                C05309_h c05309_h = this.a((List<? extends C06681_bF>)object2, (List<String>)arrayList3, n, n2);
                c02608_Ym.addBox(c05309_h);
                continue;
            }
            if (object2.size() != 1) continue;
            this.a(c02608_Ym, (C06681_bF)object2.get(0), n, n2);
        }
        return c02608_Ym;
    }

    private void a(C02608_Ym c02608_Ym, C06681_bF c06681_bF, int n, int n2) {
        int n3 = (int)Math.round(c06681_bF.gW(n));
        int n4 = (int)Math.round(c06681_bF.gX(n2));
        int n5 = (int)Math.round(c06681_bF.gY(n));
        int n6 = (int)Math.round(c06681_bF.gZ(n2));
        C05521_l c05521_l = C05521_l.fromDisplay((double)n3 + (double)n5 / 2.0, (double)n4 + (double)n6 / 2.0);
        float f2 = c05521_l.getRelativeX(n3, n5);
        float f3 = c05521_l.getRelativeY(n4, n6);
        LOGGER.debug("Old Width: " + c06681_bF.gY(n) + " Old Height: " + c06681_bF.gZ(n2) + " screenWidth: " + n + " screenHeight: " + n2);
        LOGGER.debug("Moving " + c06681_bF.getName() + " Quadrant: " + c05521_l.name() + " x: " + n3 + " y: " + n4 + " width: " + n5 + " height: " + n6 + " xPos: " + f2 + " yPos: " + f3);
        C04991_b c04991_b = new C04991_b(c05521_l, f2, f3, n5, n6, n, n2);
        c04991_b.setSize(this.a(c06681_bF, n6, n5), n6);
        c04991_b.setIdentifier(c06681_bF.getName());
        c06681_bF.g(c04991_b);
        c02608_Ym.addBox(c04991_b);
    }

    private void a(List<C06681_bF> list, Map<String, C06681_bF> map, C06681_bF c06681_bF) {
        list.add(c06681_bF);
        for (String string : c06681_bF.bfx().nd().keySet()) {
            C06681_bF c06681_bF2;
            if (string.equals("ItemInfo")) {
                string = "Item Info";
            }
            if ((c06681_bF2 = map.get(string)) == null || !c06681_bF2.apJ() || list.contains(c06681_bF2)) continue;
            this.a(list, map, c06681_bF2);
        }
    }

    private C05309_h a(List<? extends C06681_bF> list, List<String> list2, int n, int n2) {
        int n3;
        int n4;
        int n5 = Integer.MAX_VALUE;
        int n6 = Integer.MIN_VALUE;
        int n7 = Integer.MAX_VALUE;
        int n8 = Integer.MIN_VALUE;
        for (C06681_bF c06681_bF : list) {
            n4 = (int)Math.round(c06681_bF.gW(n));
            n3 = (int)Math.round(c06681_bF.gX(n2));
            int n9 = (int)Math.round(c06681_bF.gY(n));
            int n10 = (int)Math.round(c06681_bF.gZ(n2));
            n9 = this.a(c06681_bF, n10, n9);
            n5 = Math.min(n5, n4);
            n7 = Math.min(n7, n3);
            n6 = Math.max(n6, n4 + n9);
            n8 = Math.max(n8, n3 + n10);
            list2.remove(c06681_bF.getName());
        }
        int n11 = n6 - n5;
        int n12 = n8 - n7;
        n4 = n5 + n11 / 2;
        n3 = n7 + n12 / 2;
        ArrayList<C05362_i> arrayList = new ArrayList<C05362_i>();
        for (C06681_bF c06681_bF : list) {
            double d2 = c06681_bF.gW(n) - (double)n5;
            double d3 = c06681_bF.gX(n2) - (double)n7;
            int n13 = (int)Math.round(c06681_bF.gZ(n2));
            int n14 = (int)Math.round(c06681_bF.gY(n));
            n14 = this.a(c06681_bF, n13, n14);
            float f2 = (float)d2 / (float)n11;
            float f3 = (float)d3 / (float)n12;
            float f4 = (float)n14 / (float)n11;
            float f5 = (float)n13 / (float)n12;
            C05362_i c05362_i = new C05362_i(f2, f3, f4, f5);
            arrayList.add(c05362_i);
            c05362_i.setIdentifier(c06681_bF.getName());
            LOGGER.debug("Moving " + c06681_bF.getName() + " Grouped x: " + f2 + " y: " + f3 + " width: " + f4 + " height: " + f5);
        }
        C05521_l c05521_l = C05521_l.fromDisplay(n4, n3);
        float f6 = c05521_l.getRelativeX(n5, n11);
        float f7 = c05521_l.getRelativeY(n7, n12);
        LOGGER.debug("Moving Grouped Quadrant: " + c05521_l.name() + " minX: " + n5 + " minY: " + n7 + " x: " + f6 + " y: " + f7);
        return new C05309_h(arrayList, c05521_l, f6, f7, n11, n12, n, n2);
    }

    private int a(C06681_bF c06681_bF, int n, int n2) {
        if (c06681_bF.bfC() == C05284_gb.TEXT && c06681_bF.aSv().size() == 2) {
            c06681_bF.aSx();
            C05203_f c05203_f = c06681_bF.aDT();
            double d2 = (double)c05203_f.getWidth() / (double)c05203_f.getHeight();
            return (int)Math.round((double)n * d2);
        }
        return n2;
    }
}


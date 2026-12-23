/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;
import net.badlion.a.C02472_WI;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02541_XY;
import net.badlion.a.C03209_aKC;
import net.badlion.a.C03210_aKD;
import net.badlion.a.C03228_aKV;
import net.badlion.a.C03230_aKX;
import net.badlion.a.C03231_aKY;
import net.badlion.a.C03260_aLA;
import net.badlion.a.C03285_aLZ;
import net.badlion.a.C03287_aLb;
import net.badlion.a.C03308_aLw;
import net.badlion.a.C03310_aLy;
import net.badlion.a.C03341_aMc;
import net.badlion.a.C03345_aMg;
import net.badlion.a.C03349_aMk;
import net.badlion.a.C03632_aaS;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class C03232_aKZ {
    private static final Logger LOGGER = LogManager.getLogger(C03232_aKZ.class);
    private final Map<C02474_WK, C03230_aKX[]> cNk = new ConcurrentHashMap<C02474_WK, C03230_aKX[]>();
    private final Map<String, C03230_aKX[]> cNl = new ConcurrentHashMap<String, C03230_aKX[]>();
    private final Map<Pair<Object, C03230_aKX>, Object[]> cNm = new ConcurrentHashMap<Pair<Object, C03230_aKX>, Object[]>();
    private volatile boolean enabled;
    private volatile boolean cLW;

    public void update(int n) {
        this.enabled = C03210_aKD.bEz() && (n == 1 || n == 2);
        this.cLW = n == 2;
    }

    @Nullable
    public C03231_aKY b(@NotNull C03228_aKV c03228_aKV) {
        C02541_XY c02541_XY;
        Object object;
        Object object2;
        C03230_aKX[] c03230_aKXArray;
        c03228_aKV.cMl.bFu();
        C02472_WI c02472_WI = c03228_aKV.cLZ;
        C03230_aKX[] c03230_aKXArray2 = this.cNk.get(c02472_WI);
        if (c03230_aKXArray2 != null) {
            for (int i = 0; i < c03230_aKXArray2.length; ++i) {
                C03349_aMk c03349_aMk;
                c03230_aKXArray = c03230_aKXArray2[i];
                C03310_aLy c03310_aLy = c03230_aKXArray.cMG.get();
                if (c03310_aLy == null || c03310_aLy.bFy() || !c03310_aLy.b((C03230_aKX)c03230_aKXArray) || !c03230_aKXArray.cMH.get().B(c02472_WI) || !c03230_aKXArray.cMM.get().contains((Object)c03228_aKV.cMa) || (c03349_aMk = c03230_aKXArray.cMO.get()) != null && !c03349_aMk.aa(c03228_aKV.qx.getY()) || (object2 = c03230_aKXArray.cMN.get()) != null && !object2.contains(c03228_aKV.bEZ()) || (object = c03230_aKXArray.cMF.get().strategyInstance) == null) continue;
                if (c03310_aLy.bFz()) {
                    return this.c(c03228_aKV);
                }
                c03228_aKV.a((C03230_aKX)c03230_aKXArray);
                c03228_aKV.bEQ();
                if (!this.a(c03228_aKV, (C03287_aLb)object)) continue;
                return c03228_aKV.cMl;
            }
        }
        if (c03228_aKV.bVK != null && (c03230_aKXArray = this.cNl.get((c02541_XY = c03228_aKV.bVK).amD())) != null) {
            for (int i = 0; i < c03230_aKXArray.length; ++i) {
                C03287_aLb c03287_aLb;
                Set<String> set;
                C03310_aLy c03310_aLy;
                Object object3;
                object2 = c03230_aKXArray[i];
                boolean bl = false;
                object = ((C03230_aKX)object2).cMI.get();
                for (int j = 0; j < object.size(); ++j) {
                    object3 = object.get(j);
                    if (!((C03345_aMg)object3).l(c02541_XY)) continue;
                    bl = true;
                    break;
                }
                if (!bl || (c03310_aLy = ((C03230_aKX)object2).cMG.get()) == null || c03310_aLy.bFy() || !c03310_aLy.b((C03230_aKX)object2) || !((C03230_aKX)object2).cMM.get().contains((Object)c03228_aKV.cMa) || (object3 = ((C03230_aKX)object2).cMO.get()) != null && !((C03349_aMk)object3).aa(c03228_aKV.qx.getY()) || (set = ((C03230_aKX)object2).cMN.get()) != null && !set.contains(c03228_aKV.bEZ()) || (c03287_aLb = ((C03230_aKX)object2).cMF.get().strategyInstance) == null) continue;
                if (c03310_aLy.bFz()) {
                    return this.c(c03228_aKV);
                }
                c03228_aKV.a((C03230_aKX)object2);
                c03228_aKV.bEQ();
                if (!this.a(c03228_aKV, c03287_aLb)) continue;
                return c03228_aKV.cMl;
            }
        }
        return this.c(c03228_aKV);
    }

    private boolean a(C03228_aKV c03228_aKV, C03287_aLb c03287_aLb) {
        C03231_aKY c03231_aKY = c03228_aKV.cMl;
        c03231_aKY.reset();
        c03287_aLb.d(c03228_aKV);
        c03228_aKV.cMm = c03287_aLb.isOverlay();
        if (c03231_aKY.bFr() == -1) {
            return false;
        }
        return !c03231_aKY.bFv();
    }

    private C03231_aKY c(C03228_aKV c03228_aKV) {
        C03231_aKY c03231_aKY = c03228_aKV.cMl;
        if (c03231_aKY.bFq()) {
            return c03231_aKY;
        }
        return null;
    }

    public Object[] a(Object object, C03230_aKX c03230_aKX, C03228_aKV c03228_aKV, int n) {
        Pair<Object, C03230_aKX> pair = Pair.of(object, c03230_aKX);
        Object[] objectArray = this.cNm.get(pair);
        if (objectArray == null || n >= objectArray.length) {
            return null;
        }
        if (n == -1) {
            LOGGER.error("ctmIndex is -1 when fetching cache for " + c03228_aKV.toString());
            return null;
        }
        return (Object[])objectArray[n];
    }

    public synchronized void a(Object object, C03230_aKX c03230_aKX, C03228_aKV c03228_aKV, int n, Object[] objectArray) {
        if (n == -1) {
            LOGGER.error("ctmIndex is -1 when updating cache for " + c03228_aKV.toString());
            return;
        }
        Pair<Object, C03230_aKX> pair = Pair.of(object, c03230_aKX);
        Object[] objectArray2 = this.cNm.get(pair);
        if (objectArray2 == null || n >= objectArray2.length) {
            Object[] objectArray3 = objectArray2;
            C03260_aLA c03260_aLA = c03230_aKX.cMF.get();
            int n2 = c03260_aLA == C03260_aLA.CTM_COMPACT ? 47 : (c03260_aLA == C03260_aLA.OVERLAY ? 76 : c03230_aKX.cMG.get().bFb().size());
            objectArray2 = new Object[Math.min(n2, (int)Math.ceil(Math.max(1.0, (double)n) * 1.6))];
            if (objectArray3 != null) {
                System.arraycopy(objectArray3, 0, objectArray2, 0, objectArray3.length);
            }
            this.cNm.put(pair, objectArray2);
        }
        objectArray2[n] = objectArray;
    }

    public void clearCache() {
        this.cNm.clear();
    }

    public void KN() {
        Object object;
        this.cNk.clear();
        this.cNl.clear();
        HashMap<C02474_WK, ArrayList<Object>> hashMap = new HashMap<C02474_WK, ArrayList<Object>>();
        HashMap<String, ArrayList<Object>> hashMap2 = new HashMap<String, ArrayList<Object>>();
        List<C03341_aMc.N04384_a> list = C03341_aMc.a("ctm", true, null);
        String[] stringArray = (String[])list.stream().map(C03341_aMc.N04384_a::toString).toArray(String[]::new);
        Set set = Arrays.stream(C03632_aaS.filterFileNames(stringArray)).collect(Collectors.toSet());
        for (C03341_aMc.N04384_a object2 : list) {
            Object object3;
            if (!set.contains(object2.toString()) || (object3 = C03341_aMc.a(object2, C03230_aKX.class)) == null) continue;
            object = ((C03230_aKX)object3).cMH.get();
            if (object != null) {
                for (C02474_WK c02474_WK : ((C03308_aLw)object).getEntries()) {
                    List<Object> list2 = (List)hashMap.get(c02474_WK);
                    if (list2 == null) {
                        list2 = new ArrayList<Object>();
                        hashMap.put(c02474_WK, (ArrayList<Object>)list2);
                    }
                    list2.add(object3);
                }
                continue;
            }
            List<C03345_aMg> list3 = ((C03230_aKX)object3).cMI.get();
            if (list3 == null) continue;
            for (List<Object> list2 : list3) {
                ArrayList<Object> arrayList = (ArrayList<Object>)hashMap2.get(((C03345_aMg)((Object)list2)).cQk);
                if (arrayList == null) {
                    arrayList = new ArrayList<Object>();
                    hashMap2.put(((C03345_aMg)((Object)list2)).cQk, arrayList);
                }
                arrayList.add(object3);
            }
        }
        Comparator comparator = (c03230_aKX, c03230_aKX2) -> {
            Integer n;
            Integer n2 = c03230_aKX.cLS.get();
            if (n2 == (n = c03230_aKX2.cLS.get())) {
                return c03230_aKX.bGs().getFileName().compareTo(c03230_aKX2.bGs().getFileName());
            }
            return n - n2;
        };
        for (Object object3 : hashMap.keySet()) {
            object = (List)hashMap.get(object3);
            object.sort(comparator);
            this.cNk.put((C02474_WK)object3, object.toArray(new C03230_aKX[0]));
        }
        for (Object object3 : hashMap2.keySet()) {
            object = (List)hashMap2.get(object3);
            object.sort(comparator);
            this.cNl.put((String)object3, object.toArray(new C03230_aKX[0]));
        }
        this.bFw();
        C05125_db.minecraft.q(this::clearCache);
        this.update(C05125_db.getInstance().fK().C("ofConnectedTextures", 3));
    }

    public void bFw() {
        Object object;
        Object object2;
        if (!C03210_aKD.bEz()) {
            return;
        }
        ArrayList<C03230_aKX> arrayList = new ArrayList<C03230_aKX>();
        for (C03230_aKX[] object32 : this.cNk.values()) {
            arrayList.addAll(Arrays.asList(object32));
        }
        for (C03230_aKX[] c03230_aKXArray : this.cNl.values()) {
            arrayList.addAll(Arrays.asList(c03230_aKXArray));
        }
        HashSet hashSet = new HashSet();
        for (C03230_aKX c03230_aKX : arrayList) {
            object2 = c03230_aKX.cMG.get();
            if (object2 == null || (object = ((C03310_aLy)object2).bFb()) == null) continue;
            hashSet.addAll(object);
        }
        Iterator iterator = hashSet.iterator();
        while (iterator.hasNext()) {
            C02474_WK c02474_WK = (C02474_WK)iterator.next();
            C03209_aKC.z(c02474_WK);
        }
        if (C05125_db.jW.isActive()) {
            String string = C03285_aLZ.bGm().cPY.get();
            Iterator iterator2 = hashSet.iterator();
            while (iterator2.hasNext()) {
                object2 = (C02474_WK)iterator2.next();
                object = C05125_db.jd.dY(object2.toString().replace(".png", string + ".png"));
                if (C05125_db.minecraft.UO().o((C02474_WK)object) == null) continue;
                C05125_db.jW.d(object2.getResourceLocation(), object.getResourceLocation());
                C03209_aKC.z((C02474_WK)object);
                LOGGER.info("Registering emissive CTM {}", (Object)object.toString());
            }
        }
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public boolean bEF() {
        return this.cLW;
    }
}


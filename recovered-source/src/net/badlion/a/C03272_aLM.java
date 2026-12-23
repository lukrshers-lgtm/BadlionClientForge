/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.io.File;
import java.io.Serializable;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02517_XA;
import net.badlion.a.C02537_XU;
import net.badlion.a.C02538_XV;
import net.badlion.a.C02540_XX;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02553_Xk;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02602_Yg;
import net.badlion.a.C03263_aLD;
import net.badlion.a.C03264_aLE;
import net.badlion.a.C03270_aLK;
import net.badlion.a.C03273_aLN;
import net.badlion.a.C03274_aLO;
import net.badlion.a.C03341_aMc;
import net.badlion.a.C03345_aMg;
import net.badlion.a.C05125_db;
import net.badlion.a.RenderDirection;
import net.badlion.clientcommon.hooks.C06402_j;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public class C03272_aLM {
    private static final Logger LOGGER = LogManager.getLogger(C03272_aLM.class);
    private C02517_XA cOK;
    private C03270_aLK cOL;
    private volatile boolean active = false;
    private final Map<String, List<C03264_aLE>> cOM = new ConcurrentHashMap<String, List<C03264_aLE>>();
    private C03264_aLE cON;
    private C03264_aLE cOO;
    private C03264_aLE cOP;
    private C03264_aLE cOQ;
    private C03264_aLE cOR;
    private C03264_aLE cOS;
    private C03264_aLE cOT;
    private C03264_aLE cOU;
    private C03264_aLE cOV;
    private C03264_aLE cOW;
    private C03264_aLE cOX;
    private C03264_aLE cOY;
    private C03264_aLE cOZ;
    private C03264_aLE cPa;
    private C03264_aLE cPb;
    private C03264_aLE cPc;
    @Nullable
    private C03274_aLO[] cPd;
    private int cPe = 0;

    public void bFP() {
        this.cOL = C03341_aMc.b("color.properties", C03270_aLK.class);
    }

    public void update(boolean bl) {
        Map<C02538_XV, C06908_U> map;
        Serializable serializable;
        Object object2;
        this.cOK = C05125_db.jd.abU();
        this.hG(C05125_db.getInstance().fK().q("ofCustomColors", true));
        if (bl) {
            this.bFQ();
        }
        for (C02602_Yg c02602_Yg : C02602_Yg.aPS) {
            C05125_db.minecraft.a(c02602_Yg, c02602_Yg.aRd);
        }
        C02538_XV[] c02538_XVArray = C02538_XV.values();
        int n = c02538_XVArray.length;
        for (int i = 0; i < n; ++i) {
            object2 = c02538_XVArray[i];
            C05125_db.minecraft.a((C02538_XV)((Object)object2), null);
        }
        C02538_XV[] c02538_XVArray2 = c02538_XVArray = this.cOL == null || !this.isActive() ? null : this.cOL.cOm.get();
        if (c02538_XVArray != null) {
            for (C02602_Yg c02602_Yg : c02538_XVArray.keySet()) {
                object2 = (C06908_U)c02538_XVArray.get(c02602_Yg);
                serializable = this.e((C06908_U)object2);
                if (serializable == null) continue;
                C05125_db.minecraft.a(c02602_Yg, (Integer)serializable);
            }
        }
        Map<C02538_XV, C06908_U> map2 = map = this.cOL == null || !this.isActive() ? null : this.cOL.cOp.get();
        if (map != null) {
            for (Object object2 : map.keySet()) {
                serializable = map.get(object2);
                int n2 = ((C06908_U)serializable).getRed();
                int n3 = ((C06908_U)serializable).getGreen();
                int n4 = ((C06908_U)serializable).getBlue();
                float[] fArray = new float[]{(float)n2 / 255.0f, (float)n3 / 255.0f, (float)n4 / 255.0f};
                C05125_db.minecraft.a((C02538_XV)((Object)object2), fArray);
            }
        }
    }

    public void hG(boolean bl) {
        this.active = bl;
    }

    private void bFQ() {
        Object object;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        List<Pair<Path, Path>> list = C03341_aMc.mW("colormap");
        this.cON = this.b(list, "redstone", "redstonecolor");
        this.cOO = this.b(list, "pumpkinstem");
        this.cOP = this.b(list, "melonstem");
        this.cOQ = this.b(list, "lavadrop");
        this.cOR = this.b(list, "myceliumparticle", "myceliumparticlecolor");
        this.cOS = this.b(list, "xporb");
        this.cOT = this.b(list, "durability");
        this.cOU = this.b(list, "swampgrass", "swampgrasscolor");
        this.cOV = this.b(list, "swampfoliage", "swampfoliagecolor");
        this.cOW = this.b(list, "pine", "pinecolor");
        this.cOX = this.b(list, "birch", "birchcolor");
        this.cOY = this.b(list, "water", "watercolor");
        this.cOZ = this.b(list, "underwater", "underwatercolor");
        this.cPa = this.b(list, "underlava", "underlavacolor");
        this.cPb = this.b(list, "fog0", "fogcolor0");
        this.cPc = this.b(list, "sky0", "skycolor0");
        this.cOM.clear();
        HashSet<String> hashSet = new HashSet<String>();
        if (this.cOL != null && (object5 = this.cOL.cOA.get()) != null) {
            for (String object6 : object5.keySet()) {
                object4 = (List)object5.get(object6);
                if (object4 == null) continue;
                object3 = object6.replace(".png", ".properties");
                object3 = C03341_aMc.aj("minecraft/optifine/", (String)object3);
                object3 = C03341_aMc.mX((String)object3);
                hashSet.add((String)object3);
                object2 = C03341_aMc.N04384_a.mZ((String)object3);
                object = this.a((C03341_aMc.N04384_a)object2);
                ((C03264_aLE)object).cNW.Y((List<C03345_aMg>)object4);
                this.c((C03264_aLE)object);
            }
        }
        object5 = new HashSet<C03341_aMc.N04384_a>();
        object5.addAll(C03341_aMc.a("colormap/custom", true, null));
        object5.addAll(C03341_aMc.a("colormap/blocks", true, null));
        Iterator<Object> iterator = object5.iterator();
        while (iterator.hasNext()) {
            C03341_aMc.N04384_a n04384_a = (C03341_aMc.N04384_a)iterator.next();
            object4 = C03341_aMc.a(n04384_a, C03264_aLE.class);
            this.c((C03264_aLE)object4);
        }
        for (Pair pair : list) {
            C03341_aMc.N04384_a n04384_a;
            object4 = (Path)pair.getA();
            object3 = (Path)pair.getB();
            if (!object3.toString().endsWith(".png")) continue;
            object2 = object4.toString().replace(File.separator, "/");
            while (((String)object2).endsWith("/")) {
                object2 = ((String)object2).substring(0, ((String)object2).length() - 1);
            }
            if (!((String)object2).endsWith("optifine/colormap/custom") && !((String)object2).endsWith("optifine/colormap/blocks")) continue;
            object = "colormap/" + object4.relativize((Path)object3).toString().toLowerCase(Locale.ROOT).replace(File.separator, "/");
            String string = "~/" + ((String)object).replace(".png", ".properties");
            string = C03341_aMc.aj("minecraft/optifine/", string);
            if (hashSet.contains(string = C03341_aMc.mX(string)) || object5.contains(n04384_a = C03341_aMc.N04384_a.mZ(((String)object).replace(".png", ".properties")))) continue;
            this.c(this.a(n04384_a));
        }
        this.bFR();
    }

    private void bFR() {
        int n;
        Object object;
        Object object2;
        HashMap<Integer, String> hashMap = new HashMap<Integer, String>();
        this.C(hashMap);
        Object[] objectArray = hashMap.keySet().toArray(new Integer[0]);
        if (objectArray.length == 0) {
            this.cPd = null;
            return;
        }
        Arrays.sort(objectArray);
        int n2 = (Integer)objectArray[0];
        int n3 = (Integer)objectArray[objectArray.length - 1];
        int n4 = n3 - n2 + 1;
        C03264_aLE[] c03264_aLEArray = new C03264_aLE[n4];
        for (Object object3 : objectArray) {
            object2 = (String)hashMap.get(object3);
            object = new C03264_aLE();
            ((C03264_aLE)object).bFJ().Y(C05125_db.jd.dY((String)object2));
            ((C03264_aLE)object).bFH();
            n = ((C03264_aLE)object).width();
            if (n < 16) {
                LOGGER.info("Invalid lightmap width {}, path {}", (Object)n, object2);
                continue;
            }
            int n5 = (Integer)object3 - n2;
            c03264_aLEArray[n5] = object;
        }
        Object[] objectArray2 = new C03274_aLO[c03264_aLEArray.length];
        for (int i = 0; i < c03264_aLEArray.length; ++i) {
            Object object3;
            C03264_aLE c03264_aLE = c03264_aLEArray[i];
            if (c03264_aLE == null) continue;
            object3 = c03264_aLE.bFJ().get().ait();
            object2 = new C03264_aLE();
            object = C05125_db.jd.dY(((String)object3).replace(".png", "_rain.png"));
            ((C03264_aLE)object2).bFJ().Y((C02474_WK)object);
            n = C05125_db.minecraft.Va().p((C02474_WK)object) ? 1 : 0;
            if (n != 0) {
                ((C03264_aLE)object2).bFH();
            }
            C03264_aLE c03264_aLE2 = new C03264_aLE();
            C02474_WK c02474_WK = C05125_db.jd.dY(((String)object3).replace(".png", "_thunder.png"));
            c03264_aLE2.bFJ().Y(c02474_WK);
            boolean bl = C05125_db.minecraft.Va().p(c02474_WK);
            if (bl) {
                c03264_aLE2.bFH();
            }
            C03273_aLN c03273_aLN = new C03273_aLN(c03264_aLE);
            C03273_aLN c03273_aLN2 = n != 0 ? new C03273_aLN((C03264_aLE)object2) : null;
            C03273_aLN c03273_aLN3 = bl ? new C03273_aLN(c03264_aLE2) : null;
            objectArray2[i] = new C03274_aLO(c03273_aLN, c03273_aLN2, c03273_aLN3);
        }
        this.cPd = objectArray2;
        this.cPe = n2;
        C06402_j.aoP = true;
        C06402_j.aoQ = false;
    }

    private void C(Map<Integer, String> map) {
        for (Pair<Path, Path> pair : C03341_aMc.mW("lightmap")) {
            String string = pair.getB().toString();
            if (!string.endsWith(".png")) continue;
            String string2 = string.replace(pair.getA().toString() + File.separator + "world", "").replace(".png", "");
            try {
                int n = Integer.parseInt(string2);
                map.put(n, string.replace(File.separator, "/").replace("assets/minecraft/", ""));
            }
            catch (Exception exception) {
                LOGGER.info("Invalid dimension path: {}", (Object)string);
            }
        }
    }

    private C03264_aLE b(List<Pair<Path, Path>> list, String ... stringArray) {
        for (Pair<Path, Path> pair : list) {
            Path path = pair.getA();
            Path path2 = pair.getB();
            if (!path2.toString().endsWith(".png")) continue;
            String string = path.toString().replace(File.separator, "/");
            while (string.endsWith("/")) {
                string = string.substring(0, string.length() - 1);
            }
            if (!string.endsWith("optifine/colormap")) continue;
            String string2 = path.relativize(path2).toString().toLowerCase(Locale.ROOT).replace(File.separator, "/");
            if ((string2 = C03341_aMc.mX(string2)).contains("/")) continue;
            string2 = "colormap/" + string2;
            C03341_aMc.N04384_a n04384_a = C03341_aMc.N04384_a.mZ(string2.replace(".png", ".properties"));
            for (String string3 : stringArray) {
                if (!n04384_a.getFileName().equals(string3)) continue;
                return this.a(n04384_a);
            }
        }
        return null;
    }

    private C03264_aLE a(C03341_aMc.N04384_a n04384_a) {
        C03264_aLE c03264_aLE = new C03264_aLE();
        c03264_aLE.c(n04384_a);
        c03264_aLE.bED();
        c03264_aLE.bFH();
        return c03264_aLE;
    }

    private void c(C03264_aLE c03264_aLE) {
        if (c03264_aLE == null) {
            return;
        }
        for (C03345_aMg c03345_aMg : c03264_aLE.cNW.get()) {
            List<C03264_aLE> list = this.cOM.get(c03345_aMg.cQk);
            if (list == null) {
                list = new CopyOnWriteArrayList<C03264_aLE>();
                this.cOM.put(c03345_aMg.cQk, list);
            }
            if (!list.contains(c03264_aLE)) {
                list.add(c03264_aLE);
            }
            c03264_aLE.bFH();
        }
    }

    public Integer a(C02541_XY c02541_XY, C02554_Xl c02554_Xl, C02553_Xk c02553_Xk) {
        Object object;
        C02540_XX c02540_XX = c02541_XY.alX();
        if (c02540_XX.aaf() && "upper".equals(c02541_XY.getPropertyValue("half"))) {
            c02554_Xl = c02554_Xl.a(RenderDirection.DOWN, 1);
            c02541_XY = c02553_Xk.d(c02554_Xl);
        }
        int n = C05125_db.minecraft.getGameSettings().ahG();
        List<C03264_aLE> list = this.cOM.get(c02540_XX.akZ());
        if (list != null) {
            for (C03264_aLE object22 : list) {
                C06908_U c06908_U;
                if (!object22.k(c02541_XY) || (c06908_U = object22.a(c02553_Xk, c02554_Xl, n)) == null) continue;
                return this.e(c06908_U);
            }
        }
        if (c02540_XX.aks()) {
            return this.a(this.cOY, c02553_Xk, c02554_Xl, n);
        }
        if (c02540_XX.alI()) {
            return this.a(this.cOW, c02553_Xk, c02554_Xl, n);
        }
        if (c02540_XX.alJ()) {
            return this.a(this.cOX, c02553_Xk, c02554_Xl, n);
        }
        if (c02540_XX.alD() && this.cOL != null) {
            object = this.cOL.cOi.get();
            if (object == null) {
                return null;
            }
            return this.e((C06908_U)object);
        }
        object = new C03263_aLD();
        c02553_Xk.a((C03263_aLD)object, c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ());
        if ("swamp".equals(((C03263_aLD)object).cNQ)) {
            if (c02540_XX.alH()) {
                return this.a(this.cOV, c02553_Xk, c02554_Xl, n);
            }
            if (c02540_XX.aln()) {
                return this.a(this.cOU, c02553_Xk, c02554_Xl, n);
            }
            if (c02540_XX.alC()) {
                return this.a(this.cOV, c02553_Xk, c02554_Xl, n);
            }
        }
        if (c02540_XX.alE()) {
            if (this.cON == null) {
                return null;
            }
            Integer n2 = c02541_XY.eS("power");
            if (n2 == null) {
                return null;
            }
            return this.jb(n2);
        }
        if (c02540_XX.alG()) {
            if (this.cOO == null) {
                return null;
            }
            Integer n3 = c02541_XY.eS("age");
            if (n3 == null) {
                return null;
            }
            return this.cOO.iW(n3);
        }
        if (c02540_XX.alF()) {
            if (this.cOP == null) {
                return null;
            }
            Integer n4 = c02541_XY.eS("age");
            if (n4 == null) {
                return null;
            }
            return this.cOP.iW(n4);
        }
        return null;
    }

    private Integer a(C03264_aLE c03264_aLE, C02553_Xk c02553_Xk, C02554_Xl c02554_Xl, int n) {
        if (c03264_aLE == null) {
            return null;
        }
        return this.e(c03264_aLE.a(c02553_Xk, c02554_Xl, n));
    }

    public C06908_U e(C02599_Yd c02599_Yd, C02367_UJ c02367_UJ) {
        if (this.cOZ == null) {
            return null;
        }
        return this.cOZ.a(c02599_Yd.anl(), this.al(c02367_UJ), 3);
    }

    public C06908_U f(C02599_Yd c02599_Yd, C02367_UJ c02367_UJ) {
        if (this.cPa == null) {
            return null;
        }
        return this.cPa.a(c02599_Yd.anl(), this.al(c02367_UJ), 3);
    }

    public Integer ah(float f2, float f3) {
        if (this.cOT == null) {
            return null;
        }
        int n = (int)(f2 / f3 * (float)(this.cOT.size() - 1));
        return this.cOT.iW(n);
    }

    public Integer eh(float f2) {
        if (this.cOS == null) {
            return null;
        }
        return this.cOS.iW((int)(f2 % (float)this.cOS.size()));
    }

    public Integer bFS() {
        return this.cOL == null ? null : this.e(this.cOL.cOd.get());
    }

    public Integer bFT() {
        if (this.cOL == null || this.cOK == null) {
            return null;
        }
        C06908_U c06908_U = this.cOL.cOe.get();
        if (c06908_U == null) {
            return null;
        }
        int n = c06908_U.getRed();
        int n2 = c06908_U.getGreen();
        int n3 = c06908_U.getBlue();
        float f2 = 0.4f + (float)this.cOK.nextInt(1000) / 999.0f * 0.6f;
        n = (int)((float)n * f2);
        n2 = (int)((float)n2 * f2);
        n3 = (int)((float)n3 * f2);
        return n << 16 | n2 << 8 | n3;
    }

    public Integer bFU() {
        if (this.cOR == null) {
            return null;
        }
        return this.cOR.bFG();
    }

    public Integer iX(int n) {
        if (this.cOQ == null) {
            return null;
        }
        return this.cOQ.iW(n);
    }

    public Integer jb(int n) {
        if (this.cON == null) {
            return null;
        }
        return this.cON.iW(n);
    }

    public C06908_U g(C02599_Yd c02599_Yd, C02367_UJ c02367_UJ) {
        if (c02599_Yd.anj() == C02537_XU.NETHER) {
            return this.cOL == null ? null : this.cOL.cOf.get();
        }
        if (c02599_Yd.anj() == C02537_XU.END) {
            return this.cOL == null ? null : this.cOL.cOg.get();
        }
        if (c02599_Yd.anj() == C02537_XU.OVERWORLD && this.cPb != null) {
            return this.cPb.a(c02599_Yd.anl(), this.al(c02367_UJ), 3);
        }
        return null;
    }

    public C06908_U h(C02599_Yd c02599_Yd, C02367_UJ c02367_UJ) {
        if (c02599_Yd.anj() == C02537_XU.END) {
            return this.cOL == null ? null : this.cOL.cOh.get();
        }
        if (c02599_Yd.anj() == C02537_XU.OVERWORLD && this.cPc != null) {
            return this.cPc.a(c02599_Yd.anl(), this.al(c02367_UJ), 3);
        }
        return null;
    }

    private C02554_Xl al(C02367_UJ c02367_UJ) {
        return C05125_db.minecraft.Vs().T((int)c02367_UJ.lO(), (int)c02367_UJ.lP(), (int)c02367_UJ.lQ());
    }

    public Integer mR(String string) {
        if (this.cOL == null) {
            return null;
        }
        if (string == null) {
            string = "water";
        }
        return this.e(this.b(this.cOL.cOj.get(), string));
    }

    public C06908_U N(String string, int n) {
        if (this.cOL == null) {
            return null;
        }
        Map<String, C06908_U> map = (n == 0 ? this.cOL.cOk : this.cOL.cOl).get();
        C06908_U c06908_U = this.b(map, string);
        if (c06908_U == null) {
            c06908_U = this.b(map, "minecraft:" + string);
        }
        return c06908_U;
    }

    public Integer a(C03270_aLK.N04307_c n04307_c, int n) {
        if (this.cOL == null || !this.isActive()) {
            return n;
        }
        C06908_U c06908_U = this.cOL.a(n04307_c);
        if (c06908_U == null) {
            return n;
        }
        return C06910_W.c(c06908_U);
    }

    public C06908_U e(C02538_XV c02538_XV) {
        if (this.cOL == null) {
            return null;
        }
        return this.b(this.cOL.cOn.get(), c02538_XV);
    }

    public C06908_U f(C02538_XV c02538_XV) {
        if (this.cOL == null) {
            return null;
        }
        return this.b(this.cOL.cOo.get(), c02538_XV);
    }

    public float ei(float f2) {
        if (this.cOL == null) {
            return f2;
        }
        Integer n = this.cOL.cOy.get();
        if (n == null) {
            return f2;
        }
        return 628.0f / (float)n.intValue() * f2;
    }

    public Integer bFV() {
        if (this.cOL == null) {
            return null;
        }
        return this.e(this.cOL.cOq.get());
    }

    public Integer bFW() {
        if (this.cOL == null) {
            return null;
        }
        return this.e(this.cOL.cOr.get());
    }

    public Integer bFX() {
        if (this.cOL == null) {
            return null;
        }
        return this.e(this.cOL.cOs.get());
    }

    public void bFY() {
        if (this.cOL == null || !this.isActive()) {
            return;
        }
        this.cOL.bFO();
    }

    private <K, V> V b(Map<K, V> map, K k) {
        if (map == null || k == null) {
            return null;
        }
        return map.get(k);
    }

    public Integer e(C06908_U c06908_U) {
        if (c06908_U == null) {
            return null;
        }
        int n = c06908_U.getRed();
        int n2 = c06908_U.getGreen();
        int n3 = c06908_U.getBlue();
        return n << 16 | n2 << 8 | n3;
    }

    public boolean isActive() {
        return this.active;
    }

    @Nullable
    public C03274_aLO[] bFZ() {
        return this.cPd;
    }

    public int bGa() {
        return this.cPe;
    }
}


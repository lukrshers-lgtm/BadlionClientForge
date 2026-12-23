/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.FileUtils
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.File;
import java.nio.file.FileSystems;
import java.nio.file.StandardWatchEventKinds;
import java.nio.file.WatchEvent;
import java.nio.file.WatchKey;
import java.nio.file.WatchService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01324_Aa;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01427_CX;
import net.badlion.a.C01428_CY;
import net.badlion.a.C01467_DK;
import net.badlion.a.C01483_Da;
import net.badlion.a.C01505_Dw;
import net.badlion.a.C01508_Dz;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01669_HA;
import net.badlion.a.C01670_HB;
import net.badlion.a.C01673_HE;
import net.badlion.a.C01678_HJ;
import net.badlion.a.C01714_Ht;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01874_Ku;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02049_OJ;
import net.badlion.a.C02050_OK;
import net.badlion.a.C02475_WL;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02752_aBW;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06019_uU;
import net.badlion.a.C06020_uV;
import net.badlion.a.C06021_uW;
import net.badlion.a.C06022_uX;
import net.badlion.a.C06024_uZ;
import net.badlion.a.C06052_vA;
import net.badlion.a.C06053_vB;
import net.badlion.a.C06079_vb;
import net.badlion.a.C06080_vc;
import net.badlion.a.C06081_vd;
import net.badlion.a.C06082_ve;
import net.badlion.a.C06083_vf;
import net.badlion.a.C06084_vg;
import net.badlion.a.C06085_vh;
import net.badlion.a.C06086_vi;
import net.badlion.a.C06087_vj;
import net.badlion.a.C06088_vk;
import net.badlion.a.C06089_vl;
import net.badlion.a.C06090_vm;
import net.badlion.a.C06091_vn;
import net.badlion.a.C06092_vo;
import net.badlion.a.C06093_vp;
import net.badlion.a.C06094_vq;
import net.badlion.a.C06096_vs;
import net.badlion.a.C06097_vt;
import net.badlion.a.C06098_vu;
import net.badlion.a.C06099_vv;
import net.badlion.a.C06100_vw;
import net.badlion.a.C06101_vx;
import net.badlion.a.C06102_vy;
import net.badlion.a.C06103_vz;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06018_uT
extends C06223_yM {
    private static final Logger LOGGER = LogManager.getLogger(C06018_uT.class);
    @C02752_aBW
    public static final String PC = C01883_LC.b("Resource Packs", new Object[0]);
    @C02752_aBW
    public static final String PD = C01883_LC.b("Find New Packs", new Object[0]);
    @C02752_aBW
    public static final String PE = C01883_LC.b("Open Pack Folder", new Object[0]);
    protected final C07049_cx<File> PF;
    private final C01467_DK PG;
    private C01428_CY PH;
    private final C01428_CY PI;
    private final C01505_Dw<String> PJ;
    protected File PK;
    protected N07406_a PL;
    private final Map<String, List<String>> PM;
    private WatchService PN;
    private WatchKey PO;
    private long PP;
    private C01678_HJ Dw;
    private final LinkedHashSet<C01673_HE> PQ = new LinkedHashSet();
    private final List<C01483_Da> PR = new ArrayList<C01483_Da>();
    private String PS = "";
    protected boolean PT = false;
    protected boolean PU = false;
    protected boolean PV = false;
    protected boolean PW;
    private List<String> PX;
    private Map<String, C02475_WL> PY = new HashMap<String, C02475_WL>();

    public C06018_uT() {
        this(C05125_db.minecraft.kA() == null ? C06227_yQ.Aj() : C06227_yQ.Am());
    }

    private C06018_uT(Class<? extends C06223_yM> clazz) {
        Object object;
        Object object2;
        List<Object> list;
        Object object3;
        File file;
        if (clazz != null) {
            this.g(clazz);
        }
        this.PL = C05125_db.getInstance().fu().hC();
        this.aM(true);
        this.PK = file = C05125_db.minecraft.Va().acG();
        this.PF = new C06019_uU(this);
        this.PW = !C05125_db.eX();
        this.PM = C05125_db.getInstance().fu().hg();
        this.xi();
        if (this.PM.isEmpty()) {
            object3 = C05125_db.minecraft.Va().acD();
            list = new ArrayList();
            object2 = object3.iterator();
            while (object2.hasNext()) {
                object = (C02475_WL)object2.next();
                list.add(object.aiy());
            }
            this.PM.put(C05125_db.getInstance().fu().hh(), list);
        }
        if ((list = this.PM.get(object3 = C05125_db.getInstance().fu().hh())) == null) {
            list = new ArrayList();
        }
        this.PX = new ArrayList<String>(list);
        try {
            LOGGER.info("Setting up watch service for resource packs");
            this.PN = FileSystems.getDefault().newWatchService();
            this.xk();
        }
        catch (Exception exception) {
            LOGGER.error("Failed setting up watch service for resource packs!");
            LOGGER.catching((Throwable)exception);
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = new C01324_Aa().d(new C06085_vh(this));
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        C06310_zu[] c06310_zuArray3 = new C06310_zu[2];
        c06310_zuArray3[0] = ((C01325_Ab)new C01325_Ab().bT("resource-pack-menu-column-header-container")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Available", new Object[0])).bT("resource-pack-menu-column-header-title"), ((C01523_EN)new C01523_EN().bT("resource-pack-menu-column-header-search")).B(new C06088_vk(this)), this.wS()});
        C06310_zu[] c06310_zuArray4 = new C06310_zu[2];
        this.PG = new C01467_DK(file, this.PK, this.PF);
        c06310_zuArray4[0] = this.PG;
        c06310_zuArray4[1] = this.wW();
        c06310_zuArray3[1] = ((C01325_Ab)new C01325_Ab().bT("resource-pack-menu-column-body-anchor")).d(c06310_zuArray4);
        c06310_zuArray2[0] = ((C01325_Ab)new C01325_Ab().bT("resource-pack-menu-column-container")).d(c06310_zuArray3);
        C06310_zu[] c06310_zuArray5 = new C06310_zu[2];
        C06310_zu[] c06310_zuArray6 = new C06310_zu[3];
        c06310_zuArray6[0] = new C01331_Ah(C01883_LC.b("Active", new Object[0])).bT("resource-pack-menu-column-header-title");
        c06310_zuArray6[1] = this.xm();
        this.PJ = this.xn();
        c06310_zuArray6[2] = this.PJ;
        c06310_zuArray5[0] = ((C01325_Ab)new C01325_Ab().bT("resource-pack-menu-column-header-container")).d(c06310_zuArray6);
        C06310_zu[] c06310_zuArray7 = new C06310_zu[1];
        this.PI = ((C01428_CY)new C01428_CY().bT("resource-pack-menu-column-body-container")).o(this.xb()).D(new C01714_Ht(this, "lite-resource-pack-menu-column-resource-pack-title")).e(new C06091_vn(this)).d(new C06090_vm(this)).c(new C06089_vl(this));
        c06310_zuArray7[0] = this.PI;
        c06310_zuArray5[1] = ((C01325_Ab)new C01325_Ab().bT("resource-pack-menu-column-body-anchor")).d(c06310_zuArray7);
        c06310_zuArray2[1] = ((C01325_Ab)new C01325_Ab().bT("resource-pack-menu-column-container")).d(c06310_zuArray5);
        c06310_zuArray[1] = ((C01325_Ab)new C01325_Ab().bT("resource-pack-menu-main-container")).d(c06310_zuArray2);
        object2 = this.wQ();
        c06310_zuArray[2] = object2;
        object = (C06309_zt)((C06309_zt)new C06309_zt().bT("resource-pack-menu-container")).d(c06310_zuArray);
        if (C05125_db.minecraft.kA() != null) {
            boolean bl = C05125_db.getInstance().fu().hD();
            this.aN(!bl);
            ((C06310_zu)object2).y(this.wR());
        } else {
            this.aN(true);
        }
        for (String string : this.PM.keySet()) {
            this.bv(string);
        }
        this.k((C06310_zu<?>)object);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        this.PH.Bj().Bt();
        this.aL(true);
    }

    private C01428_CY wW() {
        this.PH = ((C01428_CY)new C01428_CY().bT("resource-pack-menu-column-body-container")).o(this.xc()).e((c01483_Da, c01483_Da2, c01428_CY) -> {
            C01670_HB c01670_HB;
            this.wY();
            if (c01483_Da2 != null && c01428_CY.equals(this.PH) && c01483_Da2.BP() instanceof C01673_HE && c01483_Da.BP() instanceof C01670_HB && (c01670_HB = (C01670_HB)c01483_Da.BP()).FT().getResourcePackFile() != null) {
                C01673_HE c01673_HE = (C01673_HE)c01483_Da2.BP();
                c01673_HE.bX(true);
            }
            return true;
        }).d((c01483_Da, c01483_Da2, c01428_CY) -> {
            this.i(c01483_Da, c01483_Da2, c01428_CY);
            this.wY();
            return true;
        }).c((C01483_Da c01483_Da, C01483_Da c01483_Da2, C01428_CY c01428_CY) -> {
            if (this.PI.equals(c01428_CY)) {
                C02475_WL c02475_WL = ((C01670_HB)c01483_Da.BP()).FT();
                if (c01483_Da2 == null) {
                    this.a(c02475_WL, 0);
                } else {
                    C02475_WL c02475_WL2 = ((C01670_HB)c01483_Da2.BP()).FT();
                    this.a(c02475_WL, this.PX.indexOf(c02475_WL2.aiy()) + 1);
                }
            }
            return true;
        });
        return this.PH;
    }

    private void i(C01483_Da c01483_Da, C01483_Da c01483_Da2, C01428_CY c01428_CY) {
        C02475_WL c02475_WL = ((C01670_HB)c01483_Da.BP()).FT();
        if (c01483_Da2 != null && c01428_CY.equals(this.PH) && c01483_Da2.BP() instanceof C01673_HE) {
            if (c02475_WL.getResourcePackFile() != null) {
                File file = new File(((C01673_HE)c01483_Da2.BP()).FX(), c02475_WL.getResourcePackFile().getName());
                try {
                    if (c02475_WL.getResourcePackFile().isDirectory()) {
                        FileUtils.moveDirectory((File)c02475_WL.getResourcePackFile(), (File)file);
                    } else {
                        FileUtils.moveFile((File)c02475_WL.getResourcePackFile(), (File)file);
                    }
                    this.xj();
                }
                catch (Exception exception) {
                    LOGGER.error("An error occurred while attempting to move a resource pack!", (Throwable)exception);
                }
            }
            if (c01483_Da.Ds().equals(this.PI)) {
                this.a(c02475_WL, -1);
            }
        }
    }

    public void a(String string, String string2, boolean bl) {
        if (this.PW) {
            this.PT = true;
            this.PJ.clean();
            for (String string3 : this.PM.keySet()) {
                this.bv(string3);
            }
            this.PJ.Bl();
            if (((String)this.PJ.getSelectedValue()).equals(string)) {
                if (bl) {
                    if (this.PM.size() == 0) {
                        this.wX();
                    }
                    this.PJ.aX(0);
                    this.wZ();
                } else {
                    this.PJ.i(string2);
                }
            }
        } else {
            this.PT = true;
        }
    }

    private void wX() {
        String string = "Default Profile";
        if (this.PW) {
            this.PM.put("Default Profile", new ArrayList());
            this.bv("Default Profile");
            this.PJ.Bl();
        } else {
            this.PM.put("Default Profile", new ArrayList());
        }
    }

    private void wY() {
        for (C01483_Da c01483_Da : this.PH.Df()) {
            if (!(c01483_Da.BP() instanceof C01673_HE)) continue;
            C01673_HE c01673_HE = (C01673_HE)c01483_Da.BP();
            c01673_HE.bX(false);
        }
    }

    private void bu(String string) {
        if (this.PW) {
            this.bv(string);
            this.PJ.i(string);
            this.PJ.Bl();
            this.wZ();
        }
    }

    private void bv(String string) {
        if (this.PW) {
            this.PJ.a(string, C01883_LC.b("Edit", new Object[0]), new C06092_vo(this, string));
        }
    }

    private void wZ() {
        if (this.PW) {
            String string = (String)this.PJ.getSelectedValue();
            this.PX = new ArrayList<String>((Collection)this.PM.get(string));
            this.xe();
            this.xf();
            this.PT = true;
        }
    }

    protected void xa() {
        if (this.PW) {
            if (this.PM.containsKey(this.PJ.getSelectedValue())) {
                this.PM.put((String)this.PJ.getSelectedValue(), this.PX);
            } else {
                this.PM.put("Default Profile", this.PX);
            }
        } else {
            this.PM.put("Default Profile", this.PX);
        }
        this.PT = true;
        ArrayList<C02475_WL> arrayList = new ArrayList<C02475_WL>();
        ArrayList<Object> arrayList2 = new ArrayList<Object>();
        ArrayList<Object> arrayList3 = new ArrayList<Object>();
        for (String object : this.PX) {
            C02475_WL c02475_WL = this.PY.get(object);
            if (c02475_WL == null) continue;
            arrayList.add(c02475_WL);
            arrayList2.add(c02475_WL.aiv());
        }
        for (C02475_WL c02475_WL : C05125_db.minecraft.Va().acD()) {
            arrayList3.add(c02475_WL.aiv());
        }
        Collections.reverse(arrayList);
        Collections.reverse(arrayList2);
        if (arrayList3.equals(arrayList2)) {
            return;
        }
        C05125_db.minecraft.Va().E(arrayList);
        C05125_db.minecraft.getGameSettings().agw().clear();
        C05125_db.minecraft.getGameSettings().agx().clear();
        if (C05125_db.getInstance().fr().ordinal() >= C02749_aBT.v1_14.ordinal()) {
            C05125_db.minecraft.getGameSettings().agw().add("vanilla");
        }
        for (C02475_WL c02475_WL : arrayList) {
            C05125_db.minecraft.getGameSettings().agw().add(c02475_WL.getId());
            if (c02475_WL.aiz() == 1) continue;
            C05125_db.minecraft.getGameSettings().agx().add(c02475_WL.getId());
        }
        C05125_db.getInstance().getWrapper().checkResourcePacks();
        C05125_db.minecraft.getGameSettings().agp();
        try {
            C05125_db.jg.cT();
        }
        catch (Exception exception) {
            LOGGER.catching((Throwable)exception);
        }
    }

    public void l(C06310_zu<?> c06310_zu) {
        ArrayList<C01483_Da> arrayList = new ArrayList<C01483_Da>(this.PH.Df());
        arrayList.addAll(this.PI.Df());
        for (C01483_Da c01483_Da : arrayList) {
            if (c01483_Da.BP().equals(c06310_zu) || !(c01483_Da.BP() instanceof C01669_HA)) continue;
            ((C01669_HA)c01483_Da.BP()).FS();
        }
    }

    private List<C01483_Da> xb() {
        ArrayList<C01483_Da> arrayList = new ArrayList<C01483_Da>();
        ArrayList<String> arrayList2 = new ArrayList<String>();
        MutableInt mutableInt = new MutableInt(this.PX.size());
        for (int i = 0; i < this.PX.size(); ++i) {
            String string = this.PX.get(i);
            C02475_WL c02475_WL = this.PY.get(string);
            if (c02475_WL != null) {
                arrayList.add(new C01483_Da(this.a(c02475_WL, i, mutableInt)));
                continue;
            }
            arrayList2.add(string);
        }
        this.PX.removeAll(arrayList2);
        mutableInt.setValue(this.PX.size());
        return arrayList;
    }

    private List<C01483_Da> xc() {
        Object object;
        String string = this.PS.toLowerCase(Locale.ROOT);
        HashSet<String> hashSet = new HashSet<String>(this.PX);
        ArrayList<C01483_Da> arrayList = new ArrayList<C01483_Da>();
        if (this.PK == null) {
            return arrayList;
        }
        C02049_OJ c02049_OJ = C02050_OK.j(this.PK);
        if (c02049_OJ == null) {
            return arrayList;
        }
        File file = C05125_db.minecraft.Va().acG();
        if (!this.PK.equals(file)) {
            Iterator<Object> iterator = this.PK.getParentFile();
            arrayList.add(new C01483_Da(this.a((File)((Object)iterator), C01883_LC.b("Up ({0})", ((File)((Object)iterator)).getName())).cw(false)).bV(true).bT(false).bU(false));
        }
        Collections.sort(c02049_OJ.FP(), this.PL.getFolderComparator());
        for (C02049_OJ object2 : c02049_OJ.FP()) {
            object = object2.getFile();
            this.PQ.add(this.a((File)object, ((File)object).getName()));
        }
        for (C01673_HE c01673_HE : this.PQ) {
            arrayList.add(new C01483_Da(c01673_HE).bT(false).bU(false));
            if (!c01673_HE.FY() && string.isEmpty() || (object = C02050_OK.j(c01673_HE.FX())) == null) continue;
            List<C02475_WL> list = ((C02049_OJ)object).RB();
            Collections.sort(list, this.PL.getItemComparator());
            for (C02475_WL c02475_WL : list) {
                if (hashSet.contains(c02475_WL.aiy()) || !c02475_WL.aiy().toLowerCase(Locale.ROOT).contains(string)) continue;
                arrayList.add(new C01483_Da(this.a(c02475_WL)).bU(false));
            }
        }
        if (arrayList.size() > 0) {
            arrayList.add(new C01483_Da((C06310_zu<?>)new C01427_CX().bT("resource-pack-menu-column-resource-folder-packs-divider")).bT(false).bU(false));
        }
        Collections.sort(c02049_OJ.RB(), this.PL.getItemComparator());
        for (C02475_WL c02475_WL : c02049_OJ.RB()) {
            if (c02475_WL.aiB() || hashSet.contains(c02475_WL.aiy()) || !c02475_WL.aiy().toLowerCase(Locale.ROOT).contains(string) || ((object = c02475_WL.getResourcePackFile()) != null || !this.PK.equals(file)) && (object == null || !((File)object).getParentFile().equals(this.PK))) continue;
            arrayList.add(new C01483_Da(this.a(c02475_WL)));
        }
        return arrayList;
    }

    public Map<String, List<String>> xd() {
        return this.PM;
    }

    private void xe() {
        for (C06310_zu<?> c06310_zu : this.PI.getChildren()) {
            c06310_zu.rE();
        }
        this.PI.Df().clear();
        this.PI.getChildren().clear();
        this.PI.o(this.xb());
        this.PI.D(new C01714_Ht(this, "lite-resource-pack-menu-column-resource-pack-title"));
        for (C06310_zu<?> c06310_zu : this.PI.getChildren()) {
            c06310_zu.k(this);
        }
        this.PI.Bl();
        this.PI.Bj().Bt();
    }

    public void xf() {
        C06310_zu<C01428_CY> c06310_zu = this.PH.Bd();
        c06310_zu.x(this.PH);
        this.PH.getChildren().forEach(C06310_zu::rE);
        this.PH.Bi();
        this.PH.rE();
        c06310_zu.y(this.wW());
        c06310_zu.Bl();
    }

    private void xg() {
        for (C01483_Da c01483_Da : this.PR) {
            c01483_Da.BP().rE();
            c01483_Da.Ds().Df().remove(c01483_Da);
            c01483_Da.Ds().x(c01483_Da.BP());
            this.PH.Bl();
        }
        this.PR.clear();
    }

    private void f(File file) {
        this.PK = file;
        this.PG.setFile(file);
        this.xk();
        this.xf();
    }

    public void a(C02475_WL c02475_WL, int n) {
        if (n >= 0) {
            this.PX.add(n, c02475_WL.aiy());
        } else {
            this.PX.remove(c02475_WL.aiy());
        }
        this.PV = true;
    }

    public void b(C02475_WL c02475_WL, int n) {
        boolean bl = this.PX.remove(c02475_WL.aiy());
        if (n >= 0 && n <= this.PX.size()) {
            this.PX.add(n, c02475_WL.aiy());
        } else {
            LOGGER.info("Attempted to move pack to {} when active pack size is {}, pack was removed: {}", (Object)n, (Object)this.PX.size(), (Object)bl);
            this.PX.add(c02475_WL.aiy());
        }
        this.xe();
    }

    private void xh() {
        List<WatchEvent<?>> list;
        if (this.PO != null && (list = this.PO.pollEvents()).size() > 0) {
            this.xj();
        }
    }

    private void xi() {
        for (C02475_WL object2 : this.PY.values()) {
            C07072_x.M(object2);
        }
        C05125_db.minecraft.Va().acI();
        List<C02475_WL> list = C05125_db.minecraft.Va().acF();
        HashMap<String, C02475_WL> hashMap = new HashMap<String, C02475_WL>();
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            C02475_WL c02475_WL = (C02475_WL)iterator.next();
            hashMap.put(c02475_WL.aiy(), c02475_WL);
        }
        this.PY = hashMap;
    }

    private void xj() {
        C02050_OK.p(new C06093_vp(this));
    }

    public void xk() {
        try {
            LOGGER.info("Setting up watch key for path " + this.PK.getPath());
            if (this.PO != null) {
                this.PO.cancel();
            }
            this.PO = this.PK.toPath().register(this.PN, StandardWatchEventKinds.ENTRY_CREATE, StandardWatchEventKinds.ENTRY_DELETE, StandardWatchEventKinds.ENTRY_MODIFY, StandardWatchEventKinds.OVERFLOW);
        }
        catch (Exception exception) {
            LOGGER.error("Failed setting up watch key for resource packs!");
            LOGGER.catching((Throwable)exception);
        }
    }

    public void xl() {
        try {
            LOGGER.error("Closing watch service for resource packs!");
            if (this.PN != null) {
                this.PN.close();
                this.PN = null;
            }
        }
        catch (Exception exception) {
            LOGGER.error("Failed to close watch service for resource packs!");
            LOGGER.catching((Throwable)exception);
        }
    }

    @Override
    public void close(boolean bl) {
        String string = "Default Profile";
        if (this.PW && this.PT) {
            C05125_db.getInstance().fu().N((String)this.PJ.getSelectedValue());
        } else {
            C05125_db.getInstance().fu().N("Default Profile");
        }
        C05125_db.getInstance().fB();
        this.PQ.clear();
        this.xl();
        for (C02475_WL c02475_WL : this.PY.values()) {
            C07072_x.M(c02475_WL);
        }
        super.close(bl);
    }

    @Override
    public void render() {
        this.xh();
        this.xg();
        super.render();
    }

    @Override
    public void tick() {
        super.tick();
        if (this.PV) {
            this.xf();
            this.xe();
            this.e(C06227_yQ.aD(C05125_db.minecraft.kY()), C06227_yQ.aE(C05125_db.minecraft.UH() - C05125_db.minecraft.kZ()), false);
            this.PV = false;
        }
    }

    private C06310_zu<?> xm() {
        if (!C05125_db.eX()) {
            return ((C01300_AC)new C01300_AC("resource-pack-menu-column-header-add-profile", C05272_gP.vt).f(new C06094_vq(this))).d(new C06310_zu[]{new C01730_II(C01883_LC.b("Add Profile", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.UP)});
        }
        return null;
    }

    private C01505_Dw<String> xn() {
        if (!C05125_db.eX()) {
            return (C01505_Dw)new C01505_Dw<String>(C05125_db.getInstance().fu().hh(), new C06020_uV(this)).bT("resource-pack-menu-column-header-profiles-dropdown");
        }
        return null;
    }

    private void a(int n, int n2, C01673_HE c01673_HE) {
        if (this.PP + 100L > System.currentTimeMillis()) {
            return;
        }
        this.PP = System.currentTimeMillis();
        if (this.Dw != null) {
            this.Dw.rE();
            this.getElements().remove(this.Dw);
            this.Dw = null;
        } else {
            this.Dw = (C01678_HJ)((C01678_HJ)new C01678_HJ(1000, 1000, new C06021_uW(this, c01673_HE)).a(new C01874_Ku(n), new C01874_Ku(n2))).bT("right-click-right-margin");
            this.Dw.a(new C06022_uX(this), new C06310_zu[]{new C01331_Ah(C01883_LC.b("Create Folder", new Object[0])).bT("right-click-option-text")});
            if (c01673_HE != null && c01673_HE.isEditable()) {
                this.Dw.FZ();
                this.Dw.a(new C06024_uZ(this, c01673_HE), new C06310_zu[]{new C01331_Ah(C01883_LC.b("Delete Folder", new Object[0])).bT("right-click-option-text")});
                this.Dw.FZ();
                this.Dw.a(new C06079_vb(this, c01673_HE), new C06310_zu[]{new C01331_Ah(C01883_LC.b("Rename Folder", new Object[0])).bT("right-click-option-text")});
            }
            this.p(this.Dw);
            this.Dw.k(this);
            this.Dw.Bl();
        }
    }

    @Override
    public boolean p(int n, int n2, int n3) {
        if (n3 == 1 && this.PH.H(n, n2)) {
            C01669_HA c01669_HA = null;
            for (C06310_zu<?> c06310_zu : this.PH.getChildren()) {
                if (!(c06310_zu instanceof C01673_HE) || !c06310_zu.H(n, n2)) continue;
                c01669_HA = (C01673_HE)c06310_zu;
            }
            this.a(n, n2, (C01673_HE)c01669_HA);
            if (c01669_HA != null) {
                c01669_HA.focus();
                this.l(c01669_HA);
            }
            return true;
        }
        return super.p(n, n2, n3);
    }

    protected void k(C06310_zu<?> c06310_zu) {
        this.p(c06310_zu);
    }

    protected C06310_zu<?> wQ() {
        return ((C01325_Ab)new C01325_Ab().bT("resource-pack-menu-footer-container")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(PD).bT("resource-pack-menu-footer-button")).f(new C06080_vc(this)), ((C01312_AO)new C01312_AO(PE).bT("resource-pack-menu-footer-button")).f(new C06081_vd(this)), ((C01312_AO)new C01312_AO(C01883_LC.b("Apply", new Object[0])).bT("resource-pack-menu-footer-button")).f(new C06082_ve(this)), ((C01312_AO)new C01312_AO(C01883_LC.b("Done", new Object[0])).bT("resource-pack-menu-footer-button")).f(new C06083_vf(this))});
    }

    protected C06310_zu<?> wS() {
        return new C01508_Dz<N07406_a>(this.PL, N07406_a.values(), new C06084_vg(this), new C06086_vi(this)).bT("resource-pack-menu-column-header-sort-dropdown");
    }

    protected C01673_HE a(File file, String string) {
        return new C01673_HE(this, file, this.PF, string);
    }

    protected C06310_zu<?> wR() {
        return ((C01300_AC)((C01300_AC)new C01300_AC("resource-pack-menu-background-toggle", C05272_gP.vS).bT("resource-pack-menu-background-toggle-btn")).f(new C06087_vj(this))).d(new C06310_zu[]{new C01730_II(C01883_LC.b("Toggle Panorama Background", new Object[0]), new String[0])});
    }

    protected C01670_HB a(C02475_WL c02475_WL) {
        return this.a(c02475_WL, -1, new MutableInt(-1));
    }

    protected C01670_HB a(C02475_WL c02475_WL, int n, MutableInt mutableInt) {
        return new C01670_HB(this, c02475_WL, n, mutableInt);
    }

    public LinkedHashSet<C01673_HE> xo() {
        return this.PQ;
    }

    static /* synthetic */ LinkedHashSet a(C06018_uT c06018_uT) {
        return c06018_uT.PQ;
    }

    static /* synthetic */ void a(C06018_uT c06018_uT, File file) {
        c06018_uT.f(file);
    }

    static /* synthetic */ String a(C06018_uT c06018_uT, String string) {
        c06018_uT.PS = string;
        return c06018_uT.PS;
    }

    static /* synthetic */ C01428_CY b(C06018_uT c06018_uT) {
        return c06018_uT.PH;
    }

    static /* synthetic */ void c(C06018_uT c06018_uT) {
        c06018_uT.xj();
    }

    static /* synthetic */ Logger access$500() {
        return LOGGER;
    }

    static /* synthetic */ List d(C06018_uT c06018_uT) {
        return c06018_uT.PX;
    }

    static /* synthetic */ void a(C06018_uT c06018_uT, C01483_Da c01483_Da, C01483_Da c01483_Da2, C01428_CY c01428_CY) {
        c06018_uT.i(c01483_Da, c01483_Da2, c01428_CY);
    }

    static /* synthetic */ void e(C06018_uT c06018_uT) {
        c06018_uT.wY();
    }

    static /* synthetic */ C01505_Dw f(C06018_uT c06018_uT) {
        return c06018_uT.PJ;
    }

    static /* synthetic */ void g(C06018_uT c06018_uT) {
        c06018_uT.xi();
    }

    static /* synthetic */ void h(C06018_uT c06018_uT) {
        c06018_uT.xe();
    }

    static /* synthetic */ Map i(C06018_uT c06018_uT) {
        return c06018_uT.PM;
    }

    static /* synthetic */ void b(C06018_uT c06018_uT, String string) {
        c06018_uT.bu(string);
    }

    static /* synthetic */ void j(C06018_uT c06018_uT) {
        c06018_uT.wZ();
    }

    static /* synthetic */ void a(C06018_uT c06018_uT, int n, int n2, C01673_HE c01673_HE) {
        c06018_uT.a(n, n2, c01673_HE);
    }

    public static enum N07406_a {
        NAME_ASC(C01883_LC.cW("A-Z"), new C06096_vs(), new C06098_vu()),
        NAME_DESC(C01883_LC.cW("Z-A"), new C06099_vv(), new C06100_vw()),
        FAVORITES(C01883_LC.cW("Favorites"), new C06101_vx(), new C06102_vy()),
        LAST_USED_DESC(C01883_LC.cW("Newest"), new C06103_vz(), new C06052_vA()),
        LAST_USED_ASC(C01883_LC.cW("Oldest"), new C06053_vB(), new C06097_vt());

        private final String niceName;
        private final Comparator<C02049_OJ> folderComparator;
        private final Comparator<C02475_WL> itemComparator;

        private N07406_a(String string2, Comparator<C02049_OJ> comparator, Comparator<C02475_WL> comparator2) {
            this.niceName = string2;
            this.folderComparator = comparator;
            this.itemComparator = comparator2;
        }

        public String getNiceName() {
            return C01883_LC.translate(this.niceName, new Object[0]);
        }

        public Comparator<C02049_OJ> getFolderComparator() {
            return this.folderComparator;
        }

        public Comparator<C02475_WL> getItemComparator() {
            return this.itemComparator;
        }
    }
}


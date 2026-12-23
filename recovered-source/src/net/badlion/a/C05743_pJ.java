/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01428_CY;
import net.badlion.a.C01483_Da;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01650_Gi;
import net.badlion.a.C01651_Gj;
import net.badlion.a.C01656_Go;
import net.badlion.a.C01678_HJ;
import net.badlion.a.C01729_IH;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01874_Ku;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01940_MG;
import net.badlion.a.C02027_No;
import net.badlion.a.C02421_VK;
import net.badlion.a.C02422_VL;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02741_aBL;
import net.badlion.a.C02753_aBX;
import net.badlion.a.C04908_ayW;
import net.badlion.a.C05102_dE;
import net.badlion.a.C05125_db;
import net.badlion.a.C05740_pG;
import net.badlion.a.C05742_pI;
import net.badlion.a.C05744_pK;
import net.badlion.a.C05777_pr;
import net.badlion.a.C05784_py;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.cef.C06337_b;
import net.badlion.clientcommon.util.C07049_cx;

public class C05743_pJ
extends C06223_yM
implements C05740_pG {
    private static final C05742_pI Ky = new C05742_pI();
    private final Map<String, List<C01656_Go<?>>> Kz = new HashMap();
    private final Map<C02421_VK, C01651_Gj> KA = new LinkedHashMap<C02421_VK, C01651_Gj>();
    private final C05102_dE badlionSettings;
    private final C06309_zt KB;
    private final C01428_CY KC;
    private final C01325_Ab<?> KD;
    private final C06285_zV KE;
    private final C01325_Ab<?> KF;
    private boolean KG = true;
    private C02422_VL jf = C05125_db.jf;
    private String KH = "";
    private C01678_HJ Ko;

    public C05743_pJ() {
        this(C05125_db.minecraft.kA() == null ? C06227_yQ.Aj() : C06227_yQ.Am());
    }

    public C05743_pJ(Class<? extends C06223_yM> clazz) {
        this.jf.init();
        this.badlionSettings = C05125_db.getInstance().fu();
        this.g(clazz);
        this.aN(true);
        this.aM(true);
        String string = "";
        if (C05125_db.eX()) {
            string = "lite-";
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        this.KD = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("multiplayer-menu-server-listing-container")).y((C06310_zu<?>)((C01325_Ab)new C01325_Ab().bT("multiplayer-menu-server-listing-title-container")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Play Multiplayer", new Object[0])).bT("multiplayer-menu-server-listing-title")}));
        c06310_zuArray[0] = this.KD;
        Object t = ((C01325_Ab)new C01325_Ab().bT("multiplayer-menu-server-wrapper")).d(c06310_zuArray);
        if (C01940_MG.dh("pockethost_servers")) {
            this.KD.y((C06310_zu<?>)((C01325_Ab)new C01325_Ab().bT("multiplayer-menu-server-listing-header-buttons-container")).d(((C01729_IH)new C01729_IH(string + "multiplayer-menu-server-listing-header", (String)null, C01883_LC.b("My Servers", new Object[0])).f(() -> this.b(C02753_aBX.OWN))).s(() -> this.badlionSettings.hx() == C02753_aBX.OWN), ((C01729_IH)new C01729_IH(string + "multiplayer-menu-server-listing-header", (String)null, C01883_LC.b("Pockethost", new Object[0])).f(() -> this.b(C02753_aBX.POCKETHOST))).s(() -> this.badlionSettings.hx() == C02753_aBX.POCKETHOST)));
        }
        C06310_zu[] c06310_zuArray2 = new C06310_zu[3];
        c06310_zuArray2[0] = ((C01325_Ab)new C01325_Ab().bT("multiplayer-menu-server-listing-search-container")).d(new C06310_zu[]{new C01523_EN(C01883_LC.b("Search servers...", new Object[0]), (C07049_cx<String>)new C05744_pK(this)).bT("multiplayer-menu-server-listing-search")});
        this.KB = (C06309_zt)new C06309_zt().bT("multiplayer-menu-server-listing-servers-container");
        c06310_zuArray2[1] = this.KB;
        this.KF = (C01325_Ab)new C01325_Ab().bT("multiplayer-menu-server-listing-buttons-container" + (this.KG ? "-extra" : ""));
        c06310_zuArray2[2] = this.KF;
        this.KD.d(c06310_zuArray2);
        this.KC = (C01428_CY)new C01428_CY().bT("multiplayer-menu-server-listing-servers-container-sub");
        this.KE = (C06285_zV)new C06285_zV().bT("multiplayer-menu-server-listing-servers-container-sub");
        if (this.badlionSettings.hx() == C02753_aBX.OWN || this.badlionSettings.hx() == C02753_aBX.ALL) {
            this.KB.y(this.KC);
        } else {
            this.KB.y(this.KE);
        }
        this.p((C06310_zu<?>)t);
        this.a(this.jf);
        if (!C01940_MG.dh("pockethost_servers")) {
            if (this.badlionSettings.hx() != C02753_aBX.OWN) {
                this.b(C02753_aBX.OWN);
            }
        } else {
            this.vl();
        }
        this.vj();
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        this.aL(true);
    }

    @Override
    public void close(boolean bl) {
        this.jf.cleanUp();
        super.close(bl);
    }

    @Override
    public void tick() {
        HashSet<String> hashSet = new HashSet<String>();
        for (C02421_VK object : this.jf.adr()) {
            if (!hashSet.add(object.Vz())) continue;
            if (!this.Kz.containsKey(object.Vz())) {
                this.a(object);
                this.vo();
                break;
            }
            for (C01656_Go<?> c01656_Go : this.Kz.get(object.Vz())) {
                if (c01656_Go == null) continue;
                BufferedImage bufferedImage = object.adg();
                if (bufferedImage != null) {
                    c01656_Go.e(bufferedImage);
                    c01656_Go.co(true);
                }
                c01656_Go.ct(object.getServerName());
                c01656_Go.cu(object.getVersion() == C05125_db.minecraft.getProtocolVersion() ? object.adh() : "\u00a74" + object.adf());
                c01656_Go.cv(object.adi());
                c01656_Go.b(object.adj() ? -2L : object.adk(), object.getVersion());
                c01656_Go.a(object.add(), object.ade());
                c01656_Go.d(object.adl(), object.adm());
            }
        }
        if (!this.isClosed()) {
            this.jf.update();
        }
        boolean bl = false;
        for (Map.Entry<C02421_VK, C01651_Gj> entry : this.KA.entrySet()) {
            if (entry.getKey().adk() == -3L || entry.getKey().adj()) {
                C05125_db.jf.c(entry.getKey());
                break;
            }
            if (!entry.getValue().EV()) continue;
            bl = true;
            entry.getValue().cm(false);
        }
        if (bl && this.KE.isRegistered()) {
            this.KE.Bl();
        }
        super.tick();
    }

    @Override
    public void a(C01656_Go<?> c01656_Go, boolean bl, int n, int n2) {
        if (this.Ko != null) {
            this.Ko.rE();
            this.getElements().remove(this.Ko);
            this.Ko = null;
        }
        if (c01656_Go != null) {
            this.Ko = (C01678_HJ)((C01678_HJ)new C01678_HJ(250, 400, () -> this.a(null, false, 0, 0)).a(new C01874_Ku(n), new C01874_Ku(n2 + 10))).bT("right-click-right-margin");
            this.Ko.a(() -> {
                if (!C05125_db.minecraft.VD()) {
                    this.close();
                    c01656_Go.EX().connect();
                }
            }, new C06310_zu[]{new C01331_Ah(C01883_LC.b("Connect", new Object[0])).bT("right-click-option-text")});
            if (bl) {
                boolean bl2 = C05125_db.getInstance().fu().K(c01656_Go.EX().getServerName());
                this.Ko.a(() -> {
                    C05125_db.getInstance().fu().L(c01656_Go.EX().getServerName());
                    this.vs();
                }, new C06310_zu[]{new C01331_Ah(bl2 ? C01883_LC.b("Unfavorite", new Object[0]) : C01883_LC.b("Favorite", new Object[0])).bT("right-click-option-text")});
            } else {
                this.Ko.a(() -> {
                    this.close();
                    C06223_yM c06223_yM = C05125_db.getInstance().fI().d(new C05777_pr(c01656_Go.EX(), true));
                    c06223_yM.g(C05743_pJ.class);
                }, new C06310_zu[]{new C01331_Ah(C01883_LC.b("Edit", new Object[0])).bT("right-click-option-text")});
                this.Ko.a(() -> {
                    int n = this.b(c01656_Go);
                    if (n != -1) {
                        this.jf.cX(n);
                        this.vo();
                    }
                }, new C06310_zu[]{new C01331_Ah(C01883_LC.b("Delete", new Object[0])).bT("right-click-option-text")});
            }
            this.p(this.Ko);
            this.Ko.k(this);
            this.Ko.Bl();
        }
    }

    private void vj() {
        String string = "";
        if (C05125_db.eX()) {
            string = "lite-";
        }
        if (this.KG) {
            this.KF.y((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("multiplayer-menu-server-listing-buttons-row-container")).y((C06310_zu<?>)((C01312_AO)new C01312_AO(string + "multiplayer-menu-server-listing-manage-button-extra", C01883_LC.b("+ Create Badlion Server", new Object[0])).f(() -> {
                if (C01940_MG.dh("ShowPixelhostButton") || !C06337_b.gE()) {
                    C05125_db.getInstance().fn().a(C02027_No.POCKETHOST_BROWSER, new JsonObject());
                    C05125_db.minecraft.dI("https://badlion.pockethost.app/");
                } else {
                    C05125_db.getInstance().fn().a(C02027_No.POCKETHOST_SERVERMOD, new JsonObject());
                    C05125_db.getInstance().fI().c(new C04908_ayW(null, "https://badlion.pockethost.app/"), true);
                }
            })).y((C06310_zu<?>)new C01730_II(C01883_LC.b("{0}PLAY WITH YOUR FRIENDS{1}Create your own Badlion Minecraft-Server.{2}Starting at $6,99 per Month", new Object[]{C02489_WZ.BOLD, "\n", "\n\n"}), new String[0]).a(C01731_IJ.N02504_a.MOUSE_TOP))));
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        C06309_zt c06309_zt = (C06309_zt)((C06309_zt)new C06309_zt().bT("multiplayer-menu-server-listing-buttons-row-container")).d(new C06310_zu[]{new C01312_AO(string + "multiplayer-menu-server-listing-manage-button", C01883_LC.b("Join Server", new Object[0])).f(() -> {
            C01656_Go<?> c01656_Go = this.vk();
            if (c01656_Go != null) {
                this.close();
                c01656_Go.EX().connect();
            }
        }), new C01312_AO(string + "multiplayer-menu-server-listing-manage-button", C01883_LC.b("Direct Connect", new Object[0])).f(() -> {
            this.close();
            C06223_yM c06223_yM = C05125_db.getInstance().fI().k(C05784_py.class);
            c06223_yM.g(C05743_pJ.class);
        })});
        c06310_zuArray[0] = c06309_zt;
        C06309_zt c06309_zt2 = (C06309_zt)new C06309_zt().bT("multiplayer-menu-server-listing-buttons-row-container");
        c06310_zuArray[1] = c06309_zt2;
        this.KF.d(c06310_zuArray);
        if (this.badlionSettings.hx() != C02753_aBX.POCKETHOST) {
            c06309_zt.y((C06310_zu<?>)new C01312_AO(string + "multiplayer-menu-server-listing-manage-button", C01883_LC.b("Add Server", new Object[0])).f(() -> {
                this.close();
                C06223_yM c06223_yM = C05125_db.getInstance().fI().k(C05777_pr.class);
                c06223_yM.g(C05743_pJ.class);
            }));
            c06309_zt2.d(new C06310_zu[]{new C01312_AO(string + "multiplayer-menu-server-listing-manage-button", C01883_LC.b("Edit", new Object[0])).f(() -> {
                C01656_Go<?> c01656_Go = this.vk();
                if (c01656_Go != null) {
                    this.close();
                    C06223_yM c06223_yM = C05125_db.getInstance().fI().d(new C05777_pr(c01656_Go.EX(), true));
                    c06223_yM.g(C05743_pJ.class);
                }
            }), new C01312_AO(string + "multiplayer-menu-server-listing-manage-button", C01883_LC.b("Delete", new Object[0])).f(() -> {
                int n;
                C01656_Go<?> c01656_Go = this.vk();
                if (c01656_Go != null && (n = this.b(this.vk())) != -1) {
                    this.jf.cX(n);
                    this.vo();
                }
            })});
        }
        c06309_zt2.d(new C06310_zu[]{new C01312_AO(string + "multiplayer-menu-server-listing-manage-button", C01883_LC.b("Refresh", new Object[0])).f(() -> {
            if (this.badlionSettings.hx() != C02753_aBX.POCKETHOST) {
                this.vn();
            } else {
                this.vs();
            }
        }), new C01312_AO(string + "multiplayer-menu-server-listing-manage-button", C06227_yQ.Aj().equals(this.zI()) ? C01883_LC.b("Cancel", new Object[0]) : C01883_LC.b("Back to Game", new Object[0])).f(() -> {
            this.close();
            C05125_db.getInstance().fI().k(this.zI());
        })});
    }

    public void b(C02753_aBX c02753_aBX) {
        this.badlionSettings.a(c02753_aBX);
        C05125_db.getInstance().fB();
        this.KB.getChildren().clear();
        if (c02753_aBX != C02753_aBX.POCKETHOST) {
            this.KE.rE();
            this.KB.d(this.KC);
            this.KC.k(this);
        } else {
            this.KC.rE();
            this.KB.d(this.KE);
            this.KE.k(this);
        }
        for (C06310_zu<?> c06310_zu : this.KF.getChildren()) {
            c06310_zu.rE();
        }
        this.KF.getChildren().clear();
        this.vj();
        for (C06310_zu<?> c06310_zu : this.KF.getChildren()) {
            c06310_zu.k(this);
        }
        this.KB.Bl();
        this.KF.Bl();
    }

    private C01656_Go<?> vk() {
        for (Map.Entry<String, List<C01656_Go<?>>> entry : this.Kz.entrySet()) {
            for (C01656_Go<?> c01656_Go : entry.getValue()) {
                if (!c01656_Go.isSelected()) continue;
                return c01656_Go;
            }
        }
        return null;
    }

    private void a(C02422_VL c02422_VL) {
        this.KC.c((C01483_Da c01483_Da, C01483_Da c01483_Da2, C01428_CY c01428_CY) -> {
            if (c01483_Da.Ds() == c01428_CY && c01483_Da.BP() instanceof C01656_Go && (c01483_Da2 == null || c01483_Da2.BP() instanceof C01656_Go)) {
                Collection<C02421_VK> collection = this.jf.adr();
                C02421_VK c02421_VK = ((C01656_Go)c01483_Da.BP()).EX();
                C02421_VK c02421_VK2 = null;
                if (c01483_Da2 != null) {
                    c02421_VK2 = ((C01656_Go)c01483_Da2.BP()).EX();
                }
                int n = -1;
                int n2 = -1;
                int n3 = -1;
                for (C02421_VK c02421_VK3 : collection) {
                    ++n3;
                    if (c02421_VK.Vz().equals(c02421_VK3.Vz()) && c02421_VK.getServerName().equals(c02421_VK3.getServerName())) {
                        n = n3;
                        continue;
                    }
                    if (c02421_VK2 == null || !c02421_VK2.Vz().equals(c02421_VK3.Vz()) || !c02421_VK2.getServerName().equals(c02421_VK3.getServerName())) continue;
                    n2 = n3;
                }
                if (n > n2) {
                    ++n2;
                    for (int i = n; i > n2; --i) {
                        this.jf.aT(i, i - 1);
                    }
                } else if (n < n2) {
                    for (int i = n; i < n2; ++i) {
                        this.jf.aT(i, i + 1);
                    }
                }
                this.jf.update();
                return true;
            }
            return false;
        });
        this.KC.o(this.b(c02422_VL));
    }

    private Collection<C01483_Da> b(C02422_VL c02422_VL) {
        ArrayList<C01483_Da> arrayList = new ArrayList<C01483_Da>();
        for (C02421_VK c02421_VK : c02422_VL.adr()) {
            String string = c02421_VK.getServerName() + C06285_zV.Xn + c02421_VK.Vz();
            if (!string.toLowerCase(Locale.ROOT).contains(this.KH.toLowerCase(Locale.ROOT))) continue;
            C01656_Go<?> c01656_Go = this.a(c02421_VK);
            this.KC.d(new C01483_Da(c01656_Go));
        }
        return arrayList;
    }

    private C01656_Go<?> a(C02421_VK c02421_VK) {
        C01656_Go c01656_Go = new C01656_Go(c02421_VK);
        c01656_Go.j(() -> c01656_Go.isSelected());
        c01656_Go.b(this);
        List<C01656_Go<?>> list = this.Kz.get(c02421_VK.Vz());
        if (list == null) {
            list = new ArrayList();
            this.Kz.put(c02421_VK.Vz(), list);
        }
        list.add(c01656_Go);
        return c01656_Go;
    }

    public void a(C01656_Go<?> c01656_Go) {
        for (List<C01656_Go<?>> object : this.Kz.values()) {
            for (C01656_Go<?> c01656_Go2 : object) {
                c01656_Go2.cn(c01656_Go2.equals(c01656_Go));
            }
        }
        for (C01651_Gj c01651_Gj : this.KA.values()) {
            c01651_Gj.cl(false);
        }
    }

    public void a(C01651_Gj c01651_Gj) {
        for (List<C01656_Go<?>> object : this.Kz.values()) {
            for (C01656_Go<?> c01656_Go : object) {
                c01656_Go.cn(false);
            }
        }
        for (C01651_Gj c01651_Gj2 : this.KA.values()) {
            c01651_Gj2.cl(c01651_Gj2.equals(c01651_Gj));
        }
    }

    private void vl() {
        Ky.a(this);
    }

    private void vm() {
        List<C02741_aBL> list = C05125_db.getInstance().getWrapper().getBacServers();
        Collections.sort(list, (c02741_aBL, c02741_aBL2) -> {
            boolean bl;
            boolean bl2 = this.badlionSettings.K(c02741_aBL.getServerName());
            if (bl2 != (bl = this.badlionSettings.K(c02741_aBL2.getServerName()))) {
                return Boolean.compare(bl, bl2);
            }
            return c02741_aBL2.vg() - c02741_aBL.vg();
        });
        for (C02741_aBL c02741_aBL3 : list) {
            C02421_VK c02421_VK = C05125_db.jf.o(c02741_aBL3.getServerName(), c02741_aBL3.bpV()[0]);
            c02421_VK.o(-3L);
            C01650_Gi c01650_Gi = new C01650_Gi(this, c02741_aBL3, c02421_VK);
            c01650_Gi.a(this);
            this.KA.put(c02421_VK, c01650_Gi);
            this.KE.a(new C06285_zV.N07683_a(c02741_aBL3.getServerName(), c01650_Gi));
        }
    }

    public void vn() {
        this.vp();
        this.vr();
        this.jf = C05125_db.jf;
        this.jf.init();
        this.vq();
    }

    public void vo() {
        this.vp();
        this.vq();
    }

    private void vp() {
        for (C06310_zu<?> c06310_zu : this.KC.getChildren()) {
            c06310_zu.rE();
        }
        this.KC.Df().clear();
        this.KC.refresh();
    }

    private void vq() {
        this.KC.o(this.b(this.jf));
        this.KC.refresh();
        if (this.badlionSettings.hx() != C02753_aBX.POCKETHOST) {
            for (C06310_zu<?> c06310_zu : this.KC.getChildren()) {
                c06310_zu.k(this);
            }
            this.KC.Bl();
        }
    }

    private void vr() {
        for (C02421_VK c02421_VK : this.jf.ads()) {
            this.Kz.remove(c02421_VK.Vz());
        }
    }

    public void vs() {
        this.KE.BN();
        this.KA.clear();
        this.vl();
        this.KE.aK(this.KH);
    }

    private int b(C01656_Go<?> c01656_Go) {
        int n = 0;
        for (C01483_Da c01483_Da : this.KC.Df()) {
            if (c01483_Da.BP().equals(c01656_Go)) {
                return n;
            }
            ++n;
        }
        return -1;
    }

    public C05102_dE fu() {
        return this.badlionSettings;
    }

    public void a(C02421_VK c02421_VK, C01651_Gj c01651_Gj, C06285_zV.N07683_a n07683_a) {
        this.KA.put(c02421_VK, c01651_Gj);
        this.KE.a(new C06285_zV.N07683_a[]{n07683_a});
        if (this.KE.isRegistered()) {
            this.KE.Bl();
        }
    }

    static /* synthetic */ String a(C05743_pJ c05743_pJ, String string) {
        c05743_pJ.KH = string;
        return c05743_pJ.KH;
    }

    static /* synthetic */ C05102_dE d(C05743_pJ c05743_pJ) {
        return c05743_pJ.badlionSettings;
    }

    static /* synthetic */ C06285_zV e(C05743_pJ c05743_pJ) {
        return c05743_pJ.KE;
    }
}


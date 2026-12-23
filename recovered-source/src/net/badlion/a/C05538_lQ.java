/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01536_Ea;
import net.badlion.a.C01544_Ei;
import net.badlion.a.C01545_Ej;
import net.badlion.a.C01549_En;
import net.badlion.a.C01551_Ep;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02027_No;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02752_aBW;
import net.badlion.a.C02952_aFK;
import net.badlion.a.C02954_aFM;
import net.badlion.a.C05106_dI;
import net.badlion.a.C05125_db;
import net.badlion.a.C05186_ej;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05273_gQ;
import net.badlion.a.C05401_im;
import net.badlion.a.C05516_kv;
import net.badlion.a.C05517_kw;
import net.badlion.a.C05518_kx;
import net.badlion.a.C05519_ky;
import net.badlion.a.C05539_lR;
import net.badlion.a.C05540_lS;
import net.badlion.a.C05541_lT;
import net.badlion.a.C05542_lU;
import net.badlion.a.C05543_lV;
import net.badlion.a.C05745_pL;
import net.badlion.a.C05844_rE;
import net.badlion.a.C05852_rM;
import net.badlion.a.C05855_rP;
import net.badlion.a.C05890_ry;
import net.badlion.a.C06018_uT;
import net.badlion.a.C06054_vC;
import net.badlion.a.C06067_vP;
import net.badlion.a.C06076_vY;
import net.badlion.a.C06110_wF;
import net.badlion.a.C06121_wQ;
import net.badlion.a.C06130_wZ;
import net.badlion.a.C06136_wf;
import net.badlion.a.C06184_xa;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.emotes.emotes.C06353_a;
import net.badlion.clientcommon.emotes.emotes.Emote;
import net.badlion.clientcommon.util.Pair;

public class C05538_lQ
extends C06223_yM {
    public static final float DX = 1000.0f;
    public static final float DY = 1000.0f;
    private static final Map<Class<? extends C06223_yM>, Pair<String, String>> DZ = new LinkedHashMap<Class<? extends C06223_yM>, Pair<String, String>>();
    private final List<C01544_Ei<?>> Ea = new ArrayList();
    private final C01523_EN<?> BY;
    private final C06309_zt Eb;
    private boolean Ec = false;
    private String CU = " ";

    public C05538_lQ() {
        this.qU();
        this.aM(true);
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        this.BY = (C01523_EN)new C01523_EN(new C05539_lR(this)).bT("gsm-search");
        c06310_zuArray[0] = this.BY;
        this.Eb = (C06309_zt)new C06309_zt().bT("gsm-results");
        c06310_zuArray[1] = this.Eb;
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("gsm-container")).d(c06310_zuArray);
        this.Eb.Bj().Bz().tu = 8.0f;
        this.p(c01325_Ab);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        this.aK("");
        C05125_db.jp.l(new C05540_lS(this));
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", "keybind");
        C05125_db.getInstance().fn().a(C02027_No.CLIENT_GLOBAL_SEARCH_OPENED, jsonObject);
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.Ec) {
            this.BY.Eg().cb(true);
            this.Ec = true;
        }
    }

    public static void a(List<C01544_Ei<?>> list, C01739_IR c01739_IR) {
        ArrayList<N06910_c> arrayList = new ArrayList<N06910_c>();
        boolean bl = C05125_db.getInstance().getWrapper().getActiveModProfile().getSchematica().isForceDisabled();
        try {
            for (Map.Entry object2 : DZ.entrySet()) {
                if (bl && ((String)((Pair)object2.getValue()).getA()).equals(C05272_gP.xq)) continue;
                for (Field field : ((Class)object2.getKey()).getDeclaredFields()) {
                    if (!field.isAnnotationPresent(C02752_aBW.class)) continue;
                    String string = (String)field.get(null);
                    arrayList.add(new N06909_b((String)((Pair)object2.getValue()).getA(), (String)((Pair)object2.getValue()).getB(), string, (Class)object2.getKey()));
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        C05106_dI c05106_dI = C05125_db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings();
        for (String string : c05106_dI.iU()) {
            Emote emote = C05125_db.getInstance().fk().ad(string);
            if (emote == null || !C05186_ej.V(emote.id)) continue;
            arrayList.add(new N06908_a(emote));
        }
        for (C02952_aFK c02952_aFK : C05125_db.getInstance().eY().bsF().bwK().values()) {
            if (!C02954_aFM.X(c02952_aFK.brv())) continue;
            arrayList.add(new N06912_e(c02952_aFK));
        }
        ArrayList<C02613_Yr> arrayList2 = new ArrayList<C02613_Yr>();
        for (C02613_Yr c02613_Yr : C05125_db.getInstance().getWrapper().getActiveModProfile().getAllMods()) {
            if (!c02613_Yr.isShowInModslist() || c02613_Yr.isForceDisabled()) continue;
            arrayList2.add(c02613_Yr);
        }
        C05125_db.minecraft.q(new C05541_lT(arrayList));
        C05125_db.minecraft.q(new C05542_lU(arrayList, list, arrayList2, c01739_IR));
    }

    private void aK(String string) {
        if (this.CU.equalsIgnoreCase(string = string.toLowerCase(Locale.ROOT))) {
            return;
        }
        this.CU = string;
        for (C06310_zu<?> c06310_zu : this.Eb.getChildren()) {
            c06310_zu.rE();
        }
        this.Eb.getChildren().clear();
        if (string.isEmpty()) {
            this.Eb.y((C06310_zu<?>)new C01331_Ah(C01883_LC.b("Start typing to search...", new Object[0])).bT("gsm-no-results"));
        } else {
            for (C01544_Ei c01544_Ei : this.Ea) {
                if (!c01544_Ei.getText().toLowerCase(Locale.ROOT).contains(string)) continue;
                this.Eb.y(c01544_Ei);
            }
        }
        for (C06310_zu<?> c06310_zu : this.Eb.getChildren()) {
            c06310_zu.k(this);
        }
        this.Eb.Bl();
    }

    public String qT() {
        return this.CU;
    }

    private void qU() {
        DZ.remove(C06184_xa.class);
        DZ.remove(C06130_wZ.class);
        DZ.put(C05125_db.eX() ? C06130_wZ.class : C06184_xa.class, Pair.of(C05272_gP.uM, C06184_xa.RK));
    }

    static /* synthetic */ void a(C05538_lQ c05538_lQ, String string) {
        c05538_lQ.aK(string);
    }

    static /* synthetic */ List a(C05538_lQ c05538_lQ) {
        return c05538_lQ.Ea;
    }

    static /* synthetic */ C01739_IR b(C05538_lQ c05538_lQ) {
        return c05538_lQ.TW;
    }

    static {
        String string = C05125_db.jl.ad("spray-example-icon", "blc/textures/cosmetics/spray/spray_40.png");
        String string2 = C05125_db.jl.ad("mod-profile-menu", "blc/textures/gui/icon/profiles.png");
        DZ.put(C05543_lV.class, Pair.of(C05272_gP.zJ.nz(), C01883_LC.b("Premium Menu", new Object[0])));
        DZ.put(C06121_wQ.class, Pair.of(C05125_db.jl.ad("hd-skin-menu", "blc/textures/gui/icon/hd_skins.png"), C01883_LC.b("HD Skin Menu", new Object[0])));
        DZ.put(C05273_gQ.class, Pair.of(C05125_db.jl.ad("controls-menu", "blc/textures/gui/icon/controller.png"), C01883_LC.b("Controls Menu", new Object[0])));
        DZ.put(C05401_im.class, Pair.of(C05272_gP.ws.nz(), C01883_LC.b("Friends Menu", new Object[0])));
        DZ.put(C05516_kv.class, Pair.of(C06353_a.qr.kr(), C01883_LC.b("Emote Menu", new Object[0])));
        DZ.put(C05517_kw.class, Pair.of(C06353_a.qr.kr(), C01883_LC.b("Emote Wheel", new Object[0])));
        DZ.put(C05518_kx.class, Pair.of(string, C01883_LC.b("Sprays Menu", new Object[0])));
        DZ.put(C05519_ky.class, Pair.of(string, C01883_LC.b("Sprays Wheel", new Object[0])));
        DZ.put(C06018_uT.class, Pair.of(C05125_db.jl.ad("resource-pack-menu", "blc/textures/gui/icon/resource_packs.png"), C01883_LC.b("Resource Pack Menu", new Object[0])));
        DZ.put(C05890_ry.class, Pair.of(string2, C01883_LC.b("Preset Profile Menu", new Object[0])));
        DZ.put(C05852_rM.class, Pair.of(string2, C01883_LC.b("Search Profile Menu", new Object[0])));
        DZ.put(C05855_rP.class, Pair.of(string2, C01883_LC.b("Uploaded Profile Menu", new Object[0])));
        DZ.put(C05844_rE.class, Pair.of(string2, C01883_LC.b("Profile Settings", new Object[0])));
        DZ.put(C06054_vC.class, Pair.of(C05272_gP.xq.nz(), C01883_LC.b("Export Schematic", new Object[0])));
        DZ.put(C06067_vP.class, Pair.of(C05272_gP.xq.nz(), C01883_LC.b("Load Schematic", new Object[0])));
        DZ.put(C06076_vY.class, Pair.of(C05272_gP.xq.nz(), C01883_LC.b("Schematic Material", new Object[0])));
        DZ.put(C06136_wf.class, Pair.of(C05272_gP.xq.nz(), C01883_LC.b("Move Schematic", new Object[0])));
        DZ.put(C05745_pL.class, Pair.of(C05272_gP.ws.nz(), C01883_LC.b("Party Menu", new Object[0])));
    }

    private static class N06912_e
    implements N06910_c {
        private final C02952_aFK Em;

        public N06912_e(C02952_aFK c02952_aFK) {
            this.Em = c02952_aFK;
        }

        @Override
        public C01544_Ei<?> qV() {
            return new C01551_Ep(this.Em.bwk(), this.Em);
        }
    }

    private static class N06908_a
    implements N06910_c {
        private final Emote emote;

        public N06908_a(Emote emote) {
            this.emote = emote;
        }

        @Override
        public C01544_Ei<?> qV() {
            return new C01536_Ea(this.emote);
        }
    }

    private static class N06911_d
    implements N06910_c {
        private final C06110_wF Ek;
        private final String El;

        public N06911_d(C06110_wF c06110_wF) {
            this(c06110_wF, null);
        }

        public N06911_d(C06110_wF c06110_wF, String string) {
            this.Ek = c06110_wF;
            this.El = string;
        }

        @Override
        public C01544_Ei<?> qV() {
            return new C01549_En(this.Ek, this.El);
        }
    }

    private static class N06909_b
    implements N06910_c {
        private final String iconKey;
        private final String Ei;
        private final String text;
        private final Class<? extends C06223_yM> Ej;

        public N06909_b(String string, String string2, String string3, Class<? extends C06223_yM> clazz) {
            this.iconKey = string;
            this.Ei = string2;
            this.text = string3;
            this.Ej = clazz;
        }

        @Override
        public C01544_Ei<?> qV() {
            return new C01545_Ej(this.iconKey, this.Ei, this.text, this.Ej);
        }
    }

    private static interface N06910_c {
        public C01544_Ei<?> qV();
    }
}


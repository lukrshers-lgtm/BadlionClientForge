/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import net.badlion.a.C01307_AJ;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01343_At;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01576_FN;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04575_asH;
import net.badlion.a.C04576_asI;
import net.badlion.a.C04579_asL;
import net.badlion.a.C05125_db;
import net.badlion.a.C05221_fR;
import net.badlion.a.C05270_gN;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05656_nc;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06935_aU;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C04577_asJ
extends C02615_Yt {
    private static final Logger LOGGER = LogManager.getLogger(C04577_asJ.class);
    public static final Cache<C02474_WK, Object> bXA = Caffeine.newBuilder().expireAfterWrite(3L, TimeUnit.MINUTES).build();
    public static boolean bXB = false;
    private final transient Map<String, C04576_asI> bXC = new HashMap<String, C04576_asI>();
    private final transient Map<String, C04576_asI> bXD = new HashMap<String, C04576_asI>();
    private transient boolean bXE = false;
    private final transient C04575_asH bXF = new C04575_asH(this);
    @C02746_aBQ
    private final N05810_a loadedData = new N05810_a();

    public static boolean bbm() {
        C05656_nc c05656_nc;
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getSoundsMod().isEnabled() && C05125_db.getInstance().fI() != null && (c05656_nc = C05125_db.getInstance().fI().r(C05656_nc.rb())) instanceof C05656_nc) {
            C02613_Yr c02613_Yr = c05656_nc.sm();
            return c02613_Yr instanceof C04577_asJ || c02613_Yr instanceof C04575_asH;
        }
        return false;
    }

    public C04577_asJ() {
        super(C01883_LC.cW("Sounds Mod"), C01883_LC.cW("Sounds"), false, new C02618_Yw[0]);
        this.iconDimension = new C06935_aU(128, 128);
    }

    @Override
    public void reset() {
        this.bXF.reset();
        this.bXC.forEach((string, c04576_asI) -> c04576_asI.volume.setValue(1.0));
        this.loadedData.editedSounds.clear();
        this.loadedData.favorites.clear();
        super.reset();
    }

    @Override
    public boolean isSupportingModSquareSizes() {
        return true;
    }

    public void az(List<String> list) {
        if (list.isEmpty()) {
            return;
        }
        for (String string : list) {
            String string2 = C04579_asL.getUniversalNameForSound(string);
            C04576_asI c04576_asI = this.bXC.get(string);
            if (c04576_asI == null) continue;
            string2 = string2.replace("none.", "");
            if (c04576_asI.volume.floatValue() == 1.0f) {
                this.loadedData.editedSounds.remove(string2);
                continue;
            }
            this.loadedData.editedSounds.put(string2, Float.valueOf(c04576_asI.volume.floatValue()));
        }
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.SOUND_EVENT);
        super.init();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        this.bbn();
        C05656_nc c05656_nc = C05125_db.getInstance().fI().r(C05656_nc.rb());
        boolean bl = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getCompactModSquares().getValue();
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        C02587_YR c02587_YR = c02585_YP.a(C02580_YK.NONE);
        c02587_YR.ez(true);
        C01576_FN c01576_FN = new C01576_FN(this, c05656_nc, "Favorites", f2, null, C01576_FN.N02344_a.BUTTON, true, this.getToggledCategories().contains("Favorites"), "mod-options-category-options-row");
        c02587_YR.K(c01576_FN);
        for (Map.Entry<String, C04576_asI> entry : this.bXD.entrySet()) {
            String string = entry.getValue().bbj();
            C01576_FN c01576_FN2 = new C01576_FN(this, c05656_nc, string, f2, null, C01576_FN.N02344_a.BUTTON, true, this.getToggledCategories().contains(string), "mod-options-category-options-row");
            for (C04576_asI c04576_asI : entry.getValue().subCategories) {
                String string2 = C04579_asL.getUniversalNameForSound(c04576_asI.bbk());
                String string3 = c04576_asI.bbj();
                if (this.loadedData.favorites.contains(string2)) {
                    c01576_FN.a(string3, this.a(c05656_nc, c04576_asI, bl, true, null));
                    continue;
                }
                c01576_FN2.a(string3, this.a(c05656_nc, c04576_asI, bl, false, null));
            }
            c02587_YR.K(c01576_FN2);
        }
        return c02585_YP.r(this);
    }

    public C06310_zu<?> a(C05656_nc c05656_nc, C04576_asI c04576_asI, boolean bl, boolean bl2, C01343_At.N02094_a n02094_a) {
        String string = bl ? "compact-" : "";
        String string2 = C04579_asL.getUniversalNameForSound(c04576_asI.bbk());
        return ((C01348_Ay)((C01348_Ay)new C01348_Ay().bT(string + "sounds-mod-subcategory-container")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + c04576_asI.bbj()).bT(string + "sounds-mod-subcategory-sound-title"), new C01328_Ae(this.e(c04576_asI)).bT(string + "sounds-mod-subcategory-icon"), ((C06309_zt)new C06309_zt().bT("sounds-mod-subcategory-fav-container")).d(new C06310_zu[]{new C01307_AJ(C05272_gP.vy, C05272_gP.vx, bl2, () -> {
            if (bl2) {
                this.loadedData.favorites.remove(string2);
            } else {
                this.loadedData.favorites.add(string2);
            }
            C05656_nc c05656_nc = C05125_db.getInstance().fI().r(C05656_nc.rb());
            c05656_nc.sf();
        }).bT(string + "sounds-mod-subcategory-fav")})})).f(() -> {
            this.bXF.a(c04576_asI.bXx, c04576_asI);
            c05656_nc.d(this.bXF);
            if (n02094_a != null) {
                n02094_a.onClick();
            }
        });
    }

    @Override
    public void onEvent(Event event) {
        this.bbn();
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof C05221_fR) {
            C04576_asI c04576_asI;
            C05221_fR c05221_fR = (C05221_fR)event;
            String string = c05221_fR.lM();
            String[] stringArray = string.split("\\.");
            if (stringArray.length == 2) {
                string = "none." + string;
            }
            if ((c04576_asI = this.bXC.get(string)) != null && c05221_fR.lR() > 0.0f) {
                c05221_fR.w(c04576_asI.volume.floatValue());
            }
        }
    }

    private void bbn() {
        if (this.bXE || this.loadedData == null) {
            return;
        }
        HashMap<String, C04576_asI> hashMap = new HashMap<String, C04576_asI>();
        List<String> list = C05125_db.minecraft.VW();
        if (list.isEmpty()) {
            return;
        }
        this.bXE = true;
        for (String string2 : list) {
            String string3;
            String[] stringArray = string2.split("\\.");
            if (stringArray.length < 2) continue;
            C04576_asI c04576_asI = null;
            String string4 = "";
            if (stringArray.length == 2) {
                c04576_asI = hashMap.computeIfAbsent("none.", string -> new C04576_asI(null, new ArrayList<C04576_asI>(), "none"));
                string4 = "none";
            }
            for (int i = 0; i < stringArray.length; ++i) {
                string3 = stringArray[i];
                if (!hashMap.containsKey(string4 = string4 + (i > 0 || string4.startsWith("none") ? "." + string3 : string3))) {
                    C04576_asI c04576_asI2 = new C04576_asI(c04576_asI, new ArrayList<C04576_asI>(), string3);
                    hashMap.put(string4, c04576_asI2);
                    if (c04576_asI != null) {
                        c04576_asI.subCategories.add(c04576_asI2);
                    }
                    c04576_asI = c04576_asI2;
                    continue;
                }
                c04576_asI = (C04576_asI)hashMap.get(string4);
            }
            C04576_asI c04576_asI3 = c04576_asI.bbi();
            if (c04576_asI3 == null) {
                return;
            }
            string3 = C04579_asL.getUniversalNameForSound(string2);
            if (this.loadedData.editedSounds.containsKey(string3)) {
                c04576_asI.volume.setValue((Number)this.loadedData.editedSounds.get(string3));
            }
            this.bXD.putIfAbsent(c04576_asI3.bXx, c04576_asI3);
            this.bXC.put(string4, c04576_asI);
        }
    }

    private C05270_gN e(C04576_asI c04576_asI) {
        C04576_asI c04576_asI2 = c04576_asI.bbi();
        switch (c04576_asI2.bbj().trim()) {
            case "Entity": {
                return C05272_gP.zj;
            }
            case "Item": {
                return C05272_gP.zo;
            }
            case "Ambient": {
                return C05272_gP.zk;
            }
            case "UI": {
                return C05272_gP.zl;
            }
            case "Music": {
                return C05272_gP.zr;
            }
            case "Weather": {
                return C05272_gP.zq;
            }
            case "Enchant": {
                return C05272_gP.zm;
            }
            case "None": 
            case "Event": {
                return C05272_gP.zp;
            }
        }
        return C05272_gP.zn;
    }

    public static Collection<C04576_asI> bbo() {
        C04577_asJ c04577_asJ = C05125_db.getInstance().getActiveModProfile().getSoundsMod();
        if (!c04577_asJ.bXE) {
            c04577_asJ.bbn();
        }
        return c04577_asJ.bXC.values();
    }

    @C02744_aBO
    public static class N05810_a {
        public final Map<String, Float> editedSounds = new HashMap<String, Float>();
        public final List<String> favorites = new ArrayList<String>();
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02438_Vb;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02501_Wl;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04422_apN;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05233_fd;
import net.badlion.a.C05234_fe;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06481_w;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07004_bk;
import org.apache.commons.lang3.mutable.MutableInt;

public class C04425_apQ
extends C04084_aiu {
    private transient int bMs = 0;
    private final transient Map<String, C04422_apN> bMF = new HashMap<String, C04422_apN>();
    private final transient List<MutableInt> XI = new ArrayList<MutableInt>();

    public C04425_apQ() {
        super("Bazaar Suggestions", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.MIDDLE_LEFT, 0.0f, 0.5f, 725.0f, 293.0f, 1920, 1080));
        for (int i = 0; i < 10; ++i) {
            this.XI.add(new MutableInt(-1));
        }
    }

    private void aVi() {
        this.bMF.put("Enchanted Lion", new C04422_apN("Enchanted Lion", 400.0, 1200.0, 170L, 190L));
        this.bMF.put("Superior Lion", new C04422_apN("Superior Lion", 400.0, 1200.0, 170L, 190L));
        this.bMF.put("Small Lion", new C04422_apN("Small Lion", 1.0, 12.0, 170L, 190L));
        this.bMF.put("Aspect of the Bad Lion", new C04422_apN("Aspect of the Bad Lion", 9999.0, 9999.0, 170L, 190L));
        this.bMF.put("Enchanted Bad Lion", new C04422_apN("Enchanted Bad Lion", 400.0, 1200.0, 170L, 190L));
        this.bMF.put("Superior Bad Lion", new C04422_apN("Superior Bad Lion", 400.0, 1200.0, 170L, 190L));
        this.bMF.put("Small Bad Lion", new C04422_apN("Small Bad Lion", 1.0, 12.0, 170L, 190L));
        this.bMF.put("Aspect of the Lion", new C04422_apN("Aspect of the Lion", 9999.0, 9999.0, 170L, 190L));
        this.bMF.put("Small Insider Lion", new C04422_apN("Small Insider Lion", 1.0, 12.0, 170L, 190L));
        this.bMF.put("Aspect of the Insider Lion", new C04422_apN("Aspect of the Insider Lion", 9999.0, 9999.0, 170L, 190L));
    }

    private void fS(boolean bl) {
        if (C04083_ait.bhF.aFI() != null) {
            C07004_bk.N08588_b n08588_b;
            if (!(bl || C05125_db.minecraft.UT() == null || C05125_db.minecraft.UT().afK().equals((Object)C02501_Wl.CONTAINER) || C05125_db.minecraft.UT().afK().equals((Object)C02501_Wl.CHEST))) {
                return;
            }
            Map<String, C04422_apN> map = bl ? this.bMF : C04083_ait.bhF.aFI();
            C07004_bk.N08588_b n08588_b2 = n08588_b = bl ? C07004_bk.N08588_b.GUI_INGAME : C07004_bk.N08588_b.CONTAINER;
            if (map.isEmpty()) {
                return;
            }
            boolean bl2 = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().fancyFont.isTrue();
            this.aDZ();
            double d2 = bl2 ? 1.2 : 1.25;
            C06920_aF.glScaled(d2, d2, 0.0);
            C06920_aF.glTranslatef(0.0f, 0.0f, -1000.0f);
            int n = 0;
            for (int i = this.bMs; i < Math.min(map.size(), this.bMs + 10); ++i) {
                C04422_apN c04422_apN = map.get(map.keySet().toArray()[map.size() - 1 - i]);
                String string = (Object)((Object)C02489_WZ.LIGHT_PURPLE) + "" + (i + 1) + ". " + (Object)((Object)C02489_WZ.RESET) + c04422_apN.aVq() + (Object)((Object)C02489_WZ.RESET) + " - " + (Object)((Object)C02489_WZ.RED) + "EP: " + (Object)((Object)C02489_WZ.GOLD) + String.format(Locale.ROOT, "%(,.2f", c04422_apN.aVu());
                this.a(this.XI.get(n), 0.0f, (float)((int)((double)(3 * i) / 0.25)), string, bl2, false, C02797_aCO.afV);
                ++n;
            }
            this.aEa();
        }
    }

    private boolean aVx() {
        if (C06481_w.bmu) {
            C02438_Vb c02438_Vb = C05125_db.minecraft.UQ().Zi();
            if (!(c02438_Vb instanceof C02437_Va) || ((C02437_Va)c02438_Vb).ZR() == null) {
                return true;
            }
            C06481_w.bmu = false;
            return false;
        }
        return false;
    }

    private void aVy() {
        if (C04617_asx.isOnSkyblock() && this.isEnabled() && C05125_db.minecraft.UT().afO()) {
            C02438_Vb c02438_Vb = C05125_db.minecraft.UQ().Zi();
            if (!(c02438_Vb instanceof C02437_Va)) {
                return;
            }
            String string = ((C02437_Va)c02438_Vb).ZR();
            if (string == null) {
                return;
            }
            if (string.startsWith("Bazaar") || string.contains("Bazaar Orders") || string.contains("Confirm Buy Order") || string.contains("Confirm Sell Order")) {
                C06481_w.bmu = true;
            }
        }
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.GUI_OPEN_CONTAINER);
        this.registerEvent(C06391_a.GUI_CONTAINER_POST_RENDER);
        this.aVi();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05233_fd) {
            C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (!c04083_ait.enableBazaarHelper.getValue().booleanValue()) {
                this.aVy();
            }
        } else if (event instanceof C05206_fC || event instanceof C05234_fe) {
            Object object;
            if (C06481_w.bmu) {
                object = C05125_db.minecraft.UT();
                if (C05125_db.minecraft.UQ().Zi() == null || object == null || object.afK() != C02501_Wl.CONTAINER && object.afK() != C02501_Wl.CHEST) {
                    C06481_w.bmu = false;
                }
            }
            object = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (C04617_asx.isOnSkyblock() && this.isEnabled()) {
                boolean bl = C05125_db.getInstance().fD().isOpen();
                if (event instanceof C05206_fC && bl) {
                    this.fS(true);
                } else if (event instanceof C05234_fe && ((C04083_ait)object).enableBazaarHelper.getValue().booleanValue() && C06481_w.bmu) {
                    this.fS(false);
                } else if (event instanceof C05234_fe && this.aVx()) {
                    this.fS(false);
                }
            }
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.enableBazaarSuggestions.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.enableBazaarSuggestions.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Bazaar Suggestions", new Object[0]);
    }
}


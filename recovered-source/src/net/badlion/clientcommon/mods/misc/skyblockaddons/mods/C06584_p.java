/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04144_akA;
import net.badlion.a.C04194_aky;
import net.badlion.a.C04195_akz;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06584_p
extends C04084_aiu {
    private static final C02797_aCO baU = new C02797_aCO();
    private final transient List<MutableInt> bGG = new ArrayList<MutableInt>();
    private transient List<Pair<String, String>> dH;
    private transient int bGH = 0;
    private transient int bGI = 0;
    private transient int bGJ = 0;
    private transient C04083_ait skyblockAddons;

    public C06584_p() {
        super("DragonTrackerDisplay", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_RIGHT, 0.9781f, 0.0972f, 340.0f, 230.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(C06391_a.TICK_EVENT);
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05223_fT && this.isEnabled()) {
            this.aTk();
        } else if (event instanceof C05206_fC && this.isEnabled()) {
            boolean bl = C05125_db.getInstance().fD().isOpen();
            if (this.skyblockAddons == null) {
                this.skyblockAddons = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
            }
            if (this.skyblockAddons.showDragonTrackerNestOnly.isTrue() && C04617_asx.getCurrentLocation() != C04617_asx.DRAGONS_NEST && !bl) {
                return;
            }
            if (this.bGH == 0 || this.bGI == 0) {
                this.aTk();
            }
            this.bn(this.bGH, this.bGI);
            int n = 3;
            double d2 = 0.0;
            for (Pair<String, String> pair : this.dH) {
                C02797_aCO c02797_aCO = pair.getA().contains("\u00a7") ? baU : this.skyblockAddons.dragonTrackerColor;
                double d3 = this.a(this.go(this.bGJ++), 0.0f, (float)n, pair.getA(), this.skyblockAddons.fancyFont.booleanValue(), c02797_aCO);
                d2 = Math.max(d3, d2);
                c02797_aCO = pair.getB().contains("\u00a7") ? baU : this.skyblockAddons.dragonTrackerColor;
                this.a(this.go(this.bGJ++), (float)((int)d2 + 2), (float)n, pair.getB(), this.skyblockAddons.fancyFont.booleanValue(), c02797_aCO);
                n += 11;
            }
            this.aEa();
            this.bGJ = 0;
        }
        super.onEvent(event);
    }

    private MutableInt go(int n) {
        if (n >= this.bGG.size()) {
            MutableInt mutableInt = new MutableInt(-1);
            this.bGG.add(mutableInt);
            return mutableInt;
        }
        return this.bGG.get(n);
    }

    private void aTk() {
        int n;
        if (this.skyblockAddons == null) {
            this.skyblockAddons = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        }
        List<Pair<String, String>> list = this.dH;
        ArrayList<Pair<String, String>> arrayList = new ArrayList<Pair<String, String>>();
        boolean bl = C05125_db.getInstance().fD().isOpen();
        List<C04195_akz> list2 = C04083_ait.bhI.aIB();
        if (list2.isEmpty() && bl) {
            list2 = C04194_aky.aIE();
        }
        boolean bl2 = this.skyblockAddons.dragonTrackerColorByRarity.isTrue();
        arrayList.add(Pair.of(C01883_LC.b("Recent Dragons", new Object[0]), ""));
        if (list2.size() > 0) {
            for (C04195_akz c04195_akz : list2) {
                arrayList.add(Pair.of((bl2 ? c04195_akz.getColor() : "") + c04195_akz.getDisplayName(), ""));
            }
        } else {
            arrayList.add(Pair.of((Object)((Object)C02489_WZ.RED) + C01883_LC.b("No recent dragons", new Object[0]), ""));
        }
        arrayList.add(Pair.of("", ""));
        arrayList.add(Pair.of(C01883_LC.b("Dragons Since", new Object[0]), ""));
        for (C04144_akA c04144_akA : C04144_akA.values()) {
            n = C04083_ait.bhI.a(c04144_akA);
            String string = n == 0 ? C01883_LC.b("Never", new Object[0]) : String.valueOf(n);
            arrayList.add(Pair.of((bl2 ? c04144_akA.getItemRarity().getColorCode() : "") + c04144_akA.getDisplayName() + ": ", string));
        }
        if (bl) {
            this.bGH = this.ayh();
            this.bGI = this.ayg();
            this.dH = arrayList;
            if (list != null && list.size() != arrayList.size()) {
                this.bGG.clear();
            }
            return;
        }
        double d2 = 0.0;
        double d3 = 0.0;
        n = 3;
        for (Pair pair : arrayList) {
            double d4 = this.iJ((String)pair.getA()) + 3.0;
            d2 = Math.max(d4, d2);
            double d5 = this.iJ((String)pair.getB());
            double d6 = d2 + d5;
            d3 = Math.max(d6, d3);
            n += 11;
        }
        if (list != null && list.size() != arrayList.size()) {
            this.bGG.clear();
        }
        this.dH = arrayList;
        this.bGH = (int)(d3 * 2.0) + 2;
        this.bGI = n * 2 + 2;
    }

    public double iJ(String string) {
        if (C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().fancyFont.booleanValue()) {
            float f2 = this.getGraphicModeSettings().js().getValue().floatValue() * 11.0f;
            return (int)C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, f2, string);
        }
        return C05125_db.minecraft.UP().cq(string);
    }

    @Override
    public boolean isEnabled() {
        if (this.skyblockAddons == null) {
            this.skyblockAddons = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        }
        return this.skyblockAddons.isEnabled() && this.skyblockAddons.showDragonTracker.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showDragonTracker.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Dragon Tracker Display", new Object[0]);
    }
}


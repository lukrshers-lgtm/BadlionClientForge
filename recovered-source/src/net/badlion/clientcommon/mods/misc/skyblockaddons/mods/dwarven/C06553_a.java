/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.joml.Vector3dc
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02446_Vj;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02504_Wo;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04361_aoF;
import net.badlion.a.C04569_asB;
import net.badlion.a.C04610_asq;
import net.badlion.a.C04614_asu;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.DwarvenMinesData;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.C06554_b;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.C06555_c;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06942_ab;
import org.apache.commons.lang3.mutable.MutableInt;
import org.joml.Vector3dc;

public class C06553_a
extends C04084_aiu {
    public static final C04614_asu[] bQX = new C04614_asu[]{C04614_asu.CONTROL_SWITCH, C04614_asu.FTX_3070, C04614_asu.ELECTRON_TRANSMITTER, C04614_asu.ROBOTRON_REFLECTOR, C04614_asu.SYNTHETIC_HEART, C04614_asu.SUPERLITE_MOTOR};
    private static final Map<C04614_asu, DwarvenMinesData.State> bQY = new C06554_b();
    private final transient MutableInt[] bHM = new MutableInt[6];
    private final transient List<C04614_asu> bQZ = new ArrayList<C04614_asu>();
    private final transient List<C04614_asu> bRa = new ArrayList<C04614_asu>();
    private transient C04083_ait bGg;
    private transient int adj;

    public C06553_a() {
        super("Automaton Parts Display", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.MIDDLE_LEFT, 0.6594f, 0.375f, 265.0f, 165.0f, 1920, 1080));
        for (int i = 0; i < this.bHM.length; ++i) {
            this.bHM[i] = new MutableInt(-1);
        }
    }

    @Override
    public void init() {
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.TICK_EVENT);
        super.init();
    }

    @Override
    public boolean isEnabled() {
        if (this.bGg == null) {
            this.bGg = this.getActiveModProfile().getSkyblockAddons();
        }
        if (C05125_db.getInstance().fD().isOpen() && C04617_asx.isOnSkyblock()) {
            return this.bGg.isEnabled() && this.bGg.showAutomatonParts.isTrue();
        }
        C04617_asx c04617_asx = C04617_asx.getCurrentLocation();
        return this.bGg.isEnabled() && c04617_asx != null && c04617_asx.isCrystalHollows() && this.bGg.showAutomatonParts.isTrue();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showAutomatonParts.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Show Automaton Parts", new Object[0]);
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof C05206_fC) {
            boolean bl = C05125_db.getInstance().fD().isOpen();
            this.aDZ();
            int n = 3;
            int n2 = 0;
            Map<C04614_asu, DwarvenMinesData.State> map = bl ? bQY : C04361_aoF.aRU().aRS().aOW();
            boolean bl2 = false;
            for (Map.Entry<C04614_asu, DwarvenMinesData.State> entry : map.entrySet()) {
                C04614_asu c04614_asu = entry.getKey();
                DwarvenMinesData.State state = entry.getValue();
                if (state == DwarvenMinesData.State.COLLECTED) {
                    C04361_aoF.aRU().aRS().aOW().put(c04614_asu, DwarvenMinesData.State.MISSING);
                    bl2 = true;
                }
                if (state != DwarvenMinesData.State.GIVEN && this.bRa.contains((Object)c04614_asu)) {
                    state = DwarvenMinesData.State.COLLECTED;
                }
                C02797_aCO c02797_aCO = state == DwarvenMinesData.State.COLLECTED ? C02489_WZ.GREEN.getModColor() : (state == DwarvenMinesData.State.MISSING ? C02489_WZ.RED.getModColor() : C02489_WZ.GOLD.getModColor());
                C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                int n3 = n;
                C04614_asu.toItem(c04614_asu).ifPresent(c02444_Vh -> {
                    C06920_aF.glPushMatrix();
                    C06920_aF.glScaled(2.0, 2.0, 1.0);
                    C06920_aF.glTranslated(0.0, -4.5, 0.0);
                    this.a((C02444_Vh)c02444_Vh, 0, n3);
                    C06920_aF.glPopMatrix();
                });
                String string = state == DwarvenMinesData.State.COLLECTED ? "\u26a0 " : (state == DwarvenMinesData.State.MISSING ? (Object)((Object)C02489_WZ.RED) + "\u2715 " : "\u2714 ");
                this.a(this.bHM[n2], 15.0f, (float)n, string + c04614_asu.getDisplayName(), c02797_aCO);
                ++n2;
                n += 13;
            }
            this.aEa();
            if (bl2) {
                C04083_ait.bhr.save();
            }
        } else if (event instanceof C05223_fT) {
            if (this.adj == 20) {
                for (C04614_asu c04614_asu : this.aXN()) {
                    if (this.d(c04614_asu)) {
                        if (this.bRa.contains((Object)c04614_asu)) continue;
                        this.bRa.add(c04614_asu);
                        if (!this.bGg.showAutomatonPartsMessage.isTrue()) continue;
                        C02555_Xm c02555_Xm = C06942_ab.a(C06942_ab.b("[Skyblock] ", C02489_WZ.AQUA, 2), C06942_ab.mr("\u00a7e" + C01883_LC.b("{0} is now in your inventory!", c04614_asu.getDisplayName())));
                        C05125_db.minecraft.UQ().f(c02555_Xm);
                        continue;
                    }
                    this.bRa.remove((Object)c04614_asu);
                }
                this.adj = 0;
            }
            ++this.adj;
        }
    }

    public void jF(String string) {
        C04617_asx c04617_asx = C04617_asx.getCurrentLocation();
        if (c04617_asx == C04617_asx.LOST_PRECURSOR_CITY && string.startsWith("[NPC] Professor Robot: That's not one of the components I need")) {
            C05125_db.jp.a((Runnable)new C06555_c(this), 100L);
            return;
        }
        if (c04617_asx != null && c04617_asx.isCrystalHollows() && string.contains("You've earned a Crystal Loot Bundle!")) {
            C04361_aoF.aRU().aRS().w(DwarvenMinesData.aOX());
            C04083_ait.bhr.save();
        }
    }

    private void aXM() {
        Enum illegalArgumentException;
        Object object;
        if (!this.bQZ.isEmpty()) {
            this.bQZ.clear();
        }
        C02504_Wo c02504_Wo = C05125_db.minecraft.UU().afu();
        List<C02555_Xm> list = c02504_Wo.dn(9);
        for (C02555_Xm object22 : list) {
            if (object22 == null || !this.jG((String)(object = C02489_WZ.getTextWithoutFormattingCodes(object22.ajp())))) continue;
            object = object.trim();
            try {
                illegalArgumentException = C04614_asu.valueOf(object.toUpperCase(Locale.ROOT).replace(" ", "_"));
                this.bQZ.add((C04614_asu)illegalArgumentException);
            }
            catch (IllegalArgumentException illegalArgumentException2) {}
        }
        if (this.bQZ.isEmpty()) {
            return;
        }
        ArrayList arrayList = Lists.newArrayList((Object[])((Object[])bQX.clone()));
        arrayList.removeAll(this.bQZ);
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            object = (C04614_asu)((Object)iterator.next());
            illegalArgumentException = C04361_aoF.aRU().aRS().aOW().get(object);
            if (illegalArgumentException == DwarvenMinesData.State.GIVEN) continue;
            C04361_aoF.aRU().aRS().aOW().put((C04614_asu)((Object)object), DwarvenMinesData.State.GIVEN);
            C04083_ait.bhr.save();
        }
        this.bQZ.clear();
    }

    public void i(Vector3dc vector3dc) {
        List<C02367_UJ> list = C05125_db.minecraft.kA().e(vector3dc.x() - 3.0, vector3dc.y() - 3.0, vector3dc.z() - 3.0, vector3dc.x() + 3.0, vector3dc.y() + 3.0, vector3dc.z() + 3.0);
        C02367_UJ object = null;
        for (C02367_UJ object2 : list) {
            String string;
            if (!object2.WP() || (string = C02489_WZ.getTextWithoutFormattingCodes(object2.WR())) == null || !string.contains("Professor Robot")) continue;
            object = object2;
            break;
        }
        if (object == null) {
            return;
        }
        C02444_Vh c02444_Vh = C05125_db.minecraft.UQ().YL();
        if (c02444_Vh.isEmpty()) {
            return;
        }
        for (C04614_asu c04614_asu : this.aXO()) {
            String string = C04569_asB.ad(c02444_Vh);
            if (!c04614_asu.getSkyblockID().equals(string)) continue;
            C04361_aoF.aRU().aRS().aOW().put(c04614_asu, DwarvenMinesData.State.GIVEN);
            C04083_ait.bhr.save();
            break;
        }
    }

    private boolean jG(String string) {
        for (C04614_asu c04614_asu : bQX) {
            if (!string.toLowerCase(Locale.ROOT).contains(c04614_asu.getDisplayName().toLowerCase(Locale.ROOT))) continue;
            return true;
        }
        return false;
    }

    private List<C04614_asu> aXN() {
        ArrayList<C04614_asu> arrayList = new ArrayList<C04614_asu>();
        for (Map.Entry<C04614_asu, DwarvenMinesData.State> entry : C04361_aoF.aRU().aRS().aOW().entrySet()) {
            if (entry.getValue() != DwarvenMinesData.State.MISSING) continue;
            arrayList.add(entry.getKey());
        }
        return arrayList;
    }

    private List<C04614_asu> aXO() {
        ArrayList<C04614_asu> arrayList = new ArrayList<C04614_asu>();
        for (Map.Entry<C04614_asu, DwarvenMinesData.State> entry : C04361_aoF.aRU().aRS().aOW().entrySet()) {
            if (entry.getValue() != DwarvenMinesData.State.COLLECTED) continue;
            arrayList.add(entry.getKey());
        }
        return arrayList;
    }

    private boolean d(C04614_asu c04614_asu) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return false;
        }
        C02446_Vj c02446_Vj = c02374_UQ.YN();
        if (c02446_Vj == null) {
            return false;
        }
        for (C02444_Vh c02444_Vh : c02446_Vj.getContents()) {
            if (c02444_Vh.isEmpty() || !c02444_Vh.kC().aae() || !c04614_asu.getSkyblockID().equals(C04610_asq.ad(c02444_Vh))) continue;
            return true;
        }
        return false;
    }

    static /* synthetic */ void a(C06553_a c06553_a) {
        c06553_a.aXM();
    }
}


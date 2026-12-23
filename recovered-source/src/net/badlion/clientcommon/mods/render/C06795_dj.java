/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.render;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C03255_aKw;
import net.badlion.a.C04906_ayU;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05212_fI;
import net.badlion.a.C05213_fJ;
import net.badlion.a.C05216_fM;
import net.badlion.a.C05244_fo;
import net.badlion.a.C05246_fq;
import net.badlion.a.C05521_l;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.mods.render.C06796_dk;
import net.badlion.clientcommon.mods.render.C06797_dl;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06935_aU;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06795_dj
extends C06681_bF {
    private static final Logger LOGGER = LogManager.getLogger(C06795_dj.class);
    private final transient Map<Long, N08336_b> bIP;
    private final transient Map<Long, N08336_b> cfh;
    private final transient Cache<String, Map<Long, N08336_b>> cfi;
    private transient long cfj;
    private transient boolean cfk;
    @C02746_aBQ
    private final C02797_aCO textColor = new C02797_aCO(-1);
    @C02746_aBQ
    private final MutableBoolean shortFormat = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean reversedOrder = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean reversedText = new MutableBoolean(false);

    public C06795_dj() {
        super(C01883_LC.cW("Timers"), C01883_LC.cW("Mod for displaying timers."), false, C02618_Yw.HYPIXEL);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013896500-Timers-Mod");
        this.bIP = Collections.synchronizedSortedMap(new TreeMap());
        this.cfh = new TreeMap<Long, N08336_b>();
        this.cfi = Caffeine.newBuilder().expireAfterWrite(15L, TimeUnit.MINUTES).build();
        this.cfj = 0L;
        this.iconDimension = new C06935_aU(76, 84);
        this.h(new C04991_b(C05521_l.MIDDLE_RIGHT, 1.0f, 0.5f, 200.0f, 200.0f, 1920, 1080));
        this.cfh.put(1L, new N08336_b(C01883_LC.cW("Iron Timer"), C05125_db.minecraft.UX().b(C02449_Vm.IRON_INGOT), true, 10L, -1L, null));
        this.cfh.put(2L, new N08336_b(C01883_LC.cW("Gold Timer"), C05125_db.minecraft.UX().b(C02449_Vm.GOLD_INGOT), true, 20L, -1L, null));
        this.cfh.put(3L, new N08336_b(C01883_LC.cW("Diamond Timer"), C05125_db.minecraft.UX().b(C02449_Vm.DIAMOND), true, 30L, -1L, null));
        this.cfh.put(4L, new N08336_b(C01883_LC.cW("Emerald Timer"), C05125_db.minecraft.UX().b(C02449_Vm.EMERALD), true, 40L, -1L, null));
        this.cfh.put(5L, new N08336_b(C01883_LC.cW("Obsidian Timer"), C05125_db.minecraft.UX().b(C02382_UY.OBSIDIAN), true, 1300L, -1L, null));
        this.forceNoLiteIcon = true;
        this.setSection(C04906_ayU.cot);
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.SERVER_DISCONNECT);
        this.registerEvent(C06391_a.SINGLEPLAYER_JOIN);
        this.registerEvent(C06391_a.SERVER_JOIN);
        this.registerEvent(C06391_a.WORLD_SWITCH);
        super.init();
    }

    @Override
    public void reset() {
        this.getGraphicModeSettings().iG().setValue(false);
        this.textColor.setColor(-1);
        this.textColor.setEnabled(true);
        this.textColor.d(C02797_aCO.N03726_a.STATIC);
        this.shortFormat.setValue(false);
        this.reversedOrder.setValue(false);
        this.reversedText.setValue(false);
        super.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        this.a(c02585_YP, f2, new C06681_bF[0]);
        C02587_YR c02587_YR = c02585_YP.a(C02580_YK.GENERAL);
        C02587_YR c02587_YR2 = c02585_YP.a(C02580_YK.COLOR);
        c02587_YR.a(new C02657_Zi(C01883_LC.b("Short Format", new Object[0]), this.shortFormat), new C02657_Zi(C01883_LC.b("Reversed Order", new Object[0]), this.reversedOrder), new C02657_Zi(C01883_LC.b("Reversed Text", new Object[0]), this.reversedText), C05125_db.eX() ? null : new C02657_Zi(C01883_LC.b("Text Shadow", new Object[0]), this.graphicModeSettings.jp(), new C06796_dk(this)), C05125_db.eX() ? null : new C02657_Zi(C01883_LC.b("Badlion Font", new Object[0]), this.graphicModeSettings.iG()), C05125_db.eX() ? null : new C02657_Zi(C01883_LC.b("Vanilla Font", new Object[0]), this.graphicModeSettings.jq(), new C06797_dl(this)));
        c02587_YR2.a(new C02584_YO[]{new C02659_Zk(C01883_LC.b("Text", new Object[0]), this.textColor)});
        return c02585_YP.r(this);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void onEvent(Event event) {
        Map<Long, N08336_b> map;
        if (event instanceof C05212_fI || event instanceof C05216_fM || event instanceof C05213_fJ) {
            map = this.bIP;
            synchronized (map) {
                this.bIP.clear();
            }
            this.cfk = false;
            this.cfj = 0L;
        }
        if (event instanceof C05244_fo && ((C05244_fo)event).kw().lb() && System.currentTimeMillis() - this.cfj > 1000L) {
            map = this.bIP;
            synchronized (map) {
                String string = this.bgA();
                if (string != null && !this.bIP.isEmpty()) {
                    this.cfi.put((Object)string, new TreeMap<Long, N08336_b>(this.bIP));
                }
                this.bIP.clear();
            }
            C05125_db.getInstance().eY().bsM();
        }
        if (event instanceof C05206_fC && this.isEnabled()) {
            boolean bl;
            this.textColor.awr();
            boolean bl2 = ((C05206_fC)event).lw() || C05125_db.getInstance().fD().isOpen();
            Map<Long, N08336_b> map2 = this.bIP;
            synchronized (map2) {
                bl = this.bIP.isEmpty();
            }
            if (!bl || bl2) {
                this.aDZ();
                C06920_aF.glPushMatrix();
                C06920_aF.glScaled(2.0, 2.0, 1.0);
                float f2 = 2.0f * (float)this.getScaleY();
                C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                C05125_db.iW.aea();
                boolean bl3 = this.reversedText.isTrue();
                int n = this.reversedOrder.isTrue() ? -20 : 20;
                Map.Entry<Long, N08336_b> entry = this.bIP;
                synchronized (entry) {
                    int n2 = this.reversedOrder.isTrue() ? ((bl2 ? this.cfh : this.bIP).size() - 1) * 20 : 0;
                    for (N08336_b n08336_b : (bl2 ? this.cfh : this.bIP).values()) {
                        String string;
                        long l;
                        this.a(n08336_b.item, bl3 ? 83 : 1, n2);
                        C06920_aF.glPushMatrix();
                        C06920_aF.glScalef(0.5f, 0.5f, 1.0f);
                        C06920_aF.glTranslatef(0.0f, 0.0f, 30.0f);
                        if (n08336_b.getName() != null && this.shortFormat.isFalse()) {
                            int n3 = this.graphicModeSettings.iG().isTrue() ? (bl3 ? (int)(75.0f - C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 11.0f * f2, n08336_b.getName()) / f2) : 21) : (bl3 ? 75 - C05125_db.minecraft.UP().cq(n08336_b.getName()) : 20);
                            this.a(n08336_b.renderStringId, (float)n3, (float)(n2 + 3), n08336_b.getName(), this.textColor);
                        }
                        long l2 = l = n08336_b.time != -1L ? (n08336_b.currentTime + 19L) / 20L : (n08336_b.currentTime + 999L) / 1000L;
                        if (n08336_b.time >= 1200L || n08336_b.time == 1L && n08336_b.millis > 60000L) {
                            long l3 = l / 60L;
                            long l4 = l % 60L;
                            string = (l3 < 10L ? "0" : "") + l3 + ":" + (l4 < 10L ? "0" : "") + l4;
                        } else {
                            string = String.valueOf(l);
                        }
                        float f3 = this.graphicModeSettings.iG().isTrue() ? C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 11.0f * f2, string) / 2.0f / f2 : (float)C05125_db.minecraft.UP().cq(string) / 2.0f;
                        C06920_aF.glPushMatrix();
                        C06920_aF.glScalef(0.7f, 0.7f, 1.0f);
                        float f4 = (float)(bl3 ? 131 : 14) - f3;
                        float f5 = (int)((float)n2 / 0.7f) + 15;
                        this.a(n08336_b.renderTimeStringId, f4, f5, string, this.textColor);
                        C06920_aF.glPopMatrix();
                        C06920_aF.glPopMatrix();
                        n2 += n;
                    }
                }
                C06920_aF.glPopMatrix();
                this.aEa();
            }
        }
        if (event instanceof C05246_fq) {
            LinkedList<Long> linkedList = new LinkedList<Long>();
            long l = System.currentTimeMillis();
            Map<Long, N08336_b> map3 = this.bIP;
            synchronized (map3) {
                for (Map.Entry<Long, N08336_b> entry : this.bIP.entrySet()) {
                    N08336_b n08336_b = entry.getValue();
                    if (n08336_b.time != -1L) {
                        if (--n08336_b.currentTime <= 0L) {
                            if (!n08336_b.repeating) {
                                linkedList.add(entry.getKey());
                            } else {
                                n08336_b.currentTime = n08336_b.time;
                            }
                        }
                    } else {
                        long l5 = l - n08336_b.lastTick;
                        N08336_b n08336_b2 = n08336_b;
                        if ((n08336_b2.currentTime = n08336_b2.currentTime - l5) <= 0L) {
                            if (!n08336_b.repeating) {
                                linkedList.add(entry.getKey());
                            } else {
                                n08336_b2 = n08336_b;
                                n08336_b2.currentTime = n08336_b2.currentTime + n08336_b.millis;
                            }
                        }
                    }
                    n08336_b.lastTick = l;
                }
                Iterator<Map.Entry<Long, N08336_b>> iterator = linkedList.iterator();
                while (iterator.hasNext()) {
                    long l6 = (Long)((Object)iterator.next());
                    this.bIP.remove(l6);
                }
            }
        }
        super.onEvent(event);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void kE(String string) {
        N08337_c n08337_c;
        int n = string.indexOf("|");
        if (n == -1) {
            return;
        }
        String string2 = string.substring(0, n);
        string = string.substring(n + 1);
        try {
            n08337_c = (N08337_c)C05125_db.iR.fromJson(string, N08337_c.class);
        }
        catch (Exception exception) {
            LOGGER.warn("Failed to parse Timer request : " + exception.getMessage());
            return;
        }
        Map<Long, N08336_b> map = this.bIP;
        synchronized (map) {
            switch (string2) {
                case "REGISTER": {
                    this.bIP.clear();
                    if (this.bgA() != null) {
                        this.cfi.invalidateAll();
                    }
                    if (this.isEnabled() || this.cfk) break;
                    C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Timers", new Object[0])).lN(C01883_LC.b("This server supports timers. Turn on the Timers mod to see them.", new Object[0])).a(C03056_aHI.N04018_a.INFO).byT());
                    this.cfk = true;
                    break;
                }
                case "CHANGE_WORLD": {
                    this.cfj = System.currentTimeMillis();
                    break;
                }
                case "ADD_TIMER": {
                    this.bgy();
                    try {
                        this.bIP.put(n08337_c.id, new N08336_b(n08337_c.name, C05125_db.minecraft.UX().h(n08337_c.item), n08337_c.repeating, n08337_c.time, n08337_c.millis, null));
                    }
                    catch (Exception exception) {
                        LOGGER.warn("Failed to parse Timer item : " + exception.getMessage());
                    }
                    break;
                }
                case "REMOVE_TIMER": {
                    this.bgy();
                    this.bIP.remove(n08337_c.id);
                    break;
                }
                case "REMOVE_ALL_TIMERS": {
                    this.bgy();
                    this.bIP.clear();
                    break;
                }
                case "UPDATE_TIMER": {
                    this.bgz();
                    try {
                        N08336_b n08336_b = this.bIP.get(n08337_c.id);
                        if (n08336_b == null) break;
                        n08336_b.name = n08337_c.name;
                        n08336_b.nameTranslateable = false;
                        n08336_b.item = C05125_db.minecraft.UX().h(n08337_c.item);
                        n08336_b.repeating = n08337_c.repeating;
                        n08336_b.time = n08337_c.time;
                        n08336_b.currentTime = n08337_c.currentTime;
                        n08336_b.millis = n08337_c.millis;
                    }
                    catch (Exception exception) {
                        LOGGER.warn("Failed to parse Timer item : " + exception.getMessage());
                    }
                    break;
                }
                case "SYNC_TIMERS": {
                    this.bgz();
                    N08336_b n08336_b = this.bIP.get(n08337_c.id);
                    if (n08336_b == null) break;
                    n08336_b.currentTime = n08337_c.time;
                }
            }
        }
    }

    private void bgy() {
        String string = this.bgA();
        if (string != null) {
            this.cfi.invalidate((Object)string);
        }
    }

    private void bgz() {
        Map map;
        String string = this.bgA();
        if (string != null && (map = (Map)this.cfi.getIfPresent((Object)string)) != null) {
            this.cfi.invalidate((Object)string);
            this.bIP.putAll(map);
        }
    }

    private String bgA() {
        boolean bl;
        C03255_aKw c03255_aKw = C05125_db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
        C03255_aKw.N04287_b n04287_b = c03255_aKw.atB() ? c03255_aKw.bEc() : null;
        boolean bl2 = bl = n04287_b != null && n04287_b.getServer() != null && n04287_b.beM() != null && n04287_b.bEl() != null && n04287_b.bEl().equalsIgnoreCase("bedwars");
        if (bl) {
            return n04287_b.getServer();
        }
        return null;
    }

    public static class N08336_b {
        @C02746_aBQ
        public boolean nameTranslateable;
        @C02746_aBQ
        private String name;
        @C02746_aBQ
        private C02444_Vh item;
        @C02746_aBQ
        private boolean repeating;
        @C02746_aBQ
        private long time;
        @C02746_aBQ
        private long millis;
        @C02746_aBQ
        private long currentTime;
        @C02746_aBQ
        private long lastTick;
        @C02746_aBQ
        private final MutableInt renderStringId = new MutableInt(-1);
        @C02746_aBQ
        private final MutableInt renderTimeStringId = new MutableInt(-1);

        private N08336_b(String string, C02444_Vh c02444_Vh, boolean bl, long l, long l2) {
            this.name = string;
            this.nameTranslateable = true;
            this.item = c02444_Vh;
            this.repeating = bl;
            this.time = l;
            this.millis = l2;
            this.currentTime = l != -1L ? l : l2;
            this.lastTick = System.currentTimeMillis();
        }

        public String getName() {
            if (this.nameTranslateable && this.name != null) {
                return C01883_LC.translate(this.name, new Object[0]);
            }
            return this.name;
        }

        /* synthetic */ N08336_b(String string, C02444_Vh c02444_Vh, boolean bl, long l, long l2, C06796_dk c06796_dk) {
            this(string, c02444_Vh, bl, l, l2);
        }
    }

    public static class N08335_a {
        @C02746_aBQ
        long id;
        @C02746_aBQ
        long time;
    }

    public static class N08337_c {
        @C02746_aBQ
        long id;
        @C02746_aBQ
        String name;
        @C02746_aBQ
        Map<String, Object> item;
        @C02746_aBQ
        boolean repeating;
        @C02746_aBQ
        long time;
        @C02746_aBQ
        long millis;
        @C02746_aBQ
        long currentTime;
    }
}


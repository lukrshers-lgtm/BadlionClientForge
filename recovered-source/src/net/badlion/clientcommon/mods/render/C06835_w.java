/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.clientcommon.mods.render;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02484_WU;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02514_Wy;
import net.badlion.a.C02538_XV;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C03255_aKw;
import net.badlion.a.C04906_ayU;
import net.badlion.a.C05125_db;
import net.badlion.a.C05210_fG;
import net.badlion.a.C05239_fj;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06836_x;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C07068_t;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public class C06835_w
extends C02615_Yt {
    private static final C02538_XV[] bZE = new C02538_XV[]{C02538_XV.RED, C02538_XV.BLUE, C02538_XV.LIME, C02538_XV.YELLOW, C02538_XV.LIGHT_BLUE, C02538_XV.WHITE, C02538_XV.PINK, C02538_XV.GRAY};
    private static final Logger LOGGER = LogManager.getLogger(C06835_w.class);
    private static final Map<String, N08386_a> bZF = new HashMap<String, N08386_a>();
    private final transient Map<C02484_WU, C02538_XV> bZG = new ConcurrentHashMap<C02484_WU, C02538_XV>();
    private transient String bZH;
    private transient boolean bZI;
    @C02754_aBY(bpX="4.0")
    @C02746_aBQ
    private C02538_XV practiceColor = C02538_XV.CYAN;

    public C06835_w() {
        super(C01883_LC.cW("Bed Colors"), C01883_LC.cW("Changes bed colors depending on teams"), false, C02618_Yw.HYPIXEL);
        this.iconDimension = new C06935_aU(128, 128);
        this.names.addAll(Arrays.asList("Hypixel", "Colored Beds"));
        this.forceNoLiteIcon = true;
        this.setSection(C04906_ayU.cot);
    }

    @Override
    public void init() {
        super.init();
        C06835_w.aTM();
        this.registerEvent(C06391_a.SCORE_BOARD_UPDATE_EVENT);
        this.registerEvent(C06391_a.HYPIXEL_CHANGE_LOCATION);
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.COLOR).a(new C02584_YO[]{new C02654_Zf<C02538_XV>(C01883_LC.b("Practice Color", new Object[0]), this.practiceColor, bZE, c02538_XV -> {
            this.practiceColor = c02538_XV;
        }, c02538_XV -> c02538_XV.getName().toUpperCase(Locale.ROOT).replace("_", " "))});
        return c02585_YP.r(this);
    }

    @Override
    public void reset() {
        this.practiceColor = C02538_XV.CYAN;
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
        Object object;
        Object object2;
        Event event2;
        if (event instanceof C05210_fG) {
            event2 = (C05210_fG)event;
            object2 = ((C05210_fG)event2).ly();
            object = object2.dr(1);
            if (object == null) {
                this.bZI = false;
                C02514_Wy c02514_Wy = object2.es("BForeboard");
                if (c02514_Wy != null) {
                    String string = C02489_WZ.getTextWithoutFormattingCodes(c02514_Wy.getDisplayName());
                    this.bZI = string.equals("BED WARS PRACTICE");
                }
                return;
            }
            String string = C02489_WZ.getTextWithoutFormattingCodes(object.getDisplayName());
            this.bZI = string.equals("BED WARS");
        }
        if (event instanceof C05239_fj) {
            event2 = (C05239_fj)event;
            object2 = ((C05239_fj)event2).kQ();
            if (object2 == null || !Objects.equals("BEDWARS", ((C03255_aKw.N04287_b)object2).bEl())) {
                this.bZH = null;
                return;
            }
            object = ((C03255_aKw.N04287_b)object2).beM();
            if (object == null) {
                return;
            }
            this.bZH = ((String)object).toLowerCase(Locale.ROOT);
        }
        super.onEvent(event);
    }

    public boolean gi(boolean bl) {
        return this.bZI && bl && this.isEnabled();
    }

    @Nullable
    public C02538_XV a(C02484_WU c02484_WU) {
        if ("practice".equals(this.bZH)) {
            return this.practiceColor;
        }
        N08386_a n08386_a = bZF.get(this.bZH);
        if (n08386_a == null) {
            return null;
        }
        C02538_XV c02538_XV = (C02538_XV)((Object)n08386_a.bZJ.get(c02484_WU));
        if (c02538_XV == null) {
            return null;
        }
        this.bZG.put(c02484_WU, c02538_XV);
        return c02538_XV;
    }

    @Nullable
    public C02538_XV a(boolean bl, int n, int n2) {
        if (this.isEnabled() || this.bZH == null || !bl) {
            return null;
        }
        return this.bZG.get(new C02484_WU(n >> 4, n2 >> 4));
    }

    private static void aTM() {
        if (!bZF.isEmpty()) {
            return;
        }
        C07068_t.c("https://assets.badlion.net/mods/bedwarsbedsv2.json", n08665_a -> {
            N08387_b[] n08387_bArray;
            if (!n08665_a.isSuccess()) {
                LOGGER.error("[BedwarsBeds] Loading data response is null: {}", (Object)n08665_a.bAs());
                return;
            }
            for (N08387_b n08387_b : n08387_bArray = (N08387_b[])C05125_db.iQ.fromJson(n08665_a.getContent(), N08387_b[].class)) {
                N08386_a n08386_a = new N08386_a(null);
                int n = 0;
                int n2 = 0;
                C06835_w.a(n08387_b, n2, n08386_a, n);
                for (String string : n08387_b.bZK) {
                    bZF.put(string.toLowerCase(Locale.ROOT), n08386_a);
                }
            }
            LOGGER.info("[BedwarsBeds] Loaded data {}", (Object)bZF.size());
        });
    }

    private static void a(N08387_b n08387_b, int n, N08386_a n08386_a, int n2) {
        while (n < n08387_b.bZL.size()) {
            int n3 = 2;
            Object e2 = n08387_b.bZL.get(n);
            if (e2 instanceof String) {
                n3 = Integer.parseInt((String)e2);
            }
            for (int i = ++n; i < n + n3; i += 2) {
                Object e3 = n08387_b.bZL.get(i);
                Object e4 = n08387_b.bZL.get(i + 1);
                if (!(e3 instanceof Double) || !(e4 instanceof Double)) continue;
                int n4 = ((Double)e3).intValue();
                int n5 = ((Double)e4).intValue();
                n08386_a.bZJ.put(new C02484_WU(n4, n5), bZE[n2]);
            }
            n += n3;
            ++n2;
        }
    }

    private static class N08386_a {
        private final Map<C02484_WU, C02538_XV> bZJ = new HashMap<C02484_WU, C02538_XV>();

        private N08386_a() {
        }

        /* synthetic */ N08386_a(C06836_x c06836_x) {
            this();
        }
    }

    private static class N08387_b {
        @SerializedName(value="map")
        private final List<String> bZK = new ArrayList<String>();
        @SerializedName(value="c")
        private final List<Object> bZL = new ArrayList<Object>();

        private N08387_b() {
        }
    }
}


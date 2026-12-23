/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02363_UF;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04318_anP;
import net.badlion.a.C04364_aoI;
import net.badlion.a.C04569_asB;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04708_aui;
import net.badlion.a.C05097_d;
import net.badlion.a.C05125_db;
import net.badlion.a.C05165_eO;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C07040_co;
import net.badlion.clientcommon.util.C07056_h;
import org.apache.commons.lang3.mutable.MutableInt;
import org.jetbrains.annotations.Nullable;

public class C06507_V
extends C04084_aiu {
    private final transient C04708_aui bFN = new C04708_aui(this);
    private final transient List<N07990_b> bIO = Lists.newArrayList((Object[])new N07990_b[]{new N07990_b("PHOENIX;4", "Your Phoenix Pet saved you from certain death!", () -> {
        C04318_anP c04318_anP = this.aUn();
        if (c04318_anP == null) {
            return 7000L;
        }
        return (long)c04318_anP.aQA() * 7000L / 100L;
    }, () -> 60000L), new N07990_b("BONZO_MASK", "Your Bonzo's Mask saved your life!", () -> 3000L, () -> {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null || c02374_UQ.a(C02363_UF.HEAD).isEmpty()) {
            return 360000L;
        }
        C02444_Vh c02444_Vh = c02374_UQ.a(C02363_UF.HEAD);
        for (String string : c02444_Vh.dB(false)) {
            String string2 = C02489_WZ.getTextWithoutFormattingCodes(string);
            if (!string2.startsWith("Cooldown: ")) continue;
            String string3 = string2.replace("Cooldown: ", "").replace("s", "");
            try {
                return Long.parseLong(string3) * 1000L;
            }
            catch (NumberFormatException numberFormatException) {
            }
        }
        return 360000L;
    }), new N07990_b("SPIRIT_MASK", "Second Wind Activated! Your Spirit Mask saved your life!", () -> 3000L, () -> 30000L)});
    private final transient Map<String, N07990_b> bIP = new HashMap<String, N07990_b>();
    private final transient List<N07990_b> bIQ = Lists.newArrayList((Object[])new N07990_b[]{new N07989_a("PHOENIX;4", 30000L, 2000L), new N07989_a("BONZO_MASK", 173000L, -1L), new N07989_a("SPIRIT_MASK", -1L, -1L)});
    private transient int adj = 0;

    public C06507_V() {
        super("Invincibility Timer", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C05097_d(C05521_l.TOP_RIGHT, 0.6594f, 0.375f, 1.0f));
        for (N07990_b n07990_b : this.bIO) {
            this.bIP.put(n07990_b.getId(), n07990_b);
        }
    }

    @Override
    public void init() {
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.CHAT_RECEIVED);
        this.registerEvent(C06391_a.TICK_EVENT);
        super.init();
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = this.getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.invinciblilityHud.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showAbilityCooldownTimer.setValue(false);
        super.setDisabled();
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof C05206_fC) {
            boolean bl = C05125_db.getInstance().fD().isOpen();
            this.eF(bl);
        } else if (event instanceof C05223_fT) {
            ++this.adj;
            if (this.adj >= 20) {
                this.adj = 0;
                this.update();
            }
        } else if (event instanceof C05165_eO) {
            this.e((C05165_eO)event);
        }
    }

    private void update() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        if (!C04083_ait.aCw()) {
            return;
        }
        for (N07990_b object2 : this.bIO) {
            if (object2.aUw() || object2.aUx()) continue;
            object2.fP(false);
        }
        C04318_anP c04318_anP = this.aUn();
        if (c04318_anP != null) {
            this.iS("PHOENIX;4").fP(true);
        }
        ArrayList<C02444_Vh> arrayList = new ArrayList<C02444_Vh>();
        arrayList.addAll(c02374_UQ.YN().getContents());
        arrayList.addAll(c02374_UQ.YN().abl());
        for (C02444_Vh c02444_Vh : arrayList) {
            String string = C04569_asB.ad(c02444_Vh);
            if (("BONZO_MASK".equals(string) || "STARRED_BONZO_MASK".equals(string)) && C04617_asx.isInDungeon()) {
                this.iS("BONZO_MASK").fP(true);
            }
            if (!"SPIRIT_MASK".equals(string) && !"STARRED_SPIRIT_MASK".equals(string)) continue;
            this.iS("SPIRIT_MASK").fP(true);
        }
    }

    private C04318_anP aUn() {
        C04318_anP c04318_anP = C04083_ait.bhK.aQg().orElse(null);
        if (c04318_anP != null && c04318_anP.aQC().gS("PHEONIX")) {
            return c04318_anP;
        }
        if (C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().invinciblilityHudPheonixPetOnlyWhenEquipped.isTrue()) {
            return null;
        }
        for (C04318_anP c04318_anP2 : C04083_ait.bhK.aQh()) {
            if (c04318_anP2.aQC().gS("PHOENIX")) continue;
            return c04318_anP2;
        }
        return null;
    }

    @Override
    public void eF(boolean bl) {
        List list = bl ? this.bIQ.stream().filter(N07990_b::asg).collect(Collectors.toList()) : this.bIO.stream().filter(N07990_b::asg).collect(Collectors.toList());
        if (list.isEmpty()) {
            return;
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        int n = 0;
        for (N07990_b n07990_b : list) {
            int n2;
            int n3;
            Object object = (Object)((Object)C02489_WZ.GREEN) + "READY!";
            if (n07990_b.aUw()) {
                object = (Object)((Object)C02489_WZ.YELLOW) + C04569_asB.an(n07990_b.aUu());
            } else if (n07990_b.aUx()) {
                object = (Object)((Object)C02489_WZ.RED) + C04569_asB.an(n07990_b.aUv()) + " CD!";
            }
            if ((n3 = (14 + (n2 = c04083_ait.fancyFont.isTrue() ? C05125_db.badlionFontRenderer.a((String)object, 15.0f, C07056_h.N08647_a.TEXT) : C05125_db.minecraft.UP().cq((String)object))) * 2) <= n) continue;
            n = n3;
        }
        int n4 = list.size() * 22 + 2;
        this.bn(n, n4);
        this.bFN.c(0.0f, 0.0f, n, n4, this.graphicModeSettings.jg());
        int n5 = 0;
        for (N07990_b n07990_b : list) {
            String string = (Object)((Object)C02489_WZ.GREEN) + "READY!";
            if (n07990_b.aUw()) {
                string = (Object)((Object)C02489_WZ.YELLOW) + C04569_asB.an(n07990_b.aUu());
            } else if (n07990_b.aUx()) {
                string = (Object)((Object)C02489_WZ.RED) + C04569_asB.an(n07990_b.aUv()) + " CD!";
            }
            C02444_Vh c02444_Vh = n07990_b.getItem();
            if (c02444_Vh != null) {
                C05125_db.iW.aet();
                C05125_db.iW.y(1.5, 1.5, 1.0);
                this.a(c02444_Vh, 0, (int)((double)n5 / 1.5));
                C05125_db.iW.aeu();
            }
            this.a(n07990_b.aUy(), 11.0f, (float)n5 / 2.0f + (float)(c04083_ait.fancyFont.isTrue() ? 0 : 2), string, new C02797_aCO(-1));
            n5 += 22;
        }
        this.aEa();
    }

    private void e(C05165_eO c05165_eO) {
        if (!this.isEnabled()) {
            return;
        }
        String string = C02489_WZ.getTextWithoutFormattingCodes(c05165_eO.kE().ajp());
        for (N07990_b n07990_b : this.bIO) {
            n07990_b.hB(string);
        }
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Invincibility HUD", new Object[0]);
    }

    private N07990_b iS(String string) {
        return this.bIP.get(string);
    }

    private static class N07989_a
    extends N07990_b {
        private final long bIR;
        private final long bIS;

        public N07989_a(String string, long l, long l2) {
            super(string, null, null, null);
            this.fP(true);
            this.bIR = l;
            this.bIS = l2;
        }

        @Override
        public long aUu() {
            return this.bIS;
        }

        @Override
        public long aUv() {
            return this.bIR;
        }
    }

    private static class N07990_b {
        private final String bIT;
        private final String bIU;
        private final C07040_co<Long> bIV;
        private final C07040_co<Long> bIW;
        private final MutableInt bIX = new MutableInt(-1);
        private boolean bIY = false;
        private long bIZ = 0L;
        private long bJa = 0L;
        private long bJb = 0L;

        public N07990_b(String string, String string2, C07040_co<Long> c07040_co, C07040_co<Long> c07040_co2) {
            this.bIT = string;
            this.bIU = string2;
            this.bIV = c07040_co;
            this.bIW = c07040_co2;
        }

        public void hB(String string) {
            if (this.bIU.equals(string.replace("\u269a ", ""))) {
                this.bIZ = System.currentTimeMillis();
                this.bJb = this.bIW.get();
                this.bJa = this.bIV.get();
            }
        }

        public long aUu() {
            long l = System.currentTimeMillis() - this.bIZ;
            return this.bJa - l;
        }

        public boolean aUw() {
            return this.aUu() > 0L;
        }

        public long aUv() {
            long l = System.currentTimeMillis() - this.bIZ;
            return this.bJb - l;
        }

        public boolean aUx() {
            return this.aUv() > 0L;
        }

        @Nullable
        public C02444_Vh getItem() {
            C04364_aoI c04364_aoI = C04083_ait.bhy.aFL().get(this.bIT);
            if (c04364_aoI == null) {
                return null;
            }
            return c04364_aoI.BB();
        }

        public boolean asg() {
            if (!this.aUx() && C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().invinciblilityHudHideWhenReady.isTrue()) {
                return false;
            }
            return this.bIY;
        }

        public void fP(boolean bl) {
            this.bIY = bl;
        }

        public String getId() {
            return this.bIT;
        }

        public MutableInt aUy() {
            return this.bIX;
        }
    }
}


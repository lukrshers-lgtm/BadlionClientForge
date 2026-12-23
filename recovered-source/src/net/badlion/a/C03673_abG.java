/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.a;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02668_Zt;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03255_aKw;
import net.badlion.a.C03674_abH;
import net.badlion.a.C03675_abI;
import net.badlion.a.C03676_abJ;
import net.badlion.a.C03677_abK;
import net.badlion.a.C03678_abL;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05265_gI;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06935_aU;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

public class C03673_abG
extends C02615_Yt {
    private static final C02555_Xm.N03443_c aUX = new C03674_abH();
    private static final C02797_aCO DEFAULT_COLOR = new C02797_aCO(Integer.MIN_VALUE);
    @C02746_aBQ
    private C02797_aCO backgroundColor = new C02797_aCO(Integer.MIN_VALUE);
    @C02754_aBY(bpX="3.7")
    @C02746_aBQ
    private C02797_aCO borderColor = new C02797_aCO(Integer.MIN_VALUE, false);
    @C02754_aBY(bpX="3.7")
    @C02746_aBQ
    private MutableDouble borderWidth = new MutableDouble(1.0);
    @C02746_aBQ
    private C02797_aCO rowColor = new C02797_aCO(0x20FFFFFF);
    @C02746_aBQ
    private MutableBoolean moveSelfToTop = new MutableBoolean(false);
    @C02746_aBQ
    private N04752_a scale = N04752_a.AUTO;
    @C02746_aBQ
    private MutableBoolean badlionFont = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.12")
    private MutableBoolean vanillaFont = new MutableBoolean(false);
    @C02746_aBQ
    private MutableBoolean disableHeader = new MutableBoolean(false);
    @C02746_aBQ
    private MutableBoolean disableFooter = new MutableBoolean(false);
    @C02746_aBQ
    private MutableBoolean disablePlayerHeads = new MutableBoolean(false);
    @C02746_aBQ
    private MutableBoolean showPingNumbers = new MutableBoolean(true);
    @C02746_aBQ
    private MutableBoolean hidePing = new MutableBoolean(false);
    @C02746_aBQ
    private MutableBoolean dynamicPingColor = new MutableBoolean(true);
    @C02746_aBQ
    private MutableBoolean showBlcIcons = new MutableBoolean(true);
    @C02746_aBQ
    private N04753_b blcIconPosition = N04753_b.BEFORE_PING;
    @C02746_aBQ
    private MutableBoolean namesTextShadow = new MutableBoolean(true);
    @C02746_aBQ
    private MutableBoolean pingTextShadow = new MutableBoolean(true);
    @C02746_aBQ
    private MutableBoolean headerFooterTextShadow = new MutableBoolean(true);
    @C02746_aBQ
    private MutableBoolean removeGuildTags = new MutableBoolean(false);
    @C02746_aBQ
    private MutableBoolean removeNPCs = new MutableBoolean(false);
    @C02746_aBQ
    private C02797_aCO nameHighlightColor = new C02797_aCO(1895790198, false);
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    private MutableBoolean roundedCorners = new MutableBoolean(false);

    public C03673_abG() {
        super(C01883_LC.cW("Tab"), C01883_LC.cW("Customize your player (tab) list"), true, new C02618_Yw[0]);
        this.iconDimension = new C06935_aU(286, 110);
        this.names.add("Player List");
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.RENDER_GAME);
        super.init();
    }

    @Override
    public void reset() {
        this.backgroundColor.setColor(Integer.MIN_VALUE);
        this.backgroundColor.d(C02797_aCO.N03726_a.STATIC);
        this.backgroundColor.setEnabled(true);
        this.borderColor.setColor(Integer.MIN_VALUE);
        this.borderColor.d(C02797_aCO.N03726_a.STATIC);
        this.borderColor.setEnabled(false);
        this.borderWidth.setValue(1.0);
        this.rowColor.setColor(0x20FFFFFF);
        this.rowColor.setEnabled(true);
        this.rowColor.d(C02797_aCO.N03726_a.STATIC);
        this.moveSelfToTop.setValue(false);
        this.scale = N04752_a.AUTO;
        this.badlionFont.setValue(false);
        this.vanillaFont.setValue(false);
        this.disableHeader.setValue(false);
        this.disableFooter.setValue(false);
        this.disablePlayerHeads.setValue(false);
        this.showPingNumbers.setValue(true);
        this.hidePing.setValue(false);
        this.dynamicPingColor.setValue(true);
        this.showBlcIcons.setValue(true);
        this.blcIconPosition = N04753_b.BEFORE_PING;
        this.namesTextShadow.setValue(true);
        this.pingTextShadow.setValue(true);
        this.headerFooterTextShadow.setValue(true);
        this.nameHighlightColor.setColor(1895790198);
        this.nameHighlightColor.setEnabled(false);
        this.nameHighlightColor.d(C02797_aCO.N03726_a.STATIC);
        this.removeGuildTags.setValue(false);
        this.removeNPCs.setValue(false);
        this.roundedCorners.setValue(false);
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
        if (this.isEnabled() && event instanceof C05206_fC) {
            this.backgroundColor.awr();
            this.borderColor.awr();
            this.nameHighlightColor.awr();
            this.rowColor.awr();
        }
        super.onEvent(event);
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        if (C05125_db.getInstance().fr() != C02749_aBT.v1_7) {
            c02585_YP.a(C02580_YK.GENERAL).a(new C02657_Zi(C01883_LC.b("Disable Header", new Object[0]), this.disableHeader), new C02657_Zi(C01883_LC.b("Disable Footer", new Object[0]), this.disableFooter), new C02657_Zi(C01883_LC.b("Disable Player Heads", new Object[0]), this.disablePlayerHeads), new C02657_Zi(C01883_LC.b("Header & Footer Text Shadow", new Object[0]), this.headerFooterTextShadow));
        }
        c02585_YP.a(C02580_YK.GENERAL).a(new C02657_Zi(C01883_LC.b("Show Ping Numbers", new Object[0]), this.showPingNumbers), new C02657_Zi(C01883_LC.b("Hide Ping", new Object[0]), this.hidePing), new C02657_Zi(C01883_LC.b("Dynamic Ping Color", new Object[0]), this.dynamicPingColor), new C02657_Zi(C01883_LC.b("Name Text Shadow", new Object[0]), this.namesTextShadow), new C02657_Zi(C01883_LC.b("Ping Text Shadow", new Object[0]), this.pingTextShadow), new C02657_Zi(C01883_LC.b("Badlion Font", new Object[0]), this.badlionFont), new C02657_Zi(C01883_LC.b("Vanilla Font", new Object[0]), this.vanillaFont), new C02657_Zi(C01883_LC.b("Move Self To Top", new Object[0]), this.moveSelfToTop), new C02661_Zm(C01883_LC.b("Border Width", new Object[0]), this.borderWidth, 1.0f, 10.0f, 1.0f), new C02657_Zi(C01883_LC.b("Show BLC Icons", new Object[0]), this.showBlcIcons), new C02654_Zf<N04753_b>(C01883_LC.b("BLC Icon Position", new Object[0]), this.blcIconPosition, N04753_b.values(), new C03675_abI(this), new C03676_abJ(this)), new C02654_Zf<N04752_a>(C01883_LC.b("Scale", new Object[0]), this.scale, N04752_a.values(), new C03677_abK(this), new C03678_abL(this)), new C02657_Zi(C01883_LC.b("Rounded Corners", new Object[0]), this.roundedCorners));
        c02585_YP.a(C02580_YK.COLOR).a(new C02668_Zt(C01883_LC.b("Background", new Object[0]), this.backgroundColor).aoL(), new C02668_Zt(C01883_LC.b("Border", new Object[0]), this.borderColor).aoL(), new C02668_Zt(C01883_LC.b("Rows", new Object[0]), this.rowColor).aoL(), new C02668_Zt(C01883_LC.b("Highlight Own Name", new Object[0]), this.nameHighlightColor).aoL());
        if (C05125_db.getInstance().fr() != C02749_aBT.v1_7) {
            c02585_YP.fg(C01883_LC.b("Hypixel", new Object[0])).a(new C02657_Zi(C01883_LC.b("Remove Guild Tags (Hypixel)", new Object[0]), this.removeGuildTags), new C02657_Zi(C01883_LC.b("Remove NPCs (Hypixel)", new Object[0]), this.removeNPCs));
        }
        return c02585_YP.r(this);
    }

    public String fr(String string) {
        String string2;
        String string3;
        int n;
        C03255_aKw.N04287_b n04287_b = C05125_db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().bEc();
        if (this.arX() && n04287_b != null && n04287_b.getServer().contains("lobby") && (n = (string3 = C02489_WZ.stripColorCodesIncludingInvalid(string)).lastIndexOf(" ") + 1) != 0 && (string2 = string3.substring(n)).length() >= 3 && string2.charAt(0) == '[' && string2.charAt(string2.length() - 1) == ']') {
            string = string.substring(0, string.lastIndexOf(" "));
        }
        return string;
    }

    public int J(List<String> list) {
        int n = 0;
        boolean bl = false;
        for (String string : list) {
            String string2;
            if (n != 0 && (string2 = string.replace(" ", "")).length() >= 3 && string2.charAt(0) == '[' && string2.charAt(string2.length() - 1) == ']') {
                bl = true;
                break;
            }
            ++n;
        }
        return bl ? n : -1;
    }

    public boolean g(UUID uUID, String string) {
        if (!C05125_db.getInstance().fr().is1_19_3AndUp() && !C04617_asx.isOnSkyblock() && uUID.version() == 2) {
            return false;
        }
        C03255_aKw.N04287_b n04287_b = C05125_db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().bEc();
        return n04287_b == null || !string.contains("\u00a78") || !string.contains("[NPC]");
    }

    public boolean b(UUID uUID, C02555_Xm c02555_Xm) {
        if (!C05125_db.getInstance().fr().is1_19_3AndUp() && !C04617_asx.isOnSkyblock() && uUID.version() == 2) {
            return false;
        }
        C03255_aKw.N04287_b n04287_b = C05125_db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().bEc();
        return n04287_b == null || c02555_Xm.a(aUX, true);
    }

    public boolean r(int n, int n2, int n3, int n4) {
        if (this.asb() && (this.arM() || this.arN())) {
            float f2 = this.arM() ? 4.0f : 0.0f;
            float f3 = this.arN() ? 4.0f : 0.0f;
            C05265_gI.b(n, n2, n3, n4, f2, f3, f2, f3, this.backgroundColor);
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            return false;
        }
        return true;
    }

    public int arC() {
        return this.isEnabled() ? this.backgroundColor.brd() : Integer.MIN_VALUE;
    }

    public C02797_aCO arD() {
        return this.isEnabled() ? this.backgroundColor : DEFAULT_COLOR;
    }

    public C02797_aCO arE() {
        return this.borderColor;
    }

    public MutableDouble arF() {
        return this.borderWidth;
    }

    public int arG() {
        return this.isEnabled() ? this.rowColor.brd() : 0x20FFFFFF;
    }

    public boolean arH() {
        return this.isEnabled() && !this.rowColor.isEnabled();
    }

    public boolean arI() {
        return this.isEnabled() && this.moveSelfToTop.isTrue();
    }

    public N04752_a arJ() {
        return this.isEnabled() ? this.scale : N04752_a.AUTO;
    }

    public boolean arK() {
        return this.isEnabled() && this.badlionFont.isTrue();
    }

    public boolean arL() {
        return this.isEnabled() && this.vanillaFont.isTrue();
    }

    public boolean arM() {
        return this.isEnabled() && this.disableHeader.isTrue();
    }

    public boolean arN() {
        return this.isEnabled() && this.disableFooter.isTrue();
    }

    public boolean arO() {
        return this.isEnabled() && this.disablePlayerHeads.isTrue();
    }

    public boolean arP() {
        return this.isEnabled() && this.showPingNumbers.isTrue();
    }

    public boolean arQ() {
        return this.isEnabled() && this.hidePing.isTrue();
    }

    public boolean arR() {
        return this.isEnabled() && this.dynamicPingColor.isTrue();
    }

    public boolean arS() {
        return this.isEnabled() && this.showBlcIcons.isTrue();
    }

    public N04753_b arT() {
        return this.blcIconPosition;
    }

    public boolean arU() {
        return !this.isEnabled() || this.namesTextShadow.isTrue();
    }

    public boolean arV() {
        return !this.isEnabled() || this.pingTextShadow.isTrue();
    }

    public boolean arW() {
        return !this.isEnabled() || this.headerFooterTextShadow.isTrue();
    }

    public boolean arX() {
        return this.isEnabled() && this.removeGuildTags.isTrue();
    }

    public boolean arY() {
        return this.isEnabled() && this.removeNPCs.isTrue();
    }

    public boolean arZ() {
        return this.isEnabled() && this.nameHighlightColor.isEnabled();
    }

    public int asa() {
        return this.nameHighlightColor.brd();
    }

    public boolean asb() {
        return this.isEnabled() && this.roundedCorners.getValue() != false;
    }

    static /* synthetic */ N04753_b a(C03673_abG c03673_abG, N04753_b n04753_b) {
        c03673_abG.blcIconPosition = n04753_b;
        return c03673_abG.blcIconPosition;
    }

    static /* synthetic */ N04752_a a(C03673_abG c03673_abG, N04752_a n04752_a) {
        c03673_abG.scale = n04752_a;
        return c03673_abG.scale;
    }

    public static enum N04752_a {
        SMALL("Small", 1),
        NORMAL("Normal", 2),
        LARGE("Large", 3),
        EXTRA_LARGE("Extra Large", 4),
        AUTO("Auto (Vanilla)", 0);

        private final String niceName;
        private final int scaleSetting;

        private N04752_a(String string2, int n2) {
            this.niceName = string2;
            this.scaleSetting = n2;
        }

        public int getScaleFactor() {
            int n;
            int n2 = this.scaleSetting;
            if (n2 == 0) {
                n2 = 1000;
            }
            double d2 = C05125_db.minecraft.UI();
            double d3 = C05125_db.minecraft.UJ();
            for (n = 1; n < n2 && d2 / (double)(n + 1) >= 320.0 && d3 / (double)(n + 1) >= 240.0; ++n) {
            }
            if (C05125_db.minecraft.isUnicode() && n % 2 != 0 && n != 1) {
                --n;
            }
            return n;
        }

        public String toString() {
            return C01883_LC.translate(this.niceName, new Object[0]);
        }

        static /* synthetic */ String access$300(N04752_a n04752_a) {
            return n04752_a.niceName;
        }
    }

    public static enum N04753_b {
        BEFORE_HEAD("Head"),
        BEFORE_HEAD_COMPACT("Head (Compact)"),
        BEFORE_PING("Ping");

        private final String niceName;

        private N04753_b(String string2) {
            this.niceName = string2;
        }

        public String toString() {
            return C01883_LC.translate(this.niceName, new Object[0]);
        }

        static /* synthetic */ String access$100(N04753_b n04753_b) {
            return n04753_b.niceName;
        }
    }
}


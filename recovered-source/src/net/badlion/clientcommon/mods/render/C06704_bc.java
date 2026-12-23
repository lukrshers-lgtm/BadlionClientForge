/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonPrimitive
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.clientcommon.mods.render;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02457_Vu;
import net.badlion.a.C02514_Wy;
import net.badlion.a.C02515_Wz;
import net.badlion.a.C02568_Xz;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02617_Yv;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02898_aEJ;
import net.badlion.a.C03906_afb;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04906_ayU;
import net.badlion.a.C05125_db;
import net.badlion.a.C05228_fY;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06604_I;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.mods.render.C06705_bd;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C07038_cm;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C06704_bc
extends C06681_bF {
    @C02746_aBQ
    private final MutableBoolean showSelf = new MutableBoolean(true);
    @C02746_aBQ
    private String displayValue = "Level";
    @C02746_aBQ
    private final List<String> displayValues = new ArrayList<String>();
    @C02746_aBQ
    private final C02797_aCO prefixModColor = new C02797_aCO(-11141121);
    @C02746_aBQ
    private final C02797_aCO suffixModColor = new C02797_aCO(-171);
    @C02746_aBQ
    @Deprecated
    private final C06604_I.N08123_e prefixColor = C06604_I.N08123_e.AQUA;
    @C02746_aBQ
    @Deprecated
    private final C06604_I.N08123_e suffixColor = C06604_I.N08123_e.YELLOW;
    private final transient C02797_aCO backgroundColor = new C02797_aCO(0x40000000);

    public C06704_bc() {
        super(C01883_LC.cW("LevelHead"), C01883_LC.cW("Display Hypixel player levels above their heads"), false, C02618_Yw.HYPIXEL);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991279-LevelHead-Mod");
        this.names.add("Hypixel");
        this.addModCredits(new C02617_Yv(C01883_LC.cW("Created by Sk1er")).a(C02617_Yv.N03516_a.TWITTER, "https://twitter.com/Sk1er_").a(C02617_Yv.N03516_a.YOUTUBE, "https://www.youtube.com/channel/UCupmKYprhkHcb5DJyRgA3zw"));
        this.iconDimension = new C06935_aU(66, 80);
        this.forceNoLiteIcon = true;
        this.setSection(C04906_ayU.cos);
    }

    @Override
    public void init() {
        if (!this.displayValues.contains("Level")) {
            this.displayValues.add("Level");
        }
        this.registerEvent(C06391_a.WORLD_RENDER);
        super.init();
    }

    @Override
    public void reset() {
        this.showSelf.setValue(true);
        this.displayValue = "Level";
        this.prefixModColor.setColor(-11141121);
        this.prefixModColor.d(C02797_aCO.N03726_a.STATIC);
        this.suffixModColor.setColor(-171);
        this.suffixModColor.d(C02797_aCO.N03726_a.STATIC);
        super.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02657_Zi(C01883_LC.b("Show in F5", new Object[0]), this.showSelf), C05125_db.eX() ? null : new C02657_Zi(C01883_LC.b("Badlion Font", new Object[0]), this.graphicModeSettings.iG()), new C02654_Zf<String>(C01883_LC.b("Value", new Object[0]), this.displayValue, new String[]{"Level", "Bedwars Level", "Karma", "Achievement Points", "Friends", "Quests", "Wins", "Total Coins", "Total Kills", "Guild", "Guild Level"}, new C06705_bd(this)));
        c02585_YP.a(C02580_YK.COLOR).a(new C02659_Zk(C01883_LC.b("Prefix Color", new Object[0]), this.prefixModColor).aoL(), new C02659_Zk(C01883_LC.b("Suffix Color", new Object[0]), this.suffixModColor).aoL());
        return c02585_YP.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05228_fY) {
            this.suffixModColor.awr();
            this.prefixModColor.awr();
        }
        super.onEvent(event);
    }

    public boolean beY() {
        return C05125_db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atB();
    }

    private Pair<String, String> C(UUID uUID) {
        Object object;
        C02807_aCY c02807_aCY = C05125_db.getInstance().eY();
        JsonObject jsonObject = c02807_aCY.bsc().get(uUID);
        if (jsonObject == null) {
            C05125_db.getInstance().fH().LQ().addPlayer(uUID);
            return null;
        }
        String string = this.displayValue;
        JsonElement jsonElement = jsonObject.get(string);
        if (jsonElement == null) {
            string = "Level";
            jsonElement = jsonObject.get(string);
        }
        if (jsonElement == null) {
            return null;
        }
        if (jsonElement.isJsonPrimitive()) {
            JsonPrimitive jsonPrimitive = jsonElement.getAsJsonPrimitive();
            if (jsonPrimitive.isString()) {
                object = jsonPrimitive.getAsString();
            } else if (jsonPrimitive.isBoolean()) {
                object = jsonPrimitive.getAsBoolean() ? "True" : "False";
            } else if (jsonPrimitive.isNumber()) {
                double d2;
                object = jsonPrimitive.getAsNumber();
                if (string.equals("Guild Level") && (d2 = jsonPrimitive.getAsDouble()) != (double)((long)d2)) {
                    return Pair.of(string, C07038_cm.format(d2));
                }
            } else {
                object = "ERROR";
            }
        } else {
            object = jsonElement.isJsonNull() ? "NONE" : "ERROR";
        }
        return Pair.of(string, String.valueOf(object));
    }

    public void a(C02374_UQ c02374_UQ, float f2) {
        this.a(c02374_UQ, f2, C06920_aF.cGe.y << 16 | C06920_aF.cGe.x);
    }

    public void a(C02374_UQ c02374_UQ, float f2, int n) {
        if (C05125_db.minecraft.getGameSettings().isHideGUI()) {
            return;
        }
        Pair<String, String> pair = this.q(c02374_UQ);
        Pair<String, String> pair2 = C03906_afb.awW().g(c02374_UQ);
        if (pair == null && pair2 == null) {
            return;
        }
        if (!c02374_UQ.dA(true) || !c02374_UQ.Za() || c02374_UQ.lL()) {
            return;
        }
        for (C02568_Xz c02568_Xz : c02374_UQ.YR()) {
            if (c02568_Xz.ajZ() != 14) continue;
            return;
        }
        double d2 = c02374_UQ.Xy() + (c02374_UQ.lO() - c02374_UQ.Xy()) * (double)f2 - C05125_db.minecraft.getRenderManager().act();
        double d3 = c02374_UQ.Xz() + (c02374_UQ.lP() - c02374_UQ.Xz()) * (double)f2 - C05125_db.minecraft.getRenderManager().acu();
        double d4 = c02374_UQ.XA() + (c02374_UQ.lQ() - c02374_UQ.XA()) * (double)f2 - C05125_db.minecraft.getRenderManager().acv();
        double d5 = c02374_UQ.f(C05125_db.minecraft.Vk());
        if (d5 < 4096.0) {
            boolean bl;
            float f3 = 1.0f;
            if (C04083_ait.s(c02374_UQ)) {
                f3 = C04083_ait.t(c02374_UQ);
            }
            double d6 = (double)(c02374_UQ.getHeight() * f3) + 0.5 + 0.3;
            C02515_Wz c02515_Wz = c02374_UQ.Zc();
            C02514_Wy c02514_Wy = c02515_Wz.dr(2);
            boolean bl2 = bl = c02514_Wy != null && d5 < 100.0;
            if (bl) {
                d6 += 0.25;
            }
            d6 += C05125_db.getInstance().eY().ai(c02374_UQ);
            C03906_afb c03906_afb = C05125_db.getInstance().getWrapper().getActiveModProfile().getNameTags();
            boolean bl3 = c02374_UQ.WM().equals(C05125_db.minecraft.lT().getPlayerUUID());
            if (bl3 && !c03906_afb.awF()) {
                d6 -= 0.29;
                if (bl) {
                    d6 -= 0.25;
                }
                d6 -= C02898_aEJ.a(c02374_UQ, 0.0);
            }
            if (pair != null) {
                C06704_bc.a(pair.getA() + ": ", pair.getB(), d2, d3 + d6, d4, this.prefixModColor, this.suffixModColor, c03906_afb.isEnabled() ? c03906_afb.Ic() : this.backgroundColor, this.graphicModeSettings.iG().getValue(), c03906_afb.awI(), n);
                d6 += 0.25;
            }
            if (pair2 != null) {
                C06704_bc.a(pair2.getA(), pair2.getB(), d2, d3 + d6, d4, c03906_afb.awT(), C02797_aCO.afV, c03906_afb.Ic(), c03906_afb.isBadlionFont(), c03906_afb.awI(), n);
            }
        }
    }

    private Pair<String, String> q(C02374_UQ c02374_UQ) {
        if (!this.isEnabled() || !this.beY()) {
            return null;
        }
        if (c02374_UQ.WM().equals(C05125_db.minecraft.lT().getPlayerUUID()) && !this.showSelf.isTrue()) {
            return null;
        }
        return this.C(c02374_UQ.WM());
    }

    private static void a(String string, String string2, double d2, double d3, double d4, C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, C02797_aCO c02797_aCO3, boolean bl, boolean bl2, int n) {
        C02457_Vu c02457_Vu = C05125_db.minecraft.UP();
        C05125_db.iW.aet();
        C02749_aBT c02749_aBT = C05125_db.getInstance().fr();
        C02898_aEJ.a(d2, d3, d4, c02749_aBT);
        C05125_db.iW.adX();
        C05125_db.iW.dM(false);
        C05125_db.iW.adY();
        C05125_db.iW.aea();
        C05125_db.iW.n(770, 771, 1, 0);
        String string3 = string2;
        string2 = string + string3;
        int n2 = c02457_Vu.cq(string2) / 2;
        if (bl) {
            C06704_bc.a(c02797_aCO3, c02797_aCO, c02797_aCO2, string, string3, bl2, n);
        } else {
            C05125_db.iY.a(-n2 - 1, -1, n2 + 1, 8, c02797_aCO3);
            C06704_bc.a(c02457_Vu, string, -n2, c02797_aCO, bl2, n);
            C06704_bc.a(c02457_Vu, string3, -(n2 - c02457_Vu.cq(string)), c02797_aCO2, bl2, n);
        }
        if (!C05125_db.getInstance().fr().is1_16()) {
            C05125_db.iW.adW();
        }
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.aeu();
    }

    private static void a(C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, C02797_aCO c02797_aCO3, String string, String string2, boolean bl, int n) {
        float f2 = 10.0f;
        float f3 = 8.0f * f2;
        float f4 = C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, f3, string) / f2;
        float f5 = C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, f3, string2) / f2;
        float f6 = f4 + f5;
        int n2 = (int)f6 / 2;
        C05125_db.iY.a(-n2 - 2, -1, n2 + 1, 8, c02797_aCO);
        float f7 = f6 + 2.0f;
        float f8 = f6 / 2.0f;
        float f9 = f7 / 2.0f;
        float f10 = (f7 - (float)((int)f7)) / 2.0f;
        C05125_db.iW.s(f10 - f9 - 1.0f, -1.0f, 0.0f);
        float f11 = f9 - f8;
        C05125_db.iW.s(f11 - f10, 0.0f, 0.0f);
        C05125_db.iW.r(1.0f / f2, 1.0f / f2, 1.0f);
        C02457_Vu c02457_Vu = C05125_db.minecraft.UP();
        c02457_Vu.dD(true);
        C05125_db.iW.adZ();
        C05125_db.iW.dM(true);
        C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 0.0f, 0.0f, f3, string, c02797_aCO2, bl);
        C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, (float)((int)f4 * (int)f2), 0.0f, f3, string2, c02797_aCO3, bl);
        c02457_Vu.dD(false);
    }

    private static void a(C02457_Vu c02457_Vu, String string, int n, C02797_aCO c02797_aCO, boolean bl, int n2) {
        C05125_db.iW.adZ();
        C05125_db.iW.dM(true);
        c02457_Vu.dD(true);
        c02457_Vu.a(string, (float)n, 0.0f, c02797_aCO.brd(), bl, n2);
        c02457_Vu.dD(false);
    }

    public boolean beZ() {
        return this.isEnabled() && this.showSelf.booleanValue();
    }

    static /* synthetic */ String a(C06704_bc c06704_bc, String string) {
        c06704_bc.displayValue = string;
        return c06704_bc.displayValue;
    }
}


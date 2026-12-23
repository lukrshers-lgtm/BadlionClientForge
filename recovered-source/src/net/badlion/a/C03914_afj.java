/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02617_Yv;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02641_ZS;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04116_ajZ;
import net.badlion.a.C05295_gm;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06935_aU;
import org.apache.commons.lang3.mutable.MutableBoolean;

@Deprecated
public class C03914_afj
extends C02615_Yt {
    public final transient List<String> baZ;
    @C02746_aBQ
    public MutableBoolean jungleAxeTreecapitatorIndicator = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean itemCollectionLog = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean auctionHouse = new MutableBoolean(false);
    @C02746_aBQ
    public Map<String, Set<C04116_ajZ>> profileEnabledChallenges = new HashMap<String, Set<C04116_ajZ>>();
    @C02746_aBQ
    public Map<String, Set<String>> profileUnlockedItems = new HashMap<String, Set<String>>();
    @C02746_aBQ
    public C02797_aCO jungleAxeAOEIndicatorColor = new C02797_aCO(-2147418128);
    @C02746_aBQ
    private C05295_gm activateAuctionHouse = new C05295_gm(C02565_Xw.N03455_a.KEY_I, false, false, false);
    @C02746_aBQ
    private C02565_Xw.N03455_a activateKey = C02565_Xw.N03455_a.KEY_I;
    @C02746_aBQ
    public MutableBoolean useCustomEnchantColors = new MutableBoolean(false);
    @C02746_aBQ
    public C02797_aCO defaultEnchantColor = new C02797_aCO(-11184641);
    @C02746_aBQ
    public C02797_aCO globalMaxColor = new C02797_aCO(this.defaultEnchantColor.Ay());
    @C02746_aBQ
    public C02797_aCO globalColor = new C02797_aCO(this.defaultEnchantColor.Ay());

    public C03914_afj() {
        super(C01883_LC.cW("NotEnoughUpdates"), C01883_LC.cW("More useful mods for Hypixel Skyblock"), false, new C02618_Yw[0]);
        this.iconDimension = new C06935_aU(64, 86);
        this.addModCredits(new C02617_Yv(C01883_LC.cW("Created by Moulberry")).a(C02617_Yv.N03516_a.YOUTUBE, "https://www.youtube.com/channel/UCPh-OKmRSS3IQi9p6YppLcw").a(C02617_Yv.N03516_a.TWITTER, "https://twitter.com/moulberry"));
        this.baZ = Arrays.asList("custom", "ultimate");
        this.setShowInModslist(false);
    }

    @Override
    public void init() {
        super.init();
        this.setEnabled(false);
    }

    @Override
    public void reset() {
        this.jungleAxeTreecapitatorIndicator.setValue(false);
        this.itemCollectionLog.setValue(false);
        this.profileEnabledChallenges.clear();
        this.profileUnlockedItems.clear();
        this.jungleAxeAOEIndicatorColor.setColor(-2147418128);
        this.activateAuctionHouse.reset();
        this.useCustomEnchantColors.setValue(false);
        this.defaultEnchantColor = new C02797_aCO(-11184641);
        this.globalMaxColor = new C02797_aCO(this.defaultEnchantColor.Ay());
        this.globalColor = new C02797_aCO(this.defaultEnchantColor.Ay());
        this.refreshSettingsPage();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        return new LinkedHashMap();
    }

    public static class N05022_a
    implements C02641_ZS {
        @Override
        public JsonObject j(JsonObject jsonObject) {
            if (!jsonObject.has("notEnoughUpdates") || !jsonObject.has("skyblockAddons")) {
                return jsonObject;
            }
            JsonObject jsonObject2 = jsonObject.getAsJsonObject("notEnoughUpdates");
            JsonObject jsonObject3 = jsonObject.getAsJsonObject("skyblockAddons");
            for (Field field : C03914_afj.class.getDeclaredFields()) {
                String string;
                if (field.getAnnotation(C02746_aBQ.class) == null || !jsonObject2.has(string = field.getName())) continue;
                if (jsonObject3.has(string)) {
                    jsonObject3.remove(string);
                }
                jsonObject3.add(string, jsonObject2.get(string));
            }
            return jsonObject;
        }
    }
}


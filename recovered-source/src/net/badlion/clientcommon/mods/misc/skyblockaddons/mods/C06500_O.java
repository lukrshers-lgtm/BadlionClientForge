/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02381_UX;
import net.badlion.a.C02454_Vr;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C03122_aIV;
import net.badlion.a.C03123_aIW;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C07010_bq;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class C06500_O
extends C06681_bF {
    private static final Logger LOGGER = LogManager.getLogger(C06500_O.class);

    public C06500_O() {
        super("Heart Of The Mountain Showcase", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        C05125_db.minecraft.Vm().a(new N07976_b());
    }

    @Override
    public void onEvent(Event event) {
        super.onEvent(event);
    }

    private void a(C03123_aIW c03123_aIW, String string) {
        Map<String, C03123_aIW.N04133_a> map = c03123_aIW.data.crystals;
        C02555_Xm c02555_Xm = C06942_ab.a(C06942_ab.a(C01883_LC.b("HOTM Data for: ", new Object[0]) + string, C02489_WZ.DARK_AQUA), C06942_ab.bBa(), C06942_ab.a(C01883_LC.b("Level ", new Object[0]), C02489_WZ.GOLD), C06942_ab.a(Integer.toString(c03123_aIW.data.currentLevel), C02489_WZ.LIGHT_PURPLE));
        C02555_Xm c02555_Xm2 = C06942_ab.mr((Object)((Object)C02489_WZ.DARK_GREEN) + C01883_LC.b("Tree Perks: {0}(Hover)", new Object[]{C02489_WZ.GRAY}));
        C05125_db.minecraft.UQ().f(c02555_Xm);
        C02555_Xm c02555_Xm3 = C06942_ab.bBb();
        Map<String, Object> map2 = c03123_aIW.data.treePerks;
        boolean bl = true;
        for (N07977_c n07977_c : N07977_c.values()) {
            int n;
            Object object = map2.get(n07977_c.id);
            if (object == null || (n = (int)((Double)object).doubleValue()) <= 0) continue;
            if (!bl) {
                c02555_Xm3.s(C06942_ab.bBa());
            } else {
                bl = false;
            }
            c02555_Xm3.s(C06942_ab.a(C01883_LC.translate(n07977_c.name, new Object[0]), C02489_WZ.GREEN));
            c02555_Xm3.s(C06942_ab.a(": ", C02489_WZ.GRAY));
            c02555_Xm3.s(C06942_ab.a(Integer.toString(n), C02489_WZ.DARK_AQUA));
        }
        c02555_Xm2.b(C02381_UX.N03248_a.SHOW_TEXT, c02555_Xm3);
        C05125_db.minecraft.UQ().f(c02555_Xm2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(C01883_LC.b("{0}Crystals:", "\u00a7d")).append("\n");
        for (N07975_a n07975_a : N07975_a.values()) {
            C03123_aIW.N04133_a n04133_a = map.get(n07975_a.toString().toLowerCase());
            if (n04133_a == null) continue;
            stringBuilder.append("\u00a73 - ").append(n07975_a.color).append(C01883_LC.translate(n07975_a.name, new Object[0])).append("(").append(n04133_a.totalPlaced).append(") \u00a73- \u00a7a");
            if (n04133_a.state.equals("FOUND")) {
                stringBuilder.append(C01883_LC.b("Found!", new Object[0]));
            } else {
                stringBuilder.append(C01883_LC.b("Not Found!", new Object[0]));
            }
            if (n07975_a.equals((Object)N07975_a.RUBY_CRYSTAL)) continue;
            stringBuilder.append("\n");
        }
        C05125_db.minecraft.UQ().f(C06942_ab.mr(stringBuilder.toString()));
        String string2 = (Object)((Object)C02489_WZ.GREEN) + C01883_LC.b("Powder", new Object[0]) + (Object)((Object)C02489_WZ.GOLD) + "[" + (Object)((Object)C02489_WZ.GREEN) + C01883_LC.b("Available", new Object[0]) + "\u00a76/\u00a7b" + C01883_LC.b("Total", new Object[0]) + (Object)((Object)C02489_WZ.GOLD) + "\u00a76]:\n\u00a73 - " + (Object)((Object)C02489_WZ.DARK_GREEN) + C01883_LC.b("Mithril: ", new Object[0]) + (Object)((Object)C02489_WZ.GOLD) + "\u00a76[\u00a7a" + c03123_aIW.data.powder.mithril + "\u00a76/\u00a7b" + c03123_aIW.data.powder.totalMithril + "\u00a76]\n\u00a73 - " + (Object)((Object)C02489_WZ.LIGHT_PURPLE) + C01883_LC.b("Gemstone: ", new Object[0]) + "\u00a76[\u00a7a" + c03123_aIW.data.powder.gemstones + "\u00a76/\u00a7b" + c03123_aIW.data.powder.totalGemstones + "\u00a76]";
        C05125_db.minecraft.UQ().f(C06942_ab.mr(string2));
    }

    public static C03123_aIW i(UUID uUID, String string) {
        C03122_aIV c03122_aIV = new C03122_aIV();
        c03122_aIV.uuid = uUID;
        LOGGER.debug("Checking HOTM Data for player: " + string);
        String string2 = C05125_db.iR.toJson((Object)c03122_aIV);
        String string3 = C05125_db.getInstance().getWrapper().getHypixelData(string2);
        LOGGER.debug("HOTM Data response: '" + string3 + "'");
        return (C03123_aIW)C05125_db.iR.fromJson(string3, C03123_aIW.class);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && C04617_asx.isOnSkyblock();
    }

    public static enum N07975_a {
        JADE_CRYSTAL(C01883_LC.cW("Jade Crystal"), "\u00a7a", "Fine Jade Gemstone", "7fc6225b-8faf-4bf1-8625-476dd538fdd1", "b28f1c0c5092e12d33770df45c5845a9610886039b34abe93a16c5e942dfc8e4"),
        AMBER_CRYSTAL(C01883_LC.cW("Amber Crystal"), "\u00a76", "Fine Amber Gemstone", "bffcdd29-b612-4026-b5d1-02b6e5a4e0fc", "4b1cce22de19ed6727abc5e6c2d57864c871a44c956bbe2eb3960269b686b8b3"),
        TOPAZ_CRYSTAL(C01883_LC.cW("Topaz Crystal"), "\u00a7e", "Fine Topaz Gemstone", "4414ab9a-2636-490d-bc24-aa7d899af5ed", "92cb6e51c461e7359526bea5e06209cddde7c6469a819f3405cf0a038c159502"),
        SAPPHIRE_CRYSTAL(C01883_LC.cW("Sapphire Crystal"), "\u00a7b", "Fine Sapphire Gemstone", "10d551be-ce4f-4c8e-b55a-4b44d2ee4c3a", "36161daa3589ec9c8187459ac36fd4dd2646c040678d3bfacb72a2210c6c801c"),
        AMETHYST_CRYSTAL(C01883_LC.cW("Amethyst Crystal"), "\u00a75", "Fine Amethsyt Gemstone", "3697f115-0044-4a08-9dd7-2c40e55df19d", "7a1ee5ffce04eb7da592d42414ff35e1bf38194d6b82e310dbc6261b47fb9c91"),
        JASPER_CRYSTAL(C01883_LC.cW("Jasper Crystal"), "\u00a7d", "Fine Jasper Gemstone", "b51dfe76-1866-4e90-b057-5f06e87980fd", "aac15f6fcf2ce963ef4ca71f1a8685adb97eb769e1d11194cbbd2e964a88978c"),
        RUBY_CRYSTAL(C01883_LC.cW("Ruby Crystal"), "\u00a74", "Fine Ruby Gemstone", "0b38240f-b243-4705-8935-aa01277e8ce5", "e672959028f274b379d430f068f0f15a4f793eac12afb94ae0b4e50cf895df0f"),
        ONYX_CRYSTAL(C01883_LC.cW("Onyx Crystal"), "\u00a7f", "Fine Onyx Gemstone", "b343ff62-cfcf-4859-97ff-d07e5307df2a", "787a326331fe27f7ee074f97727604c495f95c378121302e879e1f40ba4d20a8"),
        OPAL_CRYSTAL(C01883_LC.cW("Opal Crystal"), "\u00a7c", "Fine Opal Gemstone", "3f66d84e-e4cd-4fa1-abdc-c536163c88ea", "ad798e20a47d251a9e33d40332973c7189ac1550760ba25c4b956c9159364568"),
        AQUAMARINE_CRYSTAL(C01883_LC.cW("Aquamarine Crystal"), "\u00a73", "Fine Aquamarine Gemstone", "fdd6f1ed-fd56-471d-ad65-df1d6a925f8e", "2b822b9dc70b9ca20008c332f481cbebb52bd50669ca98a89fd33d1345fa10f2"),
        PERIDOT_CRYSTAL(C01883_LC.cW("Peridot Crystal"), "\u00a72", "Fine Peridot Gemstone", "a6990dcc-898a-4019-bbc4-25773a36f0e1", "fcba7aefc1c4f412868739e2f2c2e651edeb1be25d3c7175e68a05b67506a1ed"),
        CITRINE_CRYSTAL(C01883_LC.cW("Citrine Crystal"), "\u00a76", "Fine Citrine Gemstone", "49d0e029-6f6f-4759-91fd-f354a91c7c18", "ec0ab9c9f35a1bf44de18a0db2aa0ed2ebe8b9faa820307da3638f36a8306536");

        private final String name;
        private final String color;
        private final String skinName;
        private final String skullID;
        private final String textureURL;

        private N07975_a(String string2, String string3, String string4, String string5, String string6) {
            this.name = string2;
            this.color = string3;
            this.skinName = string4;
            this.skullID = string5;
            this.textureURL = string6;
        }

        public String getName() {
            return this.name;
        }

        public String getColor() {
            return this.color;
        }

        public String getSkinName() {
            return this.skinName;
        }

        public String getSkullID() {
            return this.skullID;
        }

        public String getTextureURL() {
            return this.textureURL;
        }
    }

    public static enum N07977_c {
        MINING_SPEED(C01883_LC.cW("Mining Speed"), "mining_speed"),
        MINING_SPEED_BOOST(C01883_LC.cW("Mining Speed Boost"), "mining_speed_boost"),
        TITANIUM_INSANIUM(C01883_LC.cW("Titanium Insanium"), "titanium_insanium"),
        MINING_FORTUNE(C01883_LC.cW("Mining Fortune"), "mining_fortune"),
        QUICK_FORGE(C01883_LC.cW("Quick Forge"), "forge_time"),
        PICKOBULUS(C01883_LC.cW("Pickobulus"), "pickaxe_toss"),
        LUCK_OF_THE_CAVE(C01883_LC.cW("Luck of the Cave"), "random_event"),
        DAILY_POWDER(C01883_LC.cW("Daily Powder"), "daily_powder"),
        CRYSTALLIZED(C01883_LC.cW("Crystallized"), "crystallized"),
        SKY_MALL(C01883_LC.cW("Sky Mall"), "daily_effect"),
        MINING_MADNESS(C01883_LC.cW("Mining Madness"), "mining_madness"),
        SEASONED_MINEMAN(C01883_LC.cW("Seasoned Mineman"), "mining_experience"),
        EFFICIENT_MINER(C01883_LC.cW("Efficient Miner"), "efficient_miner"),
        ORBITER(C01883_LC.cW("Orbiter"), "orbiter"),
        FRONT_LOADED(C01883_LC.cW("Front Loaded"), "front_loaded"),
        PRECISION_MINING(C01883_LC.cW("Precision Mining"), "precision_mining"),
        GOBLIN_KILLER(C01883_LC.cW("Goblin Killer"), "goblin_killer"),
        PEAK_OF_THE_MOUNTAIN(C01883_LC.cW("Peak of the Mountain"), "special_0"),
        STAR_POWDER(C01883_LC.cW("Star Powder"), "star_powder"),
        VEIN_SEEKER(C01883_LC.cW("Vein Seeker"), "vein_seeker"),
        LONESOME_MINER(C01883_LC.cW("Lonesome Miner"), "lonesome_miner"),
        PROFESSIONAL(C01883_LC.cW("Professional"), "professional"),
        MOLE(C01883_LC.cW("Mole"), "mole"),
        FORTUNATE(C01883_LC.cW("Fortunate"), "fortunate"),
        GREAT_EXPLORER(C01883_LC.cW("Great Explorer"), "great_explorer"),
        MANIAC_MINER(C01883_LC.cW("Maniac Miner"), "maniac_miner"),
        MINING_SPEED_II(C01883_LC.cW("Mining Speed II"), "mining_speed_2"),
        POWDER_BUFF(C01883_LC.cW("Powder Buff"), "powder_buff"),
        MINING_FORTUNE_II(C01883_LC.cW("Mining Fortune II"), "mining_fortune_2");

        private final String name;
        private final String id;

        private N07977_c(String string2, String string3) {
            this.name = string2;
            this.id = string3;
        }

        public String getName() {
            return this.name;
        }

        public String getId() {
            return this.id;
        }
    }

    public class N07976_b
    implements C02454_Vr.N03326_a {
        @Override
        public String getCommandName() {
            return "sbhotm";
        }

        @Override
        public int abL() {
            return 0;
        }

        @Override
        public String abM() {
            return this.getCommandName() + " <Player Name>";
        }

        @Override
        public List<String> abN() {
            return Collections.singletonList("sbhotm");
        }

        @Override
        public void i(String[] stringArray) {
            C05125_db.jp.l(() -> {
                Optional<Pair<String, UUID>> optional = C07010_bq.mz(stringArray[0]);
                optional.ifPresent(pair -> {
                    UUID uUID = (UUID)pair.getB();
                    C03123_aIW c03123_aIW = C06500_O.i(uUID, stringArray[0]);
                    if (c03123_aIW != null) {
                        C06500_O.this.a(c03123_aIW, stringArray[0]);
                    }
                });
            });
        }

        @Override
        @NotNull
        public List<String> j(String[] stringArray) {
            return Collections.emptyList();
        }

        @Override
        public boolean isEnabled() {
            return C06500_O.this.isEnabled();
        }
    }
}


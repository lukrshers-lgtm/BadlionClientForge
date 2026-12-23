/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C03794_adV;
import net.badlion.a.C04962_azX;
import net.badlion.a.C04963_azY;
import net.badlion.a.C05102_dE;
import net.badlion.a.C05125_db;
import net.badlion.a.C05143_dt;

@C02744_aBO
public class C05141_dr {
    private N06487_e vanilla = new N06487_e();
    private N06483_a graphics;
    private N06484_b insider;
    private N06485_c optifine;
    private N06486_d other;

    public C05141_dr(boolean bl) {
        this.graphics = new N06483_a(bl);
        this.insider = new N06484_b();
        this.optifine = new N06485_c();
        this.other = new N06486_d();
    }

    @C02744_aBO
    private class N06486_d {
        private boolean newChat;
        private boolean disableAchievements;
        private boolean spraySound;
        private boolean skippedTutorial;
        private String selectedTheme;
        private String titleMenuType;
        private String modMenuType;
        private boolean blcLite;
        private boolean vanillaEscapeMenu;

        public N06486_d() {
            BetterFramesConfig betterFramesConfig = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
            C05102_dE c05102_dE = C05125_db.getInstance().fu();
            this.newChat = betterFramesConfig.isNewChat().booleanValue();
            this.disableAchievements = betterFramesConfig.isDisableAcheievements().booleanValue();
            this.spraySound = betterFramesConfig.getSpraySound().booleanValue();
            this.skippedTutorial = c05102_dE.hq();
            this.selectedTheme = this.gk();
            this.titleMenuType = c05102_dE.hm().name();
            this.modMenuType = c05102_dE.hl().name();
            this.blcLite = C05125_db.eX();
            this.vanillaEscapeMenu = betterFramesConfig.getLiteShowVanillaEscapeMenu().booleanValue();
        }

        private String gk() {
            String string = C05125_db.getInstance().fI().zX().HX().getName();
            if (string.equals("Dark") || string.equals("Light")) {
                return string;
            }
            return "Other";
        }
    }

    @C02744_aBO
    private class N06485_c {
        private Map<String, String> optifineOptions = new HashMap<String, String>();

        public N06485_c() {
            C04963_azY c04963_azY;
            C05125_db c05125_db = C05125_db.getInstance();
            if (c05125_db.fL() && (c04963_azY = c05125_db.fK()) instanceof C04962_azX) {
                this.optifineOptions.putAll(((C04962_azX)c04963_azY).boJ());
            }
            if (c05125_db.fN() && (c04963_azY = c05125_db.fM()) instanceof C04962_azX) {
                this.optifineOptions.putAll(((C04962_azX)c04963_azY).boJ());
            }
        }
    }

    @C02744_aBO
    private class N06484_b {
        private boolean showNameTagIcon;
        private boolean showNameTagMessage;

        public N06484_b() {
            for (C02804_aCV c02804_aCV : C05125_db.getInstance().eY().bsd().buL()) {
                switch (c02804_aCV.brw()) {
                    case INSIDER_NAMETAG_ICON: {
                        this.showNameTagIcon = c02804_aCV.isActive();
                        break;
                    }
                    case INSIDER_NAMETAG_MESSAGE: {
                        this.showNameTagMessage = c02804_aCV.isActive();
                    }
                }
            }
        }
    }

    @C02744_aBO
    private class N06483_a {
        private boolean fpsBoost;
        private boolean simpleTextShadow;
        private boolean fancyTextShadow;
        private boolean cloaks;
        private boolean cloakParticles;
        private boolean wings;
        private boolean shields;
        private boolean hats;
        private boolean emotes;
        private String cloakType;
        private boolean worldOptimization;
        private BetterFramesConfig.N06436_b lazyChunkLoading;
        private boolean experimentalFPSBoost;
        private BetterFramesConfig.N06440_f occlusionCulling;
        private Map<String, String> modRenderTimes;
        private boolean distantHorizonsActive;

        public N06483_a(boolean bl) {
            C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
            BetterFramesConfig betterFramesConfig = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
            this.fpsBoost = betterFramesConfig.getFpsBoost().booleanValue();
            this.simpleTextShadow = c02608_Ym.getTextModeSettings().jp().booleanValue();
            this.fancyTextShadow = c02608_Ym.getGraphicModeSettings().jp().booleanValue();
            this.cloaks = betterFramesConfig.getShowCloaks().booleanValue();
            this.cloakParticles = betterFramesConfig.getShowCloakParticles().booleanValue();
            this.wings = betterFramesConfig.getShowWings().booleanValue();
            this.shields = betterFramesConfig.getShowShield().booleanValue();
            this.hats = betterFramesConfig.getShowHats().booleanValue();
            this.emotes = c02608_Ym.getEmoteSettings().getEnabled().booleanValue();
            this.cloakType = betterFramesConfig.getBadlionCloakType().name();
            this.worldOptimization = betterFramesConfig.getWorldOptimization().booleanValue();
            this.lazyChunkLoading = betterFramesConfig.getChunkLoadingSpeed();
            this.experimentalFPSBoost = betterFramesConfig.getAdvancedFpsBoost().getValue();
            this.occlusionCulling = betterFramesConfig.getOcclusionCulling();
            if (bl) {
                this.modRenderTimes = C05143_dt.go();
            }
            this.distantHorizonsActive = C03794_adV.auy();
        }
    }

    @C02744_aBO
    private class N06487_e {
        private boolean fullscreen = C05125_db.minecraft.UD();
        private int viewDistance = C05125_db.minecraft.getGameSettings().agr();
        private boolean fancyGraphics = C05125_db.minecraft.getGameSettings().agu();
        private int limitFramerate = this.gl();
        private int clouds = C05125_db.minecraft.getGameSettings().ahs();
        boolean useVbos = C05125_db.minecraft.getGameSettings().ahv();

        private int gl() {
            int n = C05125_db.minecraft.getGameSettings().agq();
            if (n <= 0) {
                return 0;
            }
            if (n < 30) {
                return 1;
            }
            if (n < 60) {
                return 2;
            }
            if (n < 100) {
                return 3;
            }
            if (n < 165) {
                return 4;
            }
            if (n < 260) {
                return 5;
            }
            return 6;
        }
    }
}


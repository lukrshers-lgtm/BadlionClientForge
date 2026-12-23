/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C01940_MG;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02745_aBP;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03157_aJD;
import net.badlion.a.C03210_aKD;
import net.badlion.a.C03673_abG;
import net.badlion.a.C04963_azY;
import net.badlion.a.C05125_db;
import net.badlion.a.ModelBatchRenderer;
import net.badlion.clientcommon.util.C06966_az;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

@C02744_aBO
@C02745_aBP
public class BetterFramesConfig {
    private C06966_az itemStitching = new C06966_az(true);
    private N06435_a renderImprovements = N06435_a.EXPERIMENTAL;
    private C06966_az weather = new C06966_az(true);
    private C06966_az reducedChunkUpdates = new C06966_az(true);
    private C06966_az fogEnabled = new C06966_az(true);
    private C06966_az worldSwitchDirtScreen = new C06966_az(true);
    @Deprecated
    private C02797_aCO chatNameColor = new C02797_aCO(-1);
    @Deprecated
    private C06966_az newChat = new C06966_az(false);
    @Deprecated
    private C06966_az chatFpsBoost = new C06966_az(true);
    @Deprecated
    private C06966_az clearGlass = new C06966_az(false);
    private C06966_az disableAcheievements = new C06966_az(false);
    private C06966_az disablePortalTextures = new C06966_az(false);
    private C06966_az disableMobInSpawner = new C06966_az(false);
    private C06966_az disableSpawnerParticles = new C06966_az(false);
    private C06966_az disableLavaParticles = new C06966_az(false);
    private C06966_az disableMapRendering = new C06966_az(false);
    private C06966_az checkGlError = new C06966_az(false);
    private C06966_az disableParticleLighting = new C06966_az(false);
    private N06437_c badlionCloakType = N06437_c.RECTANGLE;
    private N06439_e headIconType = N06439_e.NONE;
    private N06442_h watermarkLocation = N06442_h.ABOVE_INVENTORY;
    private N06441_g shieldLocation = N06441_g.ARM;
    @Deprecated
    private C03673_abG.N04753_b tabIconPosition = C03673_abG.N04753_b.BEFORE_PING;
    @Deprecated
    private MutableDouble globalScale = new MutableDouble(1.0);
    @Deprecated
    private MutableDouble hotbarBonusScaling = new MutableDouble(0.0);
    @Deprecated
    private MutableDouble crosshairBonusScaling = new MutableDouble(0.0);
    private MutableDouble wingsScaling = new MutableDouble(5.0);
    private C06966_az blockHarvestParticles = new C06966_az(true);
    private C06966_az persistMovement = new C06966_az(false);
    private C06966_az centeredPotionInventory = new C06966_az(C05125_db.getInstance().fr() == C02749_aBT.v1_8);
    private C06966_az removeVanillaPotionHud = new C06966_az(false);
    private C06966_az borderlessWindow = new C06966_az(false);
    private C06966_az snapFitting = new C06966_az(true);
    private C06966_az editAlignment = new C06966_az(false);
    private C06966_az modLocking = new C06966_az(true);
    private C06966_az modAlignment = new C06966_az(true);
    @Deprecated
    private C06966_az disableNametagsInF1 = new C06966_az(false);
    @Deprecated
    private C06966_az pingNumbers = new C06966_az(true);
    @Deprecated
    private C06966_az badlionIconsInTab = new C06966_az(true);
    @Deprecated
    private C06966_az badlionFontNameTags = new C06966_az(false);
    @Deprecated
    private C06966_az insiderNameTagsAndIcons = new C06966_az(true);
    @Deprecated
    private C06966_az blcIcons = new C06966_az(true);
    @Deprecated
    private C06966_az nametagBorders = new C06966_az(true);
    private C06966_az showCloaks = new C06966_az(true);
    private C06966_az showElytras = new C06966_az(true);
    private C06966_az showCloakParticles = new C06966_az(true);
    private C06966_az showCosmeticEffects = new C06966_az(true);
    private C06966_az showOwnParticles = new C06966_az(true);
    private C06966_az showWings = new C06966_az(true);
    private C06966_az showShield = new C06966_az(true);
    private C06966_az showHats = new C06966_az(true);
    private C06966_az showPets = new C06966_az(true);
    private C06966_az showBoots = new C06966_az(true);
    private C06966_az showHighDefSkins = new C06966_az(true);
    private C06966_az showItemCosmetics = new C06966_az(true);
    private C06966_az guiItemCosmetics = new C06966_az(true);
    @Deprecated
    private C06966_az headCosmeticsWithHelmet = new C06966_az(false);
    private C06966_az headCosmeticsWithHelmet2 = new C06966_az(true);
    private MutableDouble itemCosmeticsScale = new MutableDouble(0.65);
    private C06966_az hideCosmeticsInEmotes = new C06966_az(false);
    private C06966_az hideHeldItemsInEmotes = new C06966_az(false);
    private C06966_az hideNameTagsInEmotes = new C06966_az(false);
    private C06966_az hideArmorInEmotes = new C06966_az(false);
    private C06966_az allEmotesInfinite = new C06966_az(false);
    private C06966_az fpsBoost = new C06966_az(true);
    @Deprecated
    private C06966_az showF5NameTags = new C06966_az(false);
    @Deprecated
    private C06966_az nametagsTextShadow = new C06966_az(false);
    private C06966_az spraySound = new C06966_az(true);
    private C06966_az guiDebug = new C06966_az(false);
    @Deprecated
    private C06966_az dynamicGuiMode = new C06966_az(false);
    private C06966_az scrollableTooltip = new C06966_az(true);
    private C06966_az scrollableTooltipSmooth = new C06966_az(false);
    private C06966_az scrollableSizeLimit = new C06966_az(false);
    private MutableDouble scrollableMaxHeight = new MutableDouble(30.0);
    private C06966_az disableTallGrass = new C06966_az(false);
    private C06966_az disableDoubleTallGrass = new C06966_az(false);
    private C06966_az disableFlowers = new C06966_az(false);
    private C06966_az disableDoubleTallFlowers = new C06966_az(false);
    private C06966_az disableFences = new C06966_az(false);
    private C06966_az disableFenceGates = new C06966_az(false);
    private C06966_az disableSkulls = new C06966_az(false);
    private C06966_az disableSprays = new C06966_az(false);
    private C06966_az enableOreOverlays = new C06966_az(false);
    private C06966_az hideArmorStands = new C06966_az(false);
    private C06966_az hideItemFrames = new C06966_az(false);
    private C06966_az modelBobbingOnly = new C06966_az(false);
    private C06966_az crosshairInF5 = new C06966_az(true);
    private C06966_az smoothLightning = new C06966_az(true);
    private MutableDouble globalOpacity = new MutableDouble(0.75);
    private MutableDouble playerRenderDistanceMultiplier = new MutableDouble(1.0);
    private MutableDouble passiveRenderDistanceMultiplier = new MutableDouble(1.0);
    private MutableDouble hostileRenderDistanceMultiplier = new MutableDouble(1.0);
    private MutableDouble miscRenderDistanceMultiplier = new MutableDouble(1.0);
    private C06966_az worldOptimization = new C06966_az(true);
    private C06966_az experimentalWorldOptimizations = new C06966_az(true);
    private C06966_az bufferImprovements = new C06966_az(true);
    private C06966_az multiCoreOptimization = new C06966_az(false);
    private C06966_az tileEntityBatching = new C06966_az(true);
    private C06966_az signTextOptimization = new C06966_az(true);
    private C06966_az chunkBuildOptimization18 = new C06966_az(true);
    private C06966_az preExperimentalFpsBoost = new C06966_az(true);
    @Deprecated
    private C06966_az itemBatching = new C06966_az(true);
    private MutableDouble waterOpacity = new MutableDouble(1.0);
    private C06966_az hideStuckArrows = new C06966_az(false);
    private C06966_az hideGroundArrows = new C06966_az(false);
    private C06966_az buttonSounds = new C06966_az(false);
    @Deprecated
    private C06966_az batchItems = new C06966_az(true);
    private C06966_az backgroundBlur = new C06966_az(false);
    private C06966_az liteBackgroundBlur = new C06966_az(true);
    private C06966_az showModFavoriteButtons = new C06966_az(false);
    @Deprecated
    private C06966_az chunkFaceCulling = new C06966_az(true);
    @Deprecated
    private MutableDouble chunkGroupSize = new MutableDouble(10.0);
    private C06966_az optimizedEntityMovement = new C06966_az(false);
    @Deprecated
    private C06966_az transparentResourcePacksMenuBackground = new C06966_az(false);
    private C06966_az allowRunningInEmotes = new C06966_az(false);
    private C06966_az seeOthersRunningEmotes = new C06966_az(true);
    private N06438_d emotePerspective = N06438_d.THIRD_PERSON;
    private N06436_b chunkLoadingSpeed = N06436_b.OFF;
    private N06440_f occlusionCulling = N06440_f.QUALITY;
    private MutableDouble minLod = new MutableDouble(0.0);
    private MutableBoolean noFog = new MutableBoolean(false);
    private MutableBoolean autoReconnect = new MutableBoolean(false);
    private MutableDouble autoReconnectSeconds = new MutableDouble(5.0);
    private MutableBoolean smartDisconnect = new MutableBoolean(false);
    private final C06966_az instantWorldLoad = new C06966_az(true);
    private final C06966_az useRawMouseInput = new C06966_az(true);
    private final MutableDouble gpuFencingThreshold = new MutableDouble(4.0);
    private C06966_az forceDisableRetina = new C06966_az(false);
    private C06966_az guiPreRender = new C06966_az(false);
    private MutableBoolean liteTextShadow = new MutableBoolean(true);
    private MutableBoolean liteFancyFont = new MutableBoolean(false);
    private MutableBoolean liteVanillaFont = new MutableBoolean(true);
    private MutableBoolean liteHideInF3 = new MutableBoolean(false);
    private MutableBoolean liteShowVanillaEscapeMenu = new MutableBoolean(false);
    private final C06966_az amdfsr = new C06966_az(false);
    private final MutableDouble amdfsrRes = new MutableDouble((double)0.8f);
    private final MutableBoolean compactModSquares = new MutableBoolean(false);
    private final MutableBoolean enhancedModSorting = new MutableBoolean(false);
    private transient C06966_az disableFrustumOptimisations = new C06966_az(false);
    private final MutableBoolean limitUnfocusedFPS = new MutableBoolean(true);
    private final MutableDouble unfocusedFPSLimitValue = new MutableDouble(60.0);
    private final MutableBoolean disableScroll = new MutableBoolean(false);
    private final MutableBoolean oldSingleplayerMenu = new MutableBoolean(false);
    private C01953_MT defaultFont = C01953_MT.ROBOTO_REGULAR;

    public N06436_b getChunkLoadingSpeed() {
        return this.chunkLoadingSpeed;
    }

    public void setChunkLoadingSpeed(N06436_b n06436_b) {
        this.chunkLoadingSpeed = n06436_b;
    }

    public void init() {
        boolean bl = ModelBatchRenderer.Ok().isSupported();
        if (!bl) {
            this.preExperimentalFpsBoost.a(false, C01883_LC.b("Only on 1.8", new Object[0]));
        }
        if (C03210_aKD.bEz()) {
            C04963_azY c04963_azY = C05125_db.getInstance().fK();
            this.showCloaks.setValue(c04963_azY.q("ofShowCapes", true));
        }
        if (!C05125_db.getInstance().fr().is1_8()) {
            this.guiPreRender.a(false, C01883_LC.b("Only available on 1.8", new Object[0]));
        }
        if (!C05125_db.getInstance().fr().is1_19AndUp()) {
            this.multiCoreOptimization.a(false, C01883_LC.b("Only available on 1.19 and above", new Object[0]));
        }
        if (C05125_db.getInstance().fr().is1_21_5AndUp()) {
            this.multiCoreOptimization.a(false, C01883_LC.b("Disabled on 1.21.5 due to causing lag issues", new Object[0]));
        }
        if (!C05125_db.getInstance().fr().is1_16AndUp()) {
            this.bufferImprovements.a(false, C01883_LC.b("Only available on 1.16 and above", new Object[0]));
        } else if (this.bufferImprovements.booleanValue()) {
            C03157_aJD.b(C03157_aJD.bDD());
            C03157_aJD.reload();
        }
        if (C05125_db.iV.isPresent() && C05125_db.iV.get().Wh().ain()) {
            this.itemStitching.a(false, C01883_LC.b("Item stitching is incompatible with anti aliasing / anisotropic filtering", new Object[0]));
        }
        if (C01940_MG.dh("experimental_co")) {
            this.experimentalWorldOptimizations.a(false, C01883_LC.b("Experimental chunk optimizations under maintenance", new Object[0]));
        } else {
            C01940_MG.b("experimental_co", () -> this.experimentalWorldOptimizations.a(false, C01883_LC.b("Experimental chunk optimizations under maintenance", new Object[0])));
        }
    }

    public C06966_az getItemStitching() {
        return this.itemStitching;
    }

    public C06966_az getButtonSounds() {
        return this.buttonSounds;
    }

    public C06966_az getBackgroundBlur() {
        return C05125_db.eX() ? this.liteBackgroundBlur : this.backgroundBlur;
    }

    public C06966_az getShowModFavoriteButtons() {
        return this.showModFavoriteButtons;
    }

    public MutableDouble getWaterOpacity() {
        return this.waterOpacity;
    }

    public void setWatermarkLocation(N06442_h n06442_h) {
        this.watermarkLocation = n06442_h;
    }

    public N06442_h getWatermarkLocation() {
        return this.watermarkLocation;
    }

    public void setHeadIconType(N06439_e n06439_e) {
        this.headIconType = n06439_e;
    }

    public N06439_e getHeadIconType() {
        return this.headIconType;
    }

    public C06966_az getFpsBoost() {
        return this.fpsBoost;
    }

    public C06966_az getWorldOptimization() {
        return this.worldOptimization;
    }

    public C06966_az getExperimentalWorldOptimizations() {
        return this.experimentalWorldOptimizations;
    }

    public C06966_az getBufferImprovements() {
        return this.bufferImprovements;
    }

    public C06966_az getMultiCoreOptimization() {
        return this.multiCoreOptimization;
    }

    public C06966_az getSignTextOptimization() {
        return this.signTextOptimization;
    }

    public C06966_az getChunkBuildOptimization18() {
        return this.chunkBuildOptimization18;
    }

    public C06966_az getTileEntityBatching() {
        return this.tileEntityBatching;
    }

    public C06966_az getAdvancedFpsBoost() {
        return this.preExperimentalFpsBoost;
    }

    public void setWorldOptimization(boolean bl) {
        this.worldOptimization.setValue(bl);
    }

    public void setFpsBoost(boolean bl) {
        this.fpsBoost.setValue(bl);
    }

    public C06966_az isWeather() {
        return this.weather;
    }

    public void setWeather(boolean bl) {
        this.weather.setValue(bl);
    }

    public C06966_az isReducedChunkUpdates() {
        return this.reducedChunkUpdates;
    }

    public void setReducedChunkUpdates(boolean bl) {
        this.reducedChunkUpdates.setValue(bl);
    }

    public C06966_az isFogEnabled() {
        return this.fogEnabled;
    }

    public void setFogEnabled(boolean bl) {
        this.fogEnabled.setValue(bl);
    }

    public C06966_az isWorldSwitchDirtScreen() {
        return this.worldSwitchDirtScreen;
    }

    public void setWorldSwitchDirtScreen(boolean bl) {
        this.worldSwitchDirtScreen.setValue(bl);
    }

    public C06966_az getPersistMovement() {
        return this.persistMovement;
    }

    public C06966_az getCenteredPotionInventory() {
        return this.centeredPotionInventory;
    }

    public N06437_c getBadlionCloakType() {
        return this.badlionCloakType;
    }

    public void setBadlionCloakType(N06437_c n06437_c) {
        this.badlionCloakType = n06437_c;
    }

    public C06966_az getBorderlessWindow() {
        return this.borderlessWindow;
    }

    @Deprecated
    public C06966_az isNewChat() {
        return this.newChat;
    }

    @Deprecated
    public C06966_az isClearGlass() {
        return this.clearGlass;
    }

    public C06966_az isDisableAcheievements() {
        return this.disableAcheievements;
    }

    public C06966_az getDisablePortalTextures() {
        return this.disablePortalTextures;
    }

    public C06966_az getDisableMobInSpawner() {
        return this.disableMobInSpawner;
    }

    public C06966_az getDisableSpawnerParticles() {
        return this.disableSpawnerParticles;
    }

    public C06966_az getSnapFitting() {
        return this.snapFitting;
    }

    public C06966_az getEditAlignment() {
        return this.editAlignment;
    }

    public C06966_az getModAlignment() {
        return this.modAlignment;
    }

    public C06966_az getModLocking() {
        return this.modLocking;
    }

    public C06966_az getPingNumbers() {
        return this.pingNumbers;
    }

    public C06966_az getBadlionIconsInTab() {
        return this.badlionIconsInTab;
    }

    public C06966_az getShowCloaks() {
        return this.showCloaks;
    }

    public C06966_az getShowElytras() {
        return this.showElytras;
    }

    public C06966_az getShowCloakParticles() {
        return this.showCloakParticles;
    }

    public C06966_az getShowCosmeticEffects() {
        return this.showCosmeticEffects;
    }

    public C06966_az getShowWings() {
        return this.showWings;
    }

    public C06966_az getShowShield() {
        return this.showShield;
    }

    public C06966_az getShowHats() {
        return this.showHats;
    }

    public C06966_az getShowPets() {
        return this.showPets;
    }

    public C06966_az getShowBoots() {
        return this.showBoots;
    }

    public C06966_az getShowHighDefSkins() {
        return this.showHighDefSkins;
    }

    public C06966_az getShowItemCosmetics() {
        return this.showItemCosmetics;
    }

    public C06966_az getGuiItemCosmetics() {
        return this.guiItemCosmetics;
    }

    public C06966_az getHeadCosmeticsWithHelmet() {
        return this.headCosmeticsWithHelmet2;
    }

    public MutableDouble getItemCosmeticsScale() {
        return this.itemCosmeticsScale;
    }

    public C06966_az getHideCosmeticsInEmotes() {
        return this.hideCosmeticsInEmotes;
    }

    public C06966_az getHideHeldItemsInEmotes() {
        return this.hideHeldItemsInEmotes;
    }

    public C06966_az getAllEmotesInfinite() {
        return this.allEmotesInfinite;
    }

    public C06966_az getHideNameTagsInEmotes() {
        return this.hideNameTagsInEmotes;
    }

    public C06966_az getHideArmorInEmotes() {
        return this.hideArmorInEmotes;
    }

    public N06441_g getShieldLocation() {
        return this.shieldLocation;
    }

    public void setShieldLocation(N06441_g n06441_g) {
        this.shieldLocation = n06441_g;
    }

    @Deprecated
    @C02746_aBQ
    public MutableDouble getHotbarBonusScaling() {
        return this.hotbarBonusScaling;
    }

    @Deprecated
    @C02746_aBQ
    public MutableDouble getCrosshairBonusScaling() {
        return this.crosshairBonusScaling;
    }

    @C02746_aBQ
    public MutableDouble getWingsScaling() {
        return this.wingsScaling;
    }

    @C02746_aBQ
    public float getActualWingsScale() {
        return C02524_XH.v((this.wingsScaling.floatValue() + 5.0f) / 10.0f, 0.5f, 1.0f);
    }

    @C02746_aBQ
    public C06966_az getBlockHarvestParticles() {
        return this.blockHarvestParticles;
    }

    public C06966_az getSpraySound() {
        return this.spraySound;
    }

    public C06966_az getGuiDebug() {
        return this.guiDebug;
    }

    public C06966_az getScrollableTooltip() {
        return this.scrollableTooltip;
    }

    public C06966_az getScrollableTooltipSmooth() {
        return this.scrollableTooltipSmooth;
    }

    public C06966_az getScrollableSizeLimit() {
        return this.scrollableSizeLimit;
    }

    public MutableDouble getScrollableMaxHeight() {
        return this.scrollableMaxHeight;
    }

    public C06966_az getDisableTallGrass() {
        return this.disableTallGrass;
    }

    public C06966_az getHideArmorStands() {
        return this.hideArmorStands;
    }

    public C06966_az getHideItemFrames() {
        return this.hideItemFrames;
    }

    public C06966_az getDisableDoubleTallGrass() {
        return this.disableDoubleTallGrass;
    }

    public C06966_az getDisableFlowers() {
        return this.disableFlowers;
    }

    public C06966_az getDisableDoubleTallFlowers() {
        return this.disableDoubleTallFlowers;
    }

    public C06966_az getDisableFences() {
        return this.disableFences;
    }

    public C06966_az getDisableFenceGates() {
        return this.disableFenceGates;
    }

    public C06966_az getDisableSkulls() {
        return this.disableSkulls;
    }

    public C06966_az getEnableOreOverlays() {
        return this.enableOreOverlays;
    }

    @C02746_aBQ
    public C06966_az getModelBobbingOnly() {
        return this.modelBobbingOnly;
    }

    public C06966_az getDisableSprays() {
        return this.disableSprays;
    }

    public C06966_az getDisableLavaParticles() {
        return this.disableLavaParticles;
    }

    public C06966_az getRemoveVanillaPotionHud() {
        return this.removeVanillaPotionHud;
    }

    public C06966_az getCrosshairInF5() {
        return this.crosshairInF5;
    }

    public C06966_az getSmoothLightning() {
        return this.smoothLightning;
    }

    public C06966_az getDisableMapRendering() {
        return this.disableMapRendering;
    }

    public C06966_az getCheckGlError() {
        return this.checkGlError;
    }

    public C06966_az getDisableParticleLighting() {
        return this.disableParticleLighting;
    }

    public MutableDouble getGlobalOpacity() {
        return this.globalOpacity;
    }

    public MutableDouble getPlayerRenderDistanceMultiplier() {
        return this.playerRenderDistanceMultiplier;
    }

    public MutableDouble getPassiveRenderDistanceMultiplier() {
        return this.passiveRenderDistanceMultiplier;
    }

    public MutableDouble getHostileRenderDistanceMultiplier() {
        return this.hostileRenderDistanceMultiplier;
    }

    public MutableDouble getMiscRenderDistanceMultiplier() {
        return this.miscRenderDistanceMultiplier;
    }

    public C06966_az getHideStuckArrows() {
        return this.hideStuckArrows;
    }

    public C06966_az getHideGroundArrows() {
        return this.hideGroundArrows;
    }

    public C06966_az getAllowRunningInEmotes() {
        return this.allowRunningInEmotes;
    }

    public C06966_az getSeeOthersRunningEmotes() {
        return this.seeOthersRunningEmotes;
    }

    public N06438_d getEmotePerspective() {
        if (this.emotePerspective == N06438_d.FIRST_PERSON) {
            this.emotePerspective = N06438_d.THIRD_PERSON;
        }
        return this.emotePerspective;
    }

    public void setEmotePerspective(N06438_d n06438_d) {
        this.emotePerspective = n06438_d;
    }

    public void setOcclusionCulling(N06440_f n06440_f) {
        this.occlusionCulling = n06440_f;
    }

    public N06440_f getOcclusionCulling() {
        return this.occlusionCulling;
    }

    public MutableDouble getMinLod() {
        return this.minLod;
    }

    public C06966_az getOptimizedEntityMovement() {
        return this.optimizedEntityMovement;
    }

    public MutableBoolean getNoFog() {
        return this.noFog;
    }

    public MutableBoolean getAutoReconnect() {
        return this.autoReconnect;
    }

    public MutableDouble getAutoReconnectSeconds() {
        return this.autoReconnectSeconds;
    }

    public MutableBoolean getSmartDisconnect() {
        return this.smartDisconnect;
    }

    public C06966_az getInstantWorldLoad() {
        return this.instantWorldLoad;
    }

    public MutableBoolean getLiteTextShadow() {
        return this.liteTextShadow;
    }

    public MutableBoolean getLiteFancyFont() {
        return this.liteFancyFont;
    }

    public MutableBoolean getLiteVanillaFont() {
        return this.liteVanillaFont;
    }

    public MutableBoolean getLiteHideInF3() {
        return this.liteHideInF3;
    }

    public MutableBoolean getLiteShowVanillaEscapeMenu() {
        return this.liteShowVanillaEscapeMenu;
    }

    public boolean hasAutoReconnect() {
        return this.autoReconnect.isTrue() && this.autoReconnectSeconds.getValue() > 0.0;
    }

    public boolean hasSignOptimizations() {
        return this.getFpsBoost().booleanValue() && this.signTextOptimization.booleanValue();
    }

    public boolean hasChunkBuildOptimizations18() {
        return this.getFpsBoost().booleanValue() && this.chunkBuildOptimization18.booleanValue();
    }

    public boolean hasInstanceWorldLoad() {
        return this.instantWorldLoad.booleanValue() && this.getFpsBoost().booleanValue();
    }

    public C06966_az getShowOwnParticlesFP() {
        return this.showOwnParticles;
    }

    public C06966_az getGuiPreRender() {
        return this.guiPreRender;
    }

    public MutableDouble getGpuFencingThreshold() {
        return this.gpuFencingThreshold;
    }

    public C06966_az getUseRawInput() {
        return this.useRawMouseInput;
    }

    public C06966_az getForceDisableRetina() {
        return this.forceDisableRetina;
    }

    public C06966_az getAMDFSR() {
        return this.amdfsr;
    }

    public MutableDouble getAmdfsrRes() {
        return this.amdfsrRes;
    }

    public MutableBoolean getCompactModSquares() {
        return this.compactModSquares;
    }

    public MutableBoolean getEnhancedModSorting() {
        return this.enhancedModSorting;
    }

    public MutableBoolean getLimitUnfocusedFPS() {
        return this.limitUnfocusedFPS;
    }

    public MutableDouble getUnfocusedFPSLimitValue() {
        return this.unfocusedFPSLimitValue;
    }

    public C01953_MT getDefaultFont() {
        return this.defaultFont;
    }

    public void setDefaultFont(C01953_MT c01953_MT) {
        this.defaultFont = c01953_MT;
    }

    public static int getUnfocusedFPSLimit() {
        C02608_Ym c02608_Ym = C05125_db.getInstance().getActiveModProfile();
        if (c02608_Ym != null) {
            BetterFramesConfig betterFramesConfig = c02608_Ym.getBetterframesConfig();
            MutableBoolean mutableBoolean = betterFramesConfig.getLimitUnfocusedFPS();
            MutableDouble mutableDouble = betterFramesConfig.getUnfocusedFPSLimitValue();
            if (mutableBoolean != null && mutableDouble != null && mutableBoolean.isTrue()) {
                return mutableDouble.intValue();
            }
        }
        return -1;
    }

    public C06966_az getDisableFrustumOptimisations() {
        return this.disableFrustumOptimisations;
    }

    public MutableBoolean getDisableScroll() {
        return this.disableScroll;
    }

    public MutableBoolean getOldSingleplayerMenu() {
        return this.oldSingleplayerMenu;
    }

    public static boolean isScrollingDisabled() {
        C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
        if (c02608_Ym == null) {
            return false;
        }
        return c02608_Ym.getBetterframesConfig().getDisableScroll().isTrue();
    }

    /*
     * Exception decompiling
     */
    public static boolean forceReadRetinaToggle() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 4 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public static enum N06438_d {
        FIRST_PERSON(C01883_LC.cW("First Person"), 0),
        SECOND_PERSON(C01883_LC.cW("Second Person"), 2),
        THIRD_PERSON(C01883_LC.cW("Third Person"), 1);

        private final String name;
        private final int index;

        private N06438_d(String string2, int n2) {
            this.name = string2;
            this.index = n2;
        }

        public String getName() {
            return C01883_LC.translate(this.name, new Object[0]);
        }

        public int getIndex() {
            return this.index;
        }
    }

    public static enum N06442_h {
        ABOVE_INVENTORY(C01883_LC.cW("Above Inventory")),
        UNDER_INVENTORY(C01883_LC.cW("Under Inventory")),
        BOTTOM_RIGHT(C01883_LC.cW("Bottom Right"));

        private final String niceName;

        private N06442_h(String string2) {
            this.niceName = string2;
        }

        public String toString() {
            return C01883_LC.translate(this.niceName, new Object[0]);
        }
    }

    public static enum N06437_c {
        RECTANGLE(C01883_LC.cW("Rectangle")),
        CURVED_RECTANGLE(C01883_LC.cW("Curved Rectangle")),
        DYNAMIC_CURVE(C01883_LC.cW("Dynamic Curved"));

        private final String niceName;

        private N06437_c(String string2) {
            this.niceName = string2;
        }

        public String toString() {
            return C01883_LC.translate(this.niceName, new Object[0]);
        }
    }

    private static enum N06435_a {
        EXPERIMENTAL,
        DEFAULT;

    }

    public static enum N06439_e {
        NONE,
        ONE,
        TWO,
        THREE;

    }

    public static enum N06441_g {
        ARM,
        BACK;

    }

    public static enum N06436_b {
        PERFORMANCE(8, C01883_LC.cW("Performance")),
        BALANCE(4, C01883_LC.cW("Balance")),
        QUALITY(2, C01883_LC.cW("Quality")),
        OFF(0, C01883_LC.cW("Off"));

        int speed;
        String niceName;

        private N06436_b(int n2, String string2) {
            this.speed = n2;
            this.niceName = string2;
        }

        public int getSpeed() {
            return this.speed;
        }

        public String toString() {
            return C01883_LC.translate(this.niceName, new Object[0]);
        }
    }

    public static enum N06440_f {
        PERFORMANCE(1000, C01883_LC.cW("Performance")),
        BALANCE(500, C01883_LC.cW("Balance")),
        QUALITY(200, C01883_LC.cW("Quality")),
        OFF(0, C01883_LC.cW("Off"));

        int speed;
        String niceName;

        private N06440_f(int n2, String string2) {
            this.speed = n2;
            this.niceName = string2;
        }

        public int getSpeed() {
            return this.speed;
        }

        public String toString() {
            return C01883_LC.translate(this.niceName, new Object[0]);
        }
    }
}


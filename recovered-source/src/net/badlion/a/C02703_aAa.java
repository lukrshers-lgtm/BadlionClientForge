/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Set;
import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C02469_WF;
import net.badlion.a.C02470_WG;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C05125_db;

@C02744_aBO
public class C02703_aAa {
    public String compressedTraceData;
    public N03607_c extraData;

    public C02703_aAa(String string, N03607_c n03607_c) {
        this.compressedTraceData = string;
        this.extraData = n03607_c;
    }

    @C02744_aBO
    public static class N03605_a {
        public boolean fpsBoost;
        public boolean worldOptimizations;
        public boolean entityBatching;
        public BetterFramesConfig.N06440_f occlusionCulling;
        public BetterFramesConfig.N06436_b chunkLoadingSpeed;
        public boolean signTextOptimizations;
        public boolean tileEntityVBOs;
        public boolean smoothLighting;
        public boolean optimizedEntityMovemenet;
        public boolean minimalPortalTexture;

        public static N03605_a boP() {
            N03605_a n03605_a = new N03605_a();
            BetterFramesConfig betterFramesConfig = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
            n03605_a.fpsBoost = betterFramesConfig.getFpsBoost().getValue();
            n03605_a.worldOptimizations = betterFramesConfig.getWorldOptimization().getValue();
            n03605_a.entityBatching = betterFramesConfig.getAdvancedFpsBoost().getValue();
            n03605_a.occlusionCulling = betterFramesConfig.getOcclusionCulling();
            n03605_a.chunkLoadingSpeed = betterFramesConfig.getChunkLoadingSpeed();
            n03605_a.signTextOptimizations = betterFramesConfig.getSignTextOptimization().getValue();
            n03605_a.tileEntityVBOs = betterFramesConfig.getTileEntityBatching().getValue();
            n03605_a.smoothLighting = betterFramesConfig.getSmoothLightning().getValue();
            n03605_a.optimizedEntityMovemenet = betterFramesConfig.getOptimizedEntityMovement().getValue();
            n03605_a.minimalPortalTexture = betterFramesConfig.getDisablePortalTextures().getValue();
            return n03605_a;
        }
    }

    @C02744_aBO
    public static class N03606_b {
        public boolean isRenderRegions;
        public boolean isSmoothFps;
        public boolean isFastRender;
        public boolean antialiasing;
        public C02469_WF.N03343_a particleType;

        public static N03606_b boQ() {
            N03606_b n03606_b = new N03606_b();
            n03606_b.isFastRender = C02470_WG.aid();
            n03606_b.antialiasing = C02470_WG.aif();
            n03606_b.particleType = C02470_WG.aio();
            n03606_b.isRenderRegions = C02470_WG.aie();
            n03606_b.isSmoothFps = C02470_WG.ail();
            return n03606_b;
        }
    }

    @C02744_aBO
    public static class N03607_c {
        public String glRenderer;
        public String glVersion;
        public String glVendor;
        public int glFlags;
        public String operatingSystem;
        public String cpu;
        public String cpuVendor;
        public String badlionVersion;
        public String minecraftVersion;
        public String serverAddress;
        public String hypixelGameType;
        public Set<String> activeMods;
        public boolean optifine;
        public boolean shadersActive;
        public String shaderPackName;
        public int fpsLimit;
        public boolean menuOpened;
        public int renderDistance;
        public N03606_b optifinePerformanceSettings;
        public N03605_a badlionPerformanceSettings;
        public int averageEntityCount;
        public int averageParticleCount;
    }
}


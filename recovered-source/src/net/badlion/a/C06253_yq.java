/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01598_Fj;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05794_qH;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C06253_yq
extends C05794_qH {
    private final C01328_Ae SX;
    private final C01331_Ah SY;
    private final C01331_Ah SZ;
    private final C01598_Fj Ta;
    private boolean Tb = false;

    public C06253_yq(C06223_yM c06223_yM) {
        super(false);
        this.b(c06223_yM);
        this.aM(true);
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[1];
        C06310_zu[] c06310_zuArray3 = new C06310_zu[4];
        c06310_zuArray3[0] = ((C06310_zu)((C01328_Ae)new C01328_Ae(C05272_gP.uA).bx(true)).a(C01328_Ae.N02077_a.VERTICAL)).bT("blc4-optimise-fps-popup-blc-icon");
        this.SY = (C01331_Ah)new C01331_Ah(C01883_LC.b("Awesome, we are now making the", new Object[0])).bT("blc4-optimise-fps-popup-text");
        c06310_zuArray3[1] = this.SY;
        this.SZ = (C01331_Ah)new C01331_Ah(C01883_LC.b("required update to your settings", new Object[0])).bT("blc4-optimise-fps-popup-text");
        c06310_zuArray3[2] = this.SZ;
        this.Ta = (C01598_Fj)new C01598_Fj().bT("blc4-optimise-fps-popup-loading-bar");
        c06310_zuArray3[3] = this.Ta;
        this.SX = (C01328_Ae)((C01328_Ae)((C06310_zu)((C01328_Ae)new C01328_Ae(C05272_gP.uP).bx(true)).a(C01328_Ae.N02077_a.VERTICAL)).bT("blc4-optimise-fps-popup-image")).d(c06310_zuArray3);
        c06310_zuArray2[0] = this.SX;
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("blc4-optimise-fps-popup-image-wrapper")).d(c06310_zuArray2);
        Object t = ((C06309_zt)new C06309_zt().bT("blc4-optimise-fps-popup-container")).d(c06310_zuArray);
        this.p((C06310_zu<?>)t);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        this.zc();
    }

    private void zc() {
        BetterFramesConfig betterFramesConfig = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
        long l = 1000L;
        C05125_db.jp.b(() -> {
            if (C05125_db.iV.isPresent()) {
                C05125_db.iV.get().Wj();
            }
            betterFramesConfig.getFpsBoost().setValue(true);
            betterFramesConfig.getWorldOptimization().setValue(true);
            betterFramesConfig.getTileEntityBatching().setValue(true);
            betterFramesConfig.getAdvancedFpsBoost().setValue(true);
            betterFramesConfig.getGpuFencingThreshold().setValue(1.0);
            betterFramesConfig.getOptimizedEntityMovement().setValue(true);
            betterFramesConfig.getSmoothLightning().setValue(true);
            betterFramesConfig.setOcclusionCulling(BetterFramesConfig.N06440_f.PERFORMANCE);
            betterFramesConfig.setChunkLoadingSpeed(BetterFramesConfig.N06436_b.PERFORMANCE);
            this.Ta.aG(0.33f);
        }, l);
        C05125_db.jp.b(() -> {
            betterFramesConfig.getDisablePortalTextures().setValue(true);
            this.Ta.aG(0.67f);
        }, l += 2000L);
        C05125_db.jp.b(() -> {
            this.Ta.aG(1.0f);
            this.SY.ca(C01883_LC.b("All done! Enjoy your optimized", new Object[0]));
            this.SY.oA();
            this.SZ.ca(C01883_LC.b("gaming experience.", new Object[0]));
            this.SZ.oA();
            this.SX.Bl();
        }, l += 1200L);
        C05125_db.jp.b(() -> {
            this.Tb = true;
            this.close(true);
        }, l += 2000L);
    }

    @Override
    public void close(boolean bl) {
        super.close(bl);
    }
}


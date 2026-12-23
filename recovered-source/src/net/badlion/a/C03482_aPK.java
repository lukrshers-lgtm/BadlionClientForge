/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02366_UI;
import net.badlion.a.C02491_Wb;
import net.badlion.a.C03679_abM;
import net.badlion.a.C05125_db;
import net.badlion.a.C05680_o;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.model.ModelPlayer;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.EntityLivingBase;

public class C03482_aPK
implements LayerRenderer<AbstractClientPlayer> {
    private final RenderPlayer cVP;

    public C03482_aPK(RenderPlayer renderPlayer) {
        this.cVP = renderPlayer;
    }

    public void b(AbstractClientPlayer abstractClientPlayer, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        if (C03679_abM.b(abstractClientPlayer.getBadlionEntity())) {
            C03482_aPK.a(this.cVP.getMainModel(), true);
            int n = abstractClientPlayer.getBrightnessForRender(f4);
            C05125_db.getInstance().fc().a((C02366_UI)abstractClientPlayer.getBadlionEntity(), this.cVP.smallArms, C05680_o.cl != abstractClientPlayer, 655360, n);
        }
    }

    @Override
    public boolean shouldCombineTextures() {
        return true;
    }

    public static void a(ModelPlayer modelPlayer, boolean bl) {
        if (C03679_abM.asd()) {
            modelPlayer.bipedHeadwear.showModel = C03679_abM.b(C02491_Wb.N03367_a.BIPED_HEADWEAR) ? bl : modelPlayer.bipedHeadwear.showModel;
            modelPlayer.bipedRightArmwear.showModel = C03679_abM.b(C02491_Wb.N03367_a.PLAYER_RIGHT_ARMWEAR) ? bl : modelPlayer.bipedRightArmwear.showModel;
            modelPlayer.bipedLeftArmwear.showModel = C03679_abM.b(C02491_Wb.N03367_a.PLAYER_LEFT_ARMWEAR) ? bl : modelPlayer.bipedLeftArmwear.showModel;
            modelPlayer.bipedRightLegwear.showModel = C03679_abM.b(C02491_Wb.N03367_a.PLAYER_RIGHT_LEGWEAR) ? bl : modelPlayer.bipedRightLegwear.showModel;
            modelPlayer.bipedLeftLegwear.showModel = C03679_abM.b(C02491_Wb.N03367_a.PLAYER_LEFT_LEGWEAR) ? bl : modelPlayer.bipedLeftLegwear.showModel;
            modelPlayer.bipedBodyWear.showModel = C03679_abM.b(C02491_Wb.N03367_a.PLAYER_BODY_WEAR) ? bl : modelPlayer.bipedBodyWear.showModel;
        }
    }

    @Override
    public /* synthetic */ void doRenderLayer(EntityLivingBase entityLivingBase, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        this.b((AbstractClientPlayer)entityLivingBase, f2, f3, f4, f5, f6, f7, f8);
    }
}


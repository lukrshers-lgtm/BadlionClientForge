/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 */
package net.badlion.a;

import net.badlion.a.C02491_Wb;
import net.badlion.a.C02492_Wc;
import net.badlion.a.C03479_aPH;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelPlayer;
import org.joml.Matrix4f;

public class C03477_aPF
implements C02491_Wb {
    private final ModelBase cVJ;

    public C03477_aPF(ModelBase modelBase) {
        this.cVJ = modelBase;
    }

    @Override
    public void b(String string, int n, int n2) {
        this.cVJ.setTextureOffset(string, n, n2);
    }

    @Override
    public void a(C02491_Wb.N03367_a n03367_a, float f2) {
        if (this.cVJ instanceof ModelPlayer) {
            switch (n03367_a) {
                case PLAYER_LEFT_ARMWEAR: {
                    ((ModelPlayer)this.cVJ).bipedLeftArmwear.postRender(f2);
                    break;
                }
                case PLAYER_RIGHT_ARMWEAR: {
                    ((ModelPlayer)this.cVJ).bipedRightArmwear.postRender(f2);
                    break;
                }
                case PLAYER_LEFT_LEGWEAR: {
                    ((ModelPlayer)this.cVJ).bipedLeftLegwear.postRender(f2);
                    break;
                }
                case PLAYER_RIGHT_LEGWEAR: {
                    ((ModelPlayer)this.cVJ).bipedRightLegwear.postRender(f2);
                    break;
                }
                case PLAYER_BODY_WEAR: {
                    ((ModelPlayer)this.cVJ).bipedBodyWear.postRender(f2);
                }
            }
        }
        if (this.cVJ instanceof ModelBiped) {
            switch (n03367_a) {
                case BIPED_HEAD: {
                    ((ModelBiped)this.cVJ).bipedHead.postRender(f2);
                    break;
                }
                case BIPED_HEADWEAR: {
                    ((ModelBiped)this.cVJ).bipedHeadwear.postRender(f2);
                    break;
                }
                case BIPED_BODY: {
                    ((ModelBiped)this.cVJ).bipedBody.postRender(f2);
                    break;
                }
                case BIPED_LEFT_ARM: {
                    ((ModelBiped)this.cVJ).bipedLeftArm.postRender(f2);
                    break;
                }
                case BIPED_RIGHT_ARM: {
                    ((ModelBiped)this.cVJ).bipedRightArm.postRender(f2);
                    break;
                }
                case BIPED_LEFT_LEG: {
                    ((ModelBiped)this.cVJ).bipedLeftLeg.postRender(f2);
                    break;
                }
                case BIPED_RIGHT_LEG: {
                    ((ModelBiped)this.cVJ).bipedRightLeg.postRender(f2);
                }
            }
        }
    }

    @Override
    public void b(C02491_Wb.N03367_a n03367_a, float f2) {
        if (this.cVJ instanceof ModelPlayer) {
            switch (n03367_a) {
                case PLAYER_LEFT_ARMWEAR: {
                    ((ModelPlayer)this.cVJ).bipedLeftArmwear.render(f2);
                    break;
                }
                case PLAYER_RIGHT_ARMWEAR: {
                    ((ModelPlayer)this.cVJ).bipedRightArmwear.render(f2);
                    break;
                }
                case PLAYER_LEFT_LEGWEAR: {
                    ((ModelPlayer)this.cVJ).bipedLeftLegwear.render(f2);
                    break;
                }
                case PLAYER_RIGHT_LEGWEAR: {
                    ((ModelPlayer)this.cVJ).bipedRightLegwear.render(f2);
                    break;
                }
                case PLAYER_BODY_WEAR: {
                    ((ModelPlayer)this.cVJ).bipedBodyWear.render(f2);
                    break;
                }
                case PLAYER_CLOAK: {
                    ((ModelPlayer)this.cVJ).renderCape(f2);
                }
            }
        }
        if (this.cVJ instanceof ModelBiped) {
            switch (n03367_a) {
                case BIPED_HEAD: {
                    ((ModelBiped)this.cVJ).bipedHead.render(f2);
                    break;
                }
                case BIPED_HEADWEAR: {
                    ((ModelBiped)this.cVJ).bipedHeadwear.render(f2);
                    break;
                }
                case BIPED_BODY: {
                    ((ModelBiped)this.cVJ).bipedBody.render(f2);
                    break;
                }
                case BIPED_LEFT_ARM: {
                    ((ModelBiped)this.cVJ).bipedLeftArm.render(f2);
                    break;
                }
                case BIPED_RIGHT_ARM: {
                    ((ModelBiped)this.cVJ).bipedRightArm.render(f2);
                    break;
                }
                case BIPED_LEFT_LEG: {
                    ((ModelBiped)this.cVJ).bipedLeftLeg.render(f2);
                    break;
                }
                case BIPED_RIGHT_LEG: {
                    ((ModelBiped)this.cVJ).bipedRightLeg.render(f2);
                }
            }
        }
    }

    @Override
    public C02492_Wc a(C02491_Wb.N03367_a n03367_a) {
        if (this.cVJ instanceof ModelPlayer) {
            switch (n03367_a) {
                case PLAYER_LEFT_ARMWEAR: {
                    return new C03479_aPH(((ModelPlayer)this.cVJ).bipedLeftArmwear);
                }
                case PLAYER_RIGHT_ARMWEAR: {
                    return new C03479_aPH(((ModelPlayer)this.cVJ).bipedRightArmwear);
                }
                case PLAYER_LEFT_LEGWEAR: {
                    return new C03479_aPH(((ModelPlayer)this.cVJ).bipedLeftLegwear);
                }
                case PLAYER_RIGHT_LEGWEAR: {
                    return new C03479_aPH(((ModelPlayer)this.cVJ).bipedRightLegwear);
                }
                case PLAYER_BODY_WEAR: {
                    return new C03479_aPH(((ModelPlayer)this.cVJ).bipedBodyWear);
                }
            }
        }
        if (this.cVJ instanceof ModelBiped) {
            switch (n03367_a) {
                case BIPED_HEAD: {
                    return new C03479_aPH(((ModelBiped)this.cVJ).bipedHead);
                }
                case BIPED_HEADWEAR: {
                    return new C03479_aPH(((ModelBiped)this.cVJ).bipedHeadwear);
                }
                case BIPED_BODY: {
                    return new C03479_aPH(((ModelBiped)this.cVJ).bipedBody);
                }
                case BIPED_LEFT_ARM: {
                    return new C03479_aPH(((ModelBiped)this.cVJ).bipedLeftArm);
                }
                case BIPED_RIGHT_ARM: {
                    return new C03479_aPH(((ModelBiped)this.cVJ).bipedRightArm);
                }
                case BIPED_LEFT_LEG: {
                    return new C03479_aPH(((ModelBiped)this.cVJ).bipedLeftLeg);
                }
                case BIPED_RIGHT_LEG: {
                    return new C03479_aPH(((ModelBiped)this.cVJ).bipedRightLeg);
                }
            }
        }
        return null;
    }

    @Override
    public void a(C02492_Wc c02492_Wc) {
        this.cVJ.boxList.remove(((C03479_aPH)c02492_Wc).bJu());
    }

    public ModelBase bJt() {
        return this.cVJ;
    }

    @Override
    public Matrix4f p(String string) {
        return null;
    }
}


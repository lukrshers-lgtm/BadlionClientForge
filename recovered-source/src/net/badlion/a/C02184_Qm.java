/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02107_PO;
import net.badlion.a.C02108_PP;
import net.badlion.a.C02117_PY;
import net.badlion.a.C02172_Qa;
import net.badlion.a.C02175_Qd;
import net.badlion.a.C02185_Qn;
import net.badlion.a.C02186_Qo;
import net.badlion.a.C02187_Qp;
import net.badlion.a.C02188_Qq;
import net.badlion.a.C02189_Qr;
import net.badlion.a.C02190_Qs;
import net.badlion.a.C02191_Qt;
import net.badlion.a.C02192_Qu;
import net.badlion.a.C02193_Qv;
import net.badlion.a.C02271_ST;
import net.badlion.a.C02276_SY;
import net.badlion.a.C02391_Uh;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C04963_azY;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07067_s;

public class C02184_Qm
extends C02271_ST {
    public C02184_Qm(C02508_Ws c02508_Ws) {
        C02117_PY c02117_PY;
        String[] stringArray;
        int n;
        C02391_Uh c02391_Uh = C02108_PP.aGB;
        C02108_PP c02108_PP = C05125_db.jd.abT().To().dw(c02391_Uh.translate("of.options.animationsTitle", new Object[0]));
        N03036_a[] n03036_aArray = N03036_a.values();
        C04963_azY c04963_azY = C05125_db.getInstance().fK();
        block3: for (n = 0; n < n03036_aArray.length; ++n) {
            stringArray = n03036_aArray[n];
            if (stringArray == null) continue;
            c02117_PY = null;
            switch (C02193_Qv.aHL[stringArray.ordinal()]) {
                case 1: 
                case 2: {
                    c02117_PY = c02108_PP.b(new C02172_Qa(new C02276_SY(-155 + n % 2 * 160, 21 * (n / 2) - 12)), C02108_PP.N02956_a.aGI, C07067_s.bU(0, stringArray.getSettings().length), new C02185_Qn(this, (N03036_a)stringArray), new C02186_Qo(this, c04963_azY, (N03036_a)stringArray)).Tq();
                    ((C02175_Qd)c02117_PY).s(c04963_azY.C(((N03036_a)stringArray).optionName, 0));
                    continue block3;
                }
                default: {
                    c02117_PY = c02108_PP.b(stringArray + ": ", new C02172_Qa(new C02276_SY(-155 + n % 2 * 160, 21 * (n / 2) - 12)), C02108_PP.N02956_a.aGI, stringArray.getSettings(), new C02187_Qp(this, c04963_azY, (N03036_a)stringArray, c02391_Uh)).Tq();
                    ((C02175_Qd)c02117_PY).cB(c04963_azY.q(((N03036_a)stringArray).optionName, true) != false ? 0 : 1);
                }
            }
        }
        stringArray = new String[]{c02391_Uh.translate("options.particles.all", new Object[0]), c02391_Uh.translate("options.particles.decreased", new Object[0]), c02391_Uh.translate("options.particles.minimal", new Object[0])};
        c02117_PY = c02108_PP.b(c02391_Uh.translate("options.particles", new Object[0]) + ": ", new C02172_Qa(new C02276_SY(-155 + n % 2 * 160, 21 * (n / 2) - 12)), C02108_PP.N02956_a.aGI, stringArray, new C02188_Qq(this, stringArray)).Tq();
        ((C02175_Qd)c02117_PY).cB(C05125_db.minecraft.getGameSettings().ahq());
        c02108_PP.a(c02391_Uh.translate("of.options.animation.allOn", new Object[0]), new C02172_Qa(new C02276_SY(-155, 179)), C02108_PP.N02956_a.aGN, new C02189_Qr(this, c02108_PP, c02508_Ws));
        c02108_PP.a(c02391_Uh.translate("of.options.animation.allOff", new Object[0]), new C02172_Qa(new C02276_SY(-75, 179)), C02108_PP.N02956_a.aGN, new C02190_Qs(this, c02108_PP, c02508_Ws));
        c02108_PP.a(c02391_Uh.translate("gui.done", new Object[0]), new C02172_Qa(new C02276_SY(5, 179)), C02108_PP.N02956_a.aGI, new C02192_Qu(this, c02108_PP, c02508_Ws)).b(new C02191_Qt(this));
        C02107_PO c02107_PO = c02108_PP.Tr();
        C05125_db.minecraft.k(c02107_PO.dd());
    }

    private void ds(boolean bl) {
        N03036_a[] n03036_aArray = N03036_a.values();
        C04963_azY c04963_azY = C05125_db.getInstance().fK();
        for (int i = 0; i < n03036_aArray.length; ++i) {
            N03036_a n03036_a = n03036_aArray[i];
            if (n03036_a.optionType == Integer.class) {
                if (bl) {
                    c04963_azY.k(n03036_a.optionName, 0);
                    continue;
                }
                c04963_azY.k(n03036_a.optionName, 1);
                continue;
            }
            c04963_azY.k(n03036_a.optionName, bl);
        }
    }

    static /* synthetic */ void a(C02184_Qm c02184_Qm, boolean bl) {
        c02184_Qm.ds(bl);
    }

    public static enum N03036_a {
        ANIMATED_WATER(C02108_PP.aGB.translate("of.options.ANIMATED_WATER", new Object[0]), "ofAnimatedWater", Integer.class),
        ANIMATED_LAVA(C02108_PP.aGB.translate("of.options.ANIMATED_LAVA", new Object[0]), "ofAnimatedLava", Integer.class),
        ANIMATED_FIRE(C02108_PP.aGB.translate("of.options.ANIMATED_FIRE", new Object[0]), "ofAnimatedFire", Boolean.class),
        ANIMATED_PORTAL(C02108_PP.aGB.translate("of.options.ANIMATED_PORTAL", new Object[0]), "ofAnimatedPortal", Boolean.class),
        ANIMATED_REDSTONE(C02108_PP.aGB.translate("of.options.ANIMATED_REDSTONE", new Object[0]), "ofAnimatedRedstone", Boolean.class),
        ANIMATED_EXPLOSION(C02108_PP.aGB.translate("of.options.ANIMATED_EXPLOSION", new Object[0]), "ofAnimatedExplosion", Boolean.class),
        ANIMATED_FLAME(C02108_PP.aGB.translate("of.options.ANIMATED_FLAME", new Object[0]), "ofAnimatedFlame", Boolean.class),
        ANIMATED_SMOKE(C02108_PP.aGB.translate("of.options.ANIMATED_SMOKE", new Object[0]), "ofAnimatedSmoke", Boolean.class),
        VOID_PARTICLES(C02108_PP.aGB.translate("of.options.VOID_PARTICLES", new Object[0]), "ofVoidParticles", Boolean.class),
        WATER_PARTICLES(C02108_PP.aGB.translate("of.options.WATER_PARTICLES", new Object[0]), "ofWaterParticles", Boolean.class),
        RAIN_SPLASH(C02108_PP.aGB.translate("of.options.RAIN_SPLASH", new Object[0]), "ofRainSplash", Boolean.class),
        PORTAL_PARTICLES(C02108_PP.aGB.translate("of.options.PORTAL_PARTICLES", new Object[0]), "ofPortalParticles", Boolean.class),
        POTION_PARTICLES(C02108_PP.aGB.translate("of.options.POTION_PARTICLES", new Object[0]), "ofPotionParticles", Boolean.class),
        DRIPPING_WATER_LAVA(C02108_PP.aGB.translate("of.options.DRIPPING_WATER_LAVA", new Object[0]), "ofDrippingWaterLava", Boolean.class),
        ANIMATED_TERRAIN(C02108_PP.aGB.translate("of.options.ANIMATED_TERRAIN", new Object[0]), "ofAnimatedTerrain", Boolean.class),
        ANIMATED_TEXTURES(C02108_PP.aGB.translate("of.options.ANIMATED_TEXTURES", new Object[0]), "ofAnimatedTextures", Boolean.class),
        FIREWORK_PARTICLES(C02108_PP.aGB.translate("of.options.FIREWORK_PARTICLES", new Object[0]), "ofFireworkParticles", Boolean.class);

        private final String name;
        private final String optionName;
        private final Class<?> optionType;

        private N03036_a(String string2, String string3, Class<?> clazz) {
            this.name = string2;
            this.optionName = string3;
            this.optionType = clazz;
        }

        public String toString() {
            return this.name;
        }

        public String[] getSettings() {
            C02391_Uh c02391_Uh = C02108_PP.aGB;
            return new String[]{c02391_Uh.translate("options.on", new Object[0]), c02391_Uh.translate("options.off", new Object[0])};
        }
    }
}


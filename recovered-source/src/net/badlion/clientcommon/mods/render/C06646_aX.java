/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import java.nio.FloatBuffer;
import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03710_abr;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06935_aU;

public class C06646_aX
extends C02615_Yt {
    private static final C06908_U cbS = new C06908_U(0, 0, 0, 0);
    @C02746_aBQ
    protected C02797_aCO damageColor = new C02797_aCO(C06646_aX.beU());

    public C06646_aX() {
        super(C01883_LC.cW("Hit Color"), C01883_LC.cW("Change damage color for entities"), false, C02618_Yw.PVP);
        this.iconDimension = new C06935_aU(81, 48);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013917160-Hit-Color-Mod");
        this.names.add("Damage Color");
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.RENDER_GAME);
        super.init();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02584_YO[]{new C02659_Zk(C01883_LC.b("Damage Animation Color", new Object[0]), this.damageColor).aoL()});
        this.damageColor.init();
        return c02585_YP.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC) {
            this.damageColor.awr();
        }
        super.onEvent(event);
    }

    @Override
    public void reset() {
        this.damageColor.setColor(C06646_aX.beU());
        this.damageColor.d(C02797_aCO.N03726_a.STATIC);
        super.reset();
    }

    public C06908_U beT() {
        C03710_abr c03710_abr = C05125_db.getInstance().getActiveModProfile().getPackTweaks();
        if (c03710_abr.arx()) {
            return cbS;
        }
        if (this.isEnabled()) {
            return this.damageColor.Ay();
        }
        int n = C06646_aX.beU();
        return new C06908_U(C06910_W.getRed(n), C06910_W.getGreen(n), C06910_W.getBlue(n), C06910_W.getAlpha(n));
    }

    private static int beU() {
        C02749_aBT c02749_aBT = C05125_db.getInstance().fr();
        C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
        if (c02749_aBT == C02749_aBT.v1_7 || c02749_aBT == C02749_aBT.v1_8 && c02608_Ym != null && c02608_Ym.getAnimations().isEnabled()) {
            return 0x66FF0000;
        }
        return 1308557312;
    }

    @C02746_aBQ
    public static void loadColor(FloatBuffer floatBuffer) {
        C06908_U c06908_U = C05125_db.getInstance().getWrapper().getActiveModProfile().getHitColor().beT();
        floatBuffer.put((float)c06908_U.getRed() / 255.0f);
        floatBuffer.put((float)c06908_U.getGreen() / 255.0f);
        floatBuffer.put((float)c06908_U.getBlue() / 255.0f);
        floatBuffer.put((float)c06908_U.getAlpha() / 255.0f);
    }

    @C02746_aBQ
    public static void loadToOpenGL() {
        C06908_U c06908_U = C05125_db.getInstance().getWrapper().getActiveModProfile().getHitColor().beT();
        C05125_db.iW.color((float)c06908_U.getRed() / 255.0f, (float)c06908_U.getGreen() / 255.0f, (float)c06908_U.getBlue() / 255.0f, (float)c06908_U.getAlpha() / 255.0f);
    }
}


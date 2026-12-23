/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.clientcommon.mods.render;

import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C05206_fC;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06935_aU;
import org.apache.commons.lang3.mutable.MutableDouble;

public abstract class C06728_c
extends C02615_Yt {
    protected transient long tick = System.nanoTime();
    @C02746_aBQ
    protected MutableDouble rotateSpeed = new MutableDouble(1.0);

    public C06728_c() {
        super(C01883_LC.cW("Item Physics"), C01883_LC.cW("Better item physics"), false, C02618_Yw.VISUAL);
        this.iconDimension = new C06935_aU(83, 78);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991299-Item-Physics-Mod");
        this.names.add("3D Items");
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.RENDER_GAME);
        super.init();
    }

    @Override
    public void reset() {
        this.rotateSpeed.setValue(1.0);
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC && !((C05206_fC)event).lw()) {
            this.tick = System.nanoTime();
        }
        super.onEvent(event);
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02584_YO[]{new C02661_Zm(C01883_LC.b("Rotate Speed", new Object[0]), this.rotateSpeed, 0.0f, 5.0f, 0.1f)});
        return c02585_YP.r(this);
    }
}


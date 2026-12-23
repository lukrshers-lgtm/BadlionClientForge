/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01565_FC;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03652_aam;
import net.badlion.a.C03653_aan;
import net.badlion.a.C03654_aao;
import net.badlion.a.C03657_aar;
import net.badlion.a.C03837_aeL;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05246_fq;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06935_aU;
import org.apache.commons.lang3.mutable.MutableBoolean;

public abstract class C03651_aal
extends C02615_Yt {
    @C02746_aBQ
    private boolean legacy;
    @C02746_aBQ
    private final MutableBoolean enableAllGlints = new MutableBoolean(true);
    @C02746_aBQ
    private final C02797_aCO glintColor = new C02797_aCO(-8372020);
    @C02746_aBQ
    private final List<C03837_aeL> glintSettings = new ArrayList<C03837_aeL>();
    private static final C02797_aCO DEFAULT_COLOR = new C02797_aCO(-8372020);
    public static final String ENCH_GLINT_PATH = "blc/textures/enchanted_item_glint.png";
    protected transient boolean forceUpdate = true;

    public C03651_aal() {
        super(C01883_LC.cW("Enchant Glint"), C01883_LC.cW("Customize the enchantment glint effect"), true, C02618_Yw.VISUAL);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931740-Enchant-Glint-Mod");
        this.iconDimension = new C06935_aU(104, 91);
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.MOTION_UPDATE);
        this.registerEvent(C06391_a.RENDER_GAME);
        super.init();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        String string = C01883_LC.b("Add Item Element", new Object[0]);
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02657_Zi(C01883_LC.b("Enchantment Glints", new Object[0]), this.enableAllGlints, new C03652_aam(this)), new C02659_Zk(C01883_LC.b("Glint Color", new Object[0]), this.glintColor, false).aoL());
        c02585_YP.fg(C01883_LC.b("Item Glint Elements", new Object[0])).b("", new C01565_FC(this, f2, this.glintSettings, new C03653_aan(this), new C03654_aao(this))).b(string, (C06310_zu<?>)((C01312_AO)new C01312_AO(string).bT("mod-option-button")).f(new C03657_aar(this)));
        this.glintColor.init();
        return c02585_YP.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC) {
            this.glintColor.awr();
            for (C03837_aeL c03837_aeL : this.glintSettings) {
                c03837_aeL.avT().awr();
            }
        }
        if (event instanceof C05246_fq) {
            this.legacy = false;
        }
        super.onEvent(event);
    }

    @Override
    public void reset() {
        super.reset();
        this.glintColor.setColor(-8372020);
        this.enableAllGlints.setValue(true);
        for (C03837_aeL c03837_aeL : new ArrayList<C03837_aeL>(this.glintSettings)) {
            this.deleteSetting(c03837_aeL);
        }
        this.refreshSettingsPage();
    }

    public abstract boolean renderEffect(Object var1, Object var2, Object var3);

    public C02797_aCO getGlintColor() {
        return !this.isEnabled() ? DEFAULT_COLOR : this.glintColor;
    }

    public C02797_aCO getGlintColor(Object object) {
        if (!this.isEnabled()) {
            return DEFAULT_COLOR;
        }
        C03837_aeL c03837_aeL = this.getGlintSetting(object);
        return c03837_aeL != null ? c03837_aeL.avT() : this.glintColor;
    }

    public boolean stackHasEnabledCustomSetting(Object object) {
        C03837_aeL c03837_aeL = this.getGlintSetting(object);
        return c03837_aeL != null && c03837_aeL.isEnabled();
    }

    public C03837_aeL getGlintSetting(Object object) {
        for (C03837_aeL c03837_aeL : this.glintSettings) {
            if (c03837_aeL.avS() == null || c03837_aeL.avS().getItem() != object) continue;
            return c03837_aeL;
        }
        return null;
    }

    protected void deleteSetting(C03837_aeL c03837_aeL) {
        this.glintSettings.remove(c03837_aeL);
    }

    public void setLegacy(boolean bl) {
        this.legacy = bl;
    }

    public boolean isLegacy() {
        return this.legacy;
    }

    public boolean isDisableAllGlints() {
        return this.isEnabled() && this.enableAllGlints.isFalse();
    }

    static /* synthetic */ MutableBoolean access$000(C03651_aal c03651_aal) {
        return c03651_aal.enableAllGlints;
    }

    static /* synthetic */ List access$100(C03651_aal c03651_aal) {
        return c03651_aal.glintSettings;
    }
}


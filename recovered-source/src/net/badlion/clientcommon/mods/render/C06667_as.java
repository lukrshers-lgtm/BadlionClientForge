/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import java.util.List;
import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01841_KN;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C05125_db;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.mods.render.C06668_at;
import net.badlion.clientcommon.util.C06935_aU;

public class C06667_as
extends C02615_Yt {
    @C02746_aBQ
    private String currentMCFont = "Default";

    public C06667_as() {
        super(C01883_LC.cW("Custom Fonts"), C01883_LC.cW("Choose alternative fonts for MC"), false, new C02618_Yw[0]);
        this.iconDimension = new C06935_aU(73, 80);
    }

    @Override
    public void init() {
        if (this.isEnabled()) {
            List<C01841_KN.N02635_a> list = C05125_db.customFontManager.Lu().get(this.currentMCFont);
            if (list != null) {
                C05125_db.customFontManager.s(list);
            }
        } else {
            C05125_db.customFontManager.s(null);
        }
        super.init();
    }

    @Override
    public void reset() {
        this.currentMCFont = "Default";
        C05125_db.customFontManager.s(null);
        super.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        String[] stringArray = C05125_db.customFontManager.Lu().keySet().toArray(new String[0]);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02584_YO[]{new C02654_Zf<String>(C01883_LC.b("MC Font", new Object[0]), this.currentMCFont, stringArray, new C06668_at(this))});
        return c02585_YP.r(this);
    }

    @Override
    public void setEnabled(boolean bl) {
        super.setEnabled(bl);
        if (bl) {
            List<C01841_KN.N02635_a> list = C05125_db.customFontManager.Lu().get(this.currentMCFont);
            if (list != null) {
                C05125_db.customFontManager.s(list);
            }
        } else {
            C05125_db.customFontManager.s(null);
        }
    }

    @Override
    public void setForceDisabled(boolean bl) {
        super.setForceDisabled(bl);
        if (bl) {
            C05125_db.customFontManager.s(null);
        } else {
            List<C01841_KN.N02635_a> list = C05125_db.customFontManager.Lu().get(this.currentMCFont);
            if (list != null) {
                C05125_db.customFontManager.s(list);
            }
        }
    }

    @Override
    public boolean isForceDisabled() {
        return super.isForceDisabled() || C05125_db.getInstance().fr().is1_17AndUp();
    }

    static /* synthetic */ String a(C06667_as c06667_as, String string) {
        c06667_as.currentMCFont = string;
        return c06667_as.currentMCFont;
    }
}


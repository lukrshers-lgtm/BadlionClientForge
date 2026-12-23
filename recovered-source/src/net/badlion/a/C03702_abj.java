/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04708_aui;
import net.badlion.a.C05125_db;
import net.badlion.a.C05131_dh;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05213_fJ;
import net.badlion.a.C05216_fM;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C07056_h;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class C03702_abj
extends C06681_bF {
    private transient MutableInt renderStringId = new MutableInt(-1);
    private transient C04708_aui aUG = new C04708_aui(this);
    @C02746_aBQ
    private MutableBoolean showText = new MutableBoolean(true);
    @C02746_aBQ
    private MutableBoolean fancyFont = new MutableBoolean(true);
    @C02746_aBQ
    private C02797_aCO backgroundColor = new C02797_aCO(Integer.MIN_VALUE);
    @C02746_aBQ
    private C02797_aCO labelColor = new C02797_aCO(-1);

    public C03702_abj() {
        super(C01883_LC.cW("Minecraft Monday"), C01883_LC.cW("Turn off all mods at once"), false, new C02618_Yw[0]);
        this.setShowInModslist(C05125_db.getInstance().getWrapper().getPermissions().contains("famous"));
        this.iconDimension = new C06935_aU(95, 42);
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(C06391_a.SERVER_JOIN);
        this.registerEvent(C06391_a.SINGLEPLAYER_JOIN);
        if (this.isEnabled()) {
            this.aqP();
        }
    }

    @Override
    public void setEnabled(boolean bl) {
        super.setEnabled(bl);
        if (bl) {
            this.aqP();
        }
    }

    @Override
    public void onEvent(Event event) {
        if ((event instanceof C05213_fJ || event instanceof C05216_fM) && this.isEnabled()) {
            this.aqP();
        }
        if (event instanceof C05206_fC && this.isEnabled() && this.showText.isTrue()) {
            this.backgroundColor.awr();
            this.labelColor.awr();
            boolean bl = this.fancyFont.getValue() != false || !C05125_db.jn.Mm() || ((C05206_fC)event).lw();
            this.fd(bl);
            this.aUG.c(0.0f, 0.0f, 90.0f, 12.0f, this.backgroundColor);
            if (!this.fancyFont.getValue().booleanValue()) {
                if (!((C05206_fC)event).lw() && C05125_db.jn.Mm()) {
                    C05125_db.jn.a(this.renderStringId, C01883_LC.translate("Minecraft Monday", new Object[0]), 6, 3, this.labelColor, false);
                } else {
                    C05125_db.minecraft.UP().a(C01883_LC.translate("Minecraft Monday", new Object[0]), 6, 3, this.labelColor, false, false);
                }
            } else {
                C05125_db.badlionFontRenderer.a(2.0f, 1.0f, C01883_LC.translate("Minecraft Monday", new Object[0]), 11.0f, C07056_h.N08647_a.TITLE, this.labelColor, true);
            }
            this.fe(bl);
            if (bl) {
                C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            }
        }
        super.onEvent(event);
    }

    private void aqP() {
        C05131_dh c05131_dh = C05125_db.getInstance().getWrapper();
        for (C02613_Yr c02613_Yr : c05131_dh.getActiveModProfile().getAllMods()) {
            if (c02613_Yr == this || !(c02613_Yr instanceof C02615_Yt)) continue;
            boolean bl = ((C02615_Yt)c02613_Yr).isEnabledByDefault();
            if (bl) {
                c02613_Yr.setForceEnabled(true);
                c02613_Yr.setForceDisabled(false);
                continue;
            }
            c02613_Yr.setForceEnabled(false);
            c02613_Yr.setForceDisabled(true);
        }
    }
}


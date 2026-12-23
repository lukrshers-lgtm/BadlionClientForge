/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05228_fY;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.C06450_a;
import org.apache.commons.lang3.mutable.MutableInt;

public class C04554_arn
extends C04084_aiu {
    private final transient MutableInt bSA = new MutableInt(-1);
    private final transient MutableInt bSB = new MutableInt(-1);
    private final transient C04708_aui aUG;

    public C04554_arn() {
        super("FishingRodCastTimer", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.MIDDLE_LEFT, 0.0234f, 0.5f, 270.0f, 26.0f, 1920, 1080));
        this.aUG = new C04708_aui(this);
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.WORLD_RENDER);
    }

    @Override
    public void onEvent(Event event) {
        super.onEvent(event);
        if (!C04617_asx.isOnSkyblock()) {
            return;
        }
        C06450_a c06450_a = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().biA;
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (this.isEnabled() && event instanceof C05228_fY && c04083_ait.showFishBobTimerOnBob.isTrue()) {
            c06450_a.da(C05125_db.minecraft.US().akf());
        }
        if (this.isEnabled() && c04083_ait.showFishBobTimerHUD.isTrue() && event instanceof C05206_fC) {
            boolean bl = C05125_db.getInstance().fD().isOpen();
            String string = c06450_a.aNV();
            if (string == null) {
                if (bl) {
                    string = "12.30";
                } else {
                    return;
                }
            }
            boolean bl2 = c04083_ait.fancyFont.isTrue();
            boolean bl3 = this.graphicModeSettings.jp().booleanValue();
            boolean bl4 = c04083_ait.showFishBobTimerHudPrefix.isTrue();
            int n = bl4 ? this.ayh() : 60;
            int n2 = this.ayg();
            this.bn(n, n2);
            int n3 = bl2 ? 1 : 2;
            this.aUG.c(0.0f, 0.0f, n, n2, this.graphicModeSettings.jg());
            if (bl2) {
                C05125_db.iW.aet();
                C05125_db.iW.r(0.8f, 0.8f, 0.0f);
            }
            if (c04083_ait.showFishBobTimerHudPrefix.isTrue()) {
                float f2 = this.a(this.bSA, (float)n3, (float)n3, C01883_LC.b("Time Since Rod Cast:{0}", " "), bl2, bl3, c04083_ait.fishBobPrefixColor);
                f2 += bl2 ? 24.0f : 0.0f;
                this.a(this.bSB, (float)n3 + (f2 += (float)(6 * (5 - string.length()))), (float)n3, string, bl2, bl3, c04083_ait.fishBobTimerTextColor);
            } else {
                this.a(this.bSB, (float)n3, (float)n3, string, c04083_ait.fishBobTimerTextColor);
            }
            if (bl2) {
                C05125_db.iW.aeu();
            }
            this.aEa();
        }
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.enableFishBobTimer.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.enableFishBobTimer.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Rod Cast Timer", new Object[0]);
    }
}


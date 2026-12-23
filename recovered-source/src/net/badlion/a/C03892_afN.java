/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.C02618_Yw;
import net.badlion.a.C03255_aKw;
import net.badlion.a.C03887_afI;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C07056_h;
import org.apache.commons.lang3.mutable.MutableInt;

public class C03892_afN
extends C06681_bF {
    private transient C04708_aui aUG;
    private final transient MutableInt renderStringId = new MutableInt(-1);

    public C03892_afN() {
        super("QuickPlayLobbyHud", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_CENTER, 0.5f, 0.3278f, 180.0f, 22.0f, 1920, 1080));
        this.aUG = new C04708_aui(this);
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        C03255_aKw c03255_aKw = C05125_db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
        C03255_aKw.N04287_b n04287_b = c03255_aKw.bEc();
        if (event instanceof C05206_fC && c03255_aKw.atB() && n04287_b != null) {
            String string;
            C03887_afI c03887_afI = C05125_db.getInstance().getWrapper().getActiveModProfile().getQuickPlay();
            String string2 = string = n04287_b.bEm() != null ? n04287_b.bEm() : n04287_b.getServer();
            if (string == null) {
                return;
            }
            if (c03887_afI.isEnabled() && c03887_afI.axX().isTrue() && !string.isEmpty()) {
                this.aDZ();
                int n = 2;
                int n2 = this.graphicModeSettings.iG().isTrue() ? 80 : 100;
                int n3 = 12;
                this.aUG.c(0.0f, 0.0f, n2, n3, this.graphicModeSettings.jg());
                if (!this.graphicModeSettings.iG().getValue().booleanValue()) {
                    boolean bl = this.graphicModeSettings.jp().getValue();
                    int n4 = C05125_db.minecraft.UP().cq(string);
                    if (C05125_db.jn.Mm()) {
                        C05125_db.jn.a(this.renderStringId, string, (n2 - n4) / 2, n, c03887_afI.axY(), bl);
                    } else {
                        C05125_db.minecraft.UP().a(string, (n2 - n4) / 2, n, c03887_afI.axY(), bl, false);
                    }
                } else {
                    int n5 = C05125_db.badlionFontRenderer.a(string, 11.0f, C07056_h.N08647_a.TITLE);
                    C05125_db.badlionFontRenderer.a((float)((n2 - n5) / 2), (float)(n - 2), string, 11.0f, C07056_h.N08647_a.TITLE, c03887_afI.axY());
                }
                this.aEa();
            }
        }
        super.onEvent(event);
    }

    @Override
    public int ayg() {
        return 12;
    }

    @Override
    public int ayh() {
        return this.graphicModeSettings.iG().isTrue() ? 80 : 100;
    }

    @Override
    public boolean isEnabled() {
        C03887_afI c03887_afI = C05125_db.getInstance().getWrapper().getActiveModProfile().getQuickPlay();
        return c03887_afI.isEnabled() && c03887_afI.axX().isTrue();
    }
}


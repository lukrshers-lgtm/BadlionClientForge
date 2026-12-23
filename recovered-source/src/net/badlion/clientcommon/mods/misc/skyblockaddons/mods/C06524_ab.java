/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C07056_h;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06524_ab
extends C04084_aiu {
    private final transient List<MutableInt> bJi = new ArrayList<MutableInt>();
    private transient List<String> bJj = new ArrayList<String>();
    private final transient C04708_aui aUG;
    private transient int width = 0;
    private transient int height = 0;
    private transient int bJk = 0;

    public C06524_ab() {
        super("PotionEffectsDisplay", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.MIDDLE_LEFT, 0.1f, 0.1f, 300.0f, 64.0f, 1920, 1080));
        this.aUG = new C04708_aui(this);
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(C06391_a.TICK_EVENT);
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05223_fT) {
            C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
            if (c04083_ait.showPotionOverlay.isFalse() || !C04617_asx.isOnSkyblock()) {
                return;
            }
            ++this.bJk;
            if (this.bJk % 20 != 0) {
                return;
            }
            this.bJk = 0;
            boolean bl = C05125_db.getInstance().fD().isOpen();
            this.bJj = C04083_ait.bhZ.fh(bl);
            while (this.bJj.size() > this.bJi.size()) {
                this.bJi.add(new MutableInt(-1));
            }
            this.aUC();
            float f2 = this.mz().getWidth();
            float f3 = this.mz().getHeight();
            if (f2 / f3 != 4.0f) {
                f2 = f3 * 300.0f / 64.0f;
                this.mz().setSize(f2, f3);
            }
        }
        super.onEvent(event);
    }

    @Override
    protected void eF(boolean bl) {
        int n;
        int n2;
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.showPotionOverlay.isFalse() || !C04617_asx.isOnSkyblock()) {
            return;
        }
        this.bn(this.width, this.height);
        boolean bl2 = c04083_ait.fancyFont.isTrue();
        boolean bl3 = this.graphicModeSettings.jp().booleanValue();
        int n3 = n2 = bl2 ? 1 : 2;
        int n4 = n = bl2 ? 11 : 10;
        if (c04083_ait.showPotionOverlayBackground.isTrue()) {
            this.aUG.c(0.0f, 0.0f, this.width, this.height, this.graphicModeSettings.jg());
        }
        int n5 = 0;
        for (String string : this.bJj) {
            this.a(this.bJi.get(n5), (float)n2, (float)n3, string, bl2, bl3, C02797_aCO.afV);
            n3 += n;
            ++n5;
        }
        this.aEa();
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.showPotionOverlay.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showPotionOverlay.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Potion Overlay", new Object[0]);
    }

    private void aUC() {
        boolean bl = this.graphicModeSettings.iG().booleanValue();
        int n = bl ? 22 : 20;
        int n2 = bl ? 1 : 2;
        int n3 = 0;
        int n4 = this.bJj.size() * n + n2 * 2;
        for (String string : this.bJj) {
            int n5 = this.cq(string);
            if (n5 <= n3) continue;
            n3 = n5;
        }
        this.width = n3 + n2 * 2;
        this.height = n4;
        this.width = (int)((double)this.width * (2.0 * this.getScaleY() / this.getScaleX()));
    }

    private int cq(String string) {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.fancyFont.isTrue()) {
            return C05125_db.badlionFontRenderer.a(string, 12.0f, C07056_h.N08647_a.TEXT);
        }
        return C05125_db.minecraft.UP().cq(string);
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02402_Us;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04606_asm;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05097_d;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06930_aP;
import net.badlion.clientcommon.util.C07056_h;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06490_F
extends C04084_aiu {
    private final transient MutableInt[] bFZ = new MutableInt[]{new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1)};

    public C06490_F() {
        super("EssenceDisplay", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C05097_d(C05521_l.MIDDLE_RIGHT, 0.68f, 0.5f, 2.0f));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC && this.isEnabled()) {
            this.aTN();
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.showEssenceHud.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showEssenceHud.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Essence Hud Element", new Object[0]);
    }

    public void aTN() {
        int n;
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (!this.isEnabled()) {
            return;
        }
        int n2 = 0;
        int n3 = 0;
        for (C04606_asm c04606_asm : C04606_asm.values()) {
            if (this.a(c04606_asm)) continue;
            int n4 = C04083_ait.bhi.b(c04606_asm);
            String object = String.format("%,d", n4);
            n = c04083_ait.fancyFont.isTrue() ? C05125_db.badlionFontRenderer.a(object, 15.0f, C07056_h.N08647_a.TEXT) : C05125_db.minecraft.UP().cq(object);
            n3 = Math.max(n3, n + 6 + 18);
            n2 += 18;
        }
        this.bn(n3 * 2, n2 * 2 + 2);
        C02402_Us c02402_Us = C05125_db.minecraft;
        int n5 = 0;
        for (C04606_asm c04606_asm : C04606_asm.values()) {
            if (this.a(c04606_asm)) continue;
            n = C04083_ait.bhi.b(c04606_asm);
            String string = String.format("%,d", n);
            C06920_aF.glPushMatrix();
            C06920_aF.glScaled(2.0, 2.0, 1.0);
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.aea();
            c02402_Us.UN().q(c04606_asm.getResourceLocation());
            C06930_aP.a(2.0, (double)(n5 * 18 + 2), 0.0f, 0.0f, 16.0, 16.0, 16.0f, 16.0f);
            C06920_aF.glPopMatrix();
            this.a(this.bFZ[n5], 22.0f, (float)(n5 * 18 + 4), string, c04083_ait.fancyFont.isTrue(), true, c04083_ait.showEssenceHudColor);
            ++n5;
        }
        this.aEa();
    }

    private boolean a(C04606_asm c04606_asm) {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.essenceHudIslandSpecific.isTrue()) {
            C04617_asx.N05870_b n05870_b = C04617_asx.getCurrentIsland();
            return !(c04606_asm == C04606_asm.DRAGON && n05870_b == C04617_asx.N05870_b.THE_END || c04606_asm == C04606_asm.CRIMSON && n05870_b == C04617_asx.N05870_b.CRIMSON_ISLE || c04606_asm == C04606_asm.DIAMOND && n05870_b == C04617_asx.N05870_b.CRYSTAL_HOLLOWS || c04606_asm == C04606_asm.GOLD && n05870_b == C04617_asx.N05870_b.DWARVEN_MINES || c04606_asm == C04606_asm.ICE && n05870_b == C04617_asx.N05870_b.WINTER_ISLAND || c04606_asm == C04606_asm.SPIDER && n05870_b == C04617_asx.N05870_b.SPIDERS_DEN || c04606_asm == C04606_asm.UNDEAD && n05870_b == C04617_asx.N05870_b.DUNGEON_HUB || c04606_asm == C04606_asm.WITHER && n05870_b == C04617_asx.N05870_b.DUNGEON_HUB);
        }
        switch (c04606_asm) {
            case WITHER: {
                return c04083_ait.showWitherEssenceInHud.isFalse();
            }
            case SPIDER: {
                return c04083_ait.showSpiderEssenceInHud.isFalse();
            }
            case UNDEAD: {
                return c04083_ait.showUndeadEssenceInHud.isFalse();
            }
            case DRAGON: {
                return c04083_ait.showDragonEssenceInHud.isFalse();
            }
            case GOLD: {
                return c04083_ait.showGoldEssenceInHud.isFalse();
            }
            case DIAMOND: {
                return c04083_ait.showDiamondEssenceInHud.isFalse();
            }
            case ICE: {
                return c04083_ait.showIceEssenceInHud.isFalse();
            }
            case CRIMSON: {
                return c04083_ait.showCrimsonEssenceInHud.isFalse();
            }
        }
        throw new IllegalStateException();
    }
}


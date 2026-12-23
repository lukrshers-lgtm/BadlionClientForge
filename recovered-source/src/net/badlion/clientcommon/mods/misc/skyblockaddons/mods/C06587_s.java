/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05247_fr;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C07027_cb;

public class C06587_s
extends C04084_aiu {
    private transient int app = -1;

    public C06587_s() {
        this("DungeonMap", 0.0f);
    }

    public C06587_s(String string, float f2) {
        super(string, "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.0f, f2, 191.0f, 191.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.MOUSE_EVENT);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC) {
            if (this.isEnabled()) {
                if (this.box.getHeight() != this.box.getWidth()) {
                    this.bfA();
                }
                double d2 = -1.0;
                double d3 = -1.0;
                if (C05125_db.minecraft.UT() != null && C05125_db.minecraft.UT().afV()) {
                    d2 = (double)C05125_db.minecraft.kY() / (double)C07027_cb.bCU();
                    d3 = (double)C05125_db.minecraft.UL() - (double)C05125_db.minecraft.kZ() / (double)C07027_cb.bCU();
                }
                C04083_ait.bhE.a(this.box.getX() / (float)C07027_cb.bCU(), this.box.getY() / (float)C07027_cb.bCU(), this.box.getWidth() / (float)C07027_cb.bCU(), d2, d3, this.aTm());
            }
        } else if (event instanceof C05247_fr) {
            if (C05125_db.minecraft.UT() != null && C05125_db.minecraft.UT().afV()) {
                int n = -1;
                if (C05125_db.minecraft.cG(2)) {
                    n = 2;
                } else if (C05125_db.minecraft.cG(1)) {
                    n = 1;
                } else if (C05125_db.minecraft.cG(0)) {
                    n = 0;
                }
                if (n != -1 && this.app == -1) {
                    C04083_ait.bhE.a(this.box.getX() / (float)C07027_cb.bCU(), this.box.getY() / (float)C07027_cb.bCU(), this.box.getWidth() / (float)C07027_cb.bCU(), (double)C05125_db.minecraft.kY() / (double)C07027_cb.bCU(), (double)C05125_db.minecraft.UL() - (double)C05125_db.minecraft.kZ() / (double)C07027_cb.bCU(), n, this.aTm());
                }
                this.app = n;
            } else {
                this.app = -1;
            }
        }
        super.onEvent(event);
    }

    protected int aTm() {
        return 0;
    }

    @Override
    public boolean isEnabled() {
        if (C05125_db.minecraft.kA() == null || C05125_db.minecraft.UU().afw().isOpen()) {
            return false;
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.aCK().fx((int)this.aTm()).renderMap.getValue() != false && C04617_asx.isOnSkyblock() && C04617_asx.isInDungeon();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.aCK().fx((int)this.aTm()).renderMap.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Dungeon Map", new Object[0]);
    }

    @Override
    public int ayg() {
        return (int)this.defaultBox.getHeight();
    }

    @Override
    public int ayh() {
        return (int)this.defaultBox.getWidth();
    }
}


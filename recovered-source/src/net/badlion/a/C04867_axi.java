/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04238_alp;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04865_axg;
import net.badlion.a.C05097_d;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05521_l;
import net.badlion.a.C05656_nc;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06920_aF;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class C04867_axi
extends C06681_bF {
    @C02746_aBQ
    private final MutableBoolean toggled = new MutableBoolean(true);
    private final transient C05521_l quadrant;
    private final transient int clB;
    private final transient int clC;
    private final transient C04708_aui aUG = new C04708_aui(this);
    protected transient int clD;
    protected transient int clE;

    public C04867_axi(String string, C05521_l c05521_l, int n, int n2, int n3, int n4) {
        super(string, "", false, new C02618_Yw[0]);
        this.quadrant = c05521_l;
        this.clB = n;
        this.clC = n2;
        this.clD = n3;
        this.clE = n4;
        this.cdc = true;
        this.horizontalAlignment = null;
        this.verticalAlignment = null;
        this.setShowInModslist(false);
    }

    protected void a(C04238_alp<?> c04238_alp) {
    }

    @Override
    public void refreshSettingsPage() {
        C05656_nc c05656_nc = C05125_db.getInstance().fI().r(C05656_nc.rb());
        if (c05656_nc != null) {
            c05656_nc.d(this.getParentMod());
        }
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled() || this.toggled.isFalse()) {
            return;
        }
        boolean bl = C05125_db.getInstance().fD().isOpen();
        if (!bl && !C05125_db.minecraft.Vu()) {
            return;
        }
        if (this.mz() != null && event instanceof C05206_fC) {
            if (this.getGraphicModeSettings().jg().isEnabled()) {
                this.aUG.c(0.0f, 0.0f, this.clD, this.clE, this.getGraphicModeSettings().jg());
            }
            this.bn(this.clD, this.clE);
            this.eF(bl);
            this.aEa();
        }
    }

    protected void b(MutableInt mutableInt, float f2, float f3, String string, C02797_aCO c02797_aCO) {
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = C05125_db.minecraft.UP().cq(string);
        C05521_l c05521_l = this.mz().getQuadrant();
        if (c05521_l.isCenter()) {
            f4 = (float)((double)this.mz().getWidth() / this.getScaleX() / 2.0);
            f4 -= f6;
            f2 = 0.0f;
        }
        if (c05521_l.isRightSide()) {
            f4 -= (float)((double)(f6 * 2.0f) - (double)this.mz().getWidth() / this.getScaleX());
            f2 *= -1.0f;
        }
        C06920_aF.glPushMatrix();
        C06920_aF.glTranslatef(f4 += f2, f5 += f3, 0.0f);
        this.a(mutableInt, 0.0f, 0.0f, string, false, c02797_aCO);
        C06920_aF.glPopMatrix();
    }

    @Override
    public void init() {
        super.init();
        C05097_d c05097_d = new C05097_d(this.quadrant, (float)this.clB / 1920.0f, (float)this.clC / 1080.0f, 1.0f);
        this.h(c05097_d);
    }

    @Override
    public void reset() {
        super.reset();
        this.toggled.setFalse();
    }

    @Override
    public boolean isCurrentlyEnabled() {
        return this.toggled.isTrue() && this.isEnabled();
    }

    @Override
    public String getName() {
        return "Speedrun-" + super.getName();
    }

    public String aMn() {
        return this.name;
    }

    @Override
    public C02615_Yt getParentMod() {
        return this.getActiveModProfile().getSpeedrunMod();
    }

    protected C04865_axg blg() {
        return (C04865_axg)this.getParentMod();
    }

    @Override
    public boolean apJ() {
        return false;
    }

    public MutableBoolean aoD() {
        return this.toggled;
    }
}


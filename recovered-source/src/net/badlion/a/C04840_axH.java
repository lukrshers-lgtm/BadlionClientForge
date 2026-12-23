/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02457_Vu;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04839_axG;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06920_aF;
import org.apache.commons.lang3.mutable.MutableInt;
import org.jetbrains.annotations.Nullable;

public class C04840_axH
extends C06681_bF {
    @C02746_aBQ
    public C04839_axG type;
    private transient String title = null;
    private transient int azX = 0;
    private transient C02797_aCO modColor = new C02797_aCO();
    private final transient MutableInt bIX = new MutableInt(-1);

    public C04840_axH(C04839_axG c04839_axG) {
        super("", "", false, new C02618_Yw[0]);
        this.type = c04839_axG;
        this.cdc = true;
        this.setShowInModslist(false);
    }

    public C04840_axH() {
        this(null);
    }

    @Override
    public void init() {
        super.init();
        this.h(new C04991_b(C05521_l.MIDDLE_CENTER, (float)this.type.getX() / 1920.0f, (float)this.type.getY() / 1080.0f, this.type.getWidth(), this.type.getHeight(), 1920, 1080));
    }

    @Override
    public String getName() {
        return "movableTitle-" + this.type.ordinal();
    }

    @Override
    public void onEvent(Event event) {
        if (this.isEnabled() && this.mz() != null && event instanceof C05206_fC) {
            String string = this.title;
            int n = this.azX;
            if (C05125_db.getInstance().fD().isOpen()) {
                if (string == null) {
                    string = this.type.getPreviewText();
                }
                n = 255;
            }
            if (string == null) {
                return;
            }
            C02457_Vu c02457_Vu = C05125_db.minecraft.UP();
            float f2 = this.type.getScale();
            float f3 = (float)c02457_Vu.cq(string) * f2;
            C05521_l c05521_l = this.mz().getQuadrant();
            float f4 = 0.0f;
            float f5 = 0.0f;
            if (c05521_l.isCenter()) {
                f4 = (float)((double)this.mz().getWidth() / this.getScaleX() / 2.0);
                f4 -= f3;
            }
            if (c05521_l.isRightSide()) {
                f4 = (float)((double)f4 - ((double)(f3 * 2.0f) - (double)this.mz().getWidth() / this.getScaleX()));
            }
            if (c05521_l.isMiddle()) {
                f5 = (float)((double)this.mz().getHeight() / this.getScaleY() / 2.0);
                f5 -= (float)c02457_Vu.abV() * f2;
            }
            if (c05521_l.isBottomSide()) {
                f5 = (float)((double)this.mz().getHeight() / this.getScaleY());
                f5 -= (float)c02457_Vu.abV() * f2 * 2.0f;
            }
            this.aDZ();
            C06920_aF.glPushMatrix();
            C06920_aF.glTranslatef(f4, f5, 0.0f);
            C06920_aF.glScalef(f2, f2, 1.0f);
            C05125_db.iW.aea();
            C05125_db.iW.n(770, 771, 1, 0);
            this.modColor.dL((float)n / 255.0f);
            this.a(this.bIX, 0.0f, 0.0f, string, false, this.modColor);
            C05125_db.iW.aeb();
            C06920_aF.glPopMatrix();
            this.aEa();
        }
    }

    public void setTitle(@Nullable String string) {
        this.title = string;
    }

    public void setAlpha(int n) {
        this.azX = n;
    }

    public void G(C02797_aCO c02797_aCO) {
        this.modColor = c02797_aCO;
    }

    @Override
    public C02615_Yt getParentMod() {
        return this.getActiveModProfile().getAnimations();
    }

    @Override
    public boolean apJ() {
        return false;
    }
}


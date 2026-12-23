/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.C01953_MT;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04114_ajX;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07042_cq;
import org.apache.commons.lang3.mutable.MutableInt;

public abstract class C04112_ajV
extends C04084_aiu {
    private static final C02474_WK bqo = C05125_db.jd.n("skyblockaddons", "oldbars.png");
    private final transient C04114_ajX bqp;
    private final transient MutableInt renderStringId = new MutableInt(-1);

    protected C04112_ajV(String string, C04114_ajX c04114_ajX) {
        super(string, "", true, new C02618_Yw[0]);
        this.bqp = c04114_ajX;
        switch (this.bqp) {
            case BAR: {
                this.h(new C04991_b(C05521_l.TOP_LEFT, 0.0f, 0.0f, 479.0f, 26.0f, 1920, 1080));
                break;
            }
            case TEXT: {
                this.h(new C04991_b(C05521_l.TOP_LEFT, 0.0f, 0.0f, 112.0f, 20.0f, 1920, 1080));
            }
        }
        this.setShowInModslist(false);
    }

    protected C04112_ajV(String string, C04114_ajX c04114_ajX, int n, int n2) {
        super(string, "", true, new C02618_Yw[0]);
        this.bqp = c04114_ajX;
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.0f, 0.0f, n, n2, 1920, 1080));
        this.setShowInModslist(false);
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        C04083_ait c04083_ait;
        if (event instanceof C05206_fC && C04617_asx.isOnSkyblock() && (c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons()).isEnabled() && this.f(c04083_ait)) {
            this.aDZ();
            float f2 = this.e(c04083_ait);
            boolean bl = this.h(c04083_ait) != null;
            switch (this.bqp) {
                case BAR: {
                    this.d(c04083_ait);
                    C05125_db.minecraft.UN().q(bqo);
                    int n = 5;
                    int n2 = 92;
                    int n3 = 256;
                    float f3 = (float)this.ayh() / (float)n2;
                    float f4 = (float)this.ayg() / (float)n;
                    float f5 = this.aHI();
                    float f6 = this.getValue();
                    if (f5 > 1.0f) {
                        f5 = 1.0f;
                    }
                    if (f6 > 1.0f) {
                        f6 = 1.0f;
                    }
                    int n4 = (int)(f5 * (float)n2);
                    int n5 = (int)(f6 * (float)n2);
                    int n6 = this.g(c04083_ait).ordinal() * 10;
                    C05125_db.iW.adU();
                    C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                    C05125_db.iW.aet();
                    C05125_db.iW.r(f3, f4, 1.0f);
                    C05125_db.iY.b(0, 0, 0.0f, n6, n2, n, n3, n3);
                    if (n5 > 0) {
                        C05125_db.iY.b(0, 0, 0.0f, n6 + 5, n5, n, n3, n3);
                    }
                    if (bl && n4 > 0) {
                        int n7 = this.h(c04083_ait).ordinal() * 10;
                        C05125_db.iY.b(0, 0, 0.0f, n7 + 5, n4, n, n3, n3);
                    }
                    C05125_db.iW.aeu();
                    break;
                }
                case TEXT: {
                    String string = (Object)((Object)this.g(c04083_ait)) + this.aHJ();
                    double d2 = this.ayh();
                    float f7 = 2.0f * (float)this.getScaleY();
                    float f8 = C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 11.0f * f7, string) / f7;
                    double d3 = (d2 * 0.5 + (double)f2 - (double)f8) * 0.5;
                    C06920_aF.glPushMatrix();
                    C06920_aF.glTranslatef((float)(d3 - (double)f2), 0.0f, 0.0f);
                    this.d(c04083_ait);
                    C06920_aF.glPopMatrix();
                    this.a(0, 0, this.getWidth(), this.getHeight(), c04083_ait.fancyFont.isTrue(), true, new C07042_cq(this.renderStringId, string));
                    break;
                }
                default: {
                    this.d(c04083_ait);
                }
            }
            this.aEa();
        }
        super.onEvent(event);
    }

    protected float getValue() {
        return 0.0f;
    }

    protected float aHI() {
        return 0.0f;
    }

    protected String aHJ() {
        return "";
    }

    protected void d(C04083_ait c04083_ait) {
    }

    protected float e(C04083_ait c04083_ait) {
        return 0.0f;
    }

    protected abstract boolean f(C04083_ait var1);

    protected abstract C02489_WZ g(C04083_ait var1);

    protected C02489_WZ h(C04083_ait c04083_ait) {
        return null;
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && C04617_asx.isOnSkyblock() && this.f(c04083_ait);
    }
}


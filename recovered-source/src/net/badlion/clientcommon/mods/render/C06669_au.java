/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C02618_Yw;
import net.badlion.a.C04706_aug;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05246_fq;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06670_av;
import net.badlion.clientcommon.mods.render.C06681_bF;

public class C06669_au
extends C06681_bF {
    private transient C04708_aui aUG = new C04708_aui(this);
    private int cbp = 0;
    private String cbq = "Example";

    public C06669_au() {
        super("Custom Text Ex.", "Example mod for testing custom text", false, new C02618_Yw[0]);
        this.a(C05284_gb.GRAPHICS);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.0f, 0.0f, 120.0f, 30.0f, 1920, 1080));
    }

    @Override
    public void init() {
        this.customModText.b(this);
        C04706_aug.registerCallback(this, C04706_aug.EXAMPLE, new C06670_av(this));
        super.init();
        this.customModText.bhN().a(C04706_aug.EXAMPLE, this.graphicModeSettings.ji().bBf());
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05246_fq && this.isEnabled()) {
            ++this.cbp;
            if (this.cbp > 69) {
                this.cbp = 0;
            }
            this.cbq = "Example".substring(this.cbp / 10);
        } else if (event instanceof C05206_fC) {
            this.customModText.bhR();
            this.eF(((C05206_fC)event).lw());
        }
    }

    @Override
    protected void eF(boolean bl) {
        if (!this.isEnabled()) {
            return;
        }
        this.customModText.bhS();
        boolean bl2 = !C05125_db.jn.Mm() || bl;
        this.c(this.customModText.bhU(), this.customModText.bhT(), bl2);
        this.customModText.a(this.aUG, bl);
        this.fe(bl2);
    }

    @Override
    public int ayh() {
        return this.customModText.bhU();
    }

    @Override
    public int ayg() {
        return this.customModText.bhT();
    }

    static /* synthetic */ String a(C06669_au c06669_au) {
        return c06669_au.cbq;
    }
}


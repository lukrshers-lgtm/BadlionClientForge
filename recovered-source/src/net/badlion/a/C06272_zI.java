/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C04573_asF;
import net.badlion.a.C04574_asG;
import net.badlion.a.C05125_db;
import net.badlion.a.C05264_gH;
import net.badlion.a.C05269_gM;
import net.badlion.a.C06310_zu;

public class C06272_zI
extends C06310_zu<C06272_zI> {
    protected final C02444_Vh itemStack;
    private C04574_asG rarity;
    private boolean WM = false;
    private boolean WN = false;
    private boolean WO = false;
    private boolean WP = false;
    private boolean WQ = true;

    public C06272_zI(C02449_Vm c02449_Vm) {
        this(C05125_db.minecraft.UX().a(c02449_Vm, 1));
    }

    public C06272_zI(C02382_UY c02382_UY) {
        this(C05125_db.minecraft.UX().a(c02382_UY, 1));
    }

    public C06272_zI(C02444_Vh c02444_Vh) {
        this.c(C01856_Kc.RENDER);
        this.itemStack = c02444_Vh;
        if (this.itemStack == null) {
            throw new IllegalArgumentException("itemStack cannot be null.");
        }
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        Object object;
        C05269_gM<?> c05269_gM = this.nv();
        this.a(c05269_gM.op(), c05269_gM.oe());
        float f2 = this.width / 15.0f;
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.aet();
        C05125_db.iW.s(0.0f, 0.0f, 35.0f);
        C05125_db.iW.r(f2, f2, 1.0f);
        if (this.WM) {
            object = this.VV != null && !this.WN ? this.VV : this;
            C04573_asF.bXp = true;
            C04573_asF.a(((C05264_gH)object).getX(), ((C05264_gH)object).getY(), ((C05264_gH)object).getWidth(), ((C05264_gH)object).getHeight(), this.itemStack, this.rarity, ((C05269_gM)object).oe());
            C04573_asF.bXp = false;
        }
        if (!this.itemStack.isEmpty()) {
            C05125_db.minecraft.UW().a(this.itemStack, (int)(this.x / f2), (int)(this.y / f2), this.WP, this.WQ);
        }
        C05125_db.iW.aeu();
        if (this.WO && this.itemStack.getStackSize() > 1) {
            object = String.valueOf(this.itemStack.getStackSize());
            C01953_MT c01953_MT = C01953_MT.OPEN_SANS_BOLD;
            float f3 = this.nv().om().Ji();
            float f4 = C05125_db.customFontManager.a(c01953_MT, f3, (String)object);
            C05125_db.iW.aet();
            C05125_db.iW.adZ();
            C05125_db.iW.s(0.0f, 0.0f, 40.0f);
            C05125_db.customFontManager.a(c01953_MT, this.x + this.width - f4, this.y + this.height - f3, f3, (String)object, 255, 255, 255, 255);
            C05125_db.iW.aeu();
        }
        super.a(c01739_IR);
    }

    public <T extends C06272_zI> T a(C04574_asG c04574_asG) {
        this.rarity = c04574_asG;
        this.WM = true;
        return (T)this;
    }

    public <T extends C06272_zI> T bq(boolean bl) {
        this.WM = bl;
        this.rarity = C04574_asG.fromItem(this.itemStack);
        return (T)this;
    }

    public <T extends C06272_zI> T br(boolean bl) {
        this.WN = bl;
        return (T)this;
    }

    public <T extends C06272_zI> T bs(boolean bl) {
        this.WO = bl;
        return (T)this;
    }

    public <T extends C06272_zI> T bt(boolean bl) {
        this.WP = bl;
        return (T)this;
    }

    public <T extends C06272_zI> T bu(boolean bl) {
        this.WQ = bl;
        return (T)this;
    }

    public C02444_Vh BB() {
        return this.itemStack;
    }
}


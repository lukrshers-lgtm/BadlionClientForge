/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01878_Ky;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C04048_aiK;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04053_aiP;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C05097_d;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05307_gy;
import net.badlion.a.C05362_i;
import net.badlion.clientcommon.mods.render.C06697_bV;

public abstract class C04055_aiR
extends C04054_aiQ
implements C04048_aiK {
    private final transient C05203_f defaultBox = this.aDY();
    private final transient String name;
    private transient C05203_f box;
    private transient boolean biV = false;

    protected abstract C05203_f aDY();

    public abstract String aDQ();

    public abstract void disable();

    public C04055_aiR(String string) {
        this.name = string;
    }

    public C04055_aiR(String string, C04053_aiP c04053_aiP) {
        super(c04053_aiP);
        this.name = string;
    }

    @Override
    public String getBoxId() {
        return this.getName();
    }

    @Override
    public void init() {
        C02608_Ym c02608_Ym = C05125_db.getInstance().getActiveModProfile();
        C05203_f c05203_f = c02608_Ym.getBoxForName(this.getBoxId());
        if (c05203_f != null) {
            this.box = c05203_f;
        } else {
            this.box = this.defaultBox.clone();
            this.box.setIdentifier(this.getBoxId());
            c02608_Ym.addBox(this.box);
        }
        if (this.aEb()) {
            C05125_db.getInstance().getModProfileManager().aoo().a(this.box);
            this.biV = true;
        }
        super.init();
    }

    @Override
    public void reset() {
        C02608_Ym c02608_Ym = C05125_db.getInstance().getActiveModProfile();
        if (this.box != null) {
            if (this.box instanceof C05362_i && ((C05362_i)this.box).getParent().isEditable()) {
                C05307_gy.a((C05362_i)this.box);
            }
            if (this.biV) {
                C05125_db.getInstance().getModProfileManager().aoo().b(this.box);
            }
            c02608_Ym.removeBox(this.box);
            this.box = this.defaultBox.clone();
            this.box.setIdentifier(this.getBoxId());
            c02608_Ym.addBox(this.box);
            if (this.biV) {
                C05125_db.getInstance().getModProfileManager().aoo().a(this.box);
            }
            this.biV = true;
        }
        super.reset();
    }

    public void aDZ() {
        this.fd(true);
    }

    public void fd(boolean bl) {
        if (this.mz() instanceof C05097_d) {
            throw new IllegalStateException("ComputedBox must be given a width and height when rendered!");
        }
        this.c(this.defaultBox.getWidth(), this.defaultBox.getHeight(), bl);
    }

    public void bn(int n, int n2) {
        this.c(n, n2, true);
    }

    public void c(float f2, float f3, boolean bl) {
        C06697_bV.a(f2, f3, bl, this);
    }

    protected void a(C01878_Ky c01878_Ky, boolean bl) {
        C06697_bV.a(c01878_Ky, bl, (C04048_aiK)this);
    }

    protected void e(C01878_Ky c01878_Ky) {
        C06697_bV.a(c01878_Ky, (C04048_aiK)this);
    }

    public void aEa() {
        C06697_bV.aEa();
    }

    public void fe(boolean bl) {
        C06697_bV.fe(bl);
    }

    protected boolean aEb() {
        return this.isEnabled();
    }

    @C04049_aiL(aDU=5, aDS=true)
    private void updateBox() {
        if (this.box == null) {
            return;
        }
        boolean bl = this.aEb();
        if (bl == this.biV) {
            return;
        }
        this.biV = bl;
        if (bl) {
            C05125_db.getInstance().getModProfileManager().aoo().a(this.box);
        } else {
            C05125_db.getInstance().getModProfileManager().aoo().b(this.box);
        }
    }

    @Override
    public C05203_f aDT() {
        return this.defaultBox;
    }

    @Override
    public C05203_f mz() {
        return this.box;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public void g(C05203_f c05203_f) {
        this.box = c05203_f;
    }

    @Override
    public boolean Lk() {
        return C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().fancyFont.isTrue();
    }
}


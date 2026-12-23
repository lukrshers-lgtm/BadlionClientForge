/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import net.badlion.a.C02374_UQ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02874_aDm;
import net.badlion.a.C02890_aEB;
import net.badlion.a.C02933_aEs;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06434_F;
import net.badlion.clientcommon.util.C06936_aV;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class C02929_aEo
extends C02933_aEs {
    protected static final Logger LOGGER = LogManager.getLogger(C02929_aEo.class);
    private final C03379_aNN aAQ;
    private final C02874_aDm cxy;
    private String key;
    protected boolean smooth;

    protected C02929_aEo(C03379_aNN c03379_aNN, C02874_aDm c02874_aDm) {
        this.aAQ = c03379_aNN;
        this.cxy = c02874_aDm;
    }

    public C02929_aEo bvB() {
        this.smooth = true;
        return this;
    }

    protected String bvC() {
        if (this.key == null) {
            this.key = C05125_db.getInstance().eY().a(this.aAQ);
        }
        return this.key;
    }

    protected abstract C02890_aEB c(C02444_Vh var1, boolean var2);

    protected abstract C02890_aEB ap(C02444_Vh var1);

    public abstract boolean aq(C02444_Vh var1);

    @Override
    public boolean a(C02374_UQ c02374_UQ, C02444_Vh c02444_Vh, C06936_aV c06936_aV, boolean bl) {
        if (this.smooth) {
            C05125_db.iW.dg(7425);
        }
        if (c06936_aV != C06936_aV.GUI) {
            if (!bl) {
                this.ar(c02444_Vh);
            }
            if (!this.aq(c02444_Vh)) {
                LOGGER.debug("Not rendering item model because textures are not loaded {}", (Object)this.key);
                return false;
            }
            this.c(c02374_UQ, c02444_Vh, c06936_aV, bl);
        } else if (C05125_db.getInstance().eY().a(this.ap(c02444_Vh))) {
            C05125_db.iW.n(770, 771, 1, 771);
            boolean bl2 = C04083_ait.bho.shouldRenderGreenBow(c02444_Vh, c06936_aV, true);
            if (bl2) {
                C06434_F.bnO.bind();
            }
            C05265_gI.b(-1.0f, -1.0f, 0.0f, 0.0f, 2.0f, 2.0f);
            if (bl2) {
                C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            }
        }
        if (this.smooth) {
            C05125_db.iW.dg(7424);
        }
        return true;
    }

    @Override
    public boolean b(C02374_UQ c02374_UQ, C02444_Vh c02444_Vh, C06936_aV c06936_aV, boolean bl) {
        if (c06936_aV != C06936_aV.GUI) {
            return this.aq(c02444_Vh);
        }
        return true;
    }

    @Override
    protected void bvD() {
        if (C05125_db.getInstance().fr().is1_12AndUp()) {
            C05125_db.iW.r(2.0f, 2.0f, 0.0f);
        }
        C05125_db.iW.A(180.0f, 1.0f, 0.0f, 0.0f);
    }

    protected boolean ar(C02444_Vh c02444_Vh) {
        return C05125_db.getInstance().eY().a(this.c(c02444_Vh, true));
    }

    protected void c(C02374_UQ c02374_UQ, C02444_Vh c02444_Vh, C06936_aV c06936_aV, boolean bl) {
        this.cxy.buo();
    }

    @Override
    public boolean bvE() {
        return this.cxy.bun();
    }

    public C03379_aNN bvF() {
        return this.aAQ;
    }

    public C02874_aDm bvG() {
        return this.cxy;
    }
}


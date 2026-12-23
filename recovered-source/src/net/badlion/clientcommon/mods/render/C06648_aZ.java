/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.render;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02470_WG;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C02509_Wt;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05229_fZ;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06702_ba;
import net.badlion.clientcommon.mods.render.C06703_bb;
import net.badlion.clientcommon.util.C06890_E;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06966_az;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06648_aZ
extends C02615_Yt {
    private static final Logger LOGGER = LogManager.getLogger(C06648_aZ.class);
    public static final List<String> cbT = new ArrayList<String>();
    @C02746_aBQ
    private final MutableBoolean darkInventoryBackground = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableDouble blurAmount = new MutableDouble(0.4);
    @C02746_aBQ
    private final C06966_az oldBlur = new C06966_az(false);
    private static float cbU;

    public C06648_aZ() {
        super(C01883_LC.cW("Inventory Blur"), C01883_LC.cW("Blurs the background of inventories and overlays"), false, C02618_Yw.VISUAL);
        this.iconDimension = new C06935_aU(70, 58);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931280-Inventory-Blur");
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.TICK_EVENT);
        this.registerEvent(C06391_a.WORLD_RENDER_LAST);
        super.init();
        if (C05125_db.getInstance().fr().is1_21_5AndUp()) {
            this.oldBlur.a(false, "Old blur broken in 1.21.5");
        }
    }

    @Override
    public void reset() {
        this.blurAmount.setValue(0.4);
        this.oldBlur.setValue(false);
        this.darkInventoryBackground.setValue(false);
        C06890_E.bAF();
        super.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        if (C02470_WG.aid()) {
            c02585_YP.a(C02580_YK.GENERAL).fh(C01883_LC.b("The Optifine \"Fast Render\" option must be disabled for this feature to work.", new Object[0]));
        }
        c02585_YP.a(C02580_YK.GENERAL).a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Old Blur", new Object[0]), this.oldBlur, new C06702_ba(this))});
        c02585_YP.a(C02580_YK.GENERAL).a(new C02661_Zm(C01883_LC.b("Blur Amount", new Object[0]), new C06703_bb(this), this.blurAmount.floatValue(), 0.0f, 2.0f, 0.01f), new C02657_Zi(C01883_LC.b("Dark Inventory", new Object[0]), this.darkInventoryBackground));
        return c02585_YP.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05223_fT) {
            if (this.oldBlur.isTrue() && C06890_E.isRunning()) {
                this.gk(false);
            }
        } else if (event instanceof C05229_fZ && C05125_db.minecraft.Vw().isEnabled() && C05125_db.js.AD() && this.beW()) {
            C05125_db.js.an(4.0f * this.blurAmount.floatValue());
        }
        super.onEvent(event);
    }

    public boolean beV() {
        if (!this.isEnabled()) {
            return false;
        }
        if (this.oldBlur.isFalse()) {
            return false;
        }
        return this.beW();
    }

    public boolean beW() {
        if (C05125_db.getInstance().fC().ayw()) {
            return false;
        }
        C02508_Ws c02508_Ws = C05125_db.minecraft.UT();
        if (!this.isEnabled() || c02508_Ws == null) {
            return false;
        }
        if (c02508_Ws instanceof C02509_Wt) {
            return false;
        }
        if (c02508_Ws.afV()) {
            return false;
        }
        if (c02508_Ws.afS()) {
            return true;
        }
        return C05125_db.minecraft.kA() != null;
    }

    @Override
    public void setForceDisabled(boolean bl) {
        boolean bl2 = this.isEnabled();
        super.setForceDisabled(bl);
        if (bl && bl2 && this.oldBlur.isTrue()) {
            C06890_E.bAC();
        }
    }

    @Override
    public void setEnabled(boolean bl) {
        super.setEnabled(bl);
        C06890_E.bAC();
        this.gk(true);
        if (bl && !C05125_db.minecraft.Vw().isEnabled()) {
            C05125_db.getInstance().fI().a((C06223_yM)new C05823_qk(C01883_LC.b("Shader Mod", new Object[0]), C01883_LC.b("Fast Render and Anti Aliasing must be disabled for this feature to work.", new Object[0]), C01883_LC.b("Ok", new Object[0]), null, null), true);
            super.setEnabled(false);
        }
    }

    public void bdR() {
        if (this.isEnabled()) {
            this.bdS();
        }
    }

    private void bdS() {
        if (this.oldBlur.isTrue()) {
            C06890_E.bdR();
            this.gk(true);
        }
    }

    public void gk(boolean bl) {
        if (this.oldBlur.isTrue()) {
            float f2;
            float f3 = f2 = this.beV() ? 1.0f : 0.0f;
            if (bl || cbU != f2) {
                cbT.forEach(string -> {
                    if (C06890_E.a(string, "Inventory", f2, 0.0f, 0.0f)) {
                        C06890_E.a(string, "BlurDir", this.blurAmount.floatValue(), 0.0f);
                        cbU = f2;
                        LOGGER.info("[InventoryBlur] Uniforms updated to : " + f2);
                    }
                });
            }
        }
    }

    public void bdT() {
        cbU = -1.0f;
    }

    public boolean beX() {
        return this.darkInventoryBackground.booleanValue();
    }

    static /* synthetic */ MutableDouble a(C06648_aZ c06648_aZ) {
        return c06648_aZ.blurAmount;
    }

    static {
        if (C05125_db.getInstance().fr().is1_21_6AndUp()) {
            cbT.add("minecraft:blc_blur_v2.0-1.21.6/1");
            cbT.add("minecraft:blc_blur_v2.0-1.21.6/2");
        } else if (C05125_db.getInstance().fr().is1_21_2AndUp()) {
            cbT.add("program/blc_inventoryblur-new");
        } else {
            cbT.add("blc_inventoryblur");
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import java.util.concurrent.TimeUnit;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04569_asB;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05162_eL;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.PersistentValuesManager;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07042_cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06528_af
extends C04084_aiu {
    private static final C02444_Vh bJr = C04569_asB.b("\u00a7f\u00a7f\u00a77[Lvl 100] \u00a76Rock", null, "1ed7c993-8190-3055-a48c-f70f71b17284", "cb2b5d48e57577563aca31735519cb622219bc058b1f34648b67b8e71bc0fa");
    private final transient MutableInt stringRenderId = new MutableInt(-1);
    private final transient Cache<C02554_Xl, Boolean> bJs = Caffeine.newBuilder().expireAfterWrite(1L, TimeUnit.SECONDS).build();

    public C06528_af() {
        super("RockPetDisplay", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_CENTER, 0.5f, 0.0f, 102.0f, 31.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(C06391_a.BLOCK_CHANGE);
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        Object object;
        Object object2;
        if (!this.isEnabled()) {
            return;
        }
        PersistentValuesManager persistentValuesManager = C04083_ait.bhr;
        PersistentValuesManager.a a2 = persistentValuesManager.aFf();
        if (event instanceof C05162_eL && this.bJs.getIfPresent(object2 = ((C05162_eL)(object = (C05162_eL)event)).kx()) != null && (((C05162_eL)object).kz().alX().akL() || ((C05162_eL)object).kz().alX().alO())) {
            ++a2.oresMined;
            this.bJs.invalidate(object2);
        }
        if (event instanceof C05206_fC) {
            this.aDZ();
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C06920_aF.glPushMatrix();
            C06920_aF.glScaled(2.0, 2.0, 1.0);
            this.a(bJr, 0, -1);
            C06920_aF.glPopMatrix();
            object = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            object2 = String.valueOf(a2.oresMined);
            this.b(18, 0, ((C04083_ait)object).fancyFont.isTrue(), new C07042_cq(this.stringRenderId, (String)object2, 1.0f));
            this.aEa();
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.showRockPetCounter.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showRockPetCounter.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Rock Pet Counter", new Object[0]);
    }

    public void d(C02541_XY c02541_XY, C02554_Xl c02554_Xl) {
        if (!this.isEnabled() || !this.i(c02541_XY)) {
            return;
        }
        this.bJs.put((Object)c02554_Xl, (Object)true);
    }

    public boolean i(C02541_XY c02541_XY) {
        return c02541_XY.alX().akn() || c02541_XY.amm() || c02541_XY.amn() || c02541_XY.alX().alN();
    }
}


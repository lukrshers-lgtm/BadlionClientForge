/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05246_fq;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06920_aF;

public class C06533_ak
extends C04084_aiu {
    private static final C02444_Vh bKn = C05125_db.minecraft.UX().b(C02449_Vm.BONE);
    private transient int bKo = 0;

    public C06533_ak() {
        super("SkeletonHelmetCounter", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.0f, 0.0f, 94.0f, 31.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05246_fq) {
            int n = 0;
            for (C02367_UJ c02367_UJ : C05125_db.minecraft.kA().getEntities()) {
                C02367_UJ c02367_UJ2;
                if (!c02367_UJ.Xa() || (c02367_UJ2 = c02367_UJ.Xi()) == null || !c02367_UJ2.WP() || !c02367_UJ2.zM() || !(c02367_UJ.f(C05125_db.minecraft.UQ()) <= 64.0)) continue;
                ++n;
            }
            this.bKo = Math.min(3, n);
        }
        if (event instanceof C05206_fC) {
            C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            boolean bl = C05125_db.getInstance().fD().isOpen();
            if (C04617_asx.isOnSkyblock() && c04083_ait.isEnabled() && c04083_ait.skeletonHelmetBar.isTrue() && (C04083_ait.bhc.aFT() && this.bKo != 0 || bl)) {
                this.aDZ();
                C06920_aF.glPushMatrix();
                C06920_aF.glScaled(2.0, 2.0, 1.0);
                int n = bl ? 3 : this.bKo;
                C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                for (int i = 0; i < n; ++i) {
                    this.a(bKn, i * 16, 0);
                }
                C06920_aF.glPopMatrix();
                this.aEa();
            }
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return C04617_asx.isOnSkyblock() && c04083_ait.isEnabled() && c04083_ait.skeletonHelmetBar.isTrue();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.skeletonHelmetBar.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Skeleton Helmet Bones Bar", new Object[0]);
    }
}


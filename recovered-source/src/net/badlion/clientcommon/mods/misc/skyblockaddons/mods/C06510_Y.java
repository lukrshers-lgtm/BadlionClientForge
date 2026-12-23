/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02417_VG;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07042_cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06510_Y
extends C04084_aiu {
    private static final C02474_WK bJe = C05125_db.jd.n("skyblockaddons", "icons/book.png");
    private final transient MutableInt stringRenderId = new MutableInt(-1);

    public C06510_Y() {
        super("LegionCounter", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.MIDDLE_RIGHT, 0.2484375f, 0.2979351f, 147.0f, 31.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC) {
            String string;
            C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (!c04083_ait.isEnabled() || c04083_ait.showLegionCounter.isFalse()) {
                return;
            }
            C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
            if (c02374_UQ == null) {
                return;
            }
            this.aDZ();
            boolean bl = false;
            for (int i = 1; i < 5; ++i) {
                C02425_VO object;
                Object object2;
                C02444_Vh c02444_Vh = c02374_UQ.cI(i);
                if (c02444_Vh.isEmpty() || !c02444_Vh.aaN() || !((Optional)(object2 = c02444_Vh.aaP())).isPresent() || !(object = (C02425_VO)((Optional)object2).get()).ej("enchantments") || !object.en("enchantments").ej("ultimate_legion")) continue;
                bl = true;
                break;
            }
            if (bl) {
                int n = 0;
                for (C02374_UQ c02374_UQ2 : C05125_db.minecraft.kA().anh()) {
                    UUID uUID = c02374_UQ2.WM();
                    C02417_VG c02417_VG = C05125_db.minecraft.UZ();
                    if (Objects.equals(c02374_UQ.WM(), uUID) || uUID.version() != 4 || !(c02374_UQ.c(c02374_UQ2) <= 900.0) || c02417_VG == null || c02417_VG.o(uUID) == null) continue;
                    ++n;
                }
                string = String.valueOf(Math.min(n, 20));
                if (n > 20) {
                    string = string + "+";
                }
            } else {
                string = (Object)((Object)C02489_WZ.RED) + "0";
            }
            C06920_aF.glPushMatrix();
            C06920_aF.glScalef(2.0f, 2.0f, 1.0f);
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.aea();
            C05125_db.jl.a(bJe);
            C05125_db.iY.b(0, 0, 16.0f, 0.0f, 16, 16, 16.0f, 16.0f);
            C06920_aF.glPopMatrix();
            this.b(20, 0, c04083_ait.fancyFont.isTrue(), new C07042_cq(this.stringRenderId, string, 1.0f));
            this.aEa();
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.showLegionCounter.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showLegionCounter.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Legion Player Counter", new Object[0]);
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import com.google.common.collect.ImmutableList;
import java.util.Optional;
import java.util.UUID;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04610_asq;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07042_cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06526_ad
extends C04084_aiu {
    private static final C02444_Vh bJm = C04610_asq.i("", UUID.randomUUID().toString(), "bc8b15e85ed225c21c32367da7be244779e36afe7f7563a6a570a717cb5be1b1");
    private final transient MutableInt bIX = new MutableInt(-1);
    private transient C04083_ait bGg;
    private transient int bJn;
    private transient int adj = 0;

    public C06526_ad() {
        super("Prehistoric Egg Display", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.MIDDLE_LEFT, 0.6594f, 0.375f, 130.0f, 30.0f, 1920, 1080));
    }

    @Override
    public boolean isEnabled() {
        if (this.bGg == null) {
            this.bGg = this.getActiveModProfile().getSkyblockAddons();
        }
        return this.bGg.isEnabled() && C04617_asx.isOnSkyblock() && this.bGg.showPrehistoricEggSteps.isTrue();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showPrehistoricEggSteps.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Prehistoric Egg Blocks Walked", new Object[0]);
    }

    @Override
    public void init() {
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.TICK_EVENT);
        super.init();
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof C05206_fC) {
            C02797_aCO c02797_aCO;
            int n;
            boolean bl = C05125_db.getInstance().fD().isOpen();
            int n2 = n = bl ? 999999 : this.bJn;
            if (!bl && n == -1) {
                return;
            }
            this.aDZ();
            C06920_aF.glPushMatrix();
            C06920_aF.glScaled(2.0, 2.0, 1.0);
            this.aUD();
            C06920_aF.glPopMatrix();
            C02797_aCO c02797_aCO2 = this.bGg.prehistoricDynamicColor.isTrue() ? ((c02797_aCO = this.gs(n)) == null ? this.bGg.prehistoricTextColor : c02797_aCO) : this.bGg.prehistoricTextColor;
            this.b(20, 0, this.bGg.fancyFont.booleanValue(), new C07042_cq(this.bIX, String.valueOf(n), c02797_aCO2));
            this.aEa();
        } else if (event instanceof C05223_fT) {
            if (this.adj == 0) {
                this.bJn = this.aUE();
            }
            this.adj = (this.adj + 1) % 10;
        }
    }

    private C02797_aCO gs(int n) {
        if (n <= 4000) {
            return C02489_WZ.WHITE.getModColor();
        }
        if (n <= 10000) {
            return C02489_WZ.GREEN.getModColor();
        }
        if (n <= 20000) {
            return C02489_WZ.BLUE.getModColor();
        }
        if (n <= 40000) {
            return C02489_WZ.DARK_PURPLE.getModColor();
        }
        if (n <= 100000) {
            return C02489_WZ.GOLD.getModColor();
        }
        return null;
    }

    private void aUD() {
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        this.a(bJm, 0, -1);
    }

    private int aUE() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return -1;
        }
        ImmutableList immutableList = c02374_UQ.YN() == null ? ImmutableList.of() : c02374_UQ.YN().getContents();
        for (C02444_Vh c02444_Vh : immutableList) {
            C02425_VO c02425_VO;
            if (c02444_Vh.isEmpty()) continue;
            Optional<C02425_VO> optional = c02444_Vh.aaP();
            if (c02444_Vh.getDisplayName() == null || !C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName()).contains("Prehistoric Egg") || !optional.isPresent() || !(c02425_VO = optional.get()).ej("blocks_walked")) continue;
            return c02425_VO.ek("blocks_walked");
        }
        return -1;
    }
}


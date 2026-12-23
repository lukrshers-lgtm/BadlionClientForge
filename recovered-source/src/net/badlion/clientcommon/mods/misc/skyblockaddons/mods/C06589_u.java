/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.text.DecimalFormat;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04145_akB;
import net.badlion.a.C04148_akE;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07042_cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06589_u
extends C04084_aiu {
    private final transient MutableInt[] bFZ = new MutableInt[]{new MutableInt(-1), new MutableInt(-1), new MutableInt(-1)};

    public C06589_u() {
        super("DungeonMilestone", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.0f, 0.0f, 193.0f, 41.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC && this.isEnabled()) {
            boolean bl = C05125_db.getInstance().fD().isOpen();
            if (!bl && !C04617_asx.isInDungeon()) {
                return;
            }
            C04148_akE c04148_akE = C04083_ait.bhE.aIY();
            if (c04148_akE == null) {
                if (bl) {
                    c04148_akE = new C04148_akE(C04145_akB.HEALER);
                } else {
                    return;
                }
            }
            this.aDZ();
            String string = "Milestone " + c04148_akE.getLevel();
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C06920_aF.glPushMatrix();
            C06920_aF.glScaled(2.0, 2.0, 1.0);
            this.a(c04148_akE.aJE().getItem(), 0, -1);
            C06920_aF.glPopMatrix();
            C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            C02797_aCO c02797_aCO = c04083_ait.dungeonMilestoneColor;
            C02797_aCO c02797_aCO2 = c04083_ait.dungeonMilestoneValueColor;
            double d2 = Double.parseDouble(c04148_akE.getValue());
            DecimalFormat decimalFormat = new DecimalFormat("#,###");
            float f2 = 2.0f * (float)this.getScaleY();
            float f3 = C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 11.0f * f2, string) / f2;
            this.a((int)(f3 / 2.0f + 18.0f), 0, 0, this.getHeight(), c04083_ait.fancyFont.isTrue(), true, new C07042_cq(this.bFZ[0], string, 1.0f, c02797_aCO), new C07042_cq(this.bFZ[1], decimalFormat.format(d2), 1.0f, c02797_aCO2));
            this.aEa();
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.showDungeonMilestoneDisplay.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showDungeonMilestoneDisplay.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Milestone Display", new Object[0]);
    }
}


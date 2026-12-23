/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.EnumMap;
import java.util.Map;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02402_Us;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04606_asm;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05217_fN;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06930_aP;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06585_q
extends C04084_aiu {
    private final transient MutableInt[] bFZ = new MutableInt[]{new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1)};
    private final transient Map<C04606_asm, Integer> bGK = new EnumMap<C04606_asm, Integer>(C04606_asm.class);

    public C06585_q() {
        super("DungeonCollectedEssencesDisplay", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.MIDDLE_LEFT, 0.68f, 0.5f, 145.0f, 135.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(C06391_a.SKYBLOCK_ESSENCE_UPDATE);
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC) {
            if (this.isEnabled()) {
                boolean bl = C05125_db.getInstance().fD().isOpen();
                if (!bl && !C04617_asx.isInDungeon()) {
                    return;
                }
                this.aDZ();
                this.a(0, 0, bl, !bl);
                this.aEa();
            }
        } else if (event instanceof C05217_fN) {
            C05217_fN c05217_fN = (C05217_fN)event;
            this.bGK.compute(c05217_fN.lE(), (c04606_asm, n) -> n == null ? c05217_fN.lG() : n + c05217_fN.lG());
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.showDungeonCollectedEssencesDisplay.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showDungeonCollectedEssencesDisplay.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Collected Essences Display", new Object[0]);
    }

    public void a(int n, int n2, boolean bl, boolean bl2) {
        if (!this.isEnabled()) {
            return;
        }
        C02402_Us c02402_Us = C05125_db.minecraft;
        int n3 = n;
        int n4 = c02402_Us.UP().cq("99");
        int n5 = 0;
        for (C04606_asm c04606_asm : C04606_asm.values()) {
            int n6 = this.bGK.getOrDefault((Object)c04606_asm, 0);
            if (bl) {
                n6 = 99;
            } else if (n6 <= 0 && bl2) continue;
            int n7 = n5 % 2;
            int n8 = n5 / 2;
            if (n7 == 0) {
                n3 = n;
            } else if (n7 == 1) {
                n3 = n + 18 + 2 + n4 + 5;
            }
            int n9 = n2 + n8 * 18;
            C06920_aF.glPushMatrix();
            C06920_aF.glScaled(2.0, 2.0, 1.0);
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.aea();
            c02402_Us.UN().q(c04606_asm.getResourceLocation());
            C06930_aP.a((double)n3, (double)n9, 0.0f, 0.0f, 16.0, 16.0, 16.0f, 16.0f);
            C06920_aF.glPopMatrix();
            C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            this.a(this.bFZ[n5], (float)(n3 + 18 + 2), (float)(n9 + 2), String.valueOf(n6), c04083_ait.fancyFont.isTrue(), true, c04083_ait.collectedEssencesDisplayColor);
            ++n5;
        }
    }

    public void aTl() {
        this.bGK.clear();
    }
}


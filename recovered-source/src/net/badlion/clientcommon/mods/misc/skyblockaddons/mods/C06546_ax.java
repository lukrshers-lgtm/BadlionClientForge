/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04364_aoI;
import net.badlion.a.C04569_asB;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07042_cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06546_ax
extends C04084_aiu {
    private final transient MutableInt renderStringId = new MutableInt(-1);

    public C06546_ax() {
        super("ToxicArrowPoisonCounter", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_RIGHT, 0.8594f, 0.375f, 201.0f, 31.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.CHAT_RECEIVED);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC && this.isEnabled()) {
            boolean bl = C05125_db.getInstance().fD().isOpen();
            int n = this.aUX();
            if (n == 0) {
                if (bl) {
                    n = 13;
                } else {
                    return;
                }
            }
            C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            this.aDZ();
            C06920_aF.glPushMatrix();
            C06920_aF.glScaled(2.0, 2.0, 1.0);
            this.aUW();
            C06920_aF.glPopMatrix();
            if (c04083_ait.toxicArrowPoisonMode == N08040_a.FULL) {
                this.b(17, 0, c04083_ait.fancyFont.isTrue(), new C07042_cq(this.renderStringId, String.format("Arrow Poison: %,d", n), 1.0f, new C02797_aCO(-1)));
            } else {
                String string = String.format("%,d", n);
                int n2 = C05125_db.minecraft.UP().cq(string);
                this.b(16 - n2, 3, c04083_ait.fancyFont.isTrue(), new C07042_cq(this.renderStringId, String.format("%,d", n), 1.0f, new C02797_aCO(-1)));
            }
            this.aEa();
        }
        super.onEvent(event);
    }

    private void aUW() {
        C04364_aoI c04364_aoI = C04083_ait.bhy.aFL().get("TOXIC_ARROW_POISON");
        if (c04364_aoI != null) {
            this.a(c04364_aoI.BB(), 0, -1);
        }
    }

    public int aUX() {
        if (C05125_db.minecraft.UQ() == null) {
            return 0;
        }
        int n = 0;
        for (C02444_Vh c02444_Vh : C05125_db.minecraft.UQ().YN().getContents()) {
            String string;
            if (c02444_Vh == null || c02444_Vh.isEmpty() || !"TOXIC_ARROW_POISON".equals(string = C04569_asB.ad(c02444_Vh))) continue;
            n += c02444_Vh.getStackSize();
        }
        return n;
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.toxicArrowPoisonHud.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.toxicArrowPoisonHud.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Toxic Arrow Poison Hud Element", new Object[0]);
    }

    public static enum N08040_a {
        FULL(C01883_LC.cW("Full")),
        COMPACT(C01883_LC.cW("Compact"));

        private final String prettyName;

        private N08040_a(String string2) {
            this.prettyName = string2;
        }

        public String getPrettyName() {
            return C01883_LC.translate(this.prettyName, new Object[0]);
        }
    }
}


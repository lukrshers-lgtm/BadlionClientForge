/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.Locale;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02505_Wp;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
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
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06579_k
extends C04084_aiu {
    private static final Logger LOGGER = LogManager.getLogger(C06579_k.class);
    private final transient MutableInt renderStringId = new MutableInt(-1);
    private transient C04083_ait skyblockAddons;

    public C06579_k() {
        super("CookieBuffTimer", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_RIGHT, 0.6594f, 0.375f, 201.0f, 31.0f, 1920, 1080));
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
            String string = this.fO(bl);
            if (string.isEmpty()) {
                if (bl) {
                    string = "1:23";
                } else {
                    return;
                }
            }
            this.aDZ();
            C06920_aF.glPushMatrix();
            C06920_aF.glScaled(2.0, 2.0, 1.0);
            this.aTg();
            C06920_aF.glPopMatrix();
            this.b(17, 0, this.skyblockAddons.fancyFont.isTrue(), new C07042_cq(this.renderStringId, string, 1.0f, this.skyblockAddons.boosterCookieTimerColor));
            this.aEa();
        }
        super.onEvent(event);
    }

    private void aTg() {
        C02444_Vh c02444_Vh = C05125_db.minecraft.UX().b(C02449_Vm.COOKIE);
        this.a(c02444_Vh, 0, -1);
    }

    public String fO(boolean bl) {
        String string;
        C02505_Wp c02505_Wp = C05125_db.minecraft.UU().afw();
        C02555_Xm c02555_Xm = c02505_Wp.afC();
        String string2 = string = c02555_Xm == null ? "" : C02489_WZ.getTextWithFormattingCodesFromAmpersand(c02555_Xm.ajp());
        if (string.isEmpty()) {
            return string;
        }
        if (bl) {
            return "52:02";
        }
        String[] stringArray = string.split("Cookie Buff");
        if (stringArray.length > 1) {
            String[] stringArray2;
            String string3 = stringArray[1].replace("\n", "");
            if ((string3 = string3.substring(0, string3.indexOf("s")) + "s").toLowerCase(Locale.ROOT).contains("not active! ")) {
                string3 = "";
            } else if (string3.contains("d ") && string3.contains("h ") && string3.contains("m ") && string3.endsWith("s") && (stringArray2 = string3.split(" ")).length >= 4) {
                try {
                    int n = Integer.parseInt(stringArray2[0].replace("d", ""));
                    int n2 = Integer.parseInt(stringArray2[1].replace("h", ""));
                    int n3 = Integer.parseInt(stringArray2[2].replace("m", ""));
                    int n4 = Integer.parseInt(stringArray2[3].replace("s", ""));
                    int n5 = n * 24 + n2;
                    if (this.skyblockAddons.boosterCookieTimeLimit.isTrue() && n5 > this.skyblockAddons.hoursLeftToShowCookieTimer.getValue()) {
                        return "";
                    }
                    if (n > 1) {
                        string3 = C01883_LC.b("{0} days", n);
                    } else if (n5 > 0) {
                        string3 = C01883_LC.b("{0} hours", n5);
                    } else {
                        String string4 = n3 < 10 ? "0" + n3 : "" + n3;
                        String string5 = n4 < 10 ? "0" + n4 : "" + n4;
                        string3 = string4 + ":" + string5;
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    LOGGER.warn("Failed to parse Cookie Buff timer: '" + string3 + "'");
                }
            }
            return string3;
        }
        return "";
    }

    @Override
    public boolean isEnabled() {
        if (this.skyblockAddons == null) {
            this.skyblockAddons = this.getActiveModProfile().getSkyblockAddons();
        }
        return this.skyblockAddons.isEnabled() && this.skyblockAddons.showBoosterCookieTimer.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showBoosterCookieTimer.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Booster Cookie Timer", new Object[0]);
    }
}


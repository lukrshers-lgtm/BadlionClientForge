/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02450_Vn;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05165_eO;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06455_i;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07045_ct;
import org.apache.commons.lang3.mutable.MutableInt;
import org.jetbrains.annotations.NotNull;

public class C06512_a
extends C04084_aiu {
    private static final C02444_Vh bFJ = C05125_db.minecraft.UX().b(C02449_Vm.DIAMOND_SWORD);
    private static final Pattern bFK = Pattern.compile(".*This ability is on cooldown for (.*?)s.*");
    private static final Pattern bFL = Pattern.compile(".*Ability: ([A-Za-z -]+).*");
    private static final Pattern bFM = Pattern.compile("No more charges, next one in (\\d+)(\\.\\d+)?s!");
    private final transient C04708_aui bFN = new C04708_aui(this);
    private final transient MutableInt bFO = new MutableInt(-1);
    private final transient MutableInt bFP = new MutableInt(-1);
    @NotNull
    private transient C02444_Vh bFQ = C02450_Vn.aLm;
    private transient String bFR;
    private transient long bFS;
    private transient int adj;
    private transient C04083_ait skyblockAddons;

    public C06512_a() {
        super("Ability Cooldown Timer", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.6594f, 0.375f, 195.0f, 50.0f, 1920, 1080));
    }

    @Override
    public void init() {
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.TICK_EVENT);
        super.init();
    }

    @Override
    public boolean isEnabled() {
        if (this.skyblockAddons == null) {
            this.skyblockAddons = this.getActiveModProfile().getSkyblockAddons();
        }
        return this.skyblockAddons.isEnabled() && this.skyblockAddons.showAbilityCooldownTimer.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showAbilityCooldownTimer.setValue(false);
        super.setDisabled();
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof C05223_fT) {
            if (this.bFR == null || this.bFS <= 0L) {
                return;
            }
            if (this.adj == 20) {
                this.bFS -= 1000L;
                this.adj = 0;
            }
            ++this.adj;
        } else if (event instanceof C05206_fC) {
            int n;
            boolean bl;
            boolean bl2 = C05125_db.getInstance().fD().isOpen();
            if (!bl2) {
                if (this.bFR == null) {
                    return;
                }
                if (this.bFS <= 0L) {
                    this.bFR = null;
                    this.bFS = 0L;
                    return;
                }
            }
            String string = this.bFR;
            long l = this.bFS;
            C02444_Vh c02444_Vh = this.bFQ;
            if (bl2) {
                string = "Ability Preview  ";
                l = 120000L;
                c02444_Vh = bFJ;
            }
            int n2 = (c02444_Vh != null ? 18 : 0) + C05125_db.minecraft.UP().cq(string) * 2 + 20;
            this.bn(n2, this.ayg());
            C02797_aCO c02797_aCO = this.skyblockAddons.abilityCooldownDynamicColor.isTrue() ? (l <= 10000L ? C02489_WZ.DARK_GREEN.getModColor() : (l <= 30000L ? C02489_WZ.GREEN.getModColor() : (l <= 60000L ? C02489_WZ.YELLOW.getModColor() : C02489_WZ.RED.getModColor()))) : this.skyblockAddons.abilityCooldownColor;
            boolean bl3 = bl = this.skyblockAddons.abilityCooldownItem.isTrue() && c02444_Vh != null;
            if (!bl) {
                int n3 = C05125_db.minecraft.UP().cq(string);
                n = n2 / 2 / 2 - n3 / 2;
                this.a(this.bFO, (float)n, 3.0f, string, C02489_WZ.GOLD.getModColor());
            } else {
                this.a(this.bFO, 18.0f, 3.0f, string, C02489_WZ.GOLD.getModColor());
            }
            String string2 = C07045_ct.formatTime(l);
            n = C05125_db.minecraft.UP().cq(string2);
            int n4 = n2 / 2 / 2 - n / 2;
            this.a(this.bFP, (float)n4, 14.0f, C07045_ct.formatTime(l), c02797_aCO);
            if (bl) {
                C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                C06920_aF.glPushMatrix();
                C06920_aF.glScaled(2.0, 2.0, 1.0);
                C06920_aF.glTranslatef(1.0f, 5.0f, 0.0f);
                this.a(c02444_Vh, 0, -1);
                C06920_aF.glPopMatrix();
            }
            this.bFN.c(0.0f, 0.0f, n2, this.ayg(), this.graphicModeSettings.jg());
            this.aEa();
        }
    }

    public void e(C05165_eO c05165_eO) {
        if (!this.isEnabled()) {
            return;
        }
        String string = C02489_WZ.getTextWithoutFormattingCodes(c05165_eO.kE().ajp());
        boolean bl = string.startsWith("This ability is on cooldown");
        boolean bl2 = string.startsWith("No more charges,");
        if (bl || bl2) {
            boolean bl3;
            Matcher matcher;
            Matcher matcher2 = matcher = bl ? bFK.matcher(string) : bFM.matcher(string);
            if (!matcher.matches()) {
                return;
            }
            if (this.skyblockAddons.hideCooldownMessages.isTrue()) {
                c05165_eO.setCancelled(true);
            }
            C02444_Vh c02444_Vh = C05125_db.minecraft.UQ().YL();
            String string2 = null;
            for (String string3 : c02444_Vh.dB(false)) {
                Matcher matcher3 = bFL.matcher(string3);
                if (matcher3.matches()) {
                    string2 = matcher3.group(1);
                    break;
                }
                matcher3 = C06455_i.bkm.matcher(string3);
                if (!matcher3.find()) continue;
                string2 = matcher3.group(1);
                break;
            }
            if (string2 == null) {
                return;
            }
            int n = (int)(this.bFS / 1000L);
            int n2 = Integer.parseInt(matcher.group(1));
            boolean bl4 = bl3 = n2 >= n - 2 && n2 <= n + 2;
            if (this.bFR != null && !string2.equals(this.bFR) && bl3) {
                return;
            }
            this.bFS = (long)n2 * 1000L;
            this.bFR = string2;
            this.bFQ = c02444_Vh;
        }
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Ability Cooldown Timer", new Object[0]);
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;

import java.util.Locale;
import java.util.regex.Pattern;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02426_VP;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05165_eO;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05243_fn;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07042_cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06571_s
extends C04084_aiu {
    private static final C02444_Vh bRW = C05125_db.minecraft.UX().b(C02449_Vm.MINECART);
    private static final Pattern bRX = Pattern.compile("(?=.*?\\d{1,2}[hms])");
    private final transient MutableInt bIX = new MutableInt(-1);
    private transient C04083_ait bGg;
    private transient long bRY = 0L;
    private transient long bRZ;
    private transient int adj;

    public C06571_s() {
        super("Mining Pass Display", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.6594f, 0.375f, 135.0f, 30.0f, 1920, 1080));
    }

    @Override
    public boolean isEnabled() {
        if (this.bGg == null) {
            this.bGg = this.getActiveModProfile().getSkyblockAddons();
        }
        return this.bGg.isEnabled() && C04617_asx.isOnSkyblock() && this.bGg.showMiningPass.isTrue();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showMiningPass.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Show Mining Duration Pass", new Object[0]);
    }

    @Override
    public void init() {
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.ITEM_TOOLTIP_RENDER);
        this.registerEvent(C06391_a.CHAT_RECEIVED);
        this.registerEvent(C06391_a.TICK_EVENT);
        super.init();
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof C05243_fn) {
            C04617_asx c04617_asx = C04617_asx.getCurrentLocation();
            if (c04617_asx == null || !C04617_asx.isOnSkyblock()) {
                return;
            }
            C05243_fn c05243_fn = (C05243_fn)event;
            C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
            if (c02374_UQ != null && c02374_UQ.Zi() instanceof C02437_Va) {
                C02437_Va c02437_Va = (C02437_Va)c02374_UQ.Zi();
                String string = C02489_WZ.getTextWithoutFormattingCodes(c02437_Va.ZR());
                if (string == null) {
                    return;
                }
                if (!string.equalsIgnoreCase("Crystal Hollows") && !string.equalsIgnoreCase("SkyBlock Menu")) {
                    return;
                }
                if (c02437_Va.ZS() < c05243_fn.kX()) {
                    return;
                }
                C02444_Vh c02444_Vh = c02437_Va.cJ(c05243_fn.kX());
                if (c02444_Vh.isEmpty()) {
                    return;
                }
                if (c02444_Vh.kC() != null && !c02444_Vh.kC().a(bRW.kC())) {
                    return;
                }
                String string2 = C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName());
                boolean bl = string2.contains("Join the Crystal Hollows");
                boolean bl2 = string2.contains("Enter the Crystal Hollows");
                boolean bl3 = string2.contains("Exit the Crystal Hollows");
                if ((bl || bl2 || bl3) && this.bRZ + 10000L < System.currentTimeMillis()) {
                    C02425_VO c02425_VO = c02444_Vh.aaO().en("display");
                    C02426_VP c02426_VP = c02425_VO.n("Lore", 8);
                    if (c02426_VP == null) {
                        return;
                    }
                    for (int i = 0; i < c02426_VP.adB(); ++i) {
                        String string3;
                        if (C05125_db.getInstance().fr().is1_14AndUp()) {
                            C02555_Xm c02555_Xm = C05125_db.jd.dW(c02426_VP.cZ(i));
                            if (c02555_Xm == null) continue;
                            string3 = C02489_WZ.getTextWithoutFormattingCodes(c02555_Xm.ajr());
                        } else {
                            string3 = C02489_WZ.getTextWithoutFormattingCodes(c02426_VP.cZ(i));
                        }
                        if (!bRX.matcher(string3).lookingAt()) continue;
                        try {
                            this.bRY = this.jM(string3.trim());
                            this.bRZ = System.currentTimeMillis();
                            break;
                        }
                        catch (Exception exception) {
                            // empty catch block
                        }
                    }
                }
            }
        } else if (event instanceof C05165_eO) {
            C05165_eO c05165_eO = (C05165_eO)event;
            String string = C02489_WZ.getTextWithoutFormattingCodes(c05165_eO.kE().ajp());
            if (string.startsWith("You purchased a new pass for")) {
                this.bRY = 18000000L;
            } else if (string.equalsIgnoreCase("[NPC] Gwendolyn: Great! Now hop on into the Minecart and I'll get you on your way!")) {
                this.bRY = 18000000L;
            }
        } else if (event instanceof C05223_fT) {
            if (this.bRY <= 0L) {
                return;
            }
            if (this.adj == 20) {
                this.bRY -= 1000L;
                this.adj = 0;
            }
            ++this.adj;
        } else if (event instanceof C05206_fC) {
            boolean bl = C05125_db.getInstance().fD().isOpen();
            if (!bl && this.bRY <= 0L) {
                return;
            }
            this.aDZ();
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C06920_aF.glPushMatrix();
            C06920_aF.glScaled(2.0, 2.0, 1.0);
            this.a(bRW, 0, -1);
            C06920_aF.glPopMatrix();
            C02797_aCO c02797_aCO = this.bGg.dynamicMiningPassColor.isTrue() ? (this.bRY <= 300000L ? C02489_WZ.DARK_RED.getModColor() : (this.bRY <= 900000L ? C02489_WZ.RED.getModColor() : (this.bRY <= 1800000L ? C02489_WZ.GOLD.getModColor() : (this.bRY <= 3600000L ? C02489_WZ.GREEN.getModColor() : C02489_WZ.DARK_GREEN.getModColor())))) : this.bGg.miningPassColor;
            this.b(20, 0, this.bGg.fancyFont.booleanValue(), new C07042_cq(this.bIX, this.aYm(), c02797_aCO));
            this.aEa();
        }
    }

    private String aYm() {
        String string;
        long l = this.bRY / 1000L % 60L;
        long l2 = this.bRY / 60000L % 60L;
        long l3 = this.bRY / 3600000L % 24L;
        if (this.bGg.digitalMiningPassFormat.isTrue()) {
            string = String.format(Locale.ROOT, "%02d:%02d:%02d", l3, l2, l);
        } else {
            if (l3 == 0L && l2 == 0L && l == 0L) {
                return "0h0m0s";
            }
            StringBuilder stringBuilder = new StringBuilder();
            if (l3 > 0L) {
                stringBuilder.append(l3).append("h");
            }
            if (l2 > 0L) {
                stringBuilder.append(l2).append("m");
            }
            if (l > 0L) {
                stringBuilder.append(l).append("s");
            }
            string = stringBuilder.toString();
        }
        return string;
    }

    private long jM(String string) {
        String[] stringArray = string.split(" ");
        long l = 0L;
        for (String string2 : stringArray) {
            String string3 = string2.replaceAll("\\D", "");
            if (string3.isEmpty()) continue;
            int n = Integer.parseInt(string3);
            if (string2.endsWith("h")) {
                l += 3600000L * (long)n;
                continue;
            }
            if (string2.endsWith("m")) {
                l += 60000L * (long)n;
                continue;
            }
            if (!string2.endsWith("s.")) continue;
            l += 1000L * (long)n;
        }
        return l;
    }
}


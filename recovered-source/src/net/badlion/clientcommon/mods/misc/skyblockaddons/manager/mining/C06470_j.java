/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05165_eO;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C07042_cq;
import net.badlion.clientcommon.util.C07045_ct;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06470_j
extends C04084_aiu {
    private static final Pattern bAj = Pattern.compile("    Gemstone Powder x(?<count>[\\d,]+)");
    private final transient MutableInt[] bzH = new MutableInt[]{new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1)};
    private final transient Pair<String, String>[] bAk = new Pair[]{Pair.of("", ""), Pair.of("", ""), Pair.of("", ""), Pair.of("", ""), Pair.of("", "")};
    private transient long bAl = -1L;
    private transient long bAm = -1L;
    private transient int bAn = 0;
    private transient int gemstonePowder = 0;
    private transient long bAo = 0L;
    private transient int adj = 0;

    public C06470_j() {
        super("PowderMiningTracker", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_RIGHT, 0.05f, 0.07f, 220.0f, 140.0f, 1920, 1080));
        this.Cd();
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.CHAT_RECEIVED);
        this.registerEvent(C06391_a.TICK_EVENT);
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof C05206_fC) {
            boolean bl = C05125_db.getInstance().fD().isOpen();
            if (!bl && !this.aPl()) {
                return;
            }
            this.aDZ();
            int n = 0;
            for (Pair<String, String> pair : this.bAk) {
                this.b(0, (-this.bAk.length / 2 + n) * 10, false, new C07042_cq(this.bzH[n * 2], pair.getA(), 1.0f));
                int n2 = C05125_db.minecraft.UP().cq(pair.getB());
                this.b(110 - n2, (-this.bAk.length / 2 + n) * 10, false, new C07042_cq(this.bzH[n * 2 + 1], pair.getB(), 1.0f));
                ++n;
            }
            this.aEa();
        } else if (event instanceof C05223_fT) {
            ++this.adj;
            if (this.adj > 20) {
                this.aPi();
                this.adj = 0;
            }
            if (System.currentTimeMillis() - this.bAm > 300000L) {
                this.aPj();
            }
            this.Cd();
        } else if (event instanceof C05165_eO) {
            Matcher matcher;
            C05165_eO c05165_eO = (C05165_eO)event;
            String string = C02489_WZ.getTextWithoutFormattingCodes(c05165_eO.kE().ajp());
            if (string.equals("You uncovered a treasure chest!")) {
                ++this.bAn;
                this.aPk();
            }
            if ((matcher = bAj.matcher(string)).matches()) {
                try {
                    int n = Integer.parseInt(matcher.group("count").replace(",", ""));
                    this.gemstonePowder += n;
                    if (System.currentTimeMillis() < this.bAo) {
                        this.gemstonePowder += n;
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
        }
    }

    private void aPi() {
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd == null) {
            return;
        }
        List<Pair<C02555_Xm, Float>> list = C05125_db.getInstance().fF().dr();
        for (Pair<C02555_Xm, Float> pair : list) {
            C02555_Xm c02555_Xm = pair.getA();
            String string = c02555_Xm.ajq();
            if (!string.startsWith("PASSIVE EVENT 2X POWDER RUNNING FOR ")) continue;
            this.bAo = System.currentTimeMillis();
            try {
                String[] stringArray = string.split("RUNNING FOR ")[1].split(":");
                this.bAo += 1000L * (long)Integer.parseInt(stringArray[1]);
                this.bAo += 60000L * (long)Integer.parseInt(stringArray[0]);
            }
            catch (Exception exception) {
                // empty catch block
            }
            return;
        }
        this.bAo = -1L;
    }

    private void aPj() {
        this.bAm = -1L;
        this.bAl = -1L;
        this.bAn = 0;
        this.gemstonePowder = 0;
    }

    private void aPk() {
        this.bAm = System.currentTimeMillis();
        if (this.bAl == -1L) {
            this.bAl = this.bAm;
        }
    }

    private void Cd() {
        long l = System.currentTimeMillis();
        double d2 = 1.0;
        if (this.bAl > 0L && (d2 = (double)(l - this.bAl) / 3600000.0) < 0.016666666666666666) {
            d2 = 0.016666666666666666;
        }
        this.bAk[0].setA((Object)((Object)C02489_WZ.AQUA) + "2x Powder:");
        if (l > this.bAo) {
            this.bAk[0].setB((Object)((Object)C02489_WZ.RED) + "INACTIVE");
        } else {
            this.bAk[0].setB((Object)((Object)C02489_WZ.GREEN) + C07045_ct.formatTime(this.bAo - l));
        }
        this.bAk[1].setA((Object)((Object)C02489_WZ.GREEN) + "Chests:");
        this.bAk[1].setB((Object)((Object)C02489_WZ.AQUA) + String.format("%,d", this.bAn));
        this.bAk[2].setA((Object)((Object)C02489_WZ.GREEN) + "Chests/h:");
        this.bAk[2].setB((Object)((Object)C02489_WZ.AQUA) + String.format("%,.0f", (double)this.bAn / d2));
        this.bAk[3].setA((Object)((Object)C02489_WZ.AQUA) + "Gems:");
        this.bAk[3].setB((Object)((Object)C02489_WZ.LIGHT_PURPLE) + String.format("%,d", this.gemstonePowder));
        this.bAk[4].setA((Object)((Object)C02489_WZ.AQUA) + "Gems/h:");
        this.bAk[4].setB((Object)((Object)C02489_WZ.LIGHT_PURPLE) + String.format("%,.0f", (double)this.gemstonePowder / d2));
    }

    private boolean aPl() {
        if (System.currentTimeMillis() - this.bAm > 300000L) {
            return false;
        }
        return C04617_asx.getCurrentLocation() != null && C04617_asx.getCurrentLocation().isInCrystalHollows();
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.showPowderMiningTracker.isTrue() && C04617_asx.getCurrentLocation() != null && C04617_asx.getCurrentLocation().isInCrystalHollows();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showPowderMiningTracker.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Show Powder Mining Tracker", new Object[0]);
    }
}


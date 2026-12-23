/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02446_Vj;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04569_asB;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C07042_cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06535_am
extends C04084_aiu {
    private static final C02474_WK bKq = C05125_db.jd.n("skyblockaddons", "icons/soulflow.png");
    private static final Pattern bKr = Pattern.compile("Internalized: ([0-9,]+)\u2e0e Soulflow");
    private final transient MutableInt bKs = new MutableInt(-1);
    private final transient MutableInt bKt = new MutableInt(-1);
    private transient int adj = 0;
    private transient int bKu = 0;
    private transient boolean bKv = false;

    public C06535_am() {
        super("SoulflowShowcase", C01883_LC.cW("Soulflow Showcase"), true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.MIDDLE_RIGHT, 0.23125f, 0.7905605f, 146.0f, 62.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.TICK_EVENT);
    }

    @Override
    public void onEvent(Event event) {
        Object object;
        C02374_UQ c02374_UQ;
        C04083_ait c04083_ait;
        if (event instanceof C05206_fC && (c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons()).isEnabled() && c04083_ait.enableSoulflowShowcase.isTrue() && (c02374_UQ = C05125_db.minecraft.UQ()) != null) {
            this.aDZ();
            String string = Integer.toString(this.bKu);
            object = this.bKv ? (Object)((Object)C02489_WZ.GREEN) + C01883_LC.b("Enabled", new Object[0]) : (Object)((Object)C02489_WZ.RED) + C01883_LC.b("Disabled", new Object[0]);
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.aea();
            C05125_db.jl.a(bKq);
            C05125_db.iY.b(0, 0, 0.0f, 0.0f, 32, 32, 32.0f, 32.0f);
            int n = this.getHeight() / 2;
            this.a(20, 0, n, c04083_ait.fancyFont.isTrue(), new C07042_cq(this.bKs, string, 1.0f));
            this.a(0, 19, n / 2, c04083_ait.fancyFont.isTrue(), new C07042_cq(this.bKt, (String)object, 1.0f));
            this.aEa();
        }
        if (event instanceof C05223_fT) {
            if (this.adj == 0) {
                c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
                if (c04083_ait.isEnabled() && c04083_ait.enableSoulflowShowcase.isTrue()) {
                    int n = 0;
                    boolean bl = false;
                    object = C05125_db.minecraft.UQ();
                    if (object != null) {
                        C02446_Vj c02446_Vj = object.YN();
                        for (C02444_Vh c02444_Vh : c02446_Vj.getContents()) {
                            C02425_VO c02425_VO;
                            if (c02444_Vh.isEmpty() || !c02444_Vh.kC().aae() || !c02444_Vh.aaN() || (c02425_VO = c02444_Vh.aaO()) == null) continue;
                            boolean bl2 = false;
                            String string = C04569_asB.ad(c02444_Vh);
                            if (string != null && !string.isEmpty() && (string.equals("SOULFLOW_PILE") || string.equals("SOULFLOW_BATTERY") || string.equals("SOULFLOW_SUPERCELL"))) {
                                bl2 = true;
                            }
                            if (!bl2) continue;
                            for (String string2 : c02444_Vh.dB(false)) {
                                Matcher matcher;
                                String string3 = C02489_WZ.getTextWithoutFormattingCodes(string2);
                                if (string3.startsWith("Internalized: ") && (matcher = bKr.matcher(string3)).matches()) {
                                    n += Integer.parseInt(matcher.group(1).replace(",", ""));
                                }
                                if (!string3.startsWith("Enabled: ")) continue;
                                bl = string3.endsWith("On");
                            }
                        }
                    }
                    this.bKu = n;
                    this.bKv = bl;
                } else {
                    this.bKu = 0;
                    this.bKv = false;
                }
            }
            this.adj = (this.adj + 1) % 10;
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return C04617_asx.isOnSkyblock() && c04083_ait.isEnabled() && c04083_ait.enableSoulflowShowcase.isTrue();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.enableSoulflowShowcase.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Soulflow Showcase", new Object[0]);
    }
}


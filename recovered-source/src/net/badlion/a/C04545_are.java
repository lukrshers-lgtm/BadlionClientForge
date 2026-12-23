/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.text.DecimalFormat;
import java.util.Optional;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02536_XT;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04253_amD;
import net.badlion.a.C04569_asB;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06920_aF;
import org.apache.commons.lang3.mutable.MutableInt;

public class C04545_are
extends C04084_aiu {
    private static DecimalFormat bJl = new DecimalFormat();
    private final transient MutableInt[] bHM = new MutableInt[6];
    private final transient C04708_aui aUG = new C04708_aui(this);

    public C04545_are() {
        super("SkyblockCropMilestoneTracker", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.5f, 0.5f, 340.0f, 145.0f, 1920, 1080));
        for (int i = 0; i < this.bHM.length; ++i) {
            this.bHM[i] = new MutableInt(-1);
        }
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (event.getEventType() == C06391_a.RENDER_GAME) {
            boolean bl = C05125_db.getInstance().fD().isOpen();
            this.eF(bl);
        }
    }

    @Override
    protected void eF(boolean bl) {
        int n;
        this.aDZ();
        boolean bl2 = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().fancyFont.isTrue();
        boolean bl3 = this.graphicModeSettings.jp().booleanValue();
        int n2 = n = bl2 ? 1 : 2;
        int n3 = bl2 ? 12 : 11;
        int n4 = this.ayh();
        int n5 = this.ayg();
        this.aUG.c(0.0f, 0.0f, n4, n5, this.graphicModeSettings.jg());
        String string = C01883_LC.b("{0}Crop Milestones", (Object)((Object)C02489_WZ.GOLD) + "" + (Object)((Object)C02489_WZ.BOLD));
        this.a(this.bHM[0], (float)n, (float)n2, string, bl2, bl3, C02797_aCO.afV);
        String string2 = "";
        if (C04253_amD.P(C05125_db.minecraft.UQ().YL()) == -1) {
            string2 = C01883_LC.b("{0}Use a tool with Cultivating!", new Object[]{C02489_WZ.RED});
        }
        if (string2.isEmpty() && !C04083_ait.biw.aNr().isPresent()) {
            string2 = C01883_LC.b("{0}Harvest crops to start tracking!", new Object[]{C02489_WZ.RED});
        }
        Optional<C04253_amD.N05406_b> optional = C04083_ait.biw.aNn();
        if (string2.isEmpty() && optional.isPresent() && optional.get().aNy() == 0L) {
            string2 = C01883_LC.b("{0}Initialising...", new Object[]{C02489_WZ.RED});
        }
        if (!string2.isEmpty()) {
            this.a(this.bHM[1], (float)n, (float)(n2 += n3 + (bl2 ? 4 : 3)), string2, bl2, bl3, C02797_aCO.afV);
        }
        if (optional.isPresent() && string2.isEmpty()) {
            String string3;
            C04253_amD.N05406_b n05406_b = optional.get();
            C02536_XT c02536_XT = C04083_ait.biw.aNr().get();
            long l = n05406_b.aNz();
            int n6 = bl2 ? 4 : 3;
            C06920_aF.glScaled(1.5, 1.5, 1.0);
            this.a(c02536_XT.getCropItem(), n, (n2 += n3 + n6) + 1);
            C06920_aF.glScaled(0.6666666666666666, 0.6666666666666666, 1.0);
            int n7 = C04253_amD.a(c02536_XT, l);
            boolean bl4 = n7 == -1;
            String string4 = (Object)((Object)C02489_WZ.GRAY) + c02536_XT.getName() + " ";
            string4 = bl4 ? C01883_LC.b("{0}MAXED", string4 + (Object)((Object)C02489_WZ.GOLD)) : string4 + n7 + " \u279c " + (n7 + 1);
            this.a(this.bHM[1], (float)(n + 12), (float)n2, string4, bl2, bl3, C02797_aCO.afV);
            if (!bl4) {
                int n8 = C04253_amD.a(c02536_XT, n7 + 1);
                string3 = (Object)((Object)C02489_WZ.YELLOW) + bJl.format(l) + (Object)((Object)C02489_WZ.DARK_GRAY) + " / " + (Object)((Object)C02489_WZ.YELLOW) + bJl.format(n8);
                this.a(this.bHM[2], (float)n, (float)(n2 += n3), string3, bl2, bl3, C02797_aCO.afV);
            }
            n2 += n3;
            if (!bl4) {
                String string5 = C01883_LC.b("{0}In {1}", new Object[]{C02489_WZ.GRAY, (Object)((Object)C02489_WZ.AQUA) + this.a(n05406_b, C04569_asB.an((long)n05406_b.aNA() * 1000L))});
                this.a(this.bHM[3], (float)n, (float)n2, string5, bl2, bl3, C02797_aCO.afV);
            }
            String string6 = C01883_LC.b("{0}Crops/Min: {1}", new Object[]{C02489_WZ.GRAY, (Object)((Object)C02489_WZ.YELLOW) + this.a(n05406_b, bJl.format((int)n05406_b.aNB()))});
            this.a(this.bHM[4], (float)n, (float)(n2 += n3), string6, bl2, bl3, C02797_aCO.afV);
            string3 = C01883_LC.b("{0}Blocks/Sec: {1}", new Object[]{C02489_WZ.GRAY, (Object)((Object)C02489_WZ.YELLOW) + this.a(n05406_b, String.format("%.2f", n05406_b.aNw()))});
            this.a(this.bHM[5], (float)n, (float)(n2 += n3), string3, bl2, bl3, C02797_aCO.afV);
        }
        this.aEa();
    }

    private String a(C04253_amD.N05406_b n05406_b, String string) {
        if (!n05406_b.aNx()) {
            return "...";
        }
        return string;
    }

    private C04083_ait getSkyblockAddons() {
        return C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.enableCropMilestoneTracker.isTrue() && C04617_asx.isOnSkyblock() && C04617_asx.getCurrentLocation() == C04617_asx.THE_GARDEN && !C04617_asx.isGuesting();
    }

    @Override
    public C02615_Yt getParentMod() {
        return this.getSkyblockAddons();
    }

    @Override
    public void setDisabled() {
        this.getSkyblockAddons().enableCropMilestoneTracker.setFalse();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Crop Milestone Tracker", new Object[0]);
    }

    static {
        bJl.setGroupingUsed(true);
        bJl.setGroupingSize(3);
    }
}


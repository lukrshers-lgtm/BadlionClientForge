/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02537_XU;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04238_alp;
import net.badlion.a.C04867_axi;
import net.badlion.a.C04872_axn;
import net.badlion.a.C04873_axo;
import net.badlion.a.C04874_axp;
import net.badlion.a.C04875_axq;
import net.badlion.a.C04876_axr;
import net.badlion.a.C05125_db;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C06988_bU;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04870_axl
extends C04867_axi {
    @C02746_aBQ
    private final Map<String, MutableBoolean> milestoneToggles = new HashMap<String, MutableBoolean>();
    private final transient C06988_bU clF = new C06988_bU(8);
    private final transient Set<C04875_axq> clG = new LinkedHashSet<C04875_axq>();

    public C04870_axl() {
        super("Milestones", C05521_l.MIDDLE_LEFT, 10, 720, 350, 200);
    }

    @Override
    protected void a(C04238_alp<?> c04238_alp) {
        for (C04875_axq c04875_axq : this.clG) {
            c04238_alp.b(new C02584_YO[]{new C02657_Zi(c04875_axq.getName(), this.milestoneToggles.get(c04875_axq.getName()))});
        }
        c04238_alp.b(new C02584_YO[]{new C02659_Zk(C01883_LC.b("Text Color", new Object[0]), this.getGraphicModeSettings().ji()).eA(false)});
    }

    private void blj() {
        this.clG.add(new C04874_axp(this.blg(), "Water Bucket", "water_bucket", 1));
        this.clG.add(new C04874_axp(this.blg(), "10 Obsidian", "obsidian", 10));
        this.clG.add(new C04873_axo(this.blg(), "Enter Nether", C02537_XU.NETHER));
        if (C05125_db.getInstance().fr().is1_16AndUp()) {
            this.clG.add(new C04872_axn(this.blg(), "Piglin Trade", "nether/distract_piglin"));
        }
        this.clG.add(new C04874_axp(this.blg(), "Ender Pearls", "ender_pearl", 1));
        this.clG.add(new C04874_axp(this.blg(), "Blaze Rods", "blaze_rod", 1));
        if (C05125_db.getInstance().fr().is1_8()) {
            this.clG.add(new C04876_axr(this.blg()));
        } else {
            this.clG.add(new C04872_axn(this.blg(), "Find Stronghold", "story/follow_ender_eye"));
        }
        this.clG.add(new C04873_axo(this.blg(), "Enter End", C02537_XU.END));
        this.clG.forEach(c04875_axq -> this.milestoneToggles.computeIfAbsent(c04875_axq.getName(), string -> new MutableBoolean(true)));
    }

    @Override
    public void init() {
        super.init();
        this.blj();
        this.clG.forEach(c04875_axq -> c04875_axq.blp().forEach(this::registerEvent));
    }

    @Override
    public void reset() {
        super.reset();
        this.blj();
        this.blk();
        this.clG.forEach(c04875_axq -> this.milestoneToggles.get(c04875_axq.getName()).setTrue());
    }

    @Override
    public void onEvent(Event event) {
        super.onEvent(event);
        if (this.blg().isRunning() && C05125_db.minecraft.UQ() != null) {
            this.clG.stream().filter(c04875_axq -> c04875_axq.blp().contains((Object)event.getEventType())).forEach(c04875_axq -> c04875_axq.onEvent(event));
        }
    }

    @Override
    protected void eF(boolean bl) {
        int n = 0;
        String string = "Speedrun Milestones";
        this.a(this.clF.iC(n++), (float)this.clD / 4.0f - (float)C05125_db.minecraft.UP().cq(string) / 2.0f, 1.0f, C06942_ab.mp(string), (C02797_aCO)this.getGraphicModeSettings().ji());
        int n2 = 22;
        for (C04875_axq c04875_axq : this.clG) {
            if (!this.milestoneToggles.get(c04875_axq.getName()).isTrue()) continue;
            this.a(c04875_axq.getName(), c04875_axq.blo(), n++);
            n2 += 22;
        }
        this.clE = n2;
    }

    public void blk() {
        this.clG.forEach(C04875_axq::reset);
    }

    private void a(String string, long l, int n) {
        String string2 = string + ": " + (Object)((Object)(l == -1L ? C02489_WZ.GRAY : C02489_WZ.GREEN)) + this.blg().ble().formatTime(l);
        this.a(this.clF.iC(n), 2.0f, (float)(1 + 11 * n), string2, (C02797_aCO)this.getGraphicModeSettings().ji());
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02501_Wl;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C04238_alp;
import net.badlion.a.C04864_axf;
import net.badlion.a.C04866_axh;
import net.badlion.a.C04867_axi;
import net.badlion.a.C04868_axj;
import net.badlion.a.C04870_axl;
import net.badlion.a.C04871_axm;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05244_fo;
import net.badlion.a.C05309_h;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06637_aO;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06942_ab;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04865_axg
extends C06637_aO<C04867_axi> {
    @C02746_aBQ
    private C04864_axf category = C04864_axf.ANY;
    @C02746_aBQ
    private C04866_axh seedType = C04866_axh.RANDOM_SEED;
    @C02746_aBQ
    private final MutableBoolean glitchless = new MutableBoolean(true);
    @C02746_aBQ
    private final C04871_axm timer = new C04871_axm();
    @C02746_aBQ
    private final C04868_axj info = new C04868_axj();
    @C02746_aBQ
    private final C04870_axl milestones = new C04870_axl();
    private transient long cly = -1L;
    private transient long clz = -1L;
    private transient String clA = null;

    public C04865_axg() {
        super(C01883_LC.cW("Speedrun"), C01883_LC.cW("Display information about your current run"), false, new C02618_Yw[0]);
        this.iconDimension = new C06935_aU(200, 200);
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        C02587_YR c02587_YR = c02585_YP.fg(C01883_LC.b("Session", new Object[0]));
        c02587_YR.a(new C02584_YO[]{new C02654_Zf<C04864_axf>(C01883_LC.b("Category", new Object[0]), this.category, C04864_axf.values(), c04864_axf -> {
            this.category = c04864_axf;
        })});
        c02587_YR.a(new C02584_YO[]{new C02654_Zf<C04866_axh>(C01883_LC.b("Seed Type", new Object[0]), this.seedType, C04866_axh.values(), c04866_axh -> {
            this.seedType = c04866_axh;
        }, C04866_axh::getName)});
        c02587_YR.a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Glitchless", new Object[0]), this.glitchless)});
        if (this.isRunning()) {
            c02587_YR.a(C01883_LC.b("Abort Speedrun", new Object[0]), () -> {
                this.cly = -1L;
                this.bkX();
                this.refreshSettingsPage();
                this.clA = null;
            });
        } else {
            c02587_YR.a(C01883_LC.b("Start New Speedrun", new Object[0]), () -> {
                if (!C05125_db.minecraft.Vu()) {
                    C05125_db.getInstance().fJ().a(C03056_aHI.N04018_a.ERROR, C01883_LC.b("Speedrun", new Object[0]), C01883_LC.b("You can only start a speedrun on singleplayer!", new Object[0]));
                    return;
                }
                this.bkX();
                C05125_db.minecraft.k((C02508_Ws)null);
                this.cly = System.currentTimeMillis();
                this.clA = C05125_db.minecraft.kA().ann().toString();
            });
        }
        this.childMods.forEach(c04867_axi -> {
            C04238_alp c04238_alp = new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Enable {0}", c04867_axi.aMn()), c04867_axi.aoD(), mutableBoolean -> {
                c04867_axi.aoD().setValue(mutableBoolean.getValue());
                c04867_axi.setEnabled(c04867_axi.isEnabled());
                this.refreshSettingsPage();
            }), c04867_axi.aoD(), this::refreshSettingsPage);
            if (c04867_axi.aoD().isTrue()) {
                c04867_axi.a(c04238_alp);
                c04238_alp.b(new C02659_Zk(C01883_LC.b("Background", new Object[0]), c04867_axi.getGraphicModeSettings().jg()).eA(true), new C02659_Zk(C01883_LC.b("Background Border", new Object[0]), c04867_axi.getGraphicModeSettings().jh()).eA(true), new C02657_Zi(C01883_LC.b("Rounded Corners", new Object[0]), c04867_axi.getGraphicModeSettings().jo()));
            }
            c02585_YP.fg(c04867_axi.aMn()).a((C02584_YO<?, ?>)c04238_alp);
        });
        return c02585_YP.r(this);
    }

    private void bkX() {
        this.timer.bll();
        this.milestones.blk();
        this.clz = -1L;
    }

    @Override
    public void init() {
        this.bkY();
        super.init();
        this.childMods.forEach(c04867_axi -> c04867_axi.setEnabled(this.isEnabled()));
        this.registerEvent(C06391_a.TICK_EVENT);
        this.registerEvent(C06391_a.WORLD_SWITCH);
    }

    @Override
    public void onEvent(Event event) {
        super.onEvent(event);
        if (event instanceof C05223_fT) {
            C02508_Ws c02508_Ws = C05125_db.minecraft.UT();
            if (this.isRunning() && c02508_Ws != null && c02508_Ws.afK() == C02501_Wl.WIN_GAME) {
                this.clz = System.currentTimeMillis() - this.cly;
                this.cly = -1L;
                C05125_db.minecraft.UQ().f(C06942_ab.mp("Speedrun completed!").e(C02489_WZ.GREEN));
                C05125_db.minecraft.UQ().f(C06942_ab.mp("RTA: " + this.timer.formatTime(this.timer.blm())).e(C02489_WZ.GRAY));
                C05125_db.minecraft.UQ().f(C06942_ab.mp("IGT: " + this.timer.formatTime(this.timer.bln())).e(C02489_WZ.GRAY));
            }
            if (this.bld() != -1L && C05125_db.minecraft.UQ() == null) {
                this.bkX();
            }
        } else if (event instanceof C05244_fo) {
            C05244_fo c05244_fo = (C05244_fo)event;
            String string = c05244_fo.kA().ann().toString();
            if (this.isRunning() && !string.equals(this.clA)) {
                this.cly = -1L;
                this.bkX();
                this.clA = null;
            }
        }
    }

    @Override
    public void reset() {
        this.bkY();
        super.reset();
        this.childMods.forEach(c04867_axi -> {
            c04867_axi.aoD().setTrue();
            c04867_axi.setEnabled(this.isEnabled());
        });
        this.refreshSettingsPage();
        this.cly = -1L;
        this.bkX();
    }

    @Override
    public C05309_h createDefaultBox() {
        return null;
    }

    private void bkY() {
        this.clearChildren();
        this.addChild(this.timer);
        this.addChild(this.info);
        this.addChild(this.milestones);
        this.unlock();
    }

    public C04864_axf bkZ() {
        return this.category;
    }

    public C04866_axh bla() {
        return this.seedType;
    }

    public MutableBoolean blb() {
        return this.glitchless;
    }

    public long blc() {
        return this.cly;
    }

    public long bld() {
        return this.clz;
    }

    public boolean isRunning() {
        return this.cly != -1L;
    }

    public C04871_axm ble() {
        return this.timer;
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import com.google.common.collect.Sets;
import java.awt.Rectangle;
import java.util.EnumSet;
import java.util.Set;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02540_XX;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02566_Xx;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04116_ajZ;
import net.badlion.a.C04178_aki;
import net.badlion.a.C04279_amd;
import net.badlion.a.C04569_asB;
import net.badlion.a.C04610_asq;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05246_fq;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C07036_ck;

public class C06472_n
extends C04054_aiQ {
    private static final Set<C04617_asx> bkP = EnumSet.of(C04617_asx.DEEP_CAVERNS, new C04617_asx[]{C04617_asx.GUNPOWDER_MINES, C04617_asx.LAPIS_QUARRY, C04617_asx.PIGMAN_DEN, C04617_asx.SLIMEHILL, C04617_asx.DIAMOND_RESERVE, C04617_asx.OBSIDIAN_SANCTUARY});
    private static final Set<C04617_asx> bkQ = EnumSet.of(C04617_asx.BIRCH_PARK, new C04617_asx[]{C04617_asx.SPRUCE_WOODS, C04617_asx.SAVANNA_WOODLAND, C04617_asx.DARK_THICKET, C04617_asx.JUNGLE_ISLAND, C04617_asx.MELODYS_PLATEAU});
    private static final Set<String> bkR = Sets.newHashSet((Object[])new String[]{"MITHRIL_DRILL_1", "MITHRIL_DRILL_2", "TITANIUM_DRILL_1", "TITANIUM_DRILL_2", "TITANIUM_DRILL_3", "TITANIUM_DRILL_4", "DIVAN_DRILL", "GEMSTONE_DRILL_1", "GEMSTONE_DRILL_2", "GEMSTONE_DRILL_3", "GEMSTONE_DRILL_4", "GEMSTONE_GAUNTLET"});
    private static final Rectangle bkS = new Rectangle(-33, -33, 80, 80);
    private long bkT = -1L;
    private long bkU;
    private long bkV;
    private long bkW;
    private boolean bkX;
    private boolean bkY;
    private long bkZ;
    private double bla;
    private long blb;

    public boolean aEV() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        C02566_Xx c02566_Xx = C05125_db.minecraft.UV();
        if (c02566_Xx != null && c02566_Xx.ajW() != null) {
            if (c04083_ait.showAutomatonParts.isTrue()) {
                c04083_ait.aDe().i(c02566_Xx.ajX());
            }
            if (C04054_aiQ.getSkyblockAddons().aCL().S(c02566_Xx.ajW())) {
                return true;
            }
        }
        return false;
    }

    public boolean ac(int n, int n2, int n3) {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (!C04617_asx.isOnSkyblock() || !c04083_ait.isEnabled()) {
            return false;
        }
        C02444_Vh c02444_Vh = C05125_db.minecraft.UQ().YL();
        C02554_Xl c02554_Xl = C05125_db.minecraft.Vs().T(n, n2, n3);
        C02541_XY c02541_XY = C05125_db.minecraft.kA().k(c02554_Xl);
        C02540_XX c02540_XX = c02541_XY.alX();
        C04083_ait.bip.B(c02554_Xl);
        c04083_ait.aDq().d(c02541_XY, c02554_Xl);
        C04083_ait.biw.d(c02540_XX);
        c04083_ait.farmingTracker.d(c02540_XX);
        if (!c02444_Vh.isEmpty()) {
            if (c04083_ait.avoidBreakingStems.isTrue() && c02540_XX.akm()) {
                long l = System.currentTimeMillis();
                if (c04083_ait.disableSBAMiningMessages.isFalse() && l - this.bkU > 20000L) {
                    this.bkU = l;
                    C02555_Xm c02555_Xm = C06942_ab.a(C01883_LC.b("SkyblockAddons has stopped you from breaking this stem. Use your bare hand if you'd like to actually break it.", new Object[0]), C02489_WZ.RED);
                    C05125_db.minecraft.UQ().f(c02555_Xm);
                }
                return true;
            }
            if (c04083_ait.onlyMineOresDeepCavern.isTrue() && this.H(c02444_Vh) && !c02540_XX.ako() && bkP.contains((Object)C04617_asx.getCurrentLocation())) {
                long l = System.currentTimeMillis();
                if (c04083_ait.disableSBAMiningMessages.isFalse() && l - this.bkV > 60000L) {
                    this.bkV = l;
                    C02555_Xm c02555_Xm = C06942_ab.a(C01883_LC.b("A SkyblockAddons feature has stopped you from mining this block here.", new Object[0]), C02489_WZ.RED);
                    C05125_db.minecraft.UQ().f(c02555_Xm);
                }
                return true;
            }
            if (c04083_ait.onlyMineValuablesNether.isTrue() && this.H(c02444_Vh) && !c02540_XX.akp() && C04617_asx.getCurrentLocation() != null && C04617_asx.getCurrentLocation().isInNether()) {
                long l = System.currentTimeMillis();
                if (c04083_ait.disableSBAMiningMessages.isFalse() && l - this.bkV > 60000L) {
                    this.bkV = l;
                }
                return true;
            }
            if (c04083_ait.onlyBreakLogsPark.isTrue() && bkQ.contains((Object)C04617_asx.getCurrentLocation()) && c02444_Vh.kC().aaj() && !c02540_XX.akq()) {
                long l = System.currentTimeMillis();
                if (c04083_ait.disableSBAMiningMessages.isFalse() && l - this.bkV > 60000L) {
                    this.bkV = l;
                    C02555_Xm c02555_Xm = C06942_ab.a(C01883_LC.b("A SkyblockAddons feature has stopped you from breaking this block here.", new Object[0]), C02489_WZ.RED);
                    C05125_db.minecraft.UQ().f(c02555_Xm);
                }
                return true;
            }
            if (c04083_ait.jungleAxeCooldown.isTrue() && c02444_Vh.kC().aaj()) {
                String string = C04610_asq.ad(c02444_Vh);
                C04178_aki c04178_aki = null;
                if ("JUNGLE_AXE".equals(string) || "TREECAPITATOR_AXE".equals(string)) {
                    c04178_aki = C04083_ait.bhp.gG(c02444_Vh.getDisplayName());
                }
                if (c04178_aki != null && c02540_XX.akq() && c04178_aki.aIl() + (long)c04178_aki.aIj() > System.currentTimeMillis()) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean H(C02444_Vh c02444_Vh) {
        if (c02444_Vh.kC().aai()) {
            return true;
        }
        String string = C04569_asB.ad(c02444_Vh);
        return string != null && bkR.contains(string);
    }

    public boolean aEW() {
        return this.t(null);
    }

    public boolean t(C02554_Xl c02554_Xl) {
        Object object;
        if (!C04617_asx.isOnSkyblock()) {
            return false;
        }
        C04054_aiQ.getSkyblockAddons().smoothAote.aOD();
        C04083_ait.bip.B(c02554_Xl);
        C02444_Vh c02444_Vh = C05125_db.minecraft.UQ().YL();
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.isEnabled()) {
            Set<C04116_ajZ> set;
            C04279_amd.x(c02554_Xl);
            c04083_ait.waterRoomSolver.G(c02554_Xl);
            if (c02554_Xl != null && !c02444_Vh.isEmpty() && c02444_Vh.kC().isBlock() && C04617_asx.getCurrentLocation() == C04617_asx.ISLAND && !bkS.contains(c02554_Xl.getX(), c02554_Xl.getZ()) && (object = C04083_ait.bhB.getProfileName()) != null && (set = c04083_ait.profileEnabledChallenges.get(object)) != null && set.contains((Object)C04116_ajZ.SMALL_ISLAND)) {
                C02555_Xm c02555_Xm = C06942_ab.a(C01883_LC.b("You cannot build here because of your currently enabled SkyblockAddons challenges!", new Object[0]), C02489_WZ.RED);
                C05125_db.minecraft.UQ().f(c02555_Xm);
                return true;
            }
        }
        if (((C02615_Yt)(object = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons())).isEnabled()) {
            if (C04617_asx.isInDungeon()) {
                if (((C04083_ait)object).enableBoulderSolver.getValue().booleanValue()) {
                    ((C04083_ait)object).aCy().C(c02554_Xl);
                }
                if (((C04083_ait)object).enableTerminalSolver.getValue().booleanValue()) {
                    ((C04083_ait)object).aCL().C(c02554_Xl);
                }
                if (((C04083_ait)object).dungeonSecretDisplay.getValue().booleanValue()) {
                    ((C04083_ait)object).aCM().C(c02554_Xl);
                }
            }
            if (((C04083_ait)object).disableEmberRod.isTrue() && C04617_asx.getCurrentLocation() == C04617_asx.ISLAND && !c02444_Vh.isEmpty() && c02444_Vh.kC().aah() && c02444_Vh.aaS()) {
                return true;
            }
            if (!c02444_Vh.isEmpty() && c02444_Vh.kC().aad()) {
                if (!C05125_db.getInstance().fr().is1_8() && ((C04083_ait)object).fishingSoundIndicator.isTrue()) {
                    this.bkY = false;
                    this.bkZ = Long.MAX_VALUE;
                    this.bla = 0.0;
                }
                if (((C04083_ait)object).showItemCooldowns.isTrue() && C05125_db.minecraft.UQ().Zk() != null) {
                    C04083_ait.bhp.B(C05125_db.minecraft.UQ().YL());
                }
            }
        }
        return false;
    }

    public void n(boolean bl, boolean bl2) {
        if (bl && this.bkX) {
            this.bkW = System.currentTimeMillis();
            this.bkX = false;
            return;
        }
        if (!bl) {
            this.bkX = bl2;
        }
    }

    public boolean aEX() {
        if (!C04617_asx.isOnSkyblock()) {
            return true;
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return !c04083_ait.isEnabled() || !c04083_ait.dontResetCursorInventory.isTrue() || System.currentTimeMillis() - this.bkW > 300L;
    }

    @C04045_aiH
    private void b(C05246_fq c05246_fq) {
        C02367_UJ c02367_UJ;
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ != null && (c02367_UJ = c02374_UQ.Zk()) != null) {
            C02444_Vh c02444_Vh = c02374_UQ.YL();
            if (!C05125_db.getInstance().fr().is1_8() && !c02444_Vh.isEmpty() && c02444_Vh.kC().aad() && C04054_aiQ.getSkyblockAddons().fishingSoundIndicator.isTrue()) {
                boolean bl;
                long l = System.currentTimeMillis();
                if (C05125_db.getInstance().fr().is1_14AndUp()) {
                    int n = (int)Math.round(c02367_UJ.lO());
                    int n2 = (int)Math.round(c02367_UJ.lP());
                    int n3 = (int)Math.round(c02367_UJ.lQ());
                    C02541_XY c02541_XY = C05125_db.minecraft.kA().k(C05125_db.minecraft.Vs().T(n, n2, n3));
                    C02541_XY c02541_XY2 = C05125_db.minecraft.kA().k(C05125_db.minecraft.Vs().T(n, n2 - 1, n3));
                    bl = c02541_XY.alX().aks() || c02541_XY2.alX().aks() || C04083_ait.bhL.aOm();
                } else {
                    boolean bl2 = bl = c02367_UJ.Xk() || C04083_ait.bhL.aOm();
                }
                if (bl && !this.bkY) {
                    this.bkZ = l;
                }
                this.bkY = bl;
                if (bl && Math.abs(c02367_UJ.Xl()) < 0.01 && Math.abs(c02367_UJ.Xn()) < 0.01 && l - this.blb > 1000L && l - this.bkZ > 1500L) {
                    double d2 = c02367_UJ.lP() - this.bla;
                    this.bla = c02367_UJ.lP();
                    if (d2 < -0.04) {
                        this.blb = l;
                        if (C05125_db.getInstance().fr().equals((Object)C02749_aBT.v1_8)) {
                            c02374_UQ.b("random.successful_hit", 1.0f, 0.8f);
                        } else {
                            C05125_db.minecraft.a(C07036_ck.XP_ORB, 0.8f);
                        }
                    }
                }
            }
        }
    }

    public void a(C02554_Xl c02554_Xl, C02540_XX c02540_XX) {
        if (C04617_asx.isOnSkyblock()) {
            String string;
            C04279_amd.a(c02554_Xl, c02540_XX);
            C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            c04083_ait.farmingTracker.f(c02540_XX);
            C04083_ait.biw.e(c02540_XX);
            C02444_Vh c02444_Vh = C05125_db.minecraft.UQ().YL();
            if (c04083_ait.isEnabled() && c04083_ait.jungleAxeCooldown.isTrue() && !c02444_Vh.isEmpty() && c02444_Vh.aaH() && c02540_XX.akq() && ("JUNGLE_AXE".equals(string = C04610_asq.ad(c02444_Vh)) || "TREECAPITATOR_AXE".equals(string))) {
                C04083_ait.bhp.B(c02444_Vh);
            }
        }
    }
}


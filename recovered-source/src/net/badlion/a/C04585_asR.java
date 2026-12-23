/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Strings
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.apache.commons.codec.binary.Base64
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.base.Strings;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02363_UF;
import net.badlion.a.C02364_UG;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02446_Vj;
import net.badlion.a.C02451_Vo;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02498_Wi;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02539_XW;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02566_Xx;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02606_Yk;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02616_Yu;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02665_Zq;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C04581_asN;
import net.badlion.a.C04582_asO;
import net.badlion.a.C04584_asQ;
import net.badlion.a.C04586_asS;
import net.badlion.a.C04587_asT;
import net.badlion.a.C04588_asU;
import net.badlion.a.C04589_asV;
import net.badlion.a.C04590_asW;
import net.badlion.a.C04591_asX;
import net.badlion.a.C04592_asY;
import net.badlion.a.C04593_asZ;
import net.badlion.a.C04647_ata;
import net.badlion.a.C05125_db;
import net.badlion.a.C05165_eO;
import net.badlion.a.C05169_eS;
import net.badlion.a.C05170_eT;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05225_fV;
import net.badlion.a.C05226_fW;
import net.badlion.a.C05228_fY;
import net.badlion.a.C05231_fb;
import net.badlion.a.C05235_ff;
import net.badlion.a.C05240_fk;
import net.badlion.a.C05241_fl;
import net.badlion.a.C05242_fm;
import net.badlion.a.C05243_fn;
import net.badlion.a.C05244_fo;
import net.badlion.a.C05251_fv;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C06950_aj;
import net.badlion.clientcommon.util.C06966_az;
import net.badlion.clientcommon.util.C07036_ck;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@C02754_aBY(bpX="3.9")
public class C04585_asR
extends C02615_Yt
implements C02616_Yu {
    private static final Logger LOGGER = LogManager.getLogger(C04585_asR.class);
    private static C02555_Xm bXR;
    private static C02555_Xm bXS;
    @C02746_aBQ
    private final C04589_asV survivalDeathCounter = new C04589_asV();
    @C02746_aBQ
    private final C06966_az lockItemsInInventory = new C06966_az();
    @C02746_aBQ
    private final C06966_az antiToolBreaking = new C06966_az();
    @C02746_aBQ
    private final C06966_az highlightShulkerProjectiles = new C06966_az();
    @C02746_aBQ
    private final C06966_az antiAmethystMining = new C06966_az();
    @C02746_aBQ
    private final C06966_az showShulkerBoxInventory = new C06966_az();
    @C02746_aBQ
    private final C06966_az showEnderChestInventory = new C06966_az();
    @C02746_aBQ
    private final C06966_az inventorySearchBar = new C06966_az();
    @C02746_aBQ
    private final C06966_az removeElderGuardianEffect = new C06966_az();
    @C02746_aBQ
    private final C06950_aj searchColorMatches = new C06950_aj(0x6000FF00);
    @C02746_aBQ
    private final C06950_aj searchColorNotMatches = new C06950_aj(0x60FF0000);
    @C02746_aBQ
    private final MutableBoolean focusSearchBoxByDefault = new MutableBoolean();
    @C02746_aBQ
    private final MutableBoolean searchInInventory = new MutableBoolean();
    @C02746_aBQ
    private final C06950_aj shulkerHighlightColor = new C06950_aj(-65536);
    @C02746_aBQ
    private final Map<String, Map<String, C04593_asZ>> unbreakableItems = new HashMap<String, Map<String, C04593_asZ>>();
    @C02746_aBQ
    private final Set<Integer> lockedSlots = new HashSet<Integer>();
    @C02746_aBQ
    private final C06950_aj lockColor = new C06950_aj(-256);
    @C02746_aBQ
    private final C05295_gm itemLockKeybind = new C05295_gm();
    @C02754_aBY(bpX="3.13")
    @C02746_aBQ
    private final C06966_az antiStripLog = new C06966_az();
    @C02754_aBY(bpX="3.13")
    @C02746_aBQ
    private final C06966_az enableDeathCounter = new C06966_az();
    @C02754_aBY(bpX="3.13")
    @C02746_aBQ
    private final C06950_aj deathCounterTitleColor = new C06950_aj(-1);
    @C02754_aBY(bpX="3.13")
    @C02746_aBQ
    private final C06950_aj deathCounterEntryCountColor = new C06950_aj(-1);
    @C02754_aBY(bpX="3.13")
    @C02746_aBQ
    private final C05295_gm resetWorldDeathCounter = new C05295_gm();
    @C02754_aBY(bpX="4.4.1")
    @C02746_aBQ
    private final C06966_az deathFinder = new C06966_az();
    @C02754_aBY(bpX="4.4.1")
    @C02746_aBQ
    private final C06966_az toolStats = new C06966_az();
    @C02754_aBY(bpX="4.4.3")
    @C02746_aBQ
    private final C06966_az inventoryMove = new C06966_az(false);
    @C02754_aBY(bpX="4.4.4")
    @C02746_aBQ
    private final C06966_az enableInventoryViewer = new C06966_az(false);
    @C02746_aBQ
    private final MutableBoolean alwaysShowRepairCost = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean alwaysShowEnchants = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean alwaysShowDurability = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean showHarvestLevel = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean showMiningEff = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean showRepairCost = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean showEnchantability = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean showPossibleEnchants = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean showDurability = new MutableBoolean(false);
    @C02746_aBQ
    private final C06966_az breedingTimer = new C06966_az(false);
    @C02746_aBQ
    private final C04584_asQ sleepTimer = new C04584_asQ();
    @C02746_aBQ
    private final MutableBoolean sleepTimerEnabled = new MutableBoolean(true);
    @C02746_aBQ
    private final C04591_asX inventoryViewer = new C04591_asX();
    private final transient C04647_ata bXT = new C04647_ata();
    private final transient C04582_asO bXU = new C04582_asO();
    private final transient C04592_asY bXV = new C04592_asY();
    private final transient Map<C04590_asW, C06966_az> bXW = new EnumMap<C04590_asW, C06966_az>(C04590_asW.class);
    private transient boolean bXX = false;
    private transient String bXY;
    private final transient C04581_asN bXZ = new C04581_asN();
    private transient C02444_Vh bOw = null;
    private transient C02555_Xm bYa = null;
    private transient int bYb;
    private transient int bYc;
    private transient int bYd;
    private transient int bYe;

    public C04585_asR() {
        super(C01883_LC.cW("Survival"), C01883_LC.cW("Various quality-of-life enhancements for Survival mode."), false, new C02618_Yw[0]);
        this.forceAddMod = true;
    }

    private static C02555_Xm bbr() {
        if (bXR == null) {
            bXR = C06942_ab.a('\u2714', C02489_WZ.GREEN);
        }
        return bXR;
    }

    private static C02555_Xm bbs() {
        if (bXS == null) {
            bXS = C06942_ab.a("...", C02489_WZ.YELLOW);
        }
        return bXS;
    }

    @Override
    public void init() {
        this.bXW.put(C04590_asW.LOCK_ITEMS_IN_INVENTORY, this.lockItemsInInventory);
        this.bXW.put(C04590_asW.ANTI_BREAKING_TOOL, this.antiToolBreaking);
        this.bXW.put(C04590_asW.HIGHLIGHT_SHULKER_PROJECTILES, this.highlightShulkerProjectiles);
        this.bXW.put(C04590_asW.ANTI_AMETHYST_MINING, this.antiAmethystMining);
        this.bXW.put(C04590_asW.SHOW_SHULKER_INVENTORY, this.showShulkerBoxInventory);
        this.bXW.put(C04590_asW.SHOW_ENDERCHEST_INVENTORY, this.showEnderChestInventory);
        this.bXW.put(C04590_asW.SEARCH_BAR, this.inventorySearchBar);
        this.bXW.put(C04590_asW.REMOVE_ELDER_GUARDIAN_EFFECT, this.removeElderGuardianEffect);
        this.bXW.put(C04590_asW.ANTI_STRIP_LOG, this.antiStripLog);
        this.bXW.put(C04590_asW.DEATH_COUNTER, this.enableDeathCounter);
        this.bXW.put(C04590_asW.DEATH_FINDER, this.deathFinder);
        this.bXW.put(C04590_asW.TOOL_INFO, this.toolStats);
        this.bXW.put(C04590_asW.INVENTORY_MOVE, this.inventoryMove);
        this.bXW.put(C04590_asW.BREEDING_TIMER, this.breedingTimer);
        this.bXW.put(C04590_asW.INVENTORY_VIEWER, this.enableInventoryViewer);
        this.searchColorMatches.P(new C02797_aCO(0x6000FF00));
        this.searchColorNotMatches.P(new C02797_aCO(0x60FF0000));
        this.shulkerHighlightColor.P(new C02797_aCO(-65536));
        this.lockColor.P(new C02797_aCO(-256));
        this.bXV.c(this);
        this.bXT.c(this);
        this.registerEvent(C06391_a.WORLD_SWITCH);
        this.registerEvent(C06391_a.RENDER_GAME);
        this.registerEvent(C06391_a.CLICK_MOUSE);
        this.registerEvent(C06391_a.DAMAGE_BLOCK);
        this.registerEvent(C06391_a.USE_ITEM);
        this.registerEvent(C06391_a.ITEM_DROP);
        this.registerEvent(C06391_a.GUI_CLOSE_CONTAINER);
        this.registerEvent(C06391_a.INVENTORY_SLOT_CLICK);
        this.registerEvent(C06391_a.ITEM_TOOLTIP_RENDER);
        this.registerEvent(C06391_a.OFFHAND_SWAP);
        this.registerEvent(C06391_a.GUI_CONTAINER_RENDER_EXTRA);
        this.registerEvent(C06391_a.PLAYER_DEATH);
        this.registerEvent(C06391_a.CHAT_RECEIVED);
        this.registerEvent(C06391_a.TOOLTIP_RENDER);
        this.registerEvent(C06391_a.WORLD_RENDER);
        this.registerEvent(C06391_a.TICK_EVENT);
        this.gf(C05125_db.minecraft.Vu());
        this.sleepTimer.init();
        C05125_db.getInstance().getActiveModProfile().registerMod(this.sleepTimer);
    }

    @Override
    public void reset() {
        this.lockItemsInInventory.setValue(false);
        this.antiToolBreaking.setValue(false);
        this.highlightShulkerProjectiles.setValue(false);
        this.antiAmethystMining.setValue(false);
        this.showShulkerBoxInventory.setValue(false);
        this.showShulkerBoxInventory.setValue(false);
        this.removeElderGuardianEffect.setValue(false);
        this.inventorySearchBar.setValue(false);
        this.focusSearchBoxByDefault.setValue(false);
        this.searchInInventory.setValue(false);
        this.antiStripLog.setValue(false);
        this.enableDeathCounter.setValue(false);
        this.toolStats.setValue(false);
        this.alwaysShowRepairCost.setValue(false);
        this.alwaysShowEnchants.setValue(false);
        this.alwaysShowDurability.setFalse();
        this.showMiningEff.setFalse();
        this.showDurability.setFalse();
        this.showHarvestLevel.setFalse();
        this.showRepairCost.setFalse();
        this.showPossibleEnchants.setFalse();
        this.showEnchantability.setFalse();
        this.unbreakableItems.clear();
        this.lockedSlots.clear();
        this.itemLockKeybind.reset();
        this.survivalDeathCounter.bbP().clear();
        this.searchColorMatches.bBg();
        this.searchColorNotMatches.bBg();
        this.shulkerHighlightColor.bBg();
        this.lockColor.bBg();
        this.deathCounterTitleColor.bBg();
        this.deathCounterEntryCountColor.bBg();
        this.survivalDeathCounter.reset();
        this.survivalDeathCounter.aqY();
        this.inventoryMove.setFalse();
        this.sleepTimerEnabled.setValue(true);
        this.sleepTimer.setEnabled(true);
        this.breedingTimer.setFalse();
        this.inventoryViewer.reset();
        super.reset();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void onEvent(Event event) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (event instanceof C05244_fo && ((C05244_fo)event).kw() == c02374_UQ) {
            C02374_UQ c02374_UQ2;
            boolean bl = C05125_db.minecraft.Vu();
            this.gf(bl);
            if (!bl || (c02374_UQ2 = C05125_db.minecraft.UR()) == null) return;
            this.bXU.aA(c02374_UQ2.Zw());
            return;
        } else if (event instanceof C05206_fC) {
            this.searchColorMatches.awr();
            this.searchColorNotMatches.awr();
            this.lockColor.awr();
            this.shulkerHighlightColor.awr();
            return;
        } else if (event instanceof C05169_eS) {
            this.bXT.c((C05169_eS)event);
            return;
        } else if (event instanceof C05170_eT) {
            this.bXT.a((C05170_eT)event);
            return;
        } else if (event instanceof C05226_fW) {
            C05226_fW c05226_fW = (C05226_fW)event;
            this.bXT.b(c05226_fW);
            this.a(c05226_fW);
            if (!this.a(C04590_asW.LOCK_ITEMS_IN_INVENTORY) || c02374_UQ == null || c02374_UQ.Zv() != C02539_XW.SURVIVAL || event.isCancelled() || c05226_fW.lX() != C02364_UG.MAIN_HAND) return;
            int n = c02374_UQ.YN().abo();
            C02444_Vh c02444_Vh = c02374_UQ.cI(n);
            C05125_db.jp.b(new C04586_asS(this, c02444_Vh, n), 1L);
            return;
        } else if (event instanceof C05241_fl) {
            C05241_fl c05241_fl;
            if (!this.a(C04590_asW.LOCK_ITEMS_IN_INVENTORY) || c02374_UQ == null || c02374_UQ.Zv() != C02539_XW.SURVIVAL || !this.lockedSlots.contains((c05241_fl = (C05241_fl)event).kW())) return;
            C05125_db.minecraft.a(C07036_ck.BASS, 0.5f);
            c05241_fl.setCancelled(true);
            return;
        } else if (event instanceof C05231_fb) {
            C02374_UQ c02374_UQ3;
            this.bXY = null;
            if (!C05125_db.minecraft.Vu() || (c02374_UQ3 = C05125_db.minecraft.UR()) == null) return;
            this.bXU.aA(c02374_UQ3.Zw());
            return;
        } else if (event instanceof C05243_fn) {
            C05243_fn c05243_fn = (C05243_fn)event;
            this.bOw = c05243_fn.la();
            return;
        } else if (event instanceof C05225_fV) {
            C05225_fV c05225_fV = (C05225_fV)event;
            if (!this.a(C04590_asW.TOOL_INFO)) {
                return;
            }
            this.bXV.d(c05225_fV.la(), c05225_fV.lV());
            return;
        } else if (event instanceof C05235_ff) {
            if (this.bOw == null) return;
            try {
                boolean bl;
                C02444_Vh c02444_Vh = this.bOw;
                boolean bl2 = c02444_Vh.kC().a(C02451_Vo.SHULKER_BOX) && this.a(C04590_asW.SHOW_SHULKER_INVENTORY);
                boolean bl3 = bl = !bl2 && c02444_Vh.kC().a(C02451_Vo.ENDER_CHEST) && this.a(C04590_asW.SHOW_ENDERCHEST_INVENTORY);
                if (!bl2 && !bl) return;
                this.bXU.al(c02444_Vh);
                return;
            }
            finally {
                this.bOw = null;
            }
        } else if (event instanceof C05240_fk) {
            boolean bl;
            if (!this.a(C04590_asW.LOCK_ITEMS_IN_INVENTORY) && c02374_UQ != null && c02374_UQ.Zv() == C02539_XW.SURVIVAL) {
                return;
            }
            C05240_fk c05240_fk = (C05240_fk)event;
            int n = c05240_fk.kU();
            int n2 = c05240_fk.kV();
            boolean bl4 = c05240_fk.kS() != null && c05240_fk.kS().abu() instanceof C02446_Vj;
            boolean bl5 = bl = c05240_fk.kR() == C02606_Yk.SWAP && c05240_fk.kT() != null && c05240_fk.kT().abu() instanceof C02446_Vj;
            if (!bl4 && !bl) {
                return;
            }
            if ((!bl4 || !this.lockedSlots.contains(n)) && (c05240_fk.kR() != C02606_Yk.SWAP || !this.lockedSlots.contains(n2))) return;
            C05125_db.minecraft.a(C07036_ck.BASS, 0.5f);
            c05240_fk.setCancelled(true);
            return;
        } else if (event instanceof C05242_fm) {
            if (!this.lockedSlots.contains(((C05242_fm)event).kW())) return;
            C05125_db.minecraft.a(C07036_ck.BASS, 0.5f);
            event.setCancelled(true);
            return;
        } else if (event instanceof C05251_fv) {
            if (!this.a(C04590_asW.DEATH_FINDER) || !this.bbv()) return;
            C05251_fv c05251_fv = (C05251_fv)event;
            this.bYa = c05251_fv.lt();
            this.bYb = (int)Math.floor(c05251_fv.ls().lO());
            this.bYc = (int)Math.floor(c05251_fv.ls().lP());
            this.bYd = (int)Math.floor(c05251_fv.ls().lQ());
            this.bYe = c05251_fv.ls().getDimension();
            return;
        } else if (event instanceof C05165_eO) {
            C05165_eO c05165_eO;
            if (!this.a(C04590_asW.DEATH_FINDER) || !this.bbv() || !(c05165_eO = (C05165_eO)event).kE().equals(this.bYa)) return;
            C02554_Xl c02554_Xl = C05125_db.minecraft.VX().orElseGet(() -> {
                C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
                return C05125_db.minecraft.Vs().T((int)c02599_Yd.ane(), (int)c02599_Yd.anf(), (int)c02599_Yd.ang());
            });
            int n = (int)Math.round(C02524_XH.distance(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ(), this.bYb, this.bYc, this.bYd));
            String string = this.bYe == 0 ? "Overworld" : (this.bYe == 1 ? "Nether" : "End");
            C02555_Xm c02555_Xm = this.bYa.ajv();
            c02555_Xm.eG(" " + String.format("at [x %d, y %d, z %d] in the %s (%d blocks away)", this.bYb, this.bYc, this.bYd, string, n));
            c05165_eO.b(c02555_Xm);
            this.bYa = null;
            return;
        } else if (event instanceof C05228_fY) {
            C02367_UJ c02367_UJ;
            C02566_Xx c02566_Xx = C05125_db.minecraft.UV();
            if (c02566_Xx == null || !this.breedingTimer.isTrue() || (c02367_UJ = c02566_Xx.ajW()) == null || c02367_UJ.isDead() || c02367_UJ.zM() || !c02367_UJ.XU() || !c02367_UJ.e(C05125_db.minecraft.UQ().YL())) return;
            C02555_Xm c02555_Xm = this.bXZ.ac(c02367_UJ) ? C04585_asR.bbr() : C04585_asR.bbs();
            int n = this.bXZ.ad(c02367_UJ);
            if (n != 0) {
                int n3 = n / 20;
                n3 *= (int)Math.signum(n3);
                int n4 = n3 / 60;
                String string = ((n3 %= 60) < 10 ? "0" : "") + n3;
                String string2 = (n4 < 10 ? "0" : "") + n4;
                c02555_Xm = C06942_ab.a(string2 + ":" + string, C02489_WZ.YELLOW);
            }
            C06920_aF.glPushMatrix();
            C02498_Wi.k(c02367_UJ);
            C02498_Wi.a(c02555_Xm, 0, c02367_UJ.WQ() ? 10 : 0, false, -1, -1, C05125_db.minecraft.getRenderManager().i(c02367_UJ), 0.0f, false, C05125_db.getInstance().getWrapper().getActiveModProfile().getNameTags().Ic());
            C06920_aF.glPopMatrix();
            return;
        } else {
            if (!(event instanceof C05223_fT)) return;
            this.bXZ.tick();
        }
    }

    public void M(List<C02613_Yr> list) {
        list.add(this.survivalDeathCounter);
        list.add(this.inventoryViewer);
    }

    @Override
    public void registerKeybinds(C02614_Ys c02614_Ys) {
        super.registerKeybinds(c02614_Ys);
        c02614_Ys.a(new C05296_gn(C01883_LC.b("Survival", new Object[0]), C01883_LC.b("Lock Held Item", new Object[0]), this.itemLockKeybind, new C04587_asT(this)), new C05296_gn(C01883_LC.b("Survival", new Object[0]), C01883_LC.b("Reset World Death Counter", new Object[0]), this.resetWorldDeathCounter, new C04588_asU(this)));
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        for (Map.Entry<C04590_asW, C06966_az> entry : this.bXW.entrySet()) {
            C04590_asW c04590_asW = entry.getKey();
            if (c04590_asW == C04590_asW.ANTI_BREAKING_TOOL) {
                c02585_YP.a(C02580_YK.GENERAL).a((C02584_YO<?, ?>)new C02657_Zi(entry.getKey().getFriendlyName(), entry.getKey().getDescription(), entry.getValue(), mutableBoolean -> this.refreshSettingsPage()));
                if (!entry.getValue().booleanValue()) continue;
                c02585_YP.a(C02580_YK.GENERAL).b(C01883_LC.b("Select items to mark as unbreakable.", new Object[0]), this.bXT.bbY());
                continue;
            }
            if (c04590_asW == C04590_asW.TOOL_INFO) {
                c02585_YP.a(C02580_YK.GENERAL).a((C02584_YO<?, ?>)new C02657_Zi(entry.getKey().getFriendlyName(), entry.getKey().getDescription(), entry.getValue(), mutableBoolean -> this.refreshSettingsPage()));
                continue;
            }
            c02585_YP.a(C02580_YK.GENERAL).a((C02584_YO<?, ?>)new C02657_Zi(entry.getKey().getFriendlyName(), entry.getKey().getDescription(), entry.getValue()));
        }
        c02585_YP.fg(C01883_LC.b("Highlight Shulker Projectiles", new Object[0])).a(new C02584_YO[]{new C02659_Zk(C01883_LC.b("Shulker Highlight Color", new Object[0]), this.shulkerHighlightColor).aoL()});
        c02585_YP.fg(C01883_LC.b("Item Search", new Object[0])).a(new C02657_Zi(C01883_LC.b("Focus Item Search Box By Default", new Object[0]), this.focusSearchBoxByDefault), new C02657_Zi(C01883_LC.b("Item Search Includes Inventory", new Object[0]), this.searchInInventory), new C02659_Zk(C01883_LC.b("Item Search Color (Match)", new Object[0]), this.searchColorMatches).aoL(), new C02659_Zk(C01883_LC.b("Item Search Color (No Match)", new Object[0]), this.searchColorNotMatches).aoL());
        c02585_YP.fg(C01883_LC.b("Item Locking", new Object[0])).a(new C02659_Zk(C01883_LC.b("Item Lock Icon Color", new Object[0]), this.lockColor).aoL(), new C02665_Zq(C01883_LC.b("Lock Held Item Keybind", new Object[0]), this.itemLockKeybind));
        c02585_YP.fg(C01883_LC.b("Tool Stats", new Object[0])).a(this.toolStats.booleanValue(), new C02657_Zi(C01883_LC.b("Harvest Level", new Object[0]), this.showHarvestLevel), new C02657_Zi(C01883_LC.b("Mining Efficiency", new Object[0]), this.showMiningEff), new C02657_Zi(C01883_LC.b("Enchantability", new Object[0]), this.showEnchantability), new C02657_Zi(C01883_LC.b("Possible Enchants", new Object[0]), this.showPossibleEnchants), new C02657_Zi(C01883_LC.b("Always Show Enchantability", new Object[0]), this.alwaysShowEnchants), new C02657_Zi(C01883_LC.b("Repair Cost", new Object[0]), this.showRepairCost), new C02657_Zi(C01883_LC.b("Always Show Repair Costs", new Object[0]), this.alwaysShowRepairCost), new C02657_Zi(C01883_LC.b("Durability", new Object[0]), this.showDurability), new C02657_Zi(C01883_LC.b("Always Show Durability", new Object[0]), this.alwaysShowDurability));
        c02585_YP.fg(C01883_LC.b("Death Counter", new Object[0])).a(new C02657_Zi(C01883_LC.b("Text Shadow", new Object[0]), this.survivalDeathCounter.getGraphicModeSettings().jp()), new C02657_Zi(C01883_LC.b("Badlion Font", new Object[0]), this.survivalDeathCounter.getGraphicModeSettings().iG()), new C02659_Zk(C01883_LC.b("Background Color", new Object[0]), this.survivalDeathCounter.getGraphicModeSettings().jg()).eA(true).aoM(), new C02659_Zk(C01883_LC.b("Border Color", new Object[0]), this.survivalDeathCounter.getGraphicModeSettings().jh()).eA(true).aoM(), new C02659_Zk(C01883_LC.b("Header Color", new Object[0]), this.deathCounterTitleColor), new C02659_Zk(C01883_LC.b("Counter Color", new Object[0]), this.deathCounterEntryCountColor), new C02665_Zq(C01883_LC.b("Reset current world deaths counter", new Object[0]), this.resetWorldDeathCounter));
        c02585_YP.fg(C01883_LC.b("Sleep Timer", new Object[0])).a(new C02657_Zi(C01883_LC.b("Sleep Timer", new Object[0]), this.sleepTimerEnabled, mutableBoolean -> this.sleepTimer.setEnabled(mutableBoolean.getValue())), new C02659_Zk(C01883_LC.b("Background Color", new Object[0]), this.sleepTimer.getGraphicModeSettings().jg()).eA(true), new C02659_Zk(C01883_LC.b("Text Color", new Object[0]), this.sleepTimer.getGraphicModeSettings().ji()));
        c02585_YP.fg(C01883_LC.b("Inventory Viewer", new Object[0])).a(new C02657_Zi(C01883_LC.b("Vanilla Style", new Object[0]), this.inventoryViewer.bbQ()), new C02659_Zk(C01883_LC.b("Background Color", new Object[0]), this.inventoryViewer.Ic()).eA(true).aoM(), new C02659_Zk(C01883_LC.b("Border Color", new Object[0]), this.inventoryViewer.bfB()).eA(true).aoM());
        return c02585_YP.r(this);
    }

    @Override
    public void setEnabled(boolean bl) {
        super.setEnabled(bl);
        this.sleepTimer.setEnabled(bl);
    }

    @Override
    public void h(JsonObject jsonObject) {
        JsonElement jsonElement = jsonObject.get("type");
        if (jsonElement == null || !jsonElement.isJsonPrimitive()) {
            return;
        }
        String string = jsonElement.getAsString();
        if (string.equals("config")) {
            JsonElement jsonElement2 = jsonObject.get("features");
            if (jsonElement2 == null || !jsonElement2.isJsonArray()) {
                return;
            }
            this.gf(false);
            JsonArray jsonArray = jsonElement2.getAsJsonArray();
            for (JsonElement jsonElement3 : jsonArray) {
                if (!jsonElement3.isJsonPrimitive()) continue;
                String string2 = jsonElement3.getAsString();
                try {
                    C04590_asW c04590_asW = C04590_asW.valueOf(string2);
                    this.bXW.get((Object)c04590_asW).Z(null);
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    LOGGER.info("Server sent invalid payload {}", (Object)illegalArgumentException.getMessage());
                }
            }
        } else if (string.equals("enderchest")) {
            JsonElement jsonElement4 = jsonObject.get("value");
            if (jsonElement4 == null || !jsonElement4.isJsonPrimitive()) {
                return;
            }
            this.km(jsonElement4.getAsString());
        } else if (string.equals("breedingTracker")) {
            JsonArray jsonArray = jsonObject.getAsJsonArray("entities");
            C04581_asN.N05815_a[] n05815_aArray = new C04581_asN.N05815_a[jsonArray.size()];
            for (int i = 0; i < n05815_aArray.length; ++i) {
                JsonObject jsonObject2 = jsonArray.get(i).getAsJsonObject();
                n05815_aArray[i] = new C04581_asN.N05815_a(UUID.fromString(jsonObject2.get("id").getAsString()), jsonObject2.get("age").getAsInt());
            }
            C05125_db.jp.b(() -> this.bXZ.a(n05815_aArray), 0L);
        }
        if (!this.bXX) {
            this.bXX = true;
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Survival", new Object[0])).lN(C01883_LC.b("This server supports the Survival mod. Check your settings for which features are allowed.", new Object[0])).a(C03056_aHI.N04018_a.INFO).byT());
        }
    }

    @Override
    public void anE() {
        this.gf(C05125_db.minecraft.Vu());
        this.bXZ.reset();
    }

    private void gf(boolean bl) {
        for (C06966_az c06966_az : this.bXW.values()) {
            if (bl) {
                c06966_az.Z(null);
                continue;
            }
            c06966_az.a(false, C01883_LC.b("Feature is not permitted on this server.", new Object[0]));
        }
    }

    private void km(String string) {
        C02425_VO c02425_VO;
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(Base64.decodeBase64((String)string));
        try {
            c02425_VO = C05125_db.minecraft.Vq().f(byteArrayInputStream);
        }
        catch (IOException iOException) {
            LOGGER.error("Failed to load Ender Chest NBT from server", (Throwable)iOException);
            return;
        }
        this.bXU.u(c02425_VO);
    }

    public boolean a(C04590_asW c04590_asW) {
        return this.isEnabled() && this.bXW.get((Object)c04590_asW).isTrue();
    }

    public boolean rr() {
        return this.a(C04590_asW.SEARCH_BAR) && !Strings.isNullOrEmpty((String)this.bXY);
    }

    public void kn(String string) {
        this.bXY = string == null ? null : string.toLowerCase(Locale.ROOT);
    }

    public boolean ko(String string) {
        return !Strings.isNullOrEmpty((String)this.bXY) && string.toLowerCase(Locale.ROOT).contains(this.bXY);
    }

    public boolean bbt() {
        return this.focusSearchBoxByDefault.booleanValue();
    }

    public boolean bbu() {
        return this.searchInInventory.booleanValue();
    }

    public boolean gO(int n) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null || c02374_UQ.Zv() != C02539_XW.SURVIVAL) {
            return false;
        }
        return this.a(C04590_asW.LOCK_ITEMS_IN_INVENTORY) && this.lockedSlots.contains(n);
    }

    public boolean bbv() {
        return C05125_db.minecraft.UQ().Zv() == C02539_XW.SURVIVAL && C05125_db.minecraft.Vu();
    }

    public C02797_aCO bbw() {
        return this.searchColorMatches;
    }

    public C02797_aCO bbx() {
        return this.searchColorNotMatches;
    }

    public C04582_asO bby() {
        return this.bXU;
    }

    public C02797_aCO bbz() {
        return this.lockColor;
    }

    public C06950_aj bbA() {
        return this.deathCounterTitleColor;
    }

    public C06950_aj bbB() {
        return this.deathCounterEntryCountColor;
    }

    public boolean ae(C02367_UJ c02367_UJ) {
        if (!this.a(C04590_asW.HIGHLIGHT_SHULKER_PROJECTILES)) {
            return false;
        }
        return c02367_UJ.XI();
    }

    public C02797_aCO bbC() {
        return this.shulkerHighlightColor;
    }

    public Map<String, Map<String, C04593_asZ>> bbD() {
        return this.unbreakableItems;
    }

    public static boolean b(C04590_asW c04590_asW) {
        C04585_asR c04585_asR = C05125_db.getInstance().getWrapper().getActiveModProfile().getSurvival();
        return c04585_asR.isEnabled() && c04585_asR.bXW.get((Object)c04590_asW).isTrue();
    }

    private void a(C05226_fW c05226_fW) {
        if (!this.a(C04590_asW.ANTI_STRIP_LOG)) {
            return;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        C02444_Vh c02444_Vh = c02374_UQ.a(C02363_UF.MAINHAND);
        if ((c02444_Vh.isEmpty() || !c02444_Vh.kC().aam()) && (c02444_Vh = c02374_UQ.a(C02363_UF.OFFHAND)).isEmpty()) {
            return;
        }
        C02442_Vf c02442_Vf = c02444_Vh.kC();
        if (!c02442_Vf.aaj()) {
            return;
        }
        C02566_Xx c02566_Xx = c05226_fW.lW();
        if (c02566_Xx.ajV() != C02566_Xx.N03457_a.BLOCK) {
            return;
        }
        C02541_XY c02541_XY = C05125_db.minecraft.kA().k(c02566_Xx.kx());
        if (c02541_XY.alX().alW()) {
            c05226_fW.setCancelled(true);
        }
    }

    public void b(C02367_UJ c02367_UJ, C02367_UJ c02367_UJ2) {
        if (!C05125_db.minecraft.Vu()) {
            return;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        if (!c02367_UJ.WM().equals(c02374_UQ.WM())) {
            return;
        }
        N05822_a n05822_a = N05822_a.ENVIRONMENT;
        if (c02367_UJ2 != null) {
            n05822_a = c02367_UJ2.WD() ? N05822_a.PVP : N05822_a.OTHER;
        }
        String string = n05822_a.getDisplayName();
        if (n05822_a == N05822_a.OTHER) {
            string = c02367_UJ2.getName();
        }
        int n = 1;
        String string2 = C05125_db.minecraft.VL();
        Map<String, Integer> map = this.survivalDeathCounter.bbP().get(string2);
        if (map == null) {
            map = new HashMap<String, Integer>();
            this.survivalDeathCounter.bbP().put(string2, map);
        }
        if (map.containsKey(string)) {
            n = map.get(string) + 1;
        }
        map.put(string, n);
        this.survivalDeathCounter.aqY();
    }

    public MutableBoolean bbE() {
        return this.alwaysShowEnchants;
    }

    public MutableBoolean bbF() {
        return this.alwaysShowRepairCost;
    }

    public MutableBoolean bbG() {
        return this.alwaysShowDurability;
    }

    public MutableBoolean bbH() {
        return this.showDurability;
    }

    public MutableBoolean bbI() {
        return this.showEnchantability;
    }

    public MutableBoolean bbJ() {
        return this.showHarvestLevel;
    }

    public MutableBoolean bbK() {
        return this.showMiningEff;
    }

    public MutableBoolean bbL() {
        return this.showPossibleEnchants;
    }

    public MutableBoolean bbM() {
        return this.showRepairCost;
    }

    public boolean bbN() {
        return this.sleepTimerEnabled.getValue() != false && this.isEnabled();
    }

    static /* synthetic */ Set a(C04585_asR c04585_asR) {
        return c04585_asR.lockedSlots;
    }

    static /* synthetic */ C04589_asV b(C04585_asR c04585_asR) {
        return c04585_asR.survivalDeathCounter;
    }

    private static enum N05822_a {
        ENVIRONMENT(C01883_LC.b("Environment", new Object[0])),
        PVP(C01883_LC.b("Player", new Object[0])),
        OTHER(C01883_LC.b("", new Object[0]));

        private final String displayName;

        private N05822_a(String string2) {
            this.displayName = string2;
        }

        public String getDisplayName() {
            return this.displayName;
        }
    }
}


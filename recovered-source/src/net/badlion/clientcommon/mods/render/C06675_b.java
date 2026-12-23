/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableFloat
 */
package net.badlion.clientcommon.mods.render;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02460_Vx;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02660_Zl;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06966_az;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableFloat;

public class C06675_b
extends C02615_Yt {
    @C02746_aBQ
    private final C06966_az animalHitBoxesEnabled = new C06966_az(true);
    @C02746_aBQ
    private final C06966_az itemDropHitboxesEnabled = new C06966_az(true);
    @C02746_aBQ
    private final C06966_az monsterHitboxesEnabled = new C06966_az(true);
    @C02746_aBQ
    private final C06966_az playerHitboxesEnabled = new C06966_az(true);
    @C02746_aBQ
    private final C06966_az projectileHitboxesEnabled = new C06966_az(true);
    @C02746_aBQ
    private final C06966_az itemFrameHitboxesEnabled = new C06966_az(true);
    @C02746_aBQ
    private final C06966_az hideStuckArrows = new C06966_az(false);
    @C02746_aBQ
    private final C06966_az fireballHitboxesEnabled = new C06966_az(true);
    @C02746_aBQ
    private final C06966_az witherskullHitboxesEnabled = new C06966_az(true);
    @C02746_aBQ
    private final C06966_az arrowHitboxesEnabled = new C06966_az(true);
    @C02746_aBQ
    private final C06966_az fireworkrocketHitboxesEnabled = new C06966_az(true);
    @C02746_aBQ
    private final C06966_az snowballHitboxesEnabled = new C06966_az(true);
    @C02746_aBQ
    private final C06966_az xporbHitboxesEnabled = new C06966_az(true);
    @C02754_aBY(bpX="3.5")
    @C02746_aBQ
    private final C06966_az player1_7HitboxesEnabled = new C06966_az(false);
    @C02746_aBQ
    private C02797_aCO mainHitboxColor = new C02797_aCO(-1);
    @C02746_aBQ
    private C02797_aCO animalHitboxColor = new C02797_aCO(-1);
    @C02746_aBQ
    private C02797_aCO itemDropHitboxColor = new C02797_aCO(-1);
    @C02746_aBQ
    private C02797_aCO itemFrameHitboxColor = new C02797_aCO(-1);
    @C02746_aBQ
    private C02797_aCO monsterHitboxColor = new C02797_aCO(-1);
    @C02746_aBQ
    private C02797_aCO playerHitboxColor = new C02797_aCO(-1);
    @C02746_aBQ
    private C02797_aCO projectileHitboxColor = new C02797_aCO(-1);
    @C02746_aBQ
    private C02797_aCO fireballHitboxColor = new C02797_aCO(-1);
    @C02746_aBQ
    private C02797_aCO snowballHitboxColor = new C02797_aCO(-1);
    @C02746_aBQ
    private C02797_aCO witherskullHitboxColor = new C02797_aCO(-1);
    @C02746_aBQ
    private C02797_aCO arrowHitboxColor = new C02797_aCO(-1);
    @C02746_aBQ
    private C02797_aCO fireworkrocketHitboxColor = new C02797_aCO(-1);
    @C02746_aBQ
    private C02797_aCO xporbHitboxColor = new C02797_aCO(-1);
    @C02746_aBQ
    private MutableFloat mainHitboxSize = new MutableFloat(2.0f);
    @C02746_aBQ
    private MutableFloat projectileHitboxSize = new MutableFloat(2.0f);
    @C02746_aBQ
    private MutableFloat fireballHitboxSize = new MutableFloat(2.0f);
    @C02746_aBQ
    private MutableFloat snowballHitboxSize = new MutableFloat(2.0f);
    @C02746_aBQ
    private MutableFloat witherSkullHitboxSize = new MutableFloat(2.0f);
    @C02746_aBQ
    private MutableFloat arrowHitboxSize = new MutableFloat(2.0f);
    @C02746_aBQ
    private MutableFloat animalHitboxSize = new MutableFloat(2.0f);
    @C02746_aBQ
    private MutableFloat itemDropHitboxSize = new MutableFloat(2.0f);
    @C02746_aBQ
    private MutableFloat monsterHitboxSize = new MutableFloat(2.0f);
    @C02746_aBQ
    private MutableFloat playerHitboxSize = new MutableFloat(2.0f);
    @C02746_aBQ
    private MutableFloat fireworkHitboxSize = new MutableFloat(2.0f);
    @C02746_aBQ
    private MutableFloat xpOrbHitboxSize = new MutableFloat(2.0f);
    @C02746_aBQ
    private MutableFloat itemFrameHitboxSize = new MutableFloat(2.0f);
    @C02746_aBQ
    private MutableBoolean requireMaxDistanceForRendering = new MutableBoolean(false);
    @C02746_aBQ
    private MutableFloat maxDistanceForRendering = new MutableFloat(50.0f);
    protected static Set<Double> arrows = new HashSet<Double>();

    public C06675_b() {
        super(C01883_LC.cW("Hitboxes"), C01883_LC.cW("Display hitboxes on various entities in-game"), false, C02618_Yw.PVP);
        this.iconDimension = new C06935_aU(111, 78);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013896380-Hitboxes-Mod");
        this.names.add("Lines");
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.RENDER_GAME);
        this.offsetX = -2;
        super.init();
    }

    @Override
    public void reset() {
        this.animalHitBoxesEnabled.setValue(true);
        this.itemDropHitboxesEnabled.setValue(true);
        this.monsterHitboxesEnabled.setValue(true);
        this.playerHitboxesEnabled.setValue(true);
        this.player1_7HitboxesEnabled.setValue(false);
        this.projectileHitboxesEnabled.setValue(true);
        this.itemFrameHitboxesEnabled.setValue(true);
        this.hideStuckArrows.setValue(false);
        this.fireballHitboxesEnabled.setValue(true);
        this.witherskullHitboxesEnabled.setValue(true);
        this.arrowHitboxesEnabled.setValue(true);
        this.fireworkrocketHitboxesEnabled.setValue(true);
        this.snowballHitboxesEnabled.setValue(true);
        this.xporbHitboxesEnabled.setValue(true);
        this.fireballHitboxColor = new C02797_aCO(-1);
        this.snowballHitboxColor = new C02797_aCO(-1);
        this.witherskullHitboxColor = new C02797_aCO(-1);
        this.arrowHitboxColor = new C02797_aCO(-1);
        this.fireworkrocketHitboxColor = new C02797_aCO(-1);
        this.xporbHitboxColor = new C02797_aCO(-1);
        this.mainHitboxColor = new C02797_aCO(-1);
        this.animalHitboxColor = new C02797_aCO(-1);
        this.itemDropHitboxColor = new C02797_aCO(-1);
        this.itemFrameHitboxColor = new C02797_aCO(-1);
        this.monsterHitboxColor = new C02797_aCO(-1);
        this.playerHitboxColor = new C02797_aCO(-1);
        this.projectileHitboxColor = new C02797_aCO(-1);
        this.xporbHitboxColor = new C02797_aCO(-1);
        this.mainHitboxSize = new MutableFloat(2.0f);
        this.projectileHitboxSize = new MutableFloat(2.0f);
        this.fireballHitboxSize = new MutableFloat(2.0f);
        this.snowballHitboxSize = new MutableFloat(2.0f);
        this.witherSkullHitboxSize = new MutableFloat(2.0f);
        this.arrowHitboxSize = new MutableFloat(2.0f);
        this.animalHitboxSize = new MutableFloat(2.0f);
        this.itemDropHitboxSize = new MutableFloat(2.0f);
        this.monsterHitboxSize = new MutableFloat(2.0f);
        this.playerHitboxSize = new MutableFloat(2.0f);
        this.fireworkHitboxSize = new MutableFloat(2.0f);
        this.xpOrbHitboxSize = new MutableFloat(2.0f);
        this.itemFrameHitboxSize = new MutableFloat(2.0f);
        this.requireMaxDistanceForRendering.setValue(false);
        this.maxDistanceForRendering = new MutableFloat(50.0f);
        super.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        if (C05125_db.getInstance().fr() == C02749_aBT.v1_7 && this.isPlayerHitboxesEnabled()) {
            c02585_YP.a(C02580_YK.GENERAL).a((C02584_YO<?, ?>)new C02657_Zi(C01883_LC.b("Vanilla F5 Hitbox", new Object[0]), this.player1_7HitboxesEnabled));
        }
        c02585_YP.a(C02580_YK.GENERAL).a(new C02657_Zi(C01883_LC.b("Hide Stuck Arrows", new Object[0]), this.hideStuckArrows), new C02659_Zk(C01883_LC.b("Main Hitbox Color", new Object[0]), this.mainHitboxColor).aoL(), new C02661_Zm(C01883_LC.b("Main Hitbox Size", new Object[0]), this.mainHitboxSize, 1.0f, 10.0f, 0.1f), new C02657_Zi(C01883_LC.b("Require Max Showable Distance", new Object[0]), this.requireMaxDistanceForRendering, this.refreshSettingsPageCallback()));
        if (this.requireMaxDistanceForRendering.booleanValue()) {
            c02585_YP.a(C02580_YK.GENERAL).a((C02584_YO<?, ?>)new C02661_Zm(C01883_LC.b("Max Showable Hitbox Distance", new Object[0]), this.maxDistanceForRendering, 1.0f, 300.0f, 1.0f));
        }
        C02587_YR c02587_YR = c02585_YP.fg(C01883_LC.b("Entities", new Object[0]));
        String string = C01883_LC.b("Use slider for hitbox thickness", new Object[0]);
        this.addEntry(c02587_YR, C01883_LC.b("Projectile Hitbox", new Object[0]), string, this.projectileHitboxesEnabled, this.projectileHitboxColor, this.projectileHitboxSize);
        this.addEntry(c02587_YR, C01883_LC.b("Arrow Hitbox", new Object[0]), string, this.arrowHitboxesEnabled, this.arrowHitboxColor, this.arrowHitboxSize);
        this.addEntry(c02587_YR, C01883_LC.b("Players Hitbox", new Object[0]), string, this.playerHitboxesEnabled, this.playerHitboxColor, this.playerHitboxSize);
        this.addEntry(c02587_YR, C01883_LC.b("Passive Hitbox", new Object[0]), string, this.animalHitBoxesEnabled, this.animalHitboxColor, this.animalHitboxSize);
        this.addEntry(c02587_YR, C01883_LC.b("Monsters Hitbox", new Object[0]), string, this.monsterHitboxesEnabled, this.monsterHitboxColor, this.monsterHitboxSize);
        this.addEntry(c02587_YR, C01883_LC.b("Fireballs Hitbox", new Object[0]), string, this.fireballHitboxesEnabled, this.fireballHitboxColor, this.fireballHitboxSize);
        this.addEntry(c02587_YR, C01883_LC.b("Snowballs Hitbox", new Object[0]), string, this.snowballHitboxesEnabled, this.snowballHitboxColor, this.snowballHitboxSize);
        this.addEntry(c02587_YR, C01883_LC.b("Wither Skulls Hitbox", new Object[0]), string, this.witherskullHitboxesEnabled, this.witherskullHitboxColor, this.witherSkullHitboxSize);
        this.addEntry(c02587_YR, C01883_LC.b("Item Drops Hitbox", new Object[0]), string, this.itemDropHitboxesEnabled, this.itemDropHitboxColor, this.itemDropHitboxSize);
        this.addEntry(c02587_YR, C01883_LC.b("Fireworks Hitbox", new Object[0]), string, this.fireworkrocketHitboxesEnabled, this.fireworkrocketHitboxColor, this.fireworkHitboxSize);
        this.addEntry(c02587_YR, C01883_LC.b("XP Orbs Hitbox", new Object[0]), string, this.xporbHitboxesEnabled, this.xporbHitboxColor, this.xpOrbHitboxSize);
        this.addEntry(c02587_YR, C01883_LC.b("Item Frames Hitbox", new Object[0]), string, this.itemFrameHitboxesEnabled, this.itemFrameHitboxColor, this.itemFrameHitboxSize);
        this.mainHitboxColor.init();
        this.animalHitboxColor.init();
        this.itemDropHitboxColor.init();
        this.itemFrameHitboxColor.init();
        this.monsterHitboxColor.init();
        this.playerHitboxColor.init();
        this.projectileHitboxColor.init();
        this.fireballHitboxColor.init();
        this.snowballHitboxColor.init();
        this.witherskullHitboxColor.init();
        this.arrowHitboxColor.init();
        this.fireworkrocketHitboxColor.init();
        this.xporbHitboxColor.init();
        return c02585_YP.r(this);
    }

    private C02587_YR addEntry(C02587_YR c02587_YR, String string, String string2, C06966_az c06966_az, C02797_aCO c02797_aCO, MutableFloat mutableFloat) {
        c02587_YR.a((C02584_YO<?, ?>)new C02660_Zl(string, string2, mutableFloat, 1.0f, 10.0f, 0.1f).C(c02797_aCO).P(c06966_az));
        return c02587_YR;
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC) {
            this.mainHitboxColor.awr();
            this.animalHitboxColor.awr();
            this.itemDropHitboxColor.awr();
            this.itemFrameHitboxColor.awr();
            this.monsterHitboxColor.awr();
            this.playerHitboxColor.awr();
            this.projectileHitboxColor.awr();
            this.fireballHitboxColor.awr();
            this.snowballHitboxColor.awr();
            this.witherskullHitboxColor.awr();
            this.arrowHitboxColor.awr();
            this.fireworkrocketHitboxColor.awr();
            this.xporbHitboxColor.awr();
        }
        super.onEvent(event);
    }

    public static double getDistanceToEntity(C02367_UJ c02367_UJ) {
        C02460_Vx c02460_Vx = C05125_db.minecraft.getRenderManager();
        double d2 = c02367_UJ.lO() - c02460_Vx.act();
        double d3 = c02367_UJ.lP() - c02460_Vx.acu();
        double d4 = c02367_UJ.lQ() - c02460_Vx.acv();
        return Math.sqrt(d2 * d2 + d3 * d3 + d4 * d4);
    }

    public boolean isAnimalHitBoxesEnabled() {
        return this.animalHitBoxesEnabled.booleanValue();
    }

    public boolean isItemDropHitboxesEnabled() {
        return this.itemDropHitboxesEnabled.booleanValue();
    }

    public boolean isMonsterHitboxesEnabled() {
        return this.monsterHitboxesEnabled.booleanValue();
    }

    public boolean isPlayerHitboxesEnabled() {
        return this.playerHitboxesEnabled.booleanValue();
    }

    public boolean isPlayer1_7HitboxesEnabled() {
        return this.player1_7HitboxesEnabled.booleanValue();
    }

    public boolean isProjectileHitboxesEnabled() {
        return this.projectileHitboxesEnabled.booleanValue();
    }

    public boolean isItemFrameHitboxesEnabled() {
        return this.itemFrameHitboxesEnabled.booleanValue();
    }

    public boolean isHideStuckArrows() {
        return this.hideStuckArrows.booleanValue();
    }

    public boolean isFireballHitboxesEnabled() {
        return this.fireballHitboxesEnabled.booleanValue();
    }

    public boolean isWitherskullHitboxesEnabled() {
        return this.witherskullHitboxesEnabled.booleanValue();
    }

    public boolean isArrowHitboxesEnabled() {
        return this.arrowHitboxesEnabled.booleanValue();
    }

    public boolean isFireworkrocketHitboxesEnabled() {
        return this.fireworkrocketHitboxesEnabled.booleanValue();
    }

    public boolean isSnowballHitboxesEnabled() {
        return this.snowballHitboxesEnabled.booleanValue();
    }

    public boolean isXporbHitboxesEnabled() {
        return this.xporbHitboxesEnabled.booleanValue();
    }

    public C02797_aCO getMainHitboxColor() {
        return this.mainHitboxColor;
    }

    public C02797_aCO getAnimalHitboxColor() {
        return this.animalHitboxColor;
    }

    public C02797_aCO getItemDropHitboxColor() {
        return this.itemDropHitboxColor;
    }

    public C02797_aCO getItemFrameHitboxColor() {
        return this.itemFrameHitboxColor;
    }

    public C02797_aCO getMonsterHitboxColor() {
        return this.monsterHitboxColor;
    }

    public C02797_aCO getPlayerHitboxColor() {
        return this.playerHitboxColor;
    }

    public C02797_aCO getProjectileHitboxColor() {
        return this.projectileHitboxColor;
    }

    public C02797_aCO getFireballHitboxColor() {
        return this.fireballHitboxColor;
    }

    public C02797_aCO getSnowballHitboxColor() {
        return this.snowballHitboxColor;
    }

    public C02797_aCO getWitherskullHitboxColor() {
        return this.witherskullHitboxColor;
    }

    public C02797_aCO getArrowHitboxColor() {
        return this.arrowHitboxColor;
    }

    public C02797_aCO getFireworkrocketHitboxColor() {
        return this.fireworkrocketHitboxColor;
    }

    public C02797_aCO getXporbHitboxColor() {
        return this.xporbHitboxColor;
    }

    public MutableFloat getMainHitboxSize() {
        return this.mainHitboxSize;
    }

    public MutableFloat getProjectileHitboxSize() {
        return this.projectileHitboxSize;
    }

    public MutableFloat getFireballHitboxSize() {
        return this.fireballHitboxSize;
    }

    public MutableFloat getSnowballHitboxSize() {
        return this.snowballHitboxSize;
    }

    public MutableFloat getWitherSkullHitboxSize() {
        return this.witherSkullHitboxSize;
    }

    public MutableFloat getArrowHitboxSize() {
        return this.arrowHitboxSize;
    }

    public MutableFloat getAnimalHitboxSize() {
        return this.animalHitboxSize;
    }

    public MutableFloat getItemDropHitboxSize() {
        return this.itemDropHitboxSize;
    }

    public MutableFloat getMonsterHitboxSize() {
        return this.monsterHitboxSize;
    }

    public MutableFloat getPlayerHitboxSize() {
        return this.playerHitboxSize;
    }

    public MutableFloat getFireworkHitboxSize() {
        return this.fireworkHitboxSize;
    }

    public MutableFloat getXpOrbHitboxSize() {
        return this.xpOrbHitboxSize;
    }

    public MutableFloat getItemFrameHitboxSize() {
        return this.itemFrameHitboxSize;
    }

    public MutableBoolean getRequireMaxDistanceForRendering() {
        return this.requireMaxDistanceForRendering;
    }

    public MutableFloat getMaxDistanceForRendering() {
        return this.maxDistanceForRendering;
    }
}


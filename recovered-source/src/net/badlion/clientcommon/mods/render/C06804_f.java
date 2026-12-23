/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableFloat
 *  org.joml.Vector3f
 */
package net.badlion.clientcommon.mods.render;

import java.util.Arrays;
import java.util.Map;
import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C04839_axG;
import net.badlion.a.C04840_axH;
import net.badlion.a.C05125_db;
import net.badlion.a.C05309_h;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06637_aO;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06966_az;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableFloat;
import org.joml.Vector3f;

public class C06804_f
extends C06637_aO<C04840_axH> {
    @C02746_aBQ
    protected C06966_az itemHeld = new C06966_az(true);
    @C02746_aBQ
    protected C06966_az itemSwitch = new C06966_az(true);
    @C02746_aBQ
    protected C06966_az hitBox = new C06966_az(true);
    @C02746_aBQ
    protected C06966_az inventory = new C06966_az(true);
    @C02746_aBQ
    protected C06966_az blockHit = new C06966_az(true);
    @C02746_aBQ
    protected C06966_az heartAnimation = new C06966_az(true);
    @C02746_aBQ
    protected C06966_az damageAnimation = new C06966_az(true);
    @C02746_aBQ
    protected C06966_az sneakingAnimation = new C06966_az(true);
    @C02746_aBQ
    protected C06966_az eatAnimation = new C06966_az(true);
    @C02746_aBQ
    protected C06966_az thrownItems = new C06966_az(true);
    @C02746_aBQ
    protected C06966_az fishingRod = new C06966_az(true);
    @C02746_aBQ
    protected C06966_az swordSwing = new C06966_az(true);
    @C02746_aBQ
    protected C06966_az bowAnimation = new C06966_az(true);
    @C02746_aBQ
    protected C06966_az alwaysSwing = new C06966_az(true);
    @C02746_aBQ
    protected C06966_az removeTitles = new C06966_az(false);
    @C02746_aBQ
    protected C06966_az oldEnchantGlint = new C06966_az(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.7")
    protected C06966_az leftHanded = new C06966_az(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.7")
    protected C06966_az noSmallArms = new C06966_az(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.8")
    private C06966_az noShake = new C06966_az(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.10")
    private C06966_az fixLiquidPlace = new C06966_az(false);
    @C02746_aBQ
    @C02754_aBY(bpX="4.1")
    private C06966_az movableTitles = new C06966_az(false);
    @C02746_aBQ
    private final transient C06966_az removeHitDelay = new C06966_az(false);
    @C02746_aBQ
    @C02754_aBY(bpX="4.0")
    private float shakeIntensity = 100.0f;
    private final transient float bZh = 0.06f;
    private transient float bZi = 1.62f;
    private transient float bZj = 1.62f;
    private transient long mC;
    private transient float afS = 0.0f;
    private final transient MutableFloat bZk = new MutableFloat();
    private final transient MutableFloat bZl = new MutableFloat();
    private final transient MutableFloat bZm = new MutableFloat();
    private final transient MutableFloat bZn = new MutableFloat();
    private final transient MutableFloat bZo = new MutableFloat();
    private final transient MutableFloat bZp = new MutableFloat();
    private transient boolean bZq = false;

    public C06804_f() {
        super(C01883_LC.cW("Animations"), C01883_LC.cW("Change animation properties"), true, C02618_Yw.POPULAR, C02618_Yw.PVP);
        this.iconDimension = new C06935_aU(75, 49);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931340-Animations-Mod");
        this.names.addAll(Arrays.asList("1.7", "Orange"));
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        this.addTitleBoxes();
        this.registerEvent(C06391_a.RENDER_GAME);
        super.init();
        this.childMods.forEach(c04840_axH -> c04840_axH.setEnabled(this.isMovableTitles()));
        this.setSupportsDisableInF3(false);
    }

    @Override
    public void onEvent(Event event) {
        if (this.isEnabled() && this.sneakingAnimation.isTrue() && event.getEventType() == C06391_a.RENDER_GAME) {
            this.bcG();
        }
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f3) {
        this.inventory.setValue(C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getCenteredPotionInventory().getValue());
        C02585_YP c02585_YP = new C02585_YP(this, f3);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02657_Zi(C01883_LC.b("Hitbox", new Object[0]), C01883_LC.b("Hitboxes from 1.7", new Object[0]), this.hitBox), new C02657_Zi(C01883_LC.b("No Shaking", new Object[0]), C01883_LC.b("Remove shaking from damage", new Object[0]), this.noShake, mutableBoolean -> this.refreshSettingsPage()), this.noShake.isFalse() && !this.bZq ? new C02661_Zm(C01883_LC.b("Shaking Intensity %", new Object[0]), C01883_LC.b("The percentage of the screen shake effect to apply, 100 being default, 0 being no shake.", new Object[0]), (c01764_Iq, f2) -> {
            this.shakeIntensity = f2;
        }, this.shakeIntensity, 0.0f, 200.0f, 1.0f) : null);
        C02749_aBT c02749_aBT = C05125_db.getInstance().fr();
        if (!c02749_aBT.is1_19AndUp()) {
            c02585_YP.a(C02580_YK.GENERAL).a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Inventory", new Object[0]), C01883_LC.b("Centered inventories from 1.7", new Object[0]), this.inventory, mutableBoolean -> {
                BetterFramesConfig betterFramesConfig = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
                betterFramesConfig.getCenteredPotionInventory().setValue(mutableBoolean.getValue());
            })});
        }
        c02585_YP.a(C02580_YK.GENERAL).a(new C02657_Zi(C01883_LC.b("Health Animation", new Object[0]), C01883_LC.b("Heart blinking animation from 1.7", new Object[0]), this.heartAnimation), new C02657_Zi(C01883_LC.b("Damage Animation", new Object[0]), C01883_LC.b("Hit tint on armor from 1.7", new Object[0]), this.damageAnimation));
        if (!c02749_aBT.is1_16AndUp()) {
            c02585_YP.a(C02580_YK.GENERAL).a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Sneaking", new Object[0]), C01883_LC.b("Smooth sneaking from 1.7", new Object[0]), this.sneakingAnimation)});
        }
        c02585_YP.a(C02580_YK.GENERAL).a(new C02657_Zi(C01883_LC.b("Old Enchant Glint", new Object[0]), C01883_LC.b("", new Object[0]), this.oldEnchantGlint), new C02657_Zi(C01883_LC.b("1.8 Skins", new Object[0]), C01883_LC.b("Enables small arm skins for 1.8", new Object[0]), new MutableBoolean(this.noSmallArms.getValue() == false), mutableBoolean -> this.noSmallArms.setValue(mutableBoolean.getValue() == false)));
        if (c02749_aBT.is1_8AndUp()) {
            c02585_YP.a(C02580_YK.GENERAL).a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Titles", new Object[0]), C01883_LC.b("Enables titles (large text at the center of the screen) that are normally not present on 1.7", new Object[0]), new MutableBoolean(this.removeTitles.getValue() == false), mutableBoolean -> {
                this.removeTitles.setValue(mutableBoolean.getValue() == false);
                this.bdd();
            })});
        }
        c02585_YP.a(C02580_YK.GENERAL).a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Fix Ghost Liquid Blocks", new Object[0]), C01883_LC.b("Fixes water/lava blocks that appear on your client but aren't actually there on the server.\nHaving this option enabled might cause a slight delay between right clicking and the liquid actually being placed", new Object[0]), this.fixLiquidPlace)});
        if (c02749_aBT == C02749_aBT.v1_8 || c02749_aBT.is1_20AndUp()) {
            c02585_YP.fg(C01883_LC.b("Items", new Object[0])).a(new C02657_Zi(C01883_LC.b("Item Hold", new Object[0]), C01883_LC.b("Item holding position (bows, swords, rods) from 1.7", new Object[0]), this.itemHeld), new C02657_Zi(C01883_LC.b("Item Switch", new Object[0]), C01883_LC.b("Item switching from 1.7", new Object[0]), this.itemSwitch), new C02657_Zi(C01883_LC.b("Block Hit", new Object[0]), C01883_LC.b("Block hitting animation for bows and swords from 1.7", new Object[0]), this.blockHit), new C02657_Zi(C01883_LC.b("Eating", new Object[0]), C01883_LC.b("Eat/drink animation from 1.7", new Object[0]), this.eatAnimation), new C02657_Zi(C01883_LC.b("Throwing", new Object[0]), C01883_LC.b("Thrown items (grounded/potions) from 1.7", new Object[0]), this.thrownItems), new C02657_Zi(C01883_LC.b("Fishing Rod", new Object[0]), C01883_LC.b("Fishing rod holding position from 1.7", new Object[0]), this.fishingRod), new C02657_Zi(C01883_LC.b("Sword Swing", new Object[0]), C01883_LC.b("", new Object[0]), this.swordSwing), new C02657_Zi(C01883_LC.b("Bow Animation", new Object[0]), C01883_LC.b("", new Object[0]), this.bowAnimation), new C02657_Zi(C01883_LC.b("Always Swing", new Object[0]), C01883_LC.b("", new Object[0]), this.alwaysSwing));
        }
        if (c02749_aBT == C02749_aBT.v1_8) {
            c02585_YP.fg(C01883_LC.b("items", new Object[0])).a(new C02657_Zi(C01883_LC.b("Left Hand", new Object[0]), C01883_LC.b("", new Object[0]), this.leftHanded), new C02657_Zi(C01883_LC.b("Movable 1.8 Titles", new Object[0]), C01883_LC.b("Allows you to change the position of the in game titles using the mod edit gui", new Object[0]), this.movableTitles, mutableBoolean -> this.childMods.forEach(c04840_axH -> c04840_axH.setEnabled(this.isMovableTitles()))));
        }
        return c02585_YP.r(this);
    }

    @Override
    public void setEnabled(boolean bl) {
        super.setEnabled(bl);
        this.childMods.forEach(c04840_axH -> c04840_axH.setEnabled(this.isMovableTitles()));
    }

    @Override
    public void reset() {
        this.itemHeld.setTrue();
        this.itemSwitch.setTrue();
        this.hitBox.setTrue();
        this.inventory.setTrue();
        this.blockHit.setTrue();
        this.heartAnimation.setTrue();
        this.damageAnimation.setTrue();
        this.sneakingAnimation.setTrue();
        this.eatAnimation.setTrue();
        this.thrownItems.setTrue();
        this.fishingRod.setTrue();
        this.swordSwing.setTrue();
        this.bowAnimation.setTrue();
        this.alwaysSwing.setTrue();
        this.removeTitles.setFalse();
        this.oldEnchantGlint.setTrue();
        this.leftHanded.setFalse();
        this.noSmallArms.setFalse();
        this.noShake.setFalse();
        this.fixLiquidPlace.setFalse();
        this.shakeIntensity = 100.0f;
        this.movableTitles.setValue(false);
        this.clearChildren();
        this.addTitleBoxes();
        this.bZk.setValue(0.0f);
        this.bZl.setValue(0.0f);
        this.bZm.setValue(0.0f);
        this.bZn.setValue(0.0f);
        this.bZo.setValue(0.0f);
        this.bZp.setValue(0.0f);
        super.reset();
    }

    @Override
    public C05309_h createDefaultBox() {
        return null;
    }

    public void dl(float f2) {
        if (Float.isNaN(f2) || Float.isInfinite(f2)) {
            return;
        }
        this.bZj = f2;
    }

    @Override
    public void handleForce(String string, boolean bl) {
        super.handleForce(string, bl);
        if ("shakeIntensity".equals(string)) {
            this.bZq = !bl;
        }
    }

    public void bcG() {
        long l = System.nanoTime();
        float f2 = l - this.mC;
        this.mC = l;
        float f3 = f2 / 1.0E9f * 20.0f;
        float f4 = this.bZj - this.bZi;
        int n = (int)(Math.abs(f4) / f4);
        float f5 = f3 * this.bZh;
        this.bZi = Math.abs(f4) < f5 ? this.bZj : (this.bZi += (float)n * f5);
    }

    public float Zu() {
        return this.bZi;
    }

    @C02746_aBQ
    public boolean hasLegacyHeartAnimation() {
        return this.isEnabled() && this.heartAnimation.isTrue();
    }

    public C06966_az bcH() {
        return this.blockHit;
    }

    public C06966_az bcI() {
        return this.bowAnimation;
    }

    public boolean hasLegacyDamageAnimation() {
        return this.isEnabled() && this.damageAnimation.isTrue();
    }

    public C06966_az bcJ() {
        return this.damageAnimation;
    }

    public C06966_az bcK() {
        return this.eatAnimation;
    }

    public C06966_az bcL() {
        return this.heartAnimation;
    }

    public C06966_az bcM() {
        return this.itemHeld;
    }

    public C06966_az bcN() {
        return this.sneakingAnimation;
    }

    public C06966_az bcO() {
        return this.thrownItems;
    }

    public C06966_az bcP() {
        return this.hitBox;
    }

    public C06966_az bcQ() {
        return this.inventory;
    }

    public C06966_az bcR() {
        return this.itemSwitch;
    }

    public C06966_az bcS() {
        return this.fishingRod;
    }

    public C06966_az bcT() {
        return this.swordSwing;
    }

    public C06966_az bcU() {
        return this.alwaysSwing;
    }

    public C06966_az bcV() {
        return this.removeTitles;
    }

    public boolean bcW() {
        return this.isEnabled() && this.oldEnchantGlint.isTrue();
    }

    public C06966_az bcX() {
        return this.oldEnchantGlint;
    }

    public C06966_az bcY() {
        return this.removeHitDelay;
    }

    public C06966_az bcZ() {
        return this.fixLiquidPlace;
    }

    public C06966_az bda() {
        return this.leftHanded;
    }

    public C06966_az bdb() {
        return this.noSmallArms;
    }

    public float bdc() {
        if (!this.isEnabled() || this.bZq) {
            return 1.0f;
        }
        if (this.noShake.isTrue()) {
            return 0.0f;
        }
        return this.shakeIntensity / 100.0f;
    }

    public boolean isMovableTitles() {
        return C05125_db.getInstance().fr().is1_8() && this.isEnabled() && this.movableTitles.isTrue();
    }

    private void addTitleBoxes() {
        if (this.childMods.isEmpty()) {
            this.addChild(new C04840_axH(C04839_axG.TITLE));
            this.addChild(new C04840_axH(C04839_axG.SUBTITLE));
            if (this.isMovableTitles()) {
                this.childMods.forEach(c04840_axH -> c04840_axH.setEnabled(true));
            }
            this.unlock();
        }
    }

    public void setTitle(C04839_axG c04839_axG, String string, int n) {
        if (string != null && string.trim().isEmpty()) {
            string = null;
        }
        for (C04840_axH c04840_axH : this.childMods) {
            if (c04840_axH.type != c04839_axG) continue;
            c04840_axH.setTitle(string);
            c04840_axH.setAlpha(n);
            break;
        }
    }

    public void clearTitle(C04839_axG c04839_axG) {
        this.setTitle(c04839_axG, null, 0);
    }

    public void bdd() {
        for (C04840_axH c04840_axH : this.childMods) {
            c04840_axH.setTitle(null);
            c04840_axH.setAlpha(0);
        }
    }

    public MutableFloat bde() {
        return this.bZk;
    }

    public MutableFloat bdf() {
        return this.bZl;
    }

    public MutableFloat bdg() {
        return this.bZm;
    }

    public MutableFloat bdh() {
        return this.bZn;
    }

    public MutableFloat bdi() {
        return this.bZo;
    }

    public MutableFloat bdj() {
        return this.bZp;
    }

    public static C06804_f bdk() {
        return C05125_db.getInstance().getActiveModProfile().getAnimations();
    }

    public static enum N08348_a {
        ITEM_HOLD(new Vector3f(-0.01f, -0.01f, -0.016f), new Vector3f(0.0f, 5.0f, 0.0f)),
        EATING(new Vector3f(-0.03f, -0.08f, 0.13f), new Vector3f(0.0f, 0.0f, 0.0f)),
        FISHING_ROD(new Vector3f(0.112f, 0.1f, -0.266f), new Vector3f(0.0f, 0.0f, 0.0f)),
        BOW_ANIMATION(new Vector3f(-0.05f, 0.044f, 0.018f), new Vector3f(0.0f, -5.0f, 0.0f));

        private final Vector3f position;
        private final Vector3f rotation;

        private N08348_a(Vector3f vector3f, Vector3f vector3f2) {
            this.position = vector3f;
            this.rotation = vector3f2;
        }

        public Vector3f getPosition() {
            return this.position;
        }

        public Vector3f getRotation() {
            return this.rotation;
        }
    }
}


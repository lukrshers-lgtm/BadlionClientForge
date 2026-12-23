/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.clientcommon.mods.render;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01322_AY;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01565_FC;
import net.badlion.a.C01570_FH;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01770_Iw;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02617_Yv;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04238_alp;
import net.badlion.a.C04828_aww;
import net.badlion.a.C04829_awx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05228_fY;
import net.badlion.a.C05253_fx;
import net.badlion.a.C05579_mE;
import net.badlion.a.C05656_nc;
import net.badlion.a.C05657_nd;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06935_aU;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

public abstract class C06785_d
extends C02615_Yt {
    @C02746_aBQ
    protected MutableBoolean sharpnessParticles = new MutableBoolean(false);
    @C02746_aBQ
    protected MutableDouble particleMulti = new MutableDouble(1.0);
    @C02746_aBQ
    protected MutableBoolean showCrits = new MutableBoolean(true);
    @C02746_aBQ
    protected MutableBoolean affectCrits = new MutableBoolean(true);
    @C02746_aBQ
    protected MutableBoolean affectSharpness = new MutableBoolean(true);
    @C02746_aBQ
    protected MutableBoolean removeDefaultColorFilter = new MutableBoolean(false);
    @C02746_aBQ
    protected MutableBoolean glowPotionParticles = new MutableBoolean(false);
    @C02746_aBQ
    protected MutableBoolean glowSharpnessParticles = new MutableBoolean(false);
    @C02746_aBQ
    protected MutableBoolean glowCloakParticles = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16")
    protected MutableDouble blurRadius = new MutableDouble(2.0);
    @C02746_aBQ
    protected MutableDouble glowIntensity = new MutableDouble(1.5);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    protected MutableBoolean showBloodParticles = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    protected MutableBoolean onlyShowSelfBloodParticles = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    protected MutableBoolean onlyShowPlayersBloodParticles = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    protected MutableBoolean bloodParticlesSound = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    protected MutableDouble bloodParticlesMultiplier = new MutableDouble(1.0);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    protected C02797_aCO bloodParticlesColor = new C02797_aCO(-5365492);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    protected MutableBoolean bloodParticlesOnHead = new MutableBoolean(true);
    @C02746_aBQ
    protected final Map<C04829_awx, C04828_aww> particleAppearanceSettings = new HashMap<C04829_awx, C04828_aww>();
    @C02754_aBY(bpX="3.8")
    @C02746_aBQ
    protected final MutableBoolean ownParticles = new MutableBoolean(true);
    protected final transient Map<Class<?>, C04829_awx> particleClassTypes = new HashMap();
    private transient long lastBloodParticles = 0L;

    public C06785_d() {
        super(C01883_LC.cW("Particles"), C01883_LC.cW("Customize nearly all particles to your liking"), false, false, C02618_Yw.PVP, C02618_Yw.VISUAL);
        this.iconDimension = new C06935_aU(78, 78);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991199-Particle-Mods");
        this.addModCredits(new C02617_Yv(C01883_LC.cW("Particle Customiser created by powns")).a(C02617_Yv.N03516_a.YOUTUBE, "https://www.youtube.com/pownsdev").a(C02617_Yv.N03516_a.TWITTER, "https://twitter.com/P0WNS"));
        this.forceAddMod = true;
    }

    public abstract void createParticles(C05253_fx var1);

    @Override
    public void init() {
        for (C04829_awx c04829_awx : C04829_awx.values()) {
            C04828_aww c04828_aww = this.particleAppearanceSettings.get((Object)c04829_awx);
            if (c04828_aww == null) {
                this.particleAppearanceSettings.put(c04829_awx, new C04828_aww(c04829_awx));
                continue;
            }
            if (c04828_aww.bkE() != null) continue;
            C04828_aww c04828_aww2 = new C04828_aww(c04829_awx);
            c04828_aww2.setEnabled(c04828_aww.isEnabled());
            this.particleAppearanceSettings.put(c04829_awx, c04828_aww2);
        }
        this.initialiseParticleClassTypes();
        this.registerEvent(C06391_a.PLAYER_HIT_ENTITY);
        this.registerEvent(C06391_a.WORLD_RENDER);
        this.registerEvent(C06391_a.TICK_EVENT);
        this.registerEvent(C06391_a.RENDER_GAME);
        super.init();
    }

    @Override
    public void reset() {
        this.sharpnessParticles.setValue(false);
        this.particleMulti.setValue(1.0);
        this.showCrits.setValue(true);
        this.affectCrits.setValue(true);
        this.affectSharpness.setValue(true);
        this.glowPotionParticles.setValue(false);
        this.glowSharpnessParticles.setValue(false);
        this.glowCloakParticles.setValue(false);
        this.blurRadius.setValue(2.0);
        this.glowIntensity.setValue(1.0);
        this.showBloodParticles.setValue(false);
        this.onlyShowSelfBloodParticles.setValue(true);
        this.onlyShowPlayersBloodParticles.setValue(false);
        this.bloodParticlesSound.setValue(true);
        this.bloodParticlesMultiplier.setValue(1.0);
        this.bloodParticlesColor.setColor(-5365492);
        this.bloodParticlesOnHead.setValue(true);
        this.removeDefaultColorFilter.setValue(false);
        this.ownParticles.setValue(true);
        for (Map.Entry<C04829_awx, C04828_aww> entry : this.particleAppearanceSettings.entrySet()) {
            entry.getValue().reset();
        }
        super.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        String string = C01883_LC.b("Gives glow to particles. Only works with fast render off and OpenGL 3.2+", new Object[0]);
        List list = this.particleAppearanceSettings.entrySet().stream().filter(entry -> entry.getKey() != null).filter(entry -> ((C04829_awx)((Object)((Object)entry.getKey()))).getMinimalVersion().ordinal() <= C05125_db.getInstance().fr().ordinal()).map(Map.Entry::getValue).sorted(Comparator.comparing(c04828_aww -> c04828_aww.bkE().getDisplayName())).collect(Collectors.toList());
        c02585_YP.fg(C01883_LC.b("Settings", new Object[0])).a(new C04238_alp(C01883_LC.b("General", new Object[0]), (MutableBoolean)null, null).b(new C02657_Zi(C01883_LC.b("Show Critical Hit Particles", new Object[0]), this.showCrits), new C02657_Zi(C01883_LC.b("Always Sharpness Particles", new Object[0]), this.sharpnessParticles), new C04238_alp((C02584_YO)new C02661_Zm(C01883_LC.b("Particle Multiplier", new Object[0]), this.particleMulti, 0.0f, 15.0f, 0.1f), "particles_multi", this::refreshSettingsPage).b(new C02657_Zi(C01883_LC.b("Affect Sharpness", new Object[0]), this.affectSharpness), new C02657_Zi(C01883_LC.b("Affect Criticals", new Object[0]), this.affectCrits)), new C02657_Zi(C01883_LC.b("Remove Vanilla Color Filter", new Object[0]), this.removeDefaultColorFilter), new C02657_Zi(C01883_LC.b("Render Own Particles", new Object[0]), C01883_LC.b("Prevents particles rendering from your player if this is disabled", new Object[0]), this.ownParticles)), new C04238_alp(C01883_LC.b("Glow", new Object[0]), "particles_glow", this::refreshSettingsPage).b(new C02657_Zi(C01883_LC.b("Potion Particle Glow", new Object[0]), string, this.glowPotionParticles, this.refreshSettingsPageCallback()), new C02657_Zi(C01883_LC.b("Sharpness Particle Glow", new Object[0]), string, this.glowSharpnessParticles, this.refreshSettingsPageCallback()), new C02657_Zi(C01883_LC.b("Cloak Particle Glow", new Object[0]), string, this.glowCloakParticles, this.refreshSettingsPageCallback())).b(this.glowPotionParticles.isTrue() || this.glowSharpnessParticles.isTrue() || this.glowCloakParticles.isTrue(), new C02661_Zm(C01883_LC.b("Blur Radius", new Object[0]), this.blurRadius, 1.0f, 8.0f, 1.0f), new C02661_Zm(C01883_LC.b("Glow Intensity", new Object[0]), this.glowIntensity, 0.1f, 10.0f)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Blood Particles", new Object[0]), this.showBloodParticles, this.refreshSettingsPageCallback()), "particles_blood", this::refreshSettingsPage).b(this.showBloodParticles.isTrue(), new C02657_Zi(C01883_LC.b("Show On Self Only", new Object[0]), this.onlyShowSelfBloodParticles), new C02657_Zi(C01883_LC.b("Show On Players Only", new Object[0]), this.onlyShowPlayersBloodParticles), new C02657_Zi(C01883_LC.b("Sound", new Object[0]), this.bloodParticlesSound), new C02657_Zi(C01883_LC.b("Show On Head", new Object[0]), this.bloodParticlesOnHead), new C02661_Zm(C01883_LC.b("Blood Multiplier", new Object[0]), this.bloodParticlesMultiplier, 0.0f, 5.0f, 1.0f), new C02659_Zk(C01883_LC.b("Blood Color", new Object[0]), this.bloodParticlesColor).aoL()), new C04238_alp(C01883_LC.b("Customise Particles", new Object[0]), "particles_customizer", this::refreshSettingsPage).c("", new C01565_FC(this, f2 - (float)(C05125_db.getInstance().fu().hl() == C05657_nd.CENTER ? 8 : 4), list, null, (c03080_aHg, f3) -> {
            String string;
            if (!(c03080_aHg instanceof C04828_aww)) {
                return new ArrayList();
            }
            C04828_aww c04828_aww = (C04828_aww)c03080_aHg;
            ArrayList<Object> arrayList = new ArrayList<Object>();
            arrayList.add(new C01331_Ah(c04828_aww.bkE().getDescription()).bT(C05656_nc.rb() == C05579_mE.class ? "mod-list-options-option-description-header-sidebar" : "mod-list-options-option-description-header"));
            if (c04828_aww.bkE().isOverrideColor()) {
                string = C01883_LC.b("Particle color", new Object[0]);
                arrayList.add(new C01570_FH(f3.floatValue(), string, new C01322_AY(c04828_aww.bkD())));
            } else {
                string = C01883_LC.b("Particle opacity", new Object[0]);
                arrayList.add(new C01570_FH(f3.floatValue(), string, (C06310_zu<?>)((C01770_Iw)((C01770_Iw)new C01770_Iw((c01764_Iq, f2) -> c04828_aww.bkD().dL(f2)).D(0.05f, 1.0f)).aM(0.01f)).aN(c04828_aww.bkD().getAlpha())));
            }
            string = C01883_LC.b("Particle scale", new Object[0]);
            arrayList.add(new C01570_FH(f3.floatValue(), string, (C06310_zu<?>)((C01770_Iw)((C01770_Iw)new C01770_Iw((c01764_Iq, f2) -> c04828_aww.bkC().setValue(f2)).D(0.05f, 0.3f)).aM(0.01f)).aN(c04828_aww.bkC().getValue().floatValue())));
            String string2 = C01883_LC.b("Reset Particle Style", new Object[0]);
            arrayList.add(new C01570_FH(f3.floatValue(), "", (C06310_zu<?>)new C01312_AO(string2).f(() -> {
                c04828_aww.reset();
                this.refreshSettingsPage();
            })));
            return arrayList;
        })));
        return c02585_YP.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (this.isEnabled() && event instanceof C05253_fx && !C05125_db.getInstance().fC().ayw()) {
            this.createParticles((C05253_fx)event);
        }
        if (this.hasParticleGlow() && event instanceof C05228_fY) {
            C05125_db.ju.G(this.blurRadius.floatValue(), this.glowIntensity.floatValue());
        }
        if (event instanceof C05206_fC) {
            this.bloodParticlesColor.awr();
        }
        super.onEvent(event);
    }

    public boolean hasParticleGlow() {
        return this.glowCloakParticles.isTrue() || this.glowPotionParticles.isTrue() || this.glowSharpnessParticles.isTrue();
    }

    public int getParticleSpawnLoopAmount(boolean bl) {
        int n = 16;
        if (!this.isEnabled() || bl && this.affectSharpness.isFalse() || !bl && this.affectCrits.isFalse()) {
            return n;
        }
        return (int)((double)n * this.particleMulti.doubleValue());
    }

    public MutableBoolean getShowCrits() {
        return this.showCrits;
    }

    public MutableBoolean getRemoveDefaultColorFilter() {
        return this.removeDefaultColorFilter;
    }

    public MutableBoolean getGlowCloakParticles() {
        return this.glowCloakParticles;
    }

    public MutableBoolean getGlowPotionParticles() {
        return this.glowPotionParticles;
    }

    public MutableBoolean getGlowSharpnessParticles() {
        return this.glowSharpnessParticles;
    }

    public boolean dontRenderOwnParticles() {
        return this.isEnabled() && this.ownParticles.isFalse();
    }

    private C04829_awx getParticleType(C04828_aww c04828_aww) {
        for (Map.Entry<C04829_awx, C04828_aww> entry : this.particleAppearanceSettings.entrySet()) {
            if (!entry.getValue().equals(c04828_aww)) continue;
            return entry.getKey();
        }
        return null;
    }

    public boolean particleTypeOverridesColor(Class<?> clazz) {
        C04829_awx c04829_awx = this.particleClassTypes.get(clazz);
        if (c04829_awx == null) {
            return true;
        }
        return c04829_awx.isOverrideColor();
    }

    public C04828_aww getParticleSettings(C04829_awx c04829_awx) {
        return this.particleAppearanceSettings.get((Object)c04829_awx);
    }

    public C04828_aww getParticleSettings(Class<?> clazz) {
        C04829_awx c04829_awx = this.particleClassTypes.get(clazz);
        if (c04829_awx == null) {
            return null;
        }
        return this.particleAppearanceSettings.get((Object)c04829_awx);
    }

    public abstract void initialiseParticleClassTypes();

    protected boolean checkBloodParticlesCooldown() {
        long l = System.currentTimeMillis();
        if (l < this.lastBloodParticles) {
            return false;
        }
        this.lastBloodParticles = l + 500L;
        return true;
    }

    public C02797_aCO getBloodParticlesColor() {
        return this.bloodParticlesColor;
    }
}


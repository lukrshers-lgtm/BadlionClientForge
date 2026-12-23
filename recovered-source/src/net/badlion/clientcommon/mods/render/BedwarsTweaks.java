/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.clientcommon.mods.render;

import java.util.Locale;
import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03255_aKw;
import net.badlion.a.C04238_alp;
import net.badlion.a.C04839_axG;
import net.badlion.a.C04840_axH;
import net.badlion.a.C04906_ayU;
import net.badlion.a.C05125_db;
import net.badlion.a.C05165_eO;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05221_fR;
import net.badlion.a.C05309_h;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06637_aO;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

@C02754_aBY(bpX="4.3.2")
@C02746_aBQ
public class BedwarsTweaks
extends C06637_aO<C04840_axH> {
    private final transient C07049_cx<MutableBoolean> refreshSettings = mutableBoolean -> this.refreshSettingsPage();
    @C02746_aBQ
    private final MutableBoolean customizedTrapAlert = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean toggleSoundForTrap = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean movableTrapTitle = new MutableBoolean(false);
    @C02746_aBQ
    private final C02797_aCO trapTextColor = new C02797_aCO(-43691);
    @C02746_aBQ
    private final C02797_aCO trapSubTextColor = new C02797_aCO(-1);
    private transient boolean trapActivated;

    public BedwarsTweaks() {
        super(C01883_LC.cW("Tweaks"), C01883_LC.cW("Bedwars Tweaks & Upgrades"), false, C02618_Yw.HYPIXEL);
        this.forceNoLiteIcon = true;
        this.setSection(C04906_ayU.cot);
    }

    @Override
    public void init() {
        this.addTitleBoxes();
        this.registerEvent(C06391_a.SOUND_EVENT);
        this.registerEvent(C06391_a.CHAT_RECEIVED);
        this.registerEvent(C06391_a.RENDER_GAME);
        super.init();
    }

    @Override
    public void reset() {
        this.customizedTrapAlert.setFalse();
        this.toggleSoundForTrap.setFalse();
        this.movableTrapTitle.setFalse();
        this.trapTextColor.setColor(-43691);
        this.trapTextColor.d(C02797_aCO.N03726_a.STATIC);
        this.trapSubTextColor.setColor(-1);
        this.trapSubTextColor.d(C02797_aCO.N03726_a.STATIC);
        this.clearChildren();
        this.addTitleBoxes();
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
        Event event2;
        if (event instanceof C05206_fC) {
            this.trapTextColor.awr();
            this.trapSubTextColor.awr();
        }
        if (event instanceof C05221_fR && ((C05221_fR)(event2 = (C05221_fR)event)).lM().equals("mob.endermen.portal") && this.toggleSoundForTrap.isTrue() && this.trapActivated) {
            event2.setCancelled(true);
            this.trapActivated = false;
        }
        if (event instanceof C05165_eO) {
            String string;
            event2 = (C05165_eO)event;
            String string2 = ((C05165_eO)event2).kE().ajr();
            String string3 = string = C05125_db.getInstance().fr().is1_12AndUp() ? "" : "\u00a7r";
            if (string2.endsWith(" was set off!\u00a7r") || string2.toLowerCase(Locale.ROOT).startsWith(string + "\u00a7c\u00a7alarm trap set off by ")) {
                this.trapActivated = true;
            }
        }
    }

    @Override
    public C05309_h createDefaultBox() {
        return null;
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        C04238_alp c04238_alp = new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Customized Trap Alert", new Object[0]), this.customizedTrapAlert, mutableBoolean -> {
            if (mutableBoolean.isFalse()) {
                this.childMods.forEach(c04840_axH -> c04840_axH.setEnabled(false));
            } else if (mutableBoolean.isTrue() && this.movableTrapTitle.isTrue()) {
                this.childMods.forEach(c04840_axH -> c04840_axH.setEnabled(true));
            }
            this.refreshSettings.update((MutableBoolean)mutableBoolean);
        }), "bedwars_customized_trap_alert", this::refreshSettingsPage).b(this.customizedTrapAlert.isTrue(), new C02657_Zi(C01883_LC.b("Mute Alert Sound", new Object[0]), C01883_LC.b("Does not affect Alarm Sound trap", new Object[0]), this.toggleSoundForTrap), new C02657_Zi(C01883_LC.b("Movable Trap Title", new Object[0]), C01883_LC.b("This overwrites moveable titles in Animations Mod when traps are triggered", new Object[0]), this.movableTrapTitle, mutableBoolean -> this.childMods.forEach(c04840_axH -> c04840_axH.setEnabled(mutableBoolean.booleanValue()))), new C02659_Zk(C01883_LC.b("Alert Primary Color", new Object[0]), this.trapTextColor), new C02659_Zk(C01883_LC.b("Alert Sub Color", new Object[0]), this.trapSubTextColor));
        c02585_YP.a(C02580_YK.GENERAL).a(new C02584_YO[]{c04238_alp});
        return c02585_YP.r(this);
    }

    @Override
    public void setEnabled(boolean bl) {
        super.setEnabled(bl);
        this.childMods.forEach(c04840_axH -> c04840_axH.setEnabled(bl && this.customizedTrapAlert.isTrue() && this.movableTrapTitle.isTrue()));
    }

    public boolean isMovableTitles() {
        if (!this.isEnabled() || this.customizedTrapAlert.isFalse() || this.movableTrapTitle.isFalse()) {
            return false;
        }
        C03255_aKw c03255_aKw = C05125_db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
        C03255_aKw.N04287_b n04287_b = c03255_aKw.bEc();
        return n04287_b != null && n04287_b.beM() != null && n04287_b.bEl() != null && n04287_b.bEl().equalsIgnoreCase("bedwars");
    }

    private void addTitleBoxes() {
        if (this.childMods.isEmpty()) {
            this.addChild(new C04840_axH(C04839_axG.TITLE_TRAP));
            this.addChild(new C04840_axH(C04839_axG.SUBTITLE_TRAP));
            if (this.customizedTrapAlert.isTrue() && this.movableTrapTitle.isTrue()) {
                this.childMods.forEach(c04840_axH -> c04840_axH.setEnabled(true));
            }
            this.unlock();
        }
        this.childMods.forEach(this::setPieceColor);
    }

    private void setPieceColor(C04840_axH c04840_axH) {
        if (c04840_axH.type == C04839_axG.TITLE_TRAP) {
            c04840_axH.G(this.trapTextColor);
        } else if (c04840_axH.type == C04839_axG.SUBTITLE_TRAP) {
            c04840_axH.G(this.trapSubTextColor);
        }
    }

    public void setTitle(C04839_axG c04839_axG, String string, int n) {
        if (string != null && string.trim().isEmpty()) {
            string = null;
        }
        for (C04840_axH c04840_axH : this.childMods) {
            if (c04840_axH.type != c04839_axG) continue;
            c04840_axH.setTitle(C02489_WZ.stripColorCodesIncludingInvalid(string));
            c04840_axH.setAlpha(n);
            this.setPieceColor(c04840_axH);
            break;
        }
    }

    public void clearTitle(C04839_axG c04839_axG) {
        this.setTitle(c04839_axG, null, 0);
    }
}


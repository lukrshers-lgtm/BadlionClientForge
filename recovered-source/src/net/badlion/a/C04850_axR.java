/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02748_aBS;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04843_axK;
import net.badlion.a.C04854_axV;
import net.badlion.a.C04927_ayp;
import net.badlion.a.C04931_ayt;
import net.badlion.a.C04933_ayv;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04850_axR {
    @C02746_aBQ
    private C02797_aCO nameColor = new C02797_aCO(-1);
    @C02746_aBQ
    private C02797_aCO color = new C02797_aCO(-16777216);
    @C02746_aBQ
    private MutableBoolean beamMarker = new MutableBoolean(true);
    @C02746_aBQ
    private MutableBoolean textMarker = new MutableBoolean(true);
    @C02746_aBQ
    private MutableBoolean fancyFont = new MutableBoolean(true);
    @C02746_aBQ
    private MutableBoolean backgroundEnabled = new MutableBoolean(true);
    @C02746_aBQ
    private C02797_aCO backgroundColor = new C02797_aCO(0x68000000);
    @C02746_aBQ
    private C04843_axK.N06148_b beamMode = C04843_axK.N06148_b.SINGLE;
    @C02746_aBQ
    private MutableBoolean toBedrock = new MutableBoolean(false);
    @C02746_aBQ
    private MutableBoolean boxBlock = new MutableBoolean(true);
    @C02746_aBQ
    private C04933_ayv orderedRenderMode = C04933_ayv.CROSSHAR;
    @C02746_aBQ
    private MutableBoolean minimapMod = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean directionMod = new MutableBoolean(false);
    @C02746_aBQ
    private C02748_aBS mapMarker = C02748_aBS.DOT;
    @C02746_aBQ
    private C02797_aCO mapMarkerColor = new C02797_aCO(-16777216);
    @C02746_aBQ
    private C02748_aBS directionMarker = C02748_aBS.DOT;
    @C02746_aBQ
    private C02797_aCO directionMarkerColor = new C02797_aCO(-16777216);

    public C04850_axR() {
    }

    public void a(C04927_ayp c04927_ayp, boolean bl) {
        C04931_ayt.comment("waypoint color");
        c04927_ayp.J(this.color);
        C04931_ayt.comment("text marker enabled");
        c04927_ayp.gL(this.textMarker.isTrue());
        if (this.textMarker.isTrue()) {
            C04931_ayt.comment("fancy font enabled");
            c04927_ayp.gL(this.fancyFont.isTrue());
            C04931_ayt.comment("name color");
            c04927_ayp.J(this.nameColor);
            C04931_ayt.comment("background enabled");
            c04927_ayp.gL(this.backgroundEnabled.isTrue());
            if (this.backgroundEnabled.isTrue()) {
                C04931_ayt.comment("background color");
                c04927_ayp.J(this.backgroundColor);
            }
        }
        C04931_ayt.comment("beam enabled");
        c04927_ayp.gL(this.beamMarker.isTrue());
        if (this.beamMarker.isTrue()) {
            C04931_ayt.comment("beam mode ordinal");
            c04927_ayp.ar(this.beamMode.ordinal());
            C04931_ayt.comment("beam to bedrock");
            c04927_ayp.gL(this.toBedrock.isTrue());
        }
        C04931_ayt.comment("box block");
        c04927_ayp.gL(this.boxBlock.isTrue());
        if (bl) {
            C04931_ayt.comment("ordered render mode ordinal");
            c04927_ayp.ar(this.orderedRenderMode.ordinal());
        }
        C04931_ayt.comment("enabled minimap mod");
        c04927_ayp.gL(this.minimapMod.isTrue());
        if (this.minimapMod.isTrue()) {
            C04931_ayt.comment("minimap mapmarker enum ordinal");
            c04927_ayp.ar(this.mapMarker.ordinal());
            C04931_ayt.comment("minimap marker color");
            c04927_ayp.J(this.mapMarkerColor);
        }
        C04931_ayt.comment("enabled direction mod");
        c04927_ayp.gL(this.directionMod.isTrue());
        if (this.directionMod.isTrue()) {
            C04931_ayt.comment("direction mapmarker enum ordinal");
            c04927_ayp.ar(this.directionMarker.ordinal());
            C04931_ayt.comment("direction marker color");
            c04927_ayp.J(this.directionMarkerColor);
        }
    }

    public static C04850_axR a(C04854_axV c04854_axV, boolean bl, int n) {
        C04850_axR c04850_axR = new C04850_axR();
        c04850_axR.color = c04854_axV.bmG();
        c04850_axR.textMarker.setValue(c04854_axV.bmC());
        if (c04850_axR.textMarker.isTrue()) {
            c04850_axR.fancyFont.setValue(c04854_axV.bmC());
            c04850_axR.nameColor = c04854_axV.bmG();
            c04850_axR.backgroundEnabled.setValue(c04854_axV.bmC());
            if (c04850_axR.backgroundEnabled.isTrue()) {
                c04850_axR.backgroundColor = c04854_axV.bmG();
            }
        }
        c04850_axR.beamMarker.setValue(c04854_axV.bmC());
        if (c04850_axR.beamMarker.isTrue()) {
            c04850_axR.beamMode = C04843_axK.N06148_b.values()[(int)c04854_axV.bmF()];
            c04850_axR.toBedrock.setValue(c04854_axV.bmC());
        }
        c04850_axR.boxBlock.setValue(c04854_axV.bmC());
        if (bl) {
            c04850_axR.orderedRenderMode = C04933_ayv.values()[(int)c04854_axV.bmF()];
        }
        c04850_axR.minimapMod.setValue(c04854_axV.bmC());
        if (c04850_axR.minimapMod.isTrue()) {
            c04850_axR.mapMarker = C02748_aBS.values()[(int)c04854_axV.bmF()];
            c04850_axR.mapMarkerColor = c04854_axV.bmG();
        }
        c04850_axR.directionMod.setValue(c04854_axV.bmC());
        if (c04850_axR.directionMod.isTrue()) {
            c04850_axR.directionMarker = C02748_aBS.values()[(int)c04854_axV.bmF()];
            c04850_axR.directionMarkerColor = c04854_axV.bmG();
        }
        return c04850_axR;
    }

    public C04850_axR(C04843_axK.N06150_d n06150_d) {
        this.nameColor = n06150_d.blM().brl();
        this.color = n06150_d.blT().brl();
        this.beamMarker = new MutableBoolean(n06150_d.blR().booleanValue());
        this.textMarker = new MutableBoolean(n06150_d.blN().booleanValue());
        this.fancyFont = new MutableBoolean(n06150_d.blQ().booleanValue());
        this.backgroundEnabled = new MutableBoolean(n06150_d.Ic().isEnabled());
        this.backgroundColor = n06150_d.Ic().brl();
        this.beamMode = n06150_d.blU();
        this.toBedrock = new MutableBoolean(n06150_d.blS().booleanValue());
        this.minimapMod = new MutableBoolean(n06150_d.blW().booleanValue());
        this.directionMod = new MutableBoolean(n06150_d.directionMod.booleanValue());
        this.mapMarker = n06150_d.mapMarker;
        this.mapMarkerColor = n06150_d.blK().brl();
        this.directionMarker = n06150_d.awx();
        this.directionMarkerColor = n06150_d.blL().brl();
        this.boxBlock.setValue(false);
    }

    public C04850_axR bma() {
        C04850_axR c04850_axR = new C04850_axR();
        c04850_axR.nameColor = this.nameColor.brl();
        c04850_axR.color = this.color.brl();
        c04850_axR.beamMarker = new MutableBoolean(this.beamMarker.booleanValue());
        c04850_axR.textMarker = new MutableBoolean(this.textMarker.booleanValue());
        c04850_axR.fancyFont = new MutableBoolean(this.fancyFont.booleanValue());
        c04850_axR.backgroundEnabled = new MutableBoolean(this.backgroundEnabled.booleanValue());
        c04850_axR.backgroundColor = this.backgroundColor.brl();
        c04850_axR.beamMode = this.beamMode;
        c04850_axR.toBedrock = new MutableBoolean(this.toBedrock.booleanValue());
        c04850_axR.boxBlock = new MutableBoolean(this.boxBlock.booleanValue());
        c04850_axR.orderedRenderMode = this.orderedRenderMode;
        c04850_axR.minimapMod = new MutableBoolean(this.minimapMod.booleanValue());
        c04850_axR.directionMod = new MutableBoolean(this.directionMod.booleanValue());
        c04850_axR.mapMarker = this.mapMarker;
        c04850_axR.mapMarkerColor = this.mapMarkerColor.brl();
        c04850_axR.directionMarker = this.directionMarker;
        c04850_axR.directionMarkerColor = this.directionMarkerColor.brl();
        return c04850_axR;
    }

    public C02797_aCO Ic() {
        return this.backgroundColor;
    }

    public MutableBoolean bmb() {
        return this.backgroundEnabled;
    }

    public C02797_aCO getTextColor() {
        return this.nameColor;
    }

    public MutableBoolean bmc() {
        return this.beamMarker;
    }

    public MutableBoolean bmd() {
        return this.toBedrock;
    }

    public MutableBoolean bme() {
        return this.boxBlock;
    }

    public C02797_aCO getColor() {
        return this.color;
    }

    public C04843_axK.N06148_b blU() {
        return this.beamMode;
    }

    public void b(C04843_axK.N06148_b n06148_b) {
        this.beamMode = n06148_b;
    }

    public MutableBoolean iG() {
        return this.fancyFont;
    }

    public MutableBoolean bmf() {
        return this.directionMod;
    }

    public C02797_aCO bmg() {
        return this.directionMarkerColor;
    }

    public C02748_aBS bmh() {
        return this.directionMarker;
    }

    public void c(C02748_aBS c02748_aBS) {
        this.directionMarker = c02748_aBS;
    }

    public MutableBoolean bmi() {
        return this.minimapMod;
    }

    public C02797_aCO bmj() {
        return this.mapMarkerColor;
    }

    public C02748_aBS bmk() {
        return this.mapMarker;
    }

    public void d(C02748_aBS c02748_aBS) {
        this.mapMarker = c02748_aBS;
    }

    public MutableBoolean bml() {
        return this.textMarker;
    }

    public C04933_ayv bmm() {
        return this.orderedRenderMode;
    }

    public void a(C04933_ayv c04933_ayv) {
        this.orderedRenderMode = c04933_ayv;
    }

    public void tickColors() {
        if (this.nameColor != null) {
            this.nameColor.awr();
        }
        if (this.backgroundColor != null && this.backgroundColor.isEnabled()) {
            this.backgroundColor.awr();
        }
        if (this.color != null) {
            this.color.awr();
        }
        if (this.mapMarkerColor != null) {
            this.mapMarkerColor.awr();
        }
        if (this.directionMarkerColor != null) {
            this.directionMarkerColor.awr();
        }
    }
}


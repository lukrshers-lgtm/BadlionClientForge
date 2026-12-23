/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.clientcommon.mods.render.keystrokes.animations;

import net.badlion.a.C02744_aBO;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04736_avJ;
import net.badlion.clientcommon.mods.render.keystrokes.animations.C06811_a;
import net.badlion.clientcommon.mods.render.keystrokes.animations.C06812_b;
import net.badlion.clientcommon.mods.render.keystrokes.animations.C06813_c;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

@C02746_aBQ
@C02744_aBO
public class KeystrokesAnimationConfig {
    public MutableBoolean animate = new MutableBoolean(true);
    public C06812_b animationType = C06812_b.STACKED;
    public C04736_avJ timerType = C04736_avJ.HALF;
    public C06813_c animation = C06813_c.RIPPLE;
    public MutableBoolean animateColor = new MutableBoolean(true);
    public C02797_aCO color = new C02797_aCO(0x40FFFFFF);
    public C02797_aCO startColor = new C02797_aCO(-1056964609);
    public C02797_aCO centerColor = new C02797_aCO(0x40FFFFFF);
    public C02797_aCO endColor = new C02797_aCO(0x40FFFFFF);
    public MutableDouble duration = new MutableDouble(0.5);
    public C06811_a timingFunction = C06811_a.LINEAR;
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.commons.lang3.mutable.MutableObject
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04145_akB;
import net.badlion.a.C04199_alC;
import net.badlion.a.C04205_alI;
import net.badlion.a.C04209_alM;
import net.badlion.a.C04231_ali;
import net.badlion.a.C04234_all;
import net.badlion.a.C04235_alm;
import net.badlion.a.C04239_alq;
import net.badlion.a.C04240_alr;
import net.badlion.a.C04241_als;
import net.badlion.a.C04242_alt;
import net.badlion.a.C04243_alu;
import net.badlion.a.C04244_alv;
import net.badlion.a.C04245_alw;
import net.badlion.a.C04246_alx;
import net.badlion.a.C04569_asB;
import net.badlion.a.C05125_db;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableObject;

public class C04233_alk {
    private static final Map<C04209_alM, C02797_aCO> buE = new C04234_all(C04209_alM.class);
    private static final Map<C04209_alM, C02797_aCO> buF = new C04235_alm(C04209_alM.class);
    private static final C02797_aCO buG = new C02797_aCO(-10734578);
    @C02746_aBQ
    public MutableBoolean renderMap = new MutableBoolean(true);
    @C02746_aBQ
    public MutableObject<C04244_alv> mapStyle = new MutableObject((Object)C04244_alv.LEGAL_MAP);
    @C02746_aBQ
    public MutableObject<C04243_alu> showHeads = new MutableObject((Object)C04243_alu.HEADS);
    @C02746_aBQ
    public MutableObject<C04239_alq> headBorder = new MutableObject((Object)C04239_alq.CLASS_COLORS);
    @C02746_aBQ
    public MutableDouble headBorderThickness = new MutableDouble(1.0);
    @C02746_aBQ
    public MutableDouble headScale = new MutableDouble(4.0);
    @C02746_aBQ
    public MutableDouble tickScale = new MutableDouble(80.0);
    @C02746_aBQ
    public MutableObject<C04245_alw> tickStyle = new MutableObject((Object)C04245_alw.SECRETS);
    @C02746_aBQ
    public MutableObject<C04245_alw> tickStyleSecondary = new MutableObject((Object)C04245_alw.FANCY);
    @C02746_aBQ
    public MutableObject<C04245_alw> tickStylePuzzle = new MutableObject((Object)C04245_alw.ROOM_NAME);
    @C02746_aBQ
    public MutableBoolean secondaryForCompleted = new MutableBoolean(true);
    @C02746_aBQ
    public MutableBoolean tickOverHeads = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean centerTicks = new MutableBoolean(true);
    @C02746_aBQ
    public MutableObject<C04240_alr> playerNames = new MutableObject((Object)C04240_alr.LEAP_HELD);
    @C02746_aBQ
    public MutableObject<C04241_als> currentRoomInfo = new MutableObject((Object)C04241_als.OFF);
    @C02746_aBQ
    public MutableObject<C04242_alt> scoreInfo = new MutableObject((Object)C04242_alt.SIMPLIFIED);
    @C02746_aBQ
    public MutableBoolean scoreInfoSimplifiedShowMimicText = new MutableBoolean(true);
    @C02746_aBQ
    public MutableBoolean showInBoss = new MutableBoolean(true);
    @C02746_aBQ
    public MutableBoolean showTabs = new MutableBoolean(true);
    @C02746_aBQ
    public MutableBoolean spinnyMap = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean orientIcons = new MutableBoolean(true);
    @C02746_aBQ
    public MutableBoolean centeredMap = new MutableBoolean(false);
    @C02746_aBQ
    public C02797_aCO borderColor = new C02797_aCO(-16777216);
    @C02746_aBQ
    public C02797_aCO backgroundColor = new C02797_aCO(0x55000000);
    @C02746_aBQ
    public C02797_aCO normalRoomColor = new C02797_aCO(-9288933);
    @C02746_aBQ
    public C02797_aCO spawnRoomColor = new C02797_aCO(-16745472);
    @C02746_aBQ
    public C02797_aCO puzzleRoomColor = new C02797_aCO(-5092136);
    @C02746_aBQ
    public C02797_aCO minibossRoomColor = new C02797_aCO(-1710797);
    @C02746_aBQ
    public C02797_aCO fairyRoomColor = new C02797_aCO(-884827);
    @C02746_aBQ
    public C02797_aCO bloodRoomColor = new C02797_aCO(-65536);
    @C02746_aBQ
    public C02797_aCO trapRoomColor = new C02797_aCO(-2588877);
    @C02746_aBQ
    public C02797_aCO unknownRoomColor = new C02797_aCO(-12500671);
    @C02746_aBQ
    public C02797_aCO witherRoomColor = new C02797_aCO(-16777216);
    @C02746_aBQ
    public MutableDouble roomGapPercent = new MutableDouble(20.0);
    @C02746_aBQ
    public MutableDouble mapBorderWidth = new MutableDouble(1.5);
    @C02746_aBQ
    public MutableDouble doorWidthPercent = new MutableDouble(30.0);
    @C02746_aBQ
    public C02797_aCO selfHeadColor = new C02797_aCO(-16777216);
    @C02746_aBQ
    public C02797_aCO othersHeadColor = new C02797_aCO(-16777216);
    @C02746_aBQ
    public C02797_aCO mageHeadColor = new C02797_aCO(-12135726);
    @C02746_aBQ
    public C02797_aCO healerHeadColor = new C02797_aCO(-1030416);
    @C02746_aBQ
    public C02797_aCO archerHeadColor = new C02797_aCO(-14767566);
    @C02746_aBQ
    public C02797_aCO tankHeadColor = new C02797_aCO(-6908266);
    @C02746_aBQ
    public C02797_aCO berzHeadColor = new C02797_aCO(-65536);
    private transient boolean buH = false;

    public double aKA() {
        return this.mapBorderWidth.getValue();
    }

    private double aKB() {
        switch ((C04244_alv)((Object)this.mapStyle.getValue())) {
            case HYPIXEL: {
                return 25.0;
            }
            case LEGAL_MAP: {
                return 23.0;
            }
        }
        return this.roomGapPercent.getValue();
    }

    public double c(C04246_alx c04246_alx) {
        double d2 = this.aKB();
        return (100.0 - this.aKA() * 2.0) / (double)Math.max(c04246_alx.aKU(), c04246_alx.aKV()) * (100.0 - d2) / 100.0;
    }

    public double d(C04246_alx c04246_alx) {
        double d2;
        switch ((C04244_alv)((Object)this.mapStyle.getValue())) {
            case HYPIXEL: {
                d2 = 42.0;
                break;
            }
            case LEGAL_MAP: {
                d2 = 33.0;
                break;
            }
            default: {
                d2 = this.doorWidthPercent.getValue();
            }
        }
        return this.c(c04246_alx) * d2 / 100.0;
    }

    public void tickColors() {
        this.borderColor.awr();
        this.backgroundColor.awr();
        switch ((C04244_alv)((Object)this.mapStyle.getValue())) {
            case HYPIXEL: {
                for (C02797_aCO c02797_aCO : buE.values()) {
                    c02797_aCO.awr();
                }
                break;
            }
            case LEGAL_MAP: {
                for (C02797_aCO c02797_aCO : buF.values()) {
                    c02797_aCO.awr();
                }
                buG.awr();
                break;
            }
            case CUSTOM: {
                this.normalRoomColor.awr();
                this.spawnRoomColor.awr();
                this.puzzleRoomColor.awr();
                this.minibossRoomColor.awr();
                this.fairyRoomColor.awr();
                this.bloodRoomColor.awr();
                this.trapRoomColor.awr();
                this.unknownRoomColor.awr();
                this.witherRoomColor.awr();
            }
        }
        this.selfHeadColor.awr();
        this.othersHeadColor.awr();
        this.mageHeadColor.awr();
        this.healerHeadColor.awr();
        this.archerHeadColor.awr();
        this.tankHeadColor.awr();
        this.berzHeadColor.awr();
    }

    public double e(C04246_alx c04246_alx) {
        double d2 = this.aKB();
        return (100.0 - this.aKA() * 2.0) / (double)Math.max(c04246_alx.aKU(), c04246_alx.aKV()) * d2 / 100.0;
    }

    public C02797_aCO a(C04209_alM c04209_alM, boolean bl) {
        switch ((C04244_alv)((Object)this.mapStyle.getValue())) {
            case HYPIXEL: {
                return buE.get((Object)c04209_alM);
            }
            case LEGAL_MAP: {
                if (bl && c04209_alM == C04209_alM.NORMAL) {
                    return buG;
                }
                return buF.get((Object)c04209_alM);
            }
            case CUSTOM: {
                switch (c04209_alM) {
                    case SPAWN: {
                        return this.spawnRoomColor;
                    }
                    case NORMAL: {
                        return this.normalRoomColor;
                    }
                    case PUZZLE: {
                        return this.puzzleRoomColor;
                    }
                    case MINIBOSS: {
                        return this.minibossRoomColor;
                    }
                    case FAIRY: {
                        return this.fairyRoomColor;
                    }
                    case BLOOD: {
                        return this.bloodRoomColor;
                    }
                    case TRAP: {
                        return this.trapRoomColor;
                    }
                    case UNKNOWN: {
                        return this.unknownRoomColor;
                    }
                    case WITHER: {
                        return this.witherRoomColor;
                    }
                }
            }
        }
        return null;
    }

    public boolean aKC() {
        if (this.playerNames.getValue() == C04240_alr.LEAP_HELD) {
            C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
            if (c02374_UQ == null) {
                return false;
            }
            C02444_Vh c02444_Vh = c02374_UQ.YL();
            if (c02444_Vh == null) {
                return false;
            }
            String string = C04569_asB.ad(c02444_Vh);
            return "SPIRIT_LEAP".equals(string) || "INFINITE_SPIRIT_LEAP".equals(string);
        }
        return this.playerNames.getValue() == C04240_alr.ALWAYS;
    }

    public boolean aKD() {
        return this.tickStyle.getValue() != C04245_alw.SECRETS && this.tickStyle.getValue() != C04245_alw.ROOM_NAME && this.tickStyle.getValue() != C04245_alw.SECRETS_AND_NAME || this.tickStyleSecondary.getValue() != C04245_alw.NONE;
    }

    public C04231_ali f(C04205_alI c04205_alI) {
        C04245_alw c04245_alw;
        if (c04205_alI.aLB() != C04209_alM.PUZZLE) {
            boolean bl = this.aKE();
            if (bl && c04205_alI.aLK() != -1 && (c04205_alI.aLK() != c04205_alI.aLJ() || !this.secondaryForCompleted.isTrue())) {
                return null;
            }
            c04245_alw = bl ? (C04245_alw)((Object)this.tickStyleSecondary.getValue()) : (C04245_alw)((Object)this.tickStyle.getValue());
        } else {
            c04245_alw = (C04245_alw)((Object)this.tickStylePuzzle.getValue());
        }
        switch (c04245_alw) {
            case FANCY: {
                switch (c04205_alI.aLH()) {
                    case COMPLETED: {
                        return C04231_ali.FANCY_GREEN;
                    }
                    case CLEARED: {
                        return C04231_ali.FANCY_WHITE;
                    }
                    case ADJACENT: {
                        return C04231_ali.FANCY_UNKNOWN;
                    }
                    case FAILED: {
                        return C04231_ali.FANCY_CROSS;
                    }
                }
            }
            case HIGHRES: {
                switch (c04205_alI.aLH()) {
                    case COMPLETED: {
                        return C04231_ali.HIGHRES_GREEN;
                    }
                    case CLEARED: {
                        return C04231_ali.HIGHRES_WHITE;
                    }
                    case ADJACENT: {
                        return C04231_ali.HIGHRES_UNKNOWN;
                    }
                    case FAILED: {
                        return C04231_ali.HIGHRES_CROSS;
                    }
                }
            }
            case HYPIXEL_OLD: {
                switch (c04205_alI.aLH()) {
                    case COMPLETED: {
                        return C04231_ali.HYPIXEL_OLD_GREEN;
                    }
                    case CLEARED: {
                        return C04231_ali.HYPIXEL_OLD_WHITE;
                    }
                    case ADJACENT: {
                        return C04231_ali.HYPIXEL_OLD_UNKNOWN;
                    }
                    case FAILED: {
                        return C04231_ali.HYPIXEL_OLD_CROSS;
                    }
                }
            }
            case HYPIXEL_NEW: {
                switch (c04205_alI.aLH()) {
                    case COMPLETED: {
                        return C04231_ali.HYPIXEL_NEW_GREEN;
                    }
                    case CLEARED: {
                        return C04231_ali.HYPIXEL_NEW_WHITE;
                    }
                    case ADJACENT: {
                        return C04231_ali.HYPIXEL_NEW_UNKNOWN;
                    }
                    case FAILED: {
                        return C04231_ali.HYPIXEL_NEW_CROSS;
                    }
                }
            }
        }
        return null;
    }

    public double f(C04246_alx c04246_alx) {
        return this.c(c04246_alx) * this.tickScale.getValue() / 100.0;
    }

    public boolean aKE() {
        return this.tickStyle.getValue() == C04245_alw.ROOM_NAME || this.tickStyle.getValue() == C04245_alw.SECRETS || this.tickStyle.getValue() == C04245_alw.SECRETS_AND_NAME;
    }

    public C02797_aCO b(C04199_alC c04199_alC) {
        C04145_akB c04145_akB;
        if (this.headBorder.getValue() == C04239_alq.CLASS_COLORS && (c04145_akB = c04199_alC.aJE()) != null) {
            switch (c04145_akB) {
                case MAGE: {
                    return this.mageHeadColor;
                }
                case TANK: {
                    return this.tankHeadColor;
                }
                case ARCHER: {
                    return this.archerHeadColor;
                }
                case HEALER: {
                    return this.healerHeadColor;
                }
                case BERSERKER: {
                    return this.berzHeadColor;
                }
            }
        }
        if (c04199_alC.lb()) {
            return this.selfHeadColor;
        }
        return this.othersHeadColor;
    }

    public boolean aKF() {
        return this.buH;
    }

    public void aKG() {
        this.buH = true;
    }

    public C04233_alk aKH() {
        C04233_alk c04233_alk = new C04233_alk();
        c04233_alk.renderMap = this.renderMap;
        c04233_alk.mapStyle = this.mapStyle;
        c04233_alk.showHeads = this.showHeads;
        c04233_alk.headBorder = this.headBorder;
        c04233_alk.headBorderThickness = this.headBorderThickness;
        c04233_alk.headScale = this.headScale;
        c04233_alk.tickScale = this.tickScale;
        c04233_alk.tickStyle = this.tickStyle;
        c04233_alk.tickStyleSecondary = this.tickStyleSecondary;
        c04233_alk.tickStylePuzzle = this.tickStylePuzzle;
        c04233_alk.secondaryForCompleted = this.secondaryForCompleted;
        c04233_alk.tickOverHeads = this.tickOverHeads;
        c04233_alk.centerTicks = this.centerTicks;
        c04233_alk.playerNames = this.playerNames;
        c04233_alk.currentRoomInfo = this.currentRoomInfo;
        c04233_alk.scoreInfo = this.scoreInfo;
        c04233_alk.scoreInfoSimplifiedShowMimicText = this.scoreInfoSimplifiedShowMimicText;
        c04233_alk.showInBoss = this.showInBoss;
        c04233_alk.showTabs = this.showTabs;
        c04233_alk.spinnyMap = this.spinnyMap;
        c04233_alk.orientIcons = this.orientIcons;
        c04233_alk.centeredMap = this.centeredMap;
        c04233_alk.borderColor = this.borderColor;
        c04233_alk.backgroundColor = this.backgroundColor;
        c04233_alk.normalRoomColor = this.normalRoomColor;
        c04233_alk.spawnRoomColor = this.spawnRoomColor;
        c04233_alk.puzzleRoomColor = this.puzzleRoomColor;
        c04233_alk.minibossRoomColor = this.minibossRoomColor;
        c04233_alk.fairyRoomColor = this.fairyRoomColor;
        c04233_alk.bloodRoomColor = this.bloodRoomColor;
        c04233_alk.trapRoomColor = this.trapRoomColor;
        c04233_alk.unknownRoomColor = this.unknownRoomColor;
        c04233_alk.witherRoomColor = this.witherRoomColor;
        c04233_alk.roomGapPercent = this.roomGapPercent;
        c04233_alk.mapBorderWidth = this.mapBorderWidth;
        c04233_alk.doorWidthPercent = this.doorWidthPercent;
        c04233_alk.selfHeadColor = this.selfHeadColor;
        c04233_alk.othersHeadColor = this.othersHeadColor;
        c04233_alk.mageHeadColor = this.mageHeadColor;
        c04233_alk.healerHeadColor = this.healerHeadColor;
        c04233_alk.archerHeadColor = this.archerHeadColor;
        c04233_alk.tankHeadColor = this.tankHeadColor;
        c04233_alk.berzHeadColor = this.berzHeadColor;
        return c04233_alk;
    }
}


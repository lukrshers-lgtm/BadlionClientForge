/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableObject
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04233_alk;
import net.badlion.a.C04238_alp;
import net.badlion.a.C04239_alq;
import net.badlion.a.C04240_alr;
import net.badlion.a.C04241_als;
import net.badlion.a.C04242_alt;
import net.badlion.a.C04243_alu;
import net.badlion.a.C04244_alv;
import net.badlion.a.C04245_alw;
import net.badlion.clientcommon.util.C06966_az;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableObject;

public class C04232_alj {
    private final transient String[] but = new String[]{"Primary Map", "Spirit Leap Overlay", "Secondary Map"};
    private transient int buu = 0;
    private final transient MutableBoolean buv = new MutableBoolean(false);
    private final transient MutableBoolean buw = new MutableBoolean(false);
    private final transient MutableBoolean bux = new MutableBoolean(false);
    private final transient MutableBoolean buy = new MutableBoolean(false);
    private final transient MutableBoolean buz = new MutableBoolean(false);
    private final transient MutableBoolean buA = new MutableBoolean(false);
    private final transient MutableBoolean buB = new MutableBoolean(false);
    private final transient MutableBoolean buC = new MutableBoolean(false);
    @C02746_aBQ
    public C04233_alk[] renderContexts = new C04233_alk[3];
    @C02746_aBQ
    public MutableBoolean boxWitherDoors = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean enableSpiritLeapOverlay = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean leapMapSameAsPrimary = new MutableBoolean(true);
    @C02746_aBQ
    public MutableBoolean clearedRoomInfo = new MutableBoolean(true);
    @C02746_aBQ
    public MutableBoolean roomClearTime = new MutableBoolean(true);
    private transient boolean buD = false;

    public void a(C02587_YR c02587_YR, C04083_ait c04083_ait) {
        Object object;
        Integer[] integerArray;
        if (this.renderContexts[0] == null) {
            this.reset();
        }
        if (this.buu == 1 && this.enableSpiritLeapOverlay.isFalse()) {
            this.buu = 0;
        }
        String string = C01883_LC.b("Dungeon Map Options For: ", new Object[0]);
        Integer n2 = this.buu;
        if (this.enableSpiritLeapOverlay.isTrue()) {
            Integer[] integerArray2 = new Integer[3];
            integerArray2[0] = 0;
            integerArray2[1] = 1;
            integerArray = integerArray2;
            integerArray2[2] = 2;
        } else {
            Integer[] integerArray3 = new Integer[2];
            integerArray3[0] = 0;
            integerArray = integerArray3;
            integerArray3[1] = 2;
        }
        C04238_alp c04238_alp = new C04238_alp(new C02654_Zf<Integer>(string, n2, integerArray, n -> {
            this.buu = n;
            c04083_ait.refreshSettingsPage();
        }, n -> this.but[n]), (MutableBoolean)null, null);
        c02587_YR.a((C02584_YO<?, ?>)c04238_alp);
        C04233_alk c04233_alk = this.fx(this.buu);
        if (!c04233_alk.aKF()) {
            object = this.buu == 0 ? C01883_LC.b("Enable Map", new Object[0]) : C01883_LC.b("Enable Secondary Map", new Object[0]);
            c04238_alp.b(new C02584_YO[]{new C02657_Zi((String)object, c04233_alk.renderMap, c04083_ait.refreshSettings)});
        } else {
            c04238_alp.b(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Spirit Leap Matches Primary", new Object[0]), this.leapMapSameAsPrimary, c04083_ait.refreshSettings)});
        }
        if (c04233_alk.aKF() && this.leapMapSameAsPrimary.isFalse() || !c04233_alk.aKF() && c04233_alk.renderMap.isTrue()) {
            C04238_alp c04238_alp2;
            C04238_alp c04238_alp3;
            object = new C04238_alp(new C02654_Zf<C04244_alv>(C01883_LC.b("Map Style", new Object[0]), (C04244_alv)((Object)c04233_alk.mapStyle.getValue()), (V[])C04244_alv.values(), c04244_alv -> {
                c04233_alk.mapStyle.setValue((Object)c04244_alv);
                c04083_ait.refreshSettingsPage();
            }), this.buv, c04083_ait::refreshSettingsPage);
            c04238_alp.b((C02584_YO<?, ?>)object);
            C04238_alp c04238_alp4 = new C04238_alp((C02584_YO)new C02659_Zk(C01883_LC.b("Border Color", new Object[0]), c04233_alk.borderColor).aoL(), this.buB, c04083_ait::refreshSettingsPage);
            ((C04238_alp)object).b((C02584_YO<?, ?>)c04238_alp4);
            c04238_alp4.b(new C02584_YO[]{new C02661_Zm(C01883_LC.b("Border Width", new Object[0]), c04233_alk.mapBorderWidth, 0.0f, 5.0f, 0.5f)});
            ((C04238_alp)object).b(new C02584_YO[]{new C02659_Zk(C01883_LC.b("Background Color", new Object[0]), c04233_alk.backgroundColor).aoL()});
            if (c04233_alk.mapStyle.getValue() == C04244_alv.CUSTOM) {
                ((C04238_alp)object).b(new C02661_Zm(C01883_LC.b("Room Gap", new Object[0]), c04233_alk.roomGapPercent, 0.0f, 100.0f, 5.0f), new C02661_Zm(C01883_LC.b("Door width", new Object[0]), c04233_alk.doorWidthPercent, 0.0f, 100.0f, 5.0f), new C02659_Zk(C01883_LC.b("Room Color - Normal", new Object[0]), c04233_alk.normalRoomColor).aoL(), new C02659_Zk(C01883_LC.b("Room Color - Spawn", new Object[0]), c04233_alk.spawnRoomColor).aoL(), new C02659_Zk(C01883_LC.b("Room Color - Puzzle", new Object[0]), c04233_alk.puzzleRoomColor).aoL(), new C02659_Zk(C01883_LC.b("Room Color - Miniboss", new Object[0]), c04233_alk.minibossRoomColor).aoL(), new C02659_Zk(C01883_LC.b("Room Color - Fairy", new Object[0]), c04233_alk.fairyRoomColor).aoL(), new C02659_Zk(C01883_LC.b("Room Color - Blood", new Object[0]), c04233_alk.bloodRoomColor).aoL(), new C02659_Zk(C01883_LC.b("Room Color - Trap", new Object[0]), c04233_alk.trapRoomColor).aoL(), new C02659_Zk(C01883_LC.b("Room Color - Unknown", new Object[0]), c04233_alk.unknownRoomColor).aoL(), new C02659_Zk(C01883_LC.b("Door Color - Wither", new Object[0]), c04233_alk.witherRoomColor).aoL());
            }
            C04238_alp c04238_alp5 = new C04238_alp(new C02654_Zf<C04245_alw>(C01883_LC.b("Tick Style", new Object[0]), (C04245_alw)((Object)c04233_alk.tickStyle.getValue()), (V[])C04245_alw.knownRoomValues(), c04245_alw -> {
                c04233_alk.tickStyle.setValue((Object)c04245_alw);
                c04083_ait.refreshSettingsPage();
            }), this.buw, c04083_ait::refreshSettingsPage);
            c04238_alp.b((C02584_YO<?, ?>)c04238_alp5);
            if (c04233_alk.tickStyle.getValue() == C04245_alw.ROOM_NAME || c04233_alk.tickStyle.getValue() == C04245_alw.SECRETS || c04233_alk.tickStyle.getValue() == C04245_alw.SECRETS_AND_NAME) {
                c04238_alp3 = new C04238_alp(new C02654_Zf<C04245_alw>(C01883_LC.b("Secondary Tick Style", new Object[0]), (C04245_alw)((Object)c04233_alk.tickStyleSecondary.getValue()), (V[])C04245_alw.unknownRoomValues(), c04245_alw -> c04233_alk.tickStyleSecondary.setValue((Object)c04245_alw), C01883_LC.b("Secondary style is used when the exact room has not been identified yet.", new Object[0])), this.bux, c04083_ait::refreshSettingsPage);
                c04238_alp5.b((C02584_YO<?, ?>)c04238_alp3);
                c04238_alp3.b(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Use Secondary Tick Style For Completed Rooms", new Object[0]), c04233_alk.secondaryForCompleted)});
            }
            c04238_alp5.b(new C02584_YO[]{new C02654_Zf<C04245_alw>(C01883_LC.b("Puzzle Tick Style", new Object[0]), (C04245_alw)((Object)c04233_alk.tickStylePuzzle.getValue()), (V[])C04245_alw.knownRoomValues(), c04245_alw -> c04233_alk.tickStylePuzzle.setValue((Object)c04245_alw))});
            c04238_alp5.hC(C01883_LC.b("Advanced", new Object[0]));
            c04238_alp5.b(new C02657_Zi(C01883_LC.b("Center Checkmarks", new Object[0]), c04233_alk.centerTicks), new C02657_Zi(C01883_LC.b("Show Over Heads", new Object[0]), c04233_alk.tickOverHeads), new C02661_Zm(C01883_LC.b("Tick Scale", new Object[0]), c04233_alk.tickScale, 0.0f, 100.0f, 10.0f));
            c04238_alp3 = new C04238_alp(new C02654_Zf<C04243_alu>(C01883_LC.b("Player Heads", new Object[0]), (C04243_alu)((Object)c04233_alk.showHeads.getValue()), (V[])C04243_alu.values(), c04243_alu -> {
                c04233_alk.showHeads.setValue((Object)c04243_alu);
                c04083_ait.refreshSettingsPage();
            }), this.buy, c04083_ait::refreshSettingsPage);
            c04238_alp.b((C02584_YO<?, ?>)c04238_alp3);
            c04238_alp3.b(new C02584_YO[]{new C02661_Zm(C01883_LC.b("Head Scale", new Object[0]), c04233_alk.headScale, 1.0f, 6.0f, 0.5f)});
            if (c04233_alk.showHeads.getValue() != C04243_alu.ICONS && c04233_alk.showHeads.getValue() != C04243_alu.OFF) {
                c04238_alp2 = new C04238_alp(new C02654_Zf<C04239_alq>(C01883_LC.b("Head Border", new Object[0]), (C04239_alq)((Object)c04233_alk.headBorder.getValue()), (V[])C04239_alq.values(), c04239_alq -> {
                    c04233_alk.headBorder.setValue((Object)c04239_alq);
                    c04083_ait.refreshSettingsPage();
                }), this.buz, c04083_ait::refreshSettingsPage);
                c04238_alp3.b((C02584_YO<?, ?>)c04238_alp2);
                if (c04233_alk.headBorder.getValue() != C04239_alq.NONE) {
                    c04238_alp2.b(new C02584_YO[]{new C02661_Zm(C01883_LC.b("Head Border Thickness", new Object[0]), c04233_alk.headBorderThickness, 0.0f, 2.0f, 0.25f)});
                }
                if (c04233_alk.headBorder.getValue() == C04239_alq.SINGLE_COLOR) {
                    if (c04233_alk.showHeads.getValue() != C04243_alu.SELF_ICON) {
                        c04238_alp2.b(new C02584_YO[]{new C02659_Zk(C01883_LC.b("Self Border Color", new Object[0]), c04233_alk.selfHeadColor).aoL()});
                    }
                    c04238_alp2.b(new C02584_YO[]{new C02659_Zk(C01883_LC.b("Others Border Color", new Object[0]), c04233_alk.othersHeadColor).aoL()});
                }
                if (c04233_alk.headBorder.getValue() == C04239_alq.CLASS_COLORS) {
                    c04238_alp2.b(new C02659_Zk(C01883_LC.b("Archer Border Color", new Object[0]), c04233_alk.archerHeadColor).aoL(), new C02659_Zk(C01883_LC.b("Mage Border Color", new Object[0]), c04233_alk.mageHeadColor).aoL(), new C02659_Zk(C01883_LC.b("Berserk Border Color", new Object[0]), c04233_alk.berzHeadColor).aoL(), new C02659_Zk(C01883_LC.b("Tank Border Color", new Object[0]), c04233_alk.tankHeadColor).aoL(), new C02659_Zk(C01883_LC.b("Healer Border Color", new Object[0]), c04233_alk.healerHeadColor).aoL());
                }
            }
            if (!c04233_alk.aKF()) {
                c04238_alp3.b((C02584_YO<?, ?>)new C02654_Zf<C04240_alr>(C01883_LC.b("Player Names On Map", new Object[0]), (C04240_alr)((Object)c04233_alk.playerNames.getValue()), (V[])C04240_alr.values(), c04240_alr -> {
                    c04233_alk.playerNames.setValue((Object)c04240_alr);
                    c04083_ait.refreshSettingsPage();
                }));
                c04238_alp2 = new C04238_alp(new C02654_Zf<C04242_alt>(C01883_LC.b("Score Under Map Style", new Object[0]), (C04242_alt)((Object)c04233_alk.scoreInfo.getValue()), (V[])C04242_alt.values(), c04242_alt -> {
                    c04233_alk.scoreInfo.setValue((Object)c04242_alt);
                    c04083_ait.refreshSettingsPage();
                }), this.buA, c04083_ait::refreshSettingsPage);
                c04238_alp.b((C02584_YO<?, ?>)c04238_alp2);
                if (c04233_alk.scoreInfo.getValue() == C04242_alt.SIMPLIFIED) {
                    c04238_alp2.b(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Show 'Mimic:' Before Tick/Cross", new Object[0]), c04233_alk.scoreInfoSimplifiedShowMimicText)});
                }
                c04238_alp.hC("Other");
                C04238_alp c04238_alp6 = new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Spinny Map", new Object[0]), c04233_alk.spinnyMap, c04083_ait.refreshSettings), this.buC, c04083_ait::refreshSettingsPage);
                if (c04233_alk.spinnyMap.isTrue()) {
                    c04238_alp6.b((C02584_YO<?, ?>)new C02657_Zi(C01883_LC.b("Orient Icons", new Object[0]), c04233_alk.orientIcons));
                }
                c04238_alp.b(new C02657_Zi(C01883_LC.b("Show Map In Boss", new Object[0]), c04233_alk.showInBoss), new C02657_Zi(C01883_LC.b("Show Tabs On Map", new Object[0]), c04233_alk.showTabs), c04238_alp6, new C02657_Zi(C01883_LC.b("Centered Map", new Object[0]), c04233_alk.centeredMap), new C02654_Zf<C04241_als>(C01883_LC.b("Current Room Info", new Object[0]), (C04241_als)((Object)c04233_alk.currentRoomInfo.getValue()), (V[])C04241_als.values(), c04241_als -> c04233_alk.currentRoomInfo.setValue((Object)c04241_als)));
            }
        }
        c02587_YR.a(new C02657_Zi(C01883_LC.b("Spirit Leap Overlay", new Object[0]), this.enableSpiritLeapOverlay, c04083_ait.refreshSettings), new C02657_Zi(C01883_LC.b("Box Wither Doors", new Object[0]), this.boxWitherDoors), new C02657_Zi(C01883_LC.b("Room Clear Time (Puzzle/Trap/Blood/MiniBoss)", new Object[0]), this.roomClearTime), new C02657_Zi(C01883_LC.b("Dungeon Clear Breakdown", new Object[0]), C01883_LC.b("Gives info about how much each person contributed at the end of the run.", new Object[0]), this.clearedRoomInfo));
    }

    public void reset() {
        this.enableSpiritLeapOverlay.setValue(false);
        this.boxWitherDoors.setValue(false);
        this.roomClearTime.setValue(true);
        this.leapMapSameAsPrimary.setValue(true);
        this.clearedRoomInfo.setValue(true);
        this.renderContexts[0] = this.aKx();
        this.renderContexts[1] = this.aKy();
        this.renderContexts[2] = this.aKz();
    }

    private C04233_alk aKx() {
        return new C04233_alk();
    }

    private C04233_alk aKy() {
        C04233_alk c04233_alk = new C04233_alk();
        if (this.leapMapSameAsPrimary.isTrue()) {
            c04233_alk = this.renderContexts[0].aKH();
        }
        this.a(c04233_alk);
        return c04233_alk;
    }

    private C04233_alk aKz() {
        C04233_alk c04233_alk = new C04233_alk();
        c04233_alk.spinnyMap.setValue(true);
        c04233_alk.centeredMap.setValue(true);
        c04233_alk.renderMap.setValue(false);
        c04233_alk.scoreInfo.setValue((Object)C04242_alt.NONE);
        c04233_alk.showTabs.setValue(false);
        c04233_alk.showInBoss.setValue(false);
        return c04233_alk;
    }

    private void a(C04233_alk c04233_alk) {
        c04233_alk.showTabs = new C06966_az(false);
        c04233_alk.scoreInfo = new MutableObject((Object)C04242_alt.NONE);
        c04233_alk.playerNames = new MutableObject((Object)C04240_alr.ALWAYS);
        c04233_alk.spinnyMap = new C06966_az(false);
        c04233_alk.centeredMap = new C06966_az(false);
        c04233_alk.aKG();
    }

    public C04233_alk fx(int n) {
        if (this.renderContexts[0] == null) {
            this.reset();
        }
        if (this.renderContexts[0].mapStyle.getValue() == null) {
            this.renderContexts[0].mapStyle.setValue((Object)C04244_alv.LEGAL_MAP);
        }
        if (!this.buD && n == 1 && this.leapMapSameAsPrimary.isTrue()) {
            this.buD = true;
            this.aKy();
        }
        if (n == 1) {
            this.renderContexts[1].aKG();
        }
        return this.renderContexts[n];
    }
}


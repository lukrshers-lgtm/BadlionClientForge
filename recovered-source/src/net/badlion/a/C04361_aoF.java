/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02744_aBO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04151_akH;
import net.badlion.a.C04342_ann;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.FishingData;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.DwarvenMinesData;

@C02744_aBO
public class C04361_aoF {
    private C04151_akH dungeonStats = new C04151_akH();
    private FishingData fishingStats = new FishingData();
    private C04342_ann mythologicalStats = new C04342_ann();
    private DwarvenMinesData dwarvenMinesData = new DwarvenMinesData();
    private transient C04151_akH sessionDungeonStats;
    private transient FishingData sessionFishingStats;
    private transient C04342_ann sessionMythologicalStats;
    private transient DwarvenMinesData sessionDwarvenMinesData;

    public C04151_akH aRP() {
        if (this.dungeonStats == null) {
            this.dungeonStats = new C04151_akH();
        }
        return this.dungeonStats;
    }

    public FishingData aRQ() {
        if (this.fishingStats == null) {
            this.fishingStats = new FishingData();
        }
        return this.fishingStats;
    }

    public C04342_ann aRR() {
        if (this.mythologicalStats == null) {
            this.mythologicalStats = new C04342_ann();
        }
        return this.mythologicalStats;
    }

    public DwarvenMinesData aRS() {
        if (this.dwarvenMinesData == null) {
            this.dwarvenMinesData = new DwarvenMinesData();
        }
        return this.dwarvenMinesData;
    }

    public C04151_akH fJ(boolean bl) {
        if (bl) {
            return this.sessionDungeonStats == null ? (this.sessionDungeonStats = new C04151_akH()) : this.sessionDungeonStats;
        }
        return this.aRP();
    }

    public FishingData fK(boolean bl) {
        if (bl) {
            return this.sessionFishingStats == null ? (this.sessionFishingStats = new FishingData()) : this.sessionFishingStats;
        }
        return this.aRQ();
    }

    public C04342_ann fL(boolean bl) {
        if (bl) {
            return this.sessionMythologicalStats == null ? (this.sessionMythologicalStats = new C04342_ann()) : this.sessionMythologicalStats;
        }
        return this.aRR();
    }

    public DwarvenMinesData fM(boolean bl) {
        if (bl) {
            return this.sessionDwarvenMinesData == null ? (this.sessionDwarvenMinesData = new DwarvenMinesData()) : this.sessionDwarvenMinesData;
        }
        return this.aRS();
    }

    public void aRT() {
        this.sessionMythologicalStats = new C04342_ann();
        this.sessionDungeonStats = new C04151_akH();
        this.sessionFishingStats = new FishingData();
        this.sessionDwarvenMinesData = new DwarvenMinesData();
    }

    public static C04361_aoF aRU() {
        return C04083_ait.bhr.aFf().aFg().ir(C04083_ait.bhB.getProfileName());
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.function.Supplier;
import net.badlion.a.C03255_aKw;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;

public final class C04172_akc {
    public static final Supplier<Boolean> bqB = () -> C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().isEnabled();
    public static final Supplier<Boolean> bqC = C04617_asx::isOnSkyblock;
    public static final Supplier<Boolean> bqD = C04617_asx::isInDungeon;
    public static final Supplier<Boolean> bqE = C04617_asx::isInTheRift;
    public static final Supplier<Boolean> bqF = () -> C05125_db.minecraft.kA() != null;
    public static final Supplier<Boolean> bqG = () -> C05125_db.minecraft.UQ() != null;
    public static final Supplier<Boolean> bqH = () -> C05125_db.minecraft.Vu();
    public static final Supplier<Boolean> bqI = () -> !C05125_db.minecraft.Vu();
    public static final Supplier<Boolean> bqJ = () -> {
        C03255_aKw c03255_aKw = C05125_db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
        C03255_aKw.N04287_b n04287_b = c03255_aKw.bEc();
        return n04287_b != null && n04287_b.beM() != null && n04287_b.bEl() != null && n04287_b.bEl().equalsIgnoreCase("bedwars");
    };
}


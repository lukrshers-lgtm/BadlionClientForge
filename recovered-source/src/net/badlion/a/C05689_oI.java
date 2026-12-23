/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import net.badlion.a.C03119_aIS;
import net.badlion.a.C05687_oG;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.Pair;

class C05689_oI
extends HashMap<C06310_zu<?>, Pair<Integer, C03119_aIS.N04114_l>> {
    final /* synthetic */ C06310_zu IS;
    final /* synthetic */ C06310_zu IT;
    final /* synthetic */ C06310_zu IU;
    final /* synthetic */ C06310_zu IW;
    final /* synthetic */ C05687_oG IX;

    C05689_oI(C05687_oG c05687_oG, C06310_zu c06310_zu, C06310_zu c06310_zu2, C06310_zu c06310_zu3, C06310_zu c06310_zu4) {
        this.IX = c05687_oG;
        this.IS = c06310_zu;
        this.IT = c06310_zu2;
        this.IU = c06310_zu3;
        this.IW = c06310_zu4;
        this.put(this.IS, Pair.of(6, C05687_oG.a((C05687_oG)this.IX).inventoryStats.weapons));
        this.put(this.IT, Pair.of(3, C05687_oG.a((C05687_oG)this.IX).inventoryStats.rods));
        this.put(this.IU, Pair.of(4, C05687_oG.a((C05687_oG)this.IX).inventoryStats.armor));
        this.put(this.IW, Pair.of(4, C05687_oG.a((C05687_oG)this.IX).inventoryStats.equipment));
    }
}


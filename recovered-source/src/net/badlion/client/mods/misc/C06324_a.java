/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.client.mods.misc;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C03572_aQv;
import net.badlion.a.C03650_aak;
import net.badlion.clientcommon.util.Pair;
import net.minecraft.entity.boss.BossStatus;
import net.minecraft.util.ChatComponentText;

public class C06324_a
extends C03650_aak {
    @Override
    public List<Pair<C02555_Xm, Float>> dr() {
        ArrayList<Pair<C02555_Xm, Float>> arrayList = new ArrayList<Pair<C02555_Xm, Float>>();
        if (BossStatus.statusBarTime > 0) {
            String string = BossStatus.bossName == null ? "" : BossStatus.bossName;
            arrayList.add(new Pair<C03572_aQv, Float>(new C03572_aQv(new ChatComponentText(string)), Float.valueOf(BossStatus.healthScale)));
        }
        return arrayList;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.LinkedList;
import java.util.List;
import net.badlion.a.C02552_Xj;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02601_Yf;
import net.badlion.a.C03532_aQH;
import net.badlion.a.C03536_aQL;
import net.badlion.a.C03537_aQM;
import net.badlion.a.C03538_aQN;
import net.badlion.a.C03571_aQu;
import net.minecraft.profiler.Profiler;
import net.minecraft.util.BlockPos;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.WorldType;
import net.minecraft.world.storage.WorldInfo;

public class C03535_aQK
implements C02601_Yf {
    private C02599_Yd cXF;

    @Override
    public C02554_Xl T(int n, int n2, int n3) {
        return new C03571_aQu(new BlockPos(n, n2, n3));
    }

    @Override
    public C02554_Xl anp() {
        return new C03571_aQu(BlockPos.ORIGIN);
    }

    @Override
    public List<C02554_Xl> c(C02554_Xl c02554_Xl, C02554_Xl c02554_Xl2) {
        Iterable<BlockPos> iterable = BlockPos.getAllInBox(((C03571_aQu)c02554_Xl).bJH(), ((C03571_aQu)c02554_Xl2).bJH());
        LinkedList<C02554_Xl> linkedList = new LinkedList<C02554_Xl>();
        for (BlockPos blockPos : iterable) {
            linkedList.add(new C03571_aQu(blockPos));
        }
        return linkedList;
    }

    @Override
    public C02599_Yd anq() {
        if (this.cXF == null) {
            WorldSettings worldSettings = new WorldSettings(0L, WorldSettings.GameType.CREATIVE, false, false, WorldType.FLAT);
            WorldInfo worldInfo = new WorldInfo(worldSettings, "FakeWorld");
            this.cXF = new C03532_aQH(new C03538_aQN(this, new C03536_aQL(this), worldInfo, new C03537_aQM(this), new Profiler(), false));
        }
        return this.cXF;
    }

    @Override
    public C02552_Xj f(double d2, double d3, double d4, double d5, double d6, double d7) {
        return null;
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 */
package net.badlion.a;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02450_Vn;
import net.badlion.a.C02451_Vo;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06446_d;

public class C04582_asO {
    private static final int bXL = 27;
    private static final C02444_Vh[] bXM = C02450_Vn.cT(27);
    private final Cache<C02425_VO, C02444_Vh[]> bXN = Caffeine.newBuilder().maximumSize(46L).initialCapacity(8).expireAfterAccess(15L, TimeUnit.SECONDS).build();
    private C02444_Vh[] bXO = bXM;

    public void al(C02444_Vh c02444_Vh) {
        C02444_Vh[] c02444_VhArray;
        C02442_Vf c02442_Vf = c02444_Vh.kC();
        if (c02442_Vf.a(C02451_Vo.ENDER_CHEST)) {
            c02444_VhArray = this.bXO;
        } else if (c02442_Vf.a(C02451_Vo.SHULKER_BOX) && c02444_Vh.aaN()) {
            if (C05125_db.getInstance().fr().is1_20_6AndUp()) {
                c02444_VhArray = new C02444_Vh[27];
                List<C02444_Vh> list = c02444_Vh.abf();
                for (int i = 0; i < 27; ++i) {
                    c02444_VhArray[i] = list.size() > i ? list.get(i) : bXM[i];
                }
            } else if (c02444_Vh.aaN()) {
                C02425_VO c02425_VO = c02444_Vh.aaO();
                C02425_VO c02425_VO2 = c02425_VO.ej("BlockEntityTag") ? c02425_VO.en("BlockEntityTag") : null;
                c02444_VhArray = (C02444_Vh[])this.bXN.getIfPresent((Object)c02425_VO);
                if (c02444_VhArray == null) {
                    c02444_VhArray = c02425_VO2 != null && c02425_VO2.ej("Items") ? C05125_db.minecraft.Vq().a(c02425_VO2.n("Items", 10), 27) : bXM;
                    this.bXN.put((Object)c02425_VO, (Object)c02444_VhArray);
                }
            } else {
                c02444_VhArray = bXM;
            }
        } else {
            c02444_VhArray = bXM;
        }
        C06446_d.a(c02444_Vh.getDisplayName(), c02444_VhArray, 0, 0, 0, 0);
    }

    public void u(C02425_VO c02425_VO) {
        this.bXO = C05125_db.minecraft.Vq().a(c02425_VO.n("EnderChest", 10), 27);
    }

    public void aA(List<C02444_Vh> list) {
        this.bXO = list.toArray(new C02444_Vh[0]);
    }

    static {
        Arrays.fill(bXM, C02450_Vn.aLm);
    }
}


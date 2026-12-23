/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.google.common.primitives.Longs
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.primitives.Longs;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPOutputStream;
import net.badlion.a.C02381_UX;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02564_Xv;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C05125_db;
import net.badlion.a.C05165_eO;
import net.badlion.a.C05166_eP;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06474_p;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06475_q;
import net.badlion.clientcommon.util.C06942_ab;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06473_o
extends C04054_aiQ {
    private static final Logger LOGGER = LogManager.getLogger(C06473_o.class);
    private final Cache<Long, N07936_c_a_a> blc = Caffeine.newBuilder().expireAfterAccess(15L, TimeUnit.MINUTES).build();
    private final Cache<Integer, Long> bld = Caffeine.newBuilder().expireAfterWrite(10L, TimeUnit.MINUTES).build();
    private final Cache<Long, Boolean> ble = Caffeine.newBuilder().expireAfterWrite(2L, TimeUnit.MINUTES).build();
    private final Set<Long> blf = Collections.newSetFromMap(new ConcurrentHashMap());
    private final Set<Object> blg = Collections.newSetFromMap(new ConcurrentHashMap());
    private final C02555_Xm.N03442_b blh;
    private final Runnable bli;
    private volatile boolean blj = false;
    private final AtomicBoolean blk = new AtomicBoolean(false);

    public C06473_o() {
        this.blh = n03441_a -> {
            List<N07939_d> list = this.gJ(n03441_a.text);
            if (list.isEmpty()) {
                return Collections.singletonList(n03441_a);
            }
            ArrayList<C02555_Xm.N03441_a> arrayList = new ArrayList<C02555_Xm.N03441_a>();
            for (int i = 0; i < list.size(); ++i) {
                int n;
                N07939_d n07939_d = list.get(i);
                N07939_d n07939_d2 = i == 0 ? null : list.get(i - 1);
                N07939_d n07939_d3 = i == list.size() - 1 ? null : list.get(i + 1);
                N07936_c_a_a n07936_c_a_a = (N07936_c_a_a)this.blc.getIfPresent((Object)n07939_d.itemId);
                arrayList.add(new C02555_Xm.N03441_a(n03441_a.text.substring(n07939_d2 == null ? 0 : n07939_d2.endIndex + 1, n07939_d.startIndex), n03441_a.aNZ));
                if (n07936_c_a_a != null) {
                    for (C02555_Xm.N03441_a n03441_a2 : n07936_c_a_a.itemComponent) {
                        arrayList.add(n03441_a2);
                    }
                } else {
                    arrayList.add(new C02555_Xm.N03441_a(n03441_a.text.substring(n07939_d.startIndex, n07939_d.endIndex + 1), n03441_a.aNZ));
                }
                int n2 = n = n07939_d3 == null ? n03441_a.text.length() : n07939_d3.startIndex;
                if (n07939_d3 != null) continue;
                arrayList.add(new C02555_Xm.N03441_a(n03441_a.text.substring(n07939_d.endIndex + 1, n), n03441_a.aNZ));
            }
            return arrayList;
        };
        this.bli = new C06474_p(this);
    }

    private void a(C02444_Vh c02444_Vh, N07940_e n07940_e) {
        N07935_b n07935_b;
        long l = System.currentTimeMillis();
        try {
            n07935_b = new N07935_b(c02444_Vh);
        }
        catch (IOException iOException) {
            LOGGER.throwing((Throwable)iOException);
            n07940_e.aEZ();
            return;
        }
        int n = Arrays.hashCode(n07935_b.data);
        Long l2 = (Long)this.bld.getIfPresent((Object)n);
        if (l2 != null) {
            n07940_e.c(-1L, l2);
            return;
        }
        Object object = c02444_Vh.aaW();
        if (!this.blg.add(object)) {
            return;
        }
        C05125_db.jp.l(() -> {
            try {
                String string = C05125_db.iR.toJson((Object)n07935_b);
                N07938_c n07938_c = null;
                if (n07938_c == null) {
                    n07938_c = (N07938_c)C05125_db.iR.fromJson(C05125_db.getInstance().getWrapper().getHypixelData(string), N07938_c.class);
                }
                if (!n07938_c.success || n07938_c.data == null || n07938_c.data.itemId == -1L) {
                    LOGGER.warn("Item share failed {}", (Object)string);
                    n07940_e.aEZ();
                    return;
                }
                N07936_c_a_a n07936_c_a_a = new N07936_c_a_a();
                n07936_c_a_a.itemComponent = this.I(c02444_Vh);
                long l2 = n07938_c.data.itemId;
                this.blc.put((Object)l2, (Object)n07936_c_a_a);
                this.bld.put((Object)n, (Object)l2);
                n07940_e.c(System.currentTimeMillis() - l, l2);
            }
            finally {
                this.blg.remove(object);
            }
        });
    }

    private void E(long l) {
        if (this.ble.getIfPresent((Object)l) != null) {
            return;
        }
        if (!this.blf.add(l)) {
            return;
        }
        C05125_db.jp.l(() -> {
            try {
                N07934_a n07934_a = new N07934_a(l);
                String string = C05125_db.getInstance().getWrapper().getHypixelData(C05125_db.iR.toJson((Object)n07934_a));
                N07938_c n07938_c = (N07938_c)C05125_db.iR.fromJson(string, N07938_c.class);
                if (!n07938_c.success || n07938_c.data == null || n07938_c.data.itemInfo == null) {
                    LOGGER.info("Item lookup for id {} failed", (Object)l);
                    this.ble.put((Object)l, (Object)Boolean.TRUE);
                    return;
                }
                try {
                    C02425_VO c02425_VO = C05125_db.minecraft.Vq().f(new ByteArrayInputStream(n07938_c.data.itemInfo.data));
                    C02444_Vh c02444_Vh = C05125_db.minecraft.UX().a(c02425_VO);
                    c02444_Vh.e(c02425_VO);
                    n07938_c.data.itemInfo.itemComponent = this.I(c02444_Vh);
                }
                catch (Exception exception) {
                    LOGGER.throwing((Throwable)exception);
                }
                this.blc.put((Object)l, (Object)n07938_c.data.itemInfo);
                this.aEY();
            }
            finally {
                this.blf.remove(l);
            }
        });
    }

    @C04045_aiH
    private void a(C05166_eP c05166_eP) {
        if (C04054_aiQ.getSkyblockAddons().shareItemInfo.isFalse()) {
            return;
        }
        C02444_Vh c02444_Vh = C05125_db.minecraft.UQ().YL();
        if (c02444_Vh.isEmpty()) {
            return;
        }
        String string = c05166_eP.kH();
        if (!string.contains("[item]")) {
            return;
        }
        C05125_db.minecraft.UU().afu().ep(string);
        c05166_eP.setCancelled(true);
        String string2 = c02444_Vh.aaR().ajq();
        this.a(c02444_Vh, new C06475_q(this, string2, string));
    }

    @C04045_aiH
    private void e(C05165_eO c05165_eO) {
        String string = c05165_eO.kE().ajq();
        List<N07939_d> list = this.gJ(string);
        if (list.isEmpty()) {
            return;
        }
        boolean bl = true;
        for (N07939_d n07939_d : list) {
            if (this.blc.getIfPresent((Object)n07939_d.itemId) != null) continue;
            this.E(n07939_d.itemId);
            bl = false;
        }
        if (bl) {
            this.aEY();
        }
    }

    private void aEY() {
        this.blk.set(true);
        if (!this.blj) {
            this.blj = true;
            this.bli.run();
        }
    }

    private List<N07939_d> gJ(String string) {
        ArrayList<N07939_d> arrayList = new ArrayList<N07939_d>();
        int n = 0;
        int n2;
        while ((n2 = string.indexOf("[blcitem-")) != -1) {
            int n3 = string.indexOf("]", n2);
            if (n3 == -1) {
                int n4 = string.length();
                string = string.substring(n2 + "[blcitem-".length());
                n += n4 - string.length();
                continue;
            }
            String string2 = string.substring(n2 + 1, n3);
            string2 = string2.substring("blcitem-".length());
            long l = -1L;
            try {
                l = Long.parseLong(string2);
            }
            catch (Exception exception) {
                // empty catch block
            }
            if (l != -1L) {
                arrayList.add(new N07939_d(n + n2, n + n3, l));
            }
            int n5 = string.length();
            string = string.substring(n3 + 1);
            n += n5 - string.length();
        }
        return arrayList;
    }

    private C02555_Xm I(C02444_Vh c02444_Vh) {
        C02555_Xm c02555_Xm = C06942_ab.a((Object)((Object)C02489_WZ.WHITE) + "[", C02489_WZ.WHITE);
        C02555_Xm c02555_Xm2 = C06942_ab.mp(c02444_Vh.getDisplayName());
        c02555_Xm.s(c02555_Xm2);
        c02555_Xm2.s(C06942_ab.a((Object)((Object)C02489_WZ.WHITE) + "]", C02489_WZ.WHITE));
        List<C02555_Xm> list = c02444_Vh.abc();
        if (!list.isEmpty()) {
            C02555_Xm c02555_Xm3 = C05125_db.jd.dU("");
            for (int i = 0; i < list.size(); ++i) {
                C02555_Xm c02555_Xm4 = list.get(i);
                if (i != list.size() - 1) {
                    c02555_Xm4.s(C06942_ab.l('\n'));
                }
                c02555_Xm3.s(c02555_Xm4);
            }
            C02564_Xv c02564_Xv = c02555_Xm2.ajx();
            c02564_Xv.c(C02381_UX.N03248_a.SHOW_TEXT, c02555_Xm3);
            c02555_Xm2.c(c02564_Xv);
        }
        return c02555_Xm;
    }

    static /* synthetic */ AtomicBoolean a(C06473_o c06473_o) {
        return c06473_o.blk;
    }

    static /* synthetic */ Runnable b(C06473_o c06473_o) {
        return c06473_o.bli;
    }

    static /* synthetic */ C02555_Xm.N03442_b c(C06473_o c06473_o) {
        return c06473_o.blh;
    }

    @C02744_aBO
    public static class N07938_c {
        private boolean success;
        private N07937_c_a data = new N07937_c_a();
    }

    @C02744_aBO
    public static class N07934_a {
        private final String type = "ITEM_CACHE_LOOKUP";
        private final byte[] data;

        public N07934_a(long l) {
            this.data = Longs.toByteArray((long)l);
        }
    }

    @C02744_aBO
    public static class N07935_b {
        private final String type = "ITEM_CACHE";
        private final byte[] data;

        public N07935_b(C02444_Vh c02444_Vh) {
            C02425_VO c02425_VO = c02444_Vh.aaO();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(new GZIPOutputStream(byteArrayOutputStream));
            c02425_VO.a("stack", dataOutputStream);
            dataOutputStream.close();
            byteArrayOutputStream.close();
            this.data = byteArrayOutputStream.toByteArray();
        }
    }

    private static interface N07940_e {
        public void c(long var1, long var3);

        public void aEZ();
    }

    private static class N07939_d {
        public final int startIndex;
        public final int endIndex;
        public final long itemId;

        public N07939_d(int n, int n2, long l) {
            this.startIndex = n;
            this.endIndex = n2;
            this.itemId = l;
        }
    }

    @C02744_aBO
    public static class N07937_c_a {
        private long itemId = -1L;
        private N07936_c_a_a itemInfo = new N07936_c_a_a();
    }

    @C02744_aBO
    public static class N07936_c_a_a {
        private byte[] data;
        private transient C02555_Xm itemComponent;
    }
}


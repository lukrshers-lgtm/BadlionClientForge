/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector2d
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL20
 *  org.lwjgl.opengl.GL30
 *  org.lwjgl.opengl.GL33
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import net.badlion.a.C02500_Wk;
import net.badlion.a.C03793_adU;
import net.badlion.a.C03794_adV;
import net.badlion.a.C03795_adW;
import net.badlion.a.C03796_adX;
import net.badlion.a.C03826_aeA;
import net.badlion.a.C03827_aeB;
import net.badlion.a.C03828_aeC;
import net.badlion.a.C03832_aeG;
import net.badlion.a.C03833_aeH;
import net.badlion.a.C03870_aes;
import net.badlion.a.C03874_aew;
import net.badlion.a.C03875_aex;
import net.badlion.a.C05125_db;
import net.badlion.a.C05162_eL;
import net.badlion.clientcommon.manager.buffer.C06416_g;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector2d;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL33;

public class C03829_aeD {
    private static final Logger LOGGER = LogManager.getLogger(C03829_aeD.class);
    public static int aZR;
    private final C03833_aeH aXw;
    private final C03794_adV distantHorizons;
    private final C03832_aeG aZS;
    private final C03870_aes aZT;
    private final Map<C03795_adW, C03796_adX> aZU = new HashMap<C03795_adW, C03796_adX>();
    private final Map<C03795_adW, C03827_aeB> aZV = new HashMap<C03795_adW, C03827_aeB>();
    private final Map<C03795_adW, C03828_aeC> aZW = new ConcurrentHashMap<C03795_adW, C03828_aeC>();
    private final List<C03828_aeC> aZX = new ArrayList<C03828_aeC>();
    private final List<CompletableFuture<Void>> aZY = new ArrayList<CompletableFuture<Void>>();
    private final boolean aZG;
    private final AtomicBoolean aZZ = new AtomicBoolean(false);
    private final C03826_aeA baa = new C03826_aeA();
    private C06416_g aZw;
    private C03875_aex bab;
    private volatile boolean bac;
    private Vector3dc bad;
    private int renderDistance;

    public C03829_aeD(C03833_aeH c03833_aeH, C03794_adV c03794_adV, boolean bl) {
        this.aXw = c03833_aeH;
        this.distantHorizons = c03794_adV;
        this.aZS = new C03832_aeG(this, c03833_aeH);
        this.aZT = new C03870_aes(this, c03833_aeH);
        this.aZG = bl;
    }

    public void KO() {
        if (C05125_db.minecraft.kA() == null || C05125_db.minecraft.UQ() == null || !C05125_db.minecraft.Vu()) {
            return;
        }
        if (!this.bac) {
            this.bac = true;
            C03793_adU.aXk.execute(() -> {
                try {
                    this.avF();
                }
                catch (Exception exception) {
                    LOGGER.throwing((Throwable)exception);
                }
                finally {
                    this.bac = false;
                }
            });
        }
        Vector3d vector3d = C05125_db.minecraft.UQ().Zq();
        this.aZX.sort(Comparator.comparingDouble(arg_0 -> C03829_aeD.a((Vector3dc)vector3d, arg_0)));
    }

    public void a(C05162_eL c05162_eL) {
        C05125_db.jp.b(() -> {
            C03795_adW c03795_adW = C03795_adW.bh(c05162_eL.kx().getX(), c05162_eL.kx().getZ());
            this.aXw.aa(C05125_db.minecraft.kA().anj().getId(), c03795_adW.auU(), c03795_adW.auV());
        }, 25L);
    }

    private void avF() {
        int n = this.auI();
        Vector3d vector3d = C05125_db.minecraft.UQ().Zq();
        this.renderDistance = n;
        this.bad = vector3d;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<C03795_adW, C03827_aeB> entry : this.aZV.entrySet()) {
            if (!(entry.getKey().c((Vector3dc)vector3d) > (double)(n * n * 16 * 16))) continue;
            arrayList.add(entry.getKey());
        }
        for (Map.Entry<C03795_adW, C03827_aeB> entry : arrayList) {
            this.aZU.remove(entry);
            C03827_aeB c03827_aeB = this.aZV.remove(entry);
            C03795_adW c03795_adW = ((C03795_adW)((Object)entry)).es(8);
            C03828_aeC c03828_aeC = this.aZW.get(c03795_adW);
            if (c03828_aeC == null) continue;
            C05125_db.jp.m(() -> {
                c03827_aeB.delete();
                c03828_aeC.c(c03827_aeB);
                if (c03828_aeC.avC()) {
                    this.aZX.remove(c03828_aeC);
                    this.aZW.remove(c03795_adW);
                }
            });
        }
        this.aZS.d((Vector3dc)vector3d);
        this.aZT.d((Vector3dc)vector3d);
        long l = System.currentTimeMillis();
        while (System.currentTimeMillis() - l < 1000L) {
            if (this.isShuttingDown()) {
                return;
            }
            this.aZS.avc();
            this.aZT.avc();
            try {
                Thread.sleep(50L);
            }
            catch (InterruptedException interruptedException) {
                throw new RuntimeException(interruptedException);
            }
        }
        int n2 = (int)(vector3d.x() / 64.0);
        int n3 = (int)(vector3d.z() / 64.0);
        int n4 = n / 4;
        double d2 = Double.MAX_VALUE;
        for (int i = -n4 + n2; i < n4 + n2; ++i) {
            for (int j = -n4 + n3; j < n4 + n3; ++j) {
                double d3;
                C03795_adW c03795_adW = C03795_adW.bg(i * 4, j * 4);
                if (c03795_adW.c((Vector3dc)vector3d) > (double)(n * n * 16 * 16)) {
                    double d4 = c03795_adW.c((Vector3dc)vector3d);
                    d2 = Math.min(d2, d4);
                    continue;
                }
                C03827_aeB c03827_aeB = this.aZV.get(c03795_adW);
                if (c03827_aeB == null) {
                    d3 = c03795_adW.c((Vector3dc)vector3d);
                    d2 = Math.min(d2, d3);
                    continue;
                }
                if (c03827_aeB.getScale() != 0 && c03827_aeB.avx() != null) continue;
                d3 = c03795_adW.c((Vector3dc)vector3d);
                d2 = Math.min(d2, d3);
            }
        }
        double d5 = Math.sqrt(d2) - 48.0;
        C05125_db.jp.m(() -> this.a(d5, (Vector3dc)vector3d));
    }

    private int auI() {
        return this.distantHorizons.auI();
    }

    public void b(C03874_aew c03874_aew) {
        int n;
        boolean bl;
        if (this.isShuttingDown()) {
            return;
        }
        C06416_g c06416_g = this.Nr();
        GL30.glBindVertexArray((int)c06416_g.MC());
        GL15.glBindBuffer((int)34962, (int)c06416_g.Mx());
        for (C03828_aeC c03828_aeC : this.aZX) {
            if (!c03828_aeC.b(c06416_g)) continue;
            this.bab = null;
        }
        C03875_aex c03875_aex = C03875_aex.avm();
        boolean bl2 = bl = C03794_adV.auM() && c03875_aex.a(this.bab);
        if (!bl) {
            this.bab = c03875_aex;
        }
        C02500_Wk.aLK.setup();
        this.baa.eO(bl);
        this.baa.eP(this.aZG);
        GL30.glBindVertexArray((int)c06416_g.MC());
        GL15.glBindBuffer((int)34962, (int)c06416_g.Mx());
        if (!this.baa.auK()) {
            int n2 = this.aZX.stream().mapToInt(C03828_aeC::avr).max().orElse(0);
            Pair<Integer, Integer> pair = C05125_db.jh.dc(n2);
            GL15.glBindBuffer((int)34963, (int)((Integer)pair.getA()));
            n = (Integer)pair.getB();
        } else {
            n = 0;
        }
        if (!bl) {
            Vector3dc vector3dc = C05125_db.ja.aff();
            for (C03828_aeC c03828_aeC : this.aZX) {
                c03828_aeC.a(this.baa.c(c03828_aeC.avD()), vector3dc);
            }
            this.baa.avv();
        }
        GL30.glBindVertexArray((int)c06416_g.MC());
        GL15.glBindBuffer((int)34962, (int)c06416_g.Mx());
        C02500_Wk.aLN.setup();
        this.baa.a(n, c03874_aew);
        C02500_Wk.aLN.clear();
        C02500_Wk.aLM.setup();
        this.baa.b(n, c03874_aew);
        C02500_Wk.aLM.clear();
        GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
        C02500_Wk.aLK.clear();
    }

    private C06416_g Nr() {
        if (this.aZw == null) {
            this.aZw = new C06416_g("distanthorizons-vertex", 200000000L, () -> {
                this.bab = null;
                ++aZR;
                int n = this.aZG ? 17 : 10;
                GL20.glEnableVertexAttribArray((int)0);
                GL30.glVertexAttribIPointer((int)0, (int)3, (int)5122, (int)n, (long)3L);
                GL20.glEnableVertexAttribArray((int)1);
                GL20.glVertexAttribPointer((int)1, (int)3, (int)5121, (boolean)true, (int)n, (long)0L);
                GL20.glEnableVertexAttribArray((int)2);
                GL30.glVertexAttribIPointer((int)2, (int)1, (int)5120, (int)n, (long)9L);
                if (this.aZG) {
                    GL33.glVertexAttribDivisor((int)0, (int)1);
                    GL33.glVertexAttribDivisor((int)1, (int)1);
                    GL20.glEnableVertexAttribArray((int)2);
                    GL30.glVertexAttribIPointer((int)2, (int)4, (int)5120, (int)n, (long)20L);
                    GL33.glVertexAttribDivisor((int)2, (int)1);
                }
            });
        }
        return this.aZw;
    }

    public boolean isShuttingDown() {
        return this.aZZ.get();
    }

    public void delete() {
        this.aZZ.set(true);
        for (C03828_aeC c03828_aeC : this.aZX) {
            c03828_aeC.delete();
        }
        this.bab = null;
        this.aZX.clear();
        this.aZU.clear();
        this.aZV.clear();
        this.aZW.clear();
        if (this.aZw != null) {
            this.aZw.delete();
            this.aZw = null;
        }
        this.baa.delete();
    }

    public C03827_aeB e(C03795_adW c03795_adW2) {
        C03796_adX c03796_adX = this.aZU.computeIfAbsent(c03795_adW2, C03796_adX::new);
        return this.aZV.computeIfAbsent(c03795_adW2, c03795_adW -> {
            C03795_adW c03795_adW3 = c03795_adW.es(8);
            C03795_adW c03795_adW4 = c03795_adW3.es(63);
            C03828_aeC c03828_aeC = this.aZW.computeIfAbsent(c03795_adW3, c03795_adW2 -> {
                C03828_aeC c03828_aeC = new C03828_aeC(c03795_adW4);
                C05125_db.jp.m(() -> this.aZX.add(c03828_aeC));
                return c03828_aeC;
            });
            C03827_aeB c03827_aeB = new C03827_aeB(c03796_adX, c03795_adW4);
            C05125_db.jp.m(() -> c03828_aeC.b(c03827_aeB));
            return c03827_aeB;
        });
    }

    public void d(Consumer<C03827_aeB> consumer) {
        int n = (int)(this.bad.x() / 64.0);
        int n2 = (int)(this.bad.z() / 64.0);
        int n3 = this.renderDistance / 4;
        for (int i = -n3 + n; i < n3 + n; ++i) {
            for (int j = -n3 + n2; j < n3 + n2; ++j) {
                C03795_adW c03795_adW = C03795_adW.bg(i * 4, j * 4);
                if (c03795_adW.c(this.bad) > (double)(this.renderDistance * this.renderDistance * 16 * 16)) continue;
                consumer.accept(this.e(c03795_adW));
            }
        }
    }

    public boolean auK() {
        return this.aZG;
    }

    private /* synthetic */ void a(double d2, Vector3dc vector3dc) {
        this.distantHorizons.aXz.d(Math.min((double)C03794_adV.aeg(), d2), 0L);
        this.distantHorizons.aXz.d(d2, 500L);
        this.distantHorizons.aXy = new Vector2d(vector3dc.x(), vector3dc.z());
    }

    private static /* synthetic */ double a(Vector3dc vector3dc, C03828_aeC c03828_aeC) {
        return c03828_aeC.f(vector3dc);
    }
}


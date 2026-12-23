/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 */
package net.badlion.a;

import com.google.common.collect.Lists;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Matcher;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02373_UP;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04051_aiN;
import net.badlion.a.C04053_aiP;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04171_akb;
import net.badlion.a.C04188_aks;
import net.badlion.a.C04238_alp;
import net.badlion.a.C05125_db;
import net.badlion.a.C05172_eV;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05227_fX;
import net.badlion.a.C05228_fY;
import net.badlion.clientcommon.mods.render.C06738_cJ;
import net.badlion.clientcommon.util.C07034_ci;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public class C04563_arw
extends C04054_aiQ {
    private static final C02797_aCO bTw = new C02797_aCO(-16711936);
    private static final C02797_aCO bTx = new C02797_aCO(-1442775296);
    private static final Vector3ic bTy = new Vector3i(-101, 70, 14);
    private static final Vector3ic bTz = new Vector3i(-98, 70, 24);
    private static final Vector3ic bTA = new Vector3i(-98, 73, 32);
    private static final double bTB = bTy.distanceSquared(bTz);
    private static final double bTC = bTy.distanceSquared(bTA);
    private static final List<Vector3ic> bTD = Lists.newArrayList((Object[])new Vector3ic[]{new Vector3i(-96, 76, 31), new Vector3i(-99, 77, 32), new Vector3i(-102, 75, 32), new Vector3i(-106, 77, 31), new Vector3i(-109, 75, 30), new Vector3i(-112, 76, 28), new Vector3i(-115, 77, 25), new Vector3i(-117, 76, 22), new Vector3i(-118, 76, 19), new Vector3i(-119, 75, 15), new Vector3i(-119, 77, 12), new Vector3i(-118, 76, 9)});
    private final transient List<N05789_a> bTE = new ArrayList<N05789_a>();
    private final transient Set<UUID> bTF = new HashSet<UUID>();
    private transient boolean bTe = false;
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean enabled = new MutableBoolean(true);
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean accountPing = new MutableBoolean(true);
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean makeZombiesInvis = new MutableBoolean(false);
    @C04045_aiH
    private final transient C04170_aka.N05315_a bTk = new C04170_aka.N05315_a().aHX().hq("[NPC] Carnival Cowboy: Good luck, pal!").a((C04171_akb c04171_akb, Matcher matcher) -> {
        this.bTe = true;
    });
    @C04045_aiH
    private final transient C04170_aka.N05315_a bTl = new C04170_aka.N05315_a().aHX().hq("                             Zombie Shootout").a((C04171_akb c04171_akb, Matcher matcher) -> this.e(null));

    public C04563_arw() {
        super(C04053_aiP.EVENTS);
    }

    @Override
    public C02584_YO<?, ?> B(Runnable runnable) {
        return new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Carnival Zombie Shootout Helpers", new Object[0]), this.enabled), this.aDW(), runnable).b(this.enabled.isTrue(), new C02657_Zi(C01883_LC.b("Account Ping", new Object[0]), this.accountPing), new C02657_Zi(C01883_LC.b("Make Zombies Invisible", new Object[0]), this.makeZombiesInvis));
    }

    @C04045_aiH
    private void e(C05227_fX c05227_fX) {
        if (!this.bTe) {
            return;
        }
        this.bTe = false;
        this.bTE.clear();
    }

    @C04045_aiH
    private void d(C05172_eV c05172_eV) {
        if (!this.bTe) {
            return;
        }
        C02367_UJ c02367_UJ = c05172_eV.kw();
        if (!c02367_UJ.Xj() || !(c02367_UJ instanceof C02373_UP)) {
            return;
        }
        double d2 = c02367_UJ.a(bTy);
        if (d2 > bTC || d2 < bTB) {
            return;
        }
        this.bTF.add(c02367_UJ.WM());
        this.bTE.add(new N05789_a((C02373_UP)c02367_UJ));
    }

    @C04045_aiH
    private void f(C05223_fT c05223_fT) {
        if (!this.bTe) {
            return;
        }
        this.bTE.forEach(n05789_a -> n05789_a.ge(this.accountPing.isTrue()));
    }

    @C04045_aiH
    private void d(C05228_fY c05228_fY) {
        Object object;
        if (!this.bTe) {
            return;
        }
        for (Vector3ic object2 : bTD) {
            object = C05125_db.minecraft.kA().k(C05125_db.minecraft.Vs().T(object2.x(), object2.y(), object2.z()));
            if (object.alX().alV().orElse(null) != C02382_UY.LIT_REDSTONE_LAMP) continue;
            C07034_ci.a(object2, bTx, true, true, c05228_fY.lY());
            C07034_ci.a(object2, bTw, 3.0f, false, false, c05228_fY.lY());
        }
        Iterator<Object> iterator = this.bTE.iterator();
        while (iterator.hasNext()) {
            N05789_a n05789_a = (N05789_a)iterator.next();
            if (n05789_a.isDead()) {
                iterator.remove();
                this.bTF.remove(n05789_a.aLy());
                continue;
            }
            object = n05789_a.getColor();
            if (object == null) continue;
            double d2 = n05789_a.getX();
            double d3 = n05789_a.getY();
            double d4 = n05789_a.lg();
            double d5 = n05789_a.XH() ? 0.3 : 0.6;
            double d6 = n05789_a.XH() ? 0.975 : 1.95;
            C07034_ci.a(d2 - d5 / 2.0, d3, d4 - d5 / 2.0, d5, d6, d5, ((C02797_aCO)object).brl().dL(0.4f), true, true, c05228_fY.lY());
            C07034_ci.a(d2 - d5 / 2.0, d3, d4 - d5 / 2.0, d5, d6, d5, (C02797_aCO)object, false, 2.0f, true, c05228_fY.lY());
        }
    }

    public boolean x(C02367_UJ c02367_UJ) {
        if (!this.bTe || !this.isEnabled() || this.makeZombiesInvis.isFalse()) {
            return false;
        }
        return this.bTF.contains(c02367_UJ.WM());
    }

    @Override
    public boolean isEnabled() {
        return this.enabled.isTrue() && super.isEnabled();
    }

    private static class N05789_a {
        private final C02373_UP bTG;
        private final Vector3d pos;
        private final Vector3d bTH;
        private final Deque<Vector3dc> bTI = new ArrayDeque<Vector3dc>(10);
        private long bTJ = System.currentTimeMillis();

        public N05789_a(C02373_UP c02373_UP) {
            this.bTG = c02373_UP;
            this.pos = new Vector3d(c02373_UP.Xy(), c02373_UP.Xz(), c02373_UP.XA());
            this.bTH = new Vector3d(c02373_UP.lO(), c02373_UP.lP(), c02373_UP.lQ());
        }

        public void ge(boolean bl) {
            double d2 = C06738_cJ.bgp() + 200;
            if (!bl) {
                d2 = 0.0;
            }
            this.pos.set(this.getX(), this.getY(), this.lg());
            Vector3d vector3d = new Vector3d(this.bTG.lO() - this.bTG.Xy(), this.bTG.lP() - this.bTG.Xz(), this.bTG.lQ() - this.bTG.XA());
            this.bTI.addLast((Vector3dc)vector3d);
            if (this.bTI.size() > 10) {
                this.bTI.removeFirst();
            }
            Vector3d vector3d2 = new Vector3d();
            this.bTI.forEach(arg_0 -> ((Vector3d)vector3d2).add(arg_0));
            vector3d2.div((double)this.bTI.size());
            this.bTH.set(this.bTG.lO() + vector3d2.x() * d2 / 50.0, this.bTG.lP() + vector3d2.y() * d2 / 50.0, this.bTG.lQ() + vector3d2.z() * d2 / 50.0);
            this.bTJ = System.currentTimeMillis();
        }

        public double getX() {
            long l = System.currentTimeMillis();
            float f2 = C02524_XH.v((float)(l - this.bTJ) / 50.0f, 0.0f, 1.0f);
            return this.pos.x() * (double)(1.0f - f2) + this.bTH.x() * (double)f2;
        }

        public double getY() {
            long l = System.currentTimeMillis();
            float f2 = C02524_XH.v((float)(l - this.bTJ) / 50.0f, 0.0f, 1.0f);
            return this.pos.y() * (double)(1.0f - f2) + this.bTH.y() * (double)f2;
        }

        public double lg() {
            long l = System.currentTimeMillis();
            float f2 = C02524_XH.v((float)(l - this.bTJ) / 50.0f, 0.0f, 1.0f);
            return this.pos.z() * (double)(1.0f - f2) + this.bTH.z() * (double)f2;
        }

        public boolean isDead() {
            return this.bTG.isDead();
        }

        public C02797_aCO getColor() {
            C02444_Vh c02444_Vh = this.bTG.cI(4);
            if (c02444_Vh.isEmpty() || c02444_Vh.kC() == null) {
                return null;
            }
            C02449_Vm c02449_Vm = c02444_Vh.kC().aaC().orElse(null);
            if (c02449_Vm == null) {
                return null;
            }
            switch (c02449_Vm) {
                case DIAMOND_HELMET: {
                    return C04188_aks.N05335_a.DIAMOND.getColor();
                }
                case GOLDEN_HELMET: {
                    return C04188_aks.N05335_a.GOLD.getColor();
                }
                case IRON_HELMET: {
                    return C04188_aks.N05335_a.IRON.getColor();
                }
                case LEATHER_HELMET: {
                    return C04188_aks.N05335_a.WOOD.getColor();
                }
            }
            return null;
        }

        public boolean XH() {
            return this.bTG.XH();
        }

        public UUID aLy() {
            return this.bTG.WM();
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import java.util.Optional;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02426_VP;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04051_aiN;
import net.badlion.a.C04053_aiP;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04238_alp;
import net.badlion.a.C04569_asB;
import net.badlion.a.C05125_db;
import net.badlion.a.C05254_fy;
import net.badlion.a.C05283_ga;
import net.badlion.clientcommon.util.C07064_p;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class C04272_amW
extends C04054_aiQ {
    private static final Vector3f bzi = new Vector3f();
    private static final Vector3f bzj = new Vector3f();
    private static final Vector3f bzk = new Vector3f();
    private static final Vector3f bzl = new Vector3f();
    public static final Vector3f bzm = new Vector3f();
    private final transient C07064_p bzn = new C07064_p(1.0, C07064_p.N08660_a.SIN_OUT);
    private final transient Vector3f bzo = new Vector3f();
    private final transient Vector3f bzp = new Vector3f();
    private transient int bzq = 0;
    private transient long bzr = 0L;
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean enabled = new MutableBoolean(false);
    @C02746_aBQ
    @C04051_aiN
    private MutableDouble animationTime = new MutableDouble(100.0);
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean smoothAote = new MutableBoolean(true);
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean smoothHyperion = new MutableBoolean(true);
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean smoothEtherwarp = new MutableBoolean(true);

    public C04272_amW() {
        super(C04053_aiP.ITEMS_INVENTORY);
    }

    @Override
    public C02584_YO<?, ?> B(Runnable runnable) {
        return new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Smooth AOTE/AOTV", new Object[0]), this.enabled, mutableBoolean -> runnable.run()), this.aDW(), runnable).b(this.enabled.isTrue(), new C02657_Zi(C01883_LC.b("Smooth Aspect Of The End Teleportation", new Object[0]), this.smoothAote), new C02657_Zi(C01883_LC.b("Smooth Necron Blade Teleportation", new Object[0]), this.smoothHyperion), new C02657_Zi(C01883_LC.b("Smooth Etherwarp Teleportation", new Object[0]), this.smoothEtherwarp), new C02661_Zm(C01883_LC.b("Animation Time", new Object[0]), this.animationTime, 0.0f, 500.0f, 50.0f));
    }

    public void aOD() {
        if (!this.isEnabled()) {
            return;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null || c02374_UQ.YL().isEmpty()) {
            return;
        }
        boolean bl = C04272_amW.Q(c02374_UQ.YL());
        boolean bl2 = C04272_amW.R(c02374_UQ.YL());
        boolean bl3 = C04272_amW.S(c02374_UQ.YL());
        if (c02374_UQ.lL() && bl3 && this.smoothEtherwarp.isFalse()) {
            return;
        }
        if ((!c02374_UQ.lL() || !bl3) && bl && this.smoothAote.isFalse()) {
            return;
        }
        if (bl2 && this.smoothHyperion.isFalse()) {
            return;
        }
        if (!(bl || bl2 || bl3 && c02374_UQ.lL())) {
            return;
        }
        ++this.bzq;
        this.bzr = System.currentTimeMillis();
    }

    @C04045_aiH
    private void a(C05254_fy c05254_fy) {
        if (!c05254_fy.kw().lb() || this.bzq <= 0) {
            return;
        }
        if (System.currentTimeMillis() - this.bzr > 1000L) {
            this.bzq = 0;
            return;
        }
        --this.bzq;
        this.bzn.a(0.0, 1.0, (long)this.animationTime.getValue().doubleValue());
        this.bzp.set((Vector3fc)this.bzo);
    }

    @C04049_aiL(aDS=true, aDU=10)
    private void NL() {
        if (this.isEnabled()) {
            return;
        }
        bzi.set(0.0f, 0.0f, 0.0f);
    }

    @C04045_aiH
    private void a(C05283_ga c05283_ga) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        this.bzo.set((float)c02374_UQ.Xy(), (float)c02374_UQ.Xz(), (float)c02374_UQ.XA()).sub(C04272_amW.aOE());
        float f2 = C05125_db.minecraft.US().akf();
        Vector3f vector3f = bzj.set((float)c02374_UQ.bV(f2), (float)c02374_UQ.bW(f2), (float)c02374_UQ.bX(f2));
        float f3 = (float)this.bzn.getValue();
        Vector3f vector3f2 = this.bzp.mul(1.0f - f3, bzk);
        Vector3f vector3f3 = vector3f.mul(f3, bzl);
        vector3f.sub((Vector3fc)vector3f3.add((Vector3fc)vector3f2), bzi);
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && this.enabled.isTrue();
    }

    public static Vector3fc aOE() {
        return bzi;
    }

    private static boolean Q(C02444_Vh c02444_Vh) {
        String string = C04569_asB.ad(c02444_Vh);
        return "ASPECT_OF_THE_END".equals(string) || "ASPECT_OF_THE_VOID".equals(string);
    }

    private static boolean R(C02444_Vh c02444_Vh) {
        Optional<C02425_VO> optional = c02444_Vh.aaP();
        if (!optional.isPresent()) {
            return false;
        }
        C02425_VO c02425_VO = optional.get();
        C02426_VP c02426_VP = c02425_VO.em("ability_scroll");
        return c02426_VP != null && !c02426_VP.cZ(2).isEmpty();
    }

    private static boolean S(C02444_Vh c02444_Vh) {
        Optional<C02425_VO> optional = c02444_Vh.aaP();
        if (!optional.isPresent()) {
            return false;
        }
        C02425_VO c02425_VO = optional.get();
        return c02425_VO.ek("ethermerge") == 1;
    }
}


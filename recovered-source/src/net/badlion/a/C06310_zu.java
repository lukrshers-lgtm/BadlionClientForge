/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.annotations.VisibleForTesting
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.annotations.VisibleForTesting;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01787_JM;
import net.badlion.a.C01796_JV;
import net.badlion.a.C01798_JX;
import net.badlion.a.C01799_JY;
import net.badlion.a.C01800_JZ;
import net.badlion.a.C01803_Jc;
import net.badlion.a.C01807_Jg;
import net.badlion.a.C01809_Ji;
import net.badlion.a.C01854_Ka;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01857_Kd;
import net.badlion.a.C01860_Kg;
import net.badlion.a.C01863_Kj;
import net.badlion.a.C01864_Kk;
import net.badlion.a.C01865_Kl;
import net.badlion.a.C01868_Ko;
import net.badlion.a.C01870_Kq;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05102_dE;
import net.badlion.a.C05125_db;
import net.badlion.a.C05263_gG;
import net.badlion.a.C05264_gH;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05269_gM;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06232_yV;
import net.badlion.a.C06239_yc;
import net.badlion.a.C06312_zw;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06956_ap;
import net.badlion.clientcommon.util.C07028_cc;
import net.badlion.clientcommon.util.C07040_co;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class C06310_zu<T extends C06310_zu<?>>
extends C05264_gH<T>
implements C01857_Kd {
    private static final Logger LOGGER = LogManager.getLogger(C06310_zu.class);
    public static boolean VT = true;
    private String VU;
    protected C06223_yM Hv;
    protected C06310_zu<?> VV;
    protected boolean VW;
    protected boolean VX;
    protected List<C06310_zu<?>> children = new ArrayList();
    protected Set<C01856_Kc> registeredEvents = EnumSet.noneOf(C01856_Kc.class);
    protected Set<C01856_Kc> VY = EnumSet.noneOf(C01856_Kc.class);
    protected boolean hidden;
    protected C06312_zw VZ;
    protected boolean Wa = false;
    private boolean Wb = true;
    private C07040_co<Boolean> Wc;
    public C01854_Ka Wd;
    protected C01854_Ka We;
    private boolean tH;
    public boolean tO;
    protected int Wf = 0;
    protected boolean Wg = true;
    protected final List<C06232_yV> Wh = new ArrayList<C06232_yV>();
    protected boolean Wi;
    protected boolean Wj;
    protected boolean Wk = false;
    protected C01803_Jc dd = null;

    public void init() {
        this.Br();
        C05269_gM<?> c05269_gM = this.nv();
        this.c(c05269_gM);
        this.AR();
        if (this.VZ != null) {
            this.VZ.a(this);
            C01863_Kj c01863_Kj = this.VZ.nk();
            C01863_Kj c01863_Kj2 = this.VZ.nl();
            boolean bl = false;
            if (!(c01863_Kj instanceof C01868_Ko)) {
                this.VZ.K(1.0f);
                bl = true;
            }
            if (!(c01863_Kj2 instanceof C01868_Ko)) {
                this.VZ.L(1.0f);
                bl = true;
            }
            if (bl) {
                this.VZ.nx();
            }
            this.VZ.init();
        } else {
            for (C06310_zu<?> c06310_zu : this.children) {
                c06310_zu.init();
            }
        }
    }

    @Override
    public void no() {
        this.Br();
        this.Wd = null;
        if (this.sW == C01800_JZ.UNINITIALIZED) {
            this.init();
        }
        switch (this.sW) {
            case READY: {
                this.AP();
                boolean bl = this.AO();
                if (!bl) break;
                this.setPositions();
                break;
            }
            case PARENT: {
                break;
            }
            case CHILD: {
                this.AP();
                this.AO();
                break;
            }
            case DONE: {
                if (this.VZ != null && this.VZ.ns() != C01800_JZ.DONE) {
                    this.VZ.AO();
                    this.VZ.setPositions();
                }
                this.AP();
            }
        }
    }

    private boolean AO() {
        if (this.VZ != null) {
            return this.VZ.AO();
        }
        return true;
    }

    private void AP() {
        for (C06310_zu<?> c06310_zu : this.getChildren()) {
            c06310_zu.AR();
            c06310_zu.no();
        }
    }

    @Override
    public void setPositions() {
        this.Br();
        super.setPositions();
        if (this.VZ != null) {
            if (this.sW == C01800_JZ.DONE) {
                this.VZ.setPositions();
            }
        } else {
            for (C06310_zu<?> c06310_zu : this.children) {
                c06310_zu.setPositions();
            }
        }
    }

    @Override
    public void a(C01800_JZ c01800_JZ) {
        if (c01800_JZ == C01800_JZ.DONE && this.VZ != null && this.VZ.ns() != C01800_JZ.DONE) {
            return;
        }
        if (c01800_JZ == C01800_JZ.DONE) {
            for (C06310_zu<?> c06310_zu : this.getChildren()) {
                if (c06310_zu.ns() != C01800_JZ.PARENT) continue;
                return;
            }
        }
        if (!(c01800_JZ != C01800_JZ.READY || this.nk().isInitialized() && this.nl().isInitialized())) {
            return;
        }
        super.a(c01800_JZ);
        if (this instanceof C06312_zw && this.sW == C01800_JZ.DONE) {
            this.VV.a(c01800_JZ);
        }
    }

    public boolean AQ() {
        if (this.sW != C01800_JZ.DONE) {
            return false;
        }
        for (C06310_zu<?> c06310_zu : this.getChildren()) {
            if (c06310_zu.AQ()) continue;
            return false;
        }
        return true;
    }

    public void d(Set<C06310_zu<?>> set) {
        this.Br();
        if (this.sW != C01800_JZ.DONE) {
            set.add(this);
        }
        if (this.VZ != null) {
            this.VZ.d(set);
        }
        for (C06310_zu<?> c06310_zu : this.children) {
            c06310_zu.d(set);
        }
    }

    public void invalidateSizes() {
        C01799_JY c01799_JY;
        this.Br();
        this.nk().invalidate();
        this.nl().invalidate();
        C05269_gM<?> c05269_gM = this.nv();
        C01798_JX c01798_JX = c05269_gM.nm();
        if (c01798_JX != null) {
            c01798_JX.invalidateSizes();
        }
        if ((c01799_JY = c05269_gM.nn()) != null) {
            c01799_JY.invalidateSizes();
        }
        if (this.VZ != null) {
            this.VZ.invalidateSizes();
        }
        this.a(C01800_JZ.UNINITIALIZED);
        for (C06310_zu<?> c06310_zu : this.children) {
            c06310_zu.invalidateSizes();
        }
    }

    public void AR() {
        C01863_Kj c01863_Kj;
        if (this.sW == C01800_JZ.DONE || this.sW == C01800_JZ.READY) {
            return;
        }
        C01863_Kj c01863_Kj2 = this.nk();
        if (!c01863_Kj2.isInitialized() && !(c01863_Kj2 instanceof C01864_Kk)) {
            if (c01863_Kj2.Kz() == C01865_Kl.STANDALONE || c01863_Kj2.Kz() == C01865_Kl.CHILDREN) {
                c01863_Kj2.a(this.VV, this.Bg(), this, C01863_Kj.N02659_a.WIDTH);
            } else if (c01863_Kj2.Kz() == C01865_Kl.PARENT) {
                c01863_Kj = this.Bg();
                if (c01863_Kj2 instanceof C01870_Kq && !((C01870_Kq)c01863_Kj2).isHorizontal()) {
                    c01863_Kj = this.Bh();
                }
                if (c01863_Kj != null && c01863_Kj.isInitialized()) {
                    c01863_Kj2.a(this.VV, this.Bg(), this, C01863_Kj.N02659_a.WIDTH);
                }
            }
        }
        if (c01863_Kj2.isInitialized()) {
            this.setWidth(c01863_Kj2.Ky());
        }
        if (!(c01863_Kj = this.nl()).isInitialized()) {
            if (c01863_Kj.Kz() == C01865_Kl.STANDALONE || c01863_Kj.Kz() == C01865_Kl.CHILDREN) {
                c01863_Kj.a(this.VV, this.Bh(), this, C01863_Kj.N02659_a.HEIGHT);
            } else if (c01863_Kj.Kz() == C01865_Kl.PARENT) {
                C01863_Kj c01863_Kj3 = this.Bh();
                if (c01863_Kj instanceof C01870_Kq && ((C01870_Kq)c01863_Kj).isHorizontal()) {
                    c01863_Kj3 = this.Bg();
                }
                if (c01863_Kj3 != null && c01863_Kj3.isInitialized()) {
                    c01863_Kj.a(this.VV, this.Bh(), this, C01863_Kj.N02659_a.HEIGHT);
                }
            }
        }
        if (c01863_Kj.isInitialized()) {
            this.x(c01863_Kj.Ky());
        }
        if (c01863_Kj2 instanceof C01864_Kk && c01863_Kj.isInitialized()) {
            c01863_Kj2.a(this.VV, this.Bg(), this, C01863_Kj.N02659_a.WIDTH);
            if (c01863_Kj2.isInitialized()) {
                this.setWidth(c01863_Kj2.Ky());
            }
        }
        if (c01863_Kj2.isInitialized() && c01863_Kj.isInitialized() || this instanceof C06312_zw) {
            this.a(C01800_JZ.READY);
        } else if (c01863_Kj2.Kz() == C01865_Kl.CHILDREN || c01863_Kj.Kz() == C01865_Kl.CHILDREN) {
            this.a(C01800_JZ.CHILD);
        } else if (c01863_Kj2.Kz() == C01865_Kl.FLEX || c01863_Kj.Kz() == C01865_Kl.FLEX) {
            this.a(C01800_JZ.PARENT);
        }
    }

    public void AS() {
        this.Br();
        if (this.sW == C01800_JZ.DONE || this.sW == C01800_JZ.READY) {
            C01863_Kj c01863_Kj = this.nk();
            C01863_Kj object = this.nl();
            if (c01863_Kj.Kz() == C01865_Kl.STANDALONE || object.Kz() == C01865_Kl.STANDALONE) {
                this.a(C01800_JZ.READY);
            } else if (c01863_Kj.Kz() == C01865_Kl.FLEX || object.Kz() == C01865_Kl.FLEX) {
                this.a(C01800_JZ.PARENT);
            } else if (c01863_Kj.Kz() == C01865_Kl.CHILDREN || object.Kz() == C01865_Kl.CHILDREN) {
                this.a(C01800_JZ.CHILD);
            } else if (c01863_Kj.Kz() == C01865_Kl.PARENT && object.Kz() == C01865_Kl.PARENT) {
                C06310_zu<?> c06310_zu = this.Bd();
                if (c06310_zu instanceof C06312_zw) {
                    c06310_zu = c06310_zu.Bd();
                }
                if (c06310_zu.ns() != C01800_JZ.READY) {
                    this.a(C01800_JZ.UNINITIALIZED);
                } else {
                    this.a(C01800_JZ.READY);
                }
            }
        }
        if (this.VZ != null) {
            this.VZ.AS();
        }
        for (C06310_zu c06310_zu : this.children) {
            c06310_zu.AS();
        }
    }

    public void w(float f2, float f3) {
        this.Br();
        this.x = this.sU + f2;
        this.y = this.sV + f3;
        if (this.VZ != null) {
            this.VZ.w(f2, f3);
        }
        if (this.tO) {
            return;
        }
        List<C06310_zu<?>> list = this.children;
        for (int i = 0; i < list.size(); ++i) {
            list.get(i).w(f2, f3);
        }
    }

    public void x(float f2, float f3) {
        this.Br();
        this.x += f2;
        this.y += f3;
        if (this.VZ != null) {
            this.VZ.x(f2, f3);
        }
        for (C06310_zu<?> c06310_zu : this.children) {
            c06310_zu.x(f2, f3);
        }
    }

    public void moveTo(float f2, float f3) {
        this.Br();
        float f4 = f2 - this.x;
        float f5 = f3 - this.y;
        this.x = f2;
        this.y = f3;
        if (this.VZ != null) {
            this.VZ.moveTo(f2, f3);
        }
        for (C06310_zu<?> c06310_zu : this.children) {
            c06310_zu.x(f4, f5);
        }
    }

    @Override
    public boolean a(C01856_Kc c01856_Kc) {
        if (this.tO) {
            return false;
        }
        if (this.Hv != null && this.Hv.zG() != null && this.Hv.zG().Dl() != null) {
            C06310_zu<?> c06310_zu = this.Hv.zG().Dl().BP();
            if (c06310_zu.equals(this)) {
                return true;
            }
            if (c06310_zu.z(this)) {
                return true;
            }
        }
        if (this.AZ() && !this.Wh.isEmpty() && c01856_Kc == C01856_Kc.RENDER) {
            this.Wj = true;
            for (C06232_yV c06232_yV : this.Wh) {
                if (c06232_yV.t(this) || !c06232_yV.r(this)) continue;
                c06232_yV.s(this);
            }
            this.Wj = false;
        }
        return !this.hidden;
    }

    @Override
    public void c(C01739_IR c01739_IR) {
        if (this.Wk) {
            C05265_gI.te.JO().cS(false);
            C05265_gI.te.JN().cS(false);
        }
        this.b(c01739_IR);
        this.We = null;
        if (this.Wd != null) {
            C07028_cc.V((int)this.Wd.x1, (int)this.Wd.y1, (int)(this.Wd.x2 - this.Wd.x1), (int)(this.Wd.y2 - this.Wd.y1));
            C05265_gI.td = this.Wd;
            this.tH = true;
            this.We = this.Wd;
        }
        if (this.dd != null) {
            C01787_JM.ano.a(this.dd.If());
            C01787_JM.ano.bf(this.dd.Ig());
            C01787_JM.ano.bg(this.dd.getRadius());
            C01787_JM.ano.r(this.x, this.y, this.width, this.height);
        }
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        if (this.Wc != null && this.Wc.get().booleanValue()) {
            C06920_aF.glTranslated(0.0, 0.0, 5.0);
            C05265_gI.tc += 5.0f;
            int n = 6;
            n = Math.round((float)n * C05125_db.getInstance().fu().hy().getScaleFactor());
            C05265_gI.b(this.x + this.width - (float)n, this.y - (float)n, (float)(n * 2), (float)(n * 2), (float)n, new C02797_aCO(-65536));
            C06920_aF.glTranslated(0.0, 0.0, -5.0);
            C05265_gI.tc -= 5.0f;
        }
    }

    @Override
    public void nO() {
        if (this.tH) {
            this.tH = false;
            C07028_cc.bCZ();
        }
        this.Wd = null;
        C05265_gI.td = null;
        if (this.Wk) {
            C05265_gI.te.JO().cS(true);
            C05265_gI.te.JN().cS(true);
        }
    }

    @Override
    public void J(boolean bl) {
    }

    @Override
    public void tick() {
    }

    @Override
    public boolean a(int n, int n2, int n3, C01857_Kd.N02652_a n02652_a) {
        return false;
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        return false;
    }

    @Override
    public boolean n(int n, int n2, int n3) {
        return false;
    }

    @Override
    public boolean aj(int n) {
        return false;
    }

    @Override
    public void G(int n, int n2) {
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        return false;
    }

    @Override
    public boolean d(char c2, int n) {
        return false;
    }

    @Override
    public boolean e(char c2, int n) {
        return false;
    }

    @Override
    public void o(int n, int n2, int n3) {
    }

    @Override
    public C05263_gG.N06624_a B(int n, int n2) {
        return null;
    }

    @Override
    public C06310_zu<?> nP() {
        return this;
    }

    @Override
    public boolean H(int n, int n2) {
        float f2 = this.width;
        if (this.nv().ol()) {
            f2 = this.VV.width;
        }
        boolean bl = C06956_ap.b(n, n2, (double)this.x, this.y, (double)f2, this.height);
        C01854_Ka c01854_Ka = this.We;
        if (c01854_Ka == null && this.VZ != null) {
            c01854_Ka = this.VZ.We;
        }
        if (this.Wg) {
            if (this.tO) {
                return false;
            }
            C06310_zu<?> c06310_zu = this.VV;
            while (c01854_Ka == null && c06310_zu != null && c06310_zu.Wg) {
                c01854_Ka = c06310_zu.We;
                c06310_zu = c06310_zu.VV;
            }
        }
        if (c01854_Ka != null) {
            bl &= C06956_ap.b(n, n2, (double)c01854_Ka.x1, c01854_Ka.y1, (double)(c01854_Ka.x2 - c01854_Ka.x1), c01854_Ka.y2 - c01854_Ka.y1);
        }
        return bl;
    }

    public void k(C06223_yM c06223_yM) {
        this.e(c06223_yM, false);
    }

    public void e(C06223_yM c06223_yM, boolean bl) {
        this.Br();
        if (this.VW) {
            return;
        }
        if (c06223_yM == null) {
            if (!bl || this.VV.Hv == null) {
                return;
            }
            c06223_yM = this.VV.Hv;
        }
        for (C01856_Kc object : this.registeredEvents) {
            if (!this.VY.isEmpty() && !this.VY.contains((Object)object)) continue;
            c06223_yM.a(this.Wf, object, this);
        }
        if (this.VZ != null) {
            this.VZ.e(c06223_yM, true);
        }
        for (C06310_zu c06310_zu : this.children) {
            c06310_zu.e(c06223_yM, true);
        }
        this.Hv = c06223_yM;
        this.VW = true;
        this.VX = bl;
    }

    public void rE() {
        this.an(false);
    }

    public void an(boolean bl) {
        this.Br();
        if (!this.VW) {
            return;
        }
        for (C01856_Kc object : this.registeredEvents) {
            if (bl && object == C01856_Kc.LOSE_FOCUS) {
                this.o(-1, -1, -1);
            }
            if (this.Hv == null) continue;
            this.Hv.b(this.Wf, object, this);
        }
        if (this.VZ != null) {
            this.VZ.an(true);
        }
        for (C06310_zu c06310_zu : this.children) {
            c06310_zu.an(true);
        }
        this.VW = false;
        this.VX = bl;
    }

    public boolean AT() {
        return this.VX;
    }

    protected final void c(C01856_Kc c01856_Kc) {
        this.registeredEvents.add(c01856_Kc);
    }

    protected final void a(C01856_Kc ... c01856_KcArray) {
        for (C01856_Kc c01856_Kc : c01856_KcArray) {
            this.c(c01856_Kc);
        }
    }

    public void AU() {
        this.Br();
        if (this.Hv == null) {
            return;
        }
        for (C01856_Kc object : this.registeredEvents) {
            this.Hv.b(this.Wf, object, this);
        }
        for (C01856_Kc c01856_Kc : this.registeredEvents) {
            if (!this.VY.isEmpty() && !this.VY.contains((Object)c01856_Kc)) continue;
            this.Hv.a(this.Wf, c01856_Kc, this);
        }
        if (this.VZ != null) {
            this.VZ.AU();
        }
        for (C06310_zu c06310_zu : this.children) {
            c06310_zu.AU();
        }
    }

    public T b(C01856_Kc ... c01856_KcArray) {
        this.Br();
        this.VY.addAll(Arrays.asList(c01856_KcArray));
        if (this.VZ != null) {
            this.VZ.b(c01856_KcArray);
        }
        for (C06310_zu<?> c06310_zu : this.children) {
            c06310_zu.b(c01856_KcArray);
        }
        return (T)this;
    }

    public T AV() {
        this.Br();
        this.VY.clear();
        if (this.VZ != null) {
            this.VZ.AV();
        }
        for (C06310_zu<?> c06310_zu : this.children) {
            c06310_zu.AV();
        }
        return (T)this;
    }

    public final Set<C01856_Kc> AW() {
        return this.registeredEvents;
    }

    public boolean isHidden() {
        return this.hidden;
    }

    public T bj(boolean bl) {
        return this.f(bl, true);
    }

    public T f(boolean bl, boolean bl2) {
        this.Br();
        if (this.hidden == bl) {
            return (T)this;
        }
        this.hidden = bl;
        if (this.Hv != null && !this.Hv.isClosed()) {
            this.J(!bl);
        }
        if (bl2) {
            if (this.VZ != null) {
                this.VZ.bj(bl);
            }
            for (C06310_zu<?> c06310_zu : this.children) {
                if (!c06310_zu.Bo()) continue;
                c06310_zu.bj(bl);
            }
        }
        return (T)this;
    }

    public boolean AX() {
        return this.tO;
    }

    public T c(C06232_yV c06232_yV) {
        this.Wh.add(c06232_yV);
        return (T)this;
    }

    public T AY() {
        for (C06232_yV c06232_yV : this.Wh) {
            c06232_yV.start();
        }
        return (T)this;
    }

    public T bk(boolean bl) {
        this.Wi = bl;
        return (T)this;
    }

    public boolean AZ() {
        C05102_dE c05102_dE = C05125_db.getInstance().fu();
        return !this.Wi && c05102_dE.hK().isTrue();
    }

    public T a(C06312_zw.N07717_c n07717_c, C06312_zw.N07718_d n07718_d, C06312_zw.N07718_d n07718_d2) {
        return this.a(C06312_zw.N07716_b.ROW, n07717_c, n07718_d, n07718_d2);
    }

    public T a(C06312_zw.N07716_b n07716_b, C06312_zw.N07717_c n07717_c, C06312_zw.N07718_d n07718_d, C06312_zw.N07718_d n07718_d2) {
        this.a(new C01796_JV(n07716_b, n07717_c, n07718_d, n07718_d2));
        this.sZ = true;
        this.Bb();
        this.sZ = true;
        return (T)this;
    }

    public T bT(String string) {
        super.an(string);
        this.Bb();
        this.sZ = true;
        return (T)this;
    }

    public T c(String ... stringArray) {
        super.b(stringArray);
        this.Bb();
        this.sZ = true;
        return (T)this;
    }

    public T bU(String string) {
        super.ao(string);
        this.Bb();
        this.sZ = true;
        return (T)this;
    }

    public T Ba() {
        super.nw();
        this.Bb();
        this.sZ = true;
        return (T)this;
    }

    public T Bb() {
        this.Br();
        C05269_gM<?> c05269_gM = this.nv();
        C01796_JV c01796_JV = c05269_gM.nT();
        if (c01796_JV != null) {
            if (this.VZ == null) {
                this.VZ = (C06312_zw)((C06312_zw)((C06312_zw)new C06312_zw(c01796_JV).a(this)).bj(this.hidden)).o(1.0f, 1.0f);
                this.VZ.w(this);
            } else {
                this.VZ.b(c01796_JV);
            }
            if (this.children.size() != 0) {
                this.VZ.l(this.children);
                this.children.clear();
            }
        } else if (!this.Wa && this.VZ != null) {
            if (this.VZ.getChildren().size() > 0) {
                this.l(new ArrayList(this.VZ.getChildren()));
            }
            this.VZ = null;
        }
        return (T)this;
    }

    public T c(C01863_Kj c01863_Kj, C01863_Kj c01863_Kj2, C01863_Kj c01863_Kj3, C01863_Kj c01863_Kj4) {
        super.a(c01863_Kj, c01863_Kj2, c01863_Kj3, c01863_Kj4);
        this.Bb();
        return (T)this;
    }

    @Override
    protected void b(C01739_IR c01739_IR) {
        super.b(c01739_IR);
        this.c(this.nv());
    }

    public T Bc() {
        return this.bl(true);
    }

    public T bl(boolean bl) {
        this.Wb = bl;
        return (T)this;
    }

    public C06310_zu<?> Bd() {
        return this.VV;
    }

    public void w(C06310_zu<?> c06310_zu) {
        this.VV = c06310_zu;
        if (this.Wb) {
            this.a((C05264_gH<?>)this.VV);
        }
        if (c06310_zu.tO && !this.tO) {
            this.nR();
        }
    }

    public float Be() {
        if (this.VV == null) {
            return 0.0f;
        }
        return this.VV.getWidth();
    }

    public float Bf() {
        if (this.VV == null) {
            return 0.0f;
        }
        return this.VV.getHeight();
    }

    @VisibleForTesting
    public C01863_Kj Bg() {
        if (this.VV == null) {
            return null;
        }
        if (this.VV instanceof C06312_zw) {
            return this.VV.Bg();
        }
        return this.VV.nk();
    }

    @VisibleForTesting
    public C01863_Kj Bh() {
        if (this.VV == null) {
            return null;
        }
        if (this.VV instanceof C06312_zw) {
            return this.VV.Bh();
        }
        return this.VV.nl();
    }

    public T x(C06310_zu<?> c06310_zu) {
        this.Br();
        if (this.VZ != null) {
            this.VZ.x(c06310_zu);
        } else {
            this.children.remove(c06310_zu);
        }
        return (T)this;
    }

    public T Bi() {
        this.Br();
        this.getChildren().clear();
        return (T)this;
    }

    public T y(C06310_zu<?> c06310_zu) {
        this.Br();
        if (c06310_zu != null) {
            if (c06310_zu.getLayer() == 0) {
                c06310_zu.aH(this.Wf);
            }
            if (this.VZ != null) {
                this.VZ.y(c06310_zu);
            } else {
                c06310_zu.w(this);
                this.children.add(c06310_zu);
            }
        }
        return (T)this;
    }

    public T a(int n, C06310_zu<?> c06310_zu) {
        this.Br();
        if (c06310_zu != null) {
            if (c06310_zu.getLayer() == 0) {
                c06310_zu.aH(this.Wf);
            }
            if (this.VZ != null) {
                this.VZ.a(n, c06310_zu);
            } else {
                c06310_zu.w(this);
                this.children.add(n, c06310_zu);
            }
        }
        return (T)this;
    }

    public T d(C06310_zu<?> ... c06310_zuArray) {
        if (c06310_zuArray == null) {
            return (T)this;
        }
        for (C06310_zu<?> c06310_zu : c06310_zuArray) {
            this.y(c06310_zu);
        }
        return (T)this;
    }

    public T l(Collection<? extends C06310_zu<?>> collection) {
        for (C06310_zu<?> c06310_zu : collection) {
            this.y(c06310_zu);
        }
        return (T)this;
    }

    public List<C06310_zu<?>> getChildren() {
        this.Br();
        if (this.VZ != null) {
            return this.VZ.getChildren();
        }
        return this.children;
    }

    public void f(float f2, float f3, float f4, float f5) {
        float f6;
        float f7;
        float f8;
        float f9;
        this.Br();
        if (this.VV != null && this.VV.tO) {
            return;
        }
        boolean bl = this.tO;
        this.tO = false;
        if (this.Hv != null && this.Hv.zG() != null && this.Hv.zG().Dl() != null && this.Hv.zG().Dl().BP().equals(this)) {
            return;
        }
        float f10 = Math.round(this.x);
        float f11 = Math.round(this.y);
        float f12 = Math.round(this.x + this.width);
        float f13 = Math.round(this.y + this.height);
        if ((f2 >= f12 || f4 <= f10 || f3 >= f13 || f5 <= f11) && !this.Bk()) {
            this.tO = this.Bo();
            if (!bl) {
                this.nR();
            }
            return;
        }
        if (f2 > f10 || f4 < f12 || f3 > f11 || f5 < f13) {
            this.Wd = new C01854_Ka(f2, f3, f4, f5);
        }
        if (this.Wd != null) {
            f9 = this.Wd.x1;
            f8 = this.Wd.y1;
            f7 = this.Wd.x2;
            f6 = this.Wd.y2;
        } else {
            f9 = f10;
            f8 = f11;
            f7 = f12;
            f6 = f13;
        }
        if (this.VZ != null) {
            this.VZ.f(f9, f8, f7, f6);
        }
        if (bl) {
            float f14 = this.x - this.sU;
            float f15 = this.y - this.sV;
            for (C06310_zu<?> c06310_zu : this.children) {
                c06310_zu.w(f14, f15);
            }
        }
        for (C06310_zu<?> c06310_zu : this.children) {
            c06310_zu.f(f9, f8, f7, f6);
        }
    }

    protected void nR() {
        this.tO = this.Bo();
        if (this.VZ != null) {
            this.VZ.nR();
        } else {
            for (C06310_zu<?> c06310_zu : this.children) {
                c06310_zu.nR();
            }
        }
    }

    public void nL() {
        this.Br();
        this.tO = false;
        this.Wd = null;
        if (this.VZ != null) {
            this.VZ.nL();
        }
        for (C06310_zu<?> c06310_zu : this.children) {
            c06310_zu.nL();
        }
    }

    public C06312_zw Bj() {
        return this.VZ;
    }

    public T aH(int n) {
        return this.g(n, false);
    }

    public T g(int n, boolean bl) {
        this.Br();
        if (this.Wf == n) {
            return (T)this;
        }
        C06223_yM c06223_yM = this.Hv;
        if (c06223_yM != null) {
            this.rE();
        }
        int n2 = n - this.Wf;
        this.Wf = n;
        for (C06310_zu<?> c06310_zu : this.children) {
            if (c06310_zu.getLayer() == 0) {
                c06310_zu.g(n, bl);
                continue;
            }
            if (!bl) continue;
            c06310_zu.g(c06310_zu.getLayer() + n2, true);
        }
        if (this.VZ != null) {
            this.VZ.g(n, bl);
        }
        if (c06223_yM != null) {
            this.k(c06223_yM);
        }
        return (T)this;
    }

    public int getLayer() {
        return this.Wf;
    }

    public boolean isRegistered() {
        return this.VW;
    }

    public boolean Bk() {
        boolean bl = false;
        for (C06232_yV c06232_yV : this.Wh) {
            if (c06232_yV.Ap()) continue;
            bl = true;
        }
        return bl;
    }

    public void Bl() {
        this.bm(false);
    }

    public void bm(boolean bl) {
        this.Br();
        if (this.nk() instanceof C01860_Kg || this.nl() instanceof C01860_Kg) {
            C06310_zu<?> c06310_zu = this.Bd();
            if (c06310_zu instanceof C06312_zw) {
                c06310_zu = c06310_zu.Bd();
            }
            c06310_zu.bm(bl);
            return;
        }
        this.AS();
        this.init();
        C06310_zu<?> c06310_zu = this;
        if (!bl) {
            while (c06310_zu.Bd() != null) {
                c06310_zu = c06310_zu.Bd();
            }
        }
        int n = 0;
        while (!c06310_zu.AQ()) {
            c06310_zu.no();
            if (++n != 20) continue;
            C05125_db.jp.b(() -> {
                if (C05125_db.minecraft.kA() == null) {
                    C05125_db.getInstance().fI().l(C06239_yc.class);
                } else {
                    C05125_db.getInstance().fI().zW();
                }
                C05125_db.getInstance().fI().a((C06223_yM)new C05823_qk(C01883_LC.b("Something is broken!", new Object[0]), C01883_LC.b("A developer made a mistake and this menu isn't openable!", new Object[0]), C01883_LC.b("Confirm", new Object[0]), null, null), true);
            }, 100L);
            LOGGER.catching((Throwable)new RuntimeException("Menu Failed To Load"));
            HashSet hashSet = new HashSet();
            c06310_zu.d(hashSet);
            for (C06310_zu c06310_zu2 : hashSet) {
                StringBuilder stringBuilder = new StringBuilder();
                for (String string : c06310_zu2.getClasses()) {
                    stringBuilder.append(string).append(" ");
                }
                LOGGER.error("Element: " + c06310_zu2.getClass().getSimpleName() + " is stuck in state: " + c06310_zu2.ns().name() + " with classes: " + stringBuilder);
            }
            return;
        }
        c06310_zu.setPositions();
        this.nL();
    }

    protected int Bm() {
        return C06227_yQ.aD(C05125_db.minecraft.kY());
    }

    protected int Bn() {
        return C06227_yQ.aE(C05125_db.minecraft.UH() - C05125_db.minecraft.kZ());
    }

    protected void c(C05269_gM<?> c05269_gM) {
        if (this.nk() == null || this.nl() == null) {
            throw new RuntimeException("Invalid object (" + this + ") being created missing width: " + c05269_gM.nk() + " or height " + c05269_gM.nl());
        }
        if (c05269_gM.nm() != null) {
            c05269_gM.nm().o(this.VV);
        }
        if (c05269_gM.nn() != null) {
            c05269_gM.nn().b(this.Bg(), this.Bh());
        }
        if (c05269_gM.nV() != null && c05269_gM.nV().nm() != null) {
            c05269_gM.nV().nm().o(this.VV);
        }
    }

    public void zJ() {
        this.Br();
        for (C06310_zu<?> c06310_zu : this.children) {
            c06310_zu.zJ();
        }
        this.nx();
    }

    public boolean z(C06310_zu<?> c06310_zu) {
        if (this.getChildren().contains(c06310_zu)) {
            return true;
        }
        for (C06310_zu<?> c06310_zu2 : this.getChildren()) {
            if (!c06310_zu2.z(c06310_zu)) continue;
            return true;
        }
        return false;
    }

    @Override
    public void nQ() {
        this.Br();
        if (this.VZ != null) {
            this.VZ.nQ();
        } else {
            for (C06310_zu<?> c06310_zu : this.children) {
                c06310_zu.nQ();
            }
        }
    }

    public void a(C01807_Jg c01807_Jg, C01809_Ji c01809_Ji) {
        if (!this.registeredEvents.contains((Object)C01856_Kc.RENDER)) {
            throw new RuntimeException("An element is trying to render an outline but doesn't have render registered");
        }
        if (c01807_Jg != null && c01807_Jg.Iu()) {
            if (c01809_Ji != null && c01809_Ji.IA()) {
                c01807_Jg.q(c01809_Ji.IC() ? c01809_Ji.IG() : 0.0f, c01809_Ji.ID() ? c01809_Ji.IH() : 0.0f, c01809_Ji.IF() ? c01809_Ji.IJ() : 0.0f, c01809_Ji.IE() ? c01809_Ji.II() : 0.0f);
            }
            float f2 = this.width;
            if (this.VV != null && this.nv().ol()) {
                f2 = this.VV.width;
            }
            if (c01807_Jg.It()) {
                C05265_gI.a(this.x, this.y, f2, this.height, c01807_Jg);
            } else {
                float f3 = c01807_Jg.Ij();
                C05265_gI.a(this.x - f3, this.y - f3, f2 + f3 * 2.0f, this.height + f3 * 2.0f, c01807_Jg);
            }
        }
    }

    public boolean Bo() {
        return this.Wg;
    }

    public T bn(boolean bl) {
        this.Wg = bl;
        return (T)this;
    }

    public T c(C07040_co<Boolean> c07040_co) {
        this.Wc = c07040_co;
        return (T)this;
    }

    public T bo(boolean bl) {
        this.Wk = bl;
        return (T)this;
    }

    public String Bp() {
        return this.VU;
    }

    public T bV(String string) {
        this.VU = string;
        return (T)this;
    }

    public C01803_Jc Bq() {
        return this.dd;
    }

    public T a(C01803_Jc c01803_Jc) {
        if (c01803_Jc == null) {
            return (T)this;
        }
        if (this.VU != null && !C05125_db.getInstance().fu().R(this.VU) && c01803_Jc.Ii()) {
            return (T)this;
        }
        if (this.dd == null) {
            this.aH(this.Wf + 1);
        }
        this.dd = c01803_Jc;
        return (T)this;
    }

    protected void Br() {
        if (!C05125_db.minecraft.isMainThread() && VT) {
            RuntimeException runtimeException = new RuntimeException("You cannot change the menu like this asynchronous!");
            LOGGER.catching((Throwable)runtimeException);
            throw runtimeException;
        }
    }

    @Override
    public /* synthetic */ C05264_gH nw() {
        return this.Ba();
    }

    @Override
    public /* synthetic */ C05264_gH ao(String string) {
        return this.bU(string);
    }

    @Override
    public /* synthetic */ C05264_gH b(String[] stringArray) {
        return this.c(stringArray);
    }

    @Override
    public /* synthetic */ C05264_gH an(String string) {
        return this.bT(string);
    }

    @Override
    public /* synthetic */ C05269_gM a(C01863_Kj c01863_Kj, C01863_Kj c01863_Kj2, C01863_Kj c01863_Kj3, C01863_Kj c01863_Kj4) {
        return this.c(c01863_Kj, c01863_Kj2, c01863_Kj3, c01863_Kj4);
    }
}


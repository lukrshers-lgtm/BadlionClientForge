/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 *  org.joml.Vector2i
 *  org.joml.Vector4i
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02417_VG;
import net.badlion.a.C02419_VI;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02607_Yl;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04146_akC;
import net.badlion.a.C04157_akN;
import net.badlion.a.C04197_alA;
import net.badlion.a.C04198_alB;
import net.badlion.a.C04199_alC;
import net.badlion.a.C04202_alF;
import net.badlion.a.C04204_alH;
import net.badlion.a.C04205_alI;
import net.badlion.a.C04209_alM;
import net.badlion.a.C04248_alz;
import net.badlion.a.C04276_ama;
import net.badlion.a.C04277_amb;
import net.badlion.a.C04443_api;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06479_u;
import net.badlion.clientcommon.util.C06942_ab;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector2i;
import org.joml.Vector4i;

public class C04246_alx {
    public static final int buV = 32;
    private final C04248_alz buW = new C04248_alz(this);
    private final List<C04199_alC> players = new ArrayList<C04199_alC>();
    private final Map<String, C04205_alI> buX = new HashMap<String, C04205_alI>();
    private final Map<String, C04204_alH> buY = new HashMap<String, C04204_alH>();
    private final Set<C04204_alH> buZ = new HashSet<C04204_alH>();
    private final Set<C04205_alI> bva = new HashSet<C04205_alI>();
    private final List<C04205_alI> bvb = new ArrayList<C04205_alI>();
    private final List<C04204_alH> bvc = new ArrayList<C04204_alH>();
    private final Map<String, C04199_alC> bvd = new HashMap<String, C04199_alC>();
    private final C04146_akC bve;
    private final boolean bvf;
    private final long bvg;
    public int bvh = 15;
    public int bvi = 20;
    public Vector2i bvj = null;
    public Vector2i bvk = new Vector2i(-200, -200);
    private boolean bvl = false;
    @Nullable
    private String bvm = null;
    private int adj = 0;
    private C02607_Yl bvn;

    public C04246_alx(C04146_akC c04146_akC, boolean bl) {
        this.bvg = System.currentTimeMillis();
        this.bve = c04146_akC;
        this.bvf = bl;
        C04157_akN.btz = true;
    }

    public void aKL() {
        if (!this.bvf) {
            return;
        }
        if (System.currentTimeMillis() - this.bvg < 2000L) {
            return;
        }
        this.aKM();
        this.aKN();
    }

    public void KO() {
        Optional<C02374_UQ> optional;
        if (!this.bvf) {
            return;
        }
        if (System.currentTimeMillis() - this.bvg < 2000L) {
            return;
        }
        C04199_alC c04199_alC = this.aKW();
        C04205_alI c04205_alI = null;
        if (c04199_alC != null) {
            c04205_alI = c04199_alC.aLl();
            C04083_ait.bhE.bsX.a(this.bvj != null, c04205_alI, c04199_alC);
            if (c04205_alI != null && c04205_alI.aLT()) {
                if (!Objects.equals(this.bvm, c04205_alI.aLM())) {
                    C04083_ait.bhE.bsX.a(c04205_alI);
                }
                this.bvm = c04205_alI.aLM();
            } else {
                this.bvm = null;
            }
        }
        for (C04199_alC c04199_alC2 : this.players) {
            c04199_alC2.tick();
        }
        if (c04205_alI != null && !c04199_alC.aLt()) {
            int n = C04083_ait.bhE.aIS();
            int n2 = C04083_ait.bhE.aIT();
            if (n != -1 && (c04205_alI.aLJ() != n || c04205_alI.aLL() != n2)) {
                c04205_alI.fz(n);
                c04205_alI.fA(n2);
                if (!c04205_alI.getComponents().isEmpty()) {
                    optional = c04205_alI.getComponents().get(0);
                    this.aLf().i("ROOM_SECRETS", new C04276_ama(((C04277_amb)((Object)optional)).aMd(), ((C04277_amb)((Object)optional)).aMe(), n, n2));
                }
            }
        }
        ++this.adj;
        if (this.adj > 10) {
            this.adj = 0;
            if (this.bvj == null || this.aKr()) {
                for (C04199_alC c04199_alC3 : this.players) {
                    optional = c04199_alC3.aLz();
                    if (!optional.isPresent()) {
                        return;
                    }
                    C02374_UQ c02374_UQ = (C02374_UQ)optional.get();
                }
            }
        }
    }

    private boolean aKr() {
        return C04083_ait.bhE.aJD().aKr();
    }

    private void aKM() {
        String[] stringArray;
        C02419_VI c02419_VI2;
        C02417_VG c02417_VG = C05125_db.minecraft.UZ();
        if (c02417_VG == null) {
            return;
        }
        this.players.clear();
        boolean bl = true;
        for (C02419_VI c02419_VI2 : c02417_VG.acV()) {
            String string;
            if (c02419_VI2.Zb() == null || (stringArray = C04443_api.iB(string = c02419_VI2.Zb().ajq())) == null || !stringArray.getPlayerName().equals(C05125_db.minecraft.UQ().getName())) continue;
            bl = false;
        }
        Object object = null;
        c02419_VI2 = null;
        int n = 0;
        stringArray = null;
        boolean bl2 = false;
        boolean bl3 = false;
        for (C02419_VI c02419_VI3 : c02417_VG.acV()) {
            String[] stringArray2;
            if (c02419_VI3.Zb() == null) continue;
            String string = c02419_VI3.Zb().ajq();
            C04443_api.N05640_a n05640_a = C04443_api.iB(string);
            if (n05640_a == null) {
                if (bl2) {
                    bl3 = true;
                    bl2 = false;
                    continue;
                }
                if (!bl3) continue;
                if (string.trim().startsWith("Revive Stones: ") && (stringArray2 = string.split(": ")).length >= 2) {
                    try {
                        int n2 = Integer.parseInt(stringArray2[1]);
                        if (stringArray == null) {
                            n = n2;
                        } else {
                            stringArray.fy(n2);
                        }
                    }
                    catch (NumberFormatException numberFormatException) {
                        // empty catch block
                    }
                }
                bl3 = false;
                continue;
            }
            bl2 = true;
            if (bl && c02419_VI3.ada().equals(C05125_db.minecraft.UQ().WA()) || !bl && n05640_a.getPlayerName().equals(C05125_db.minecraft.UQ().getName())) {
                object = n05640_a;
                c02419_VI2 = c02419_VI3;
                stringArray = null;
                continue;
            }
            stringArray2 = this.b(c02419_VI3);
            this.players.add((C04199_alC)stringArray2);
            stringArray2.h(n05640_a.getPlayerName(), n05640_a.aSI(), n05640_a.aSJ());
            stringArray2.c(c02419_VI3);
            stringArray = stringArray2;
        }
        if (object != null) {
            C04199_alC c04199_alC = this.b(c02419_VI2);
            this.players.add(c04199_alC);
            c04199_alC.h(((C04443_api.N05640_a)object).getPlayerName(), ((C04443_api.N05640_a)object).aSI(), ((C04443_api.N05640_a)object).aSJ());
            c04199_alC.c(c02419_VI2);
            c04199_alC.fy(n);
        }
    }

    private C04199_alC b(C02419_VI c02419_VI) {
        return this.bvd.computeIfAbsent(c02419_VI.getName(), string -> new C04199_alC(c02419_VI, this));
    }

    private C02607_Yl abb() {
        if (C05125_db.minecraft.UQ() == null) {
            return null;
        }
        C02444_Vh c02444_Vh = C05125_db.minecraft.UQ().YN().cJ(8);
        if (c02444_Vh.isEmpty() || !c02444_Vh.kC().aav() || !c02444_Vh.aaH()) {
            return this.bvn;
        }
        if (!c02444_Vh.getDisplayName().contains("Magical Map")) {
            return null;
        }
        if (this.aKY()) {
            return null;
        }
        C02607_Yl c02607_Yl = c02444_Vh.abb();
        if (c02607_Yl == null) {
            return null;
        }
        this.bvn = c02607_Yl;
        return c02607_Yl;
    }

    private void aKN() {
        C02607_Yl c02607_Yl = this.abb();
        if (c02607_Yl == null) {
            return;
        }
        this.u(c02607_Yl.anz());
        this.a(c02607_Yl);
        if (this.bvj == null) {
            return;
        }
        this.b(c02607_Yl);
    }

    private void u(Map<String, Vector4i> map) {
        if (this.bvj == null || this.bvk == null) {
            return;
        }
        long l = System.currentTimeMillis();
        int n = 0;
        for (int i = 0; i < map.keySet().size(); ++i) {
            Vector4i vector4i = map.get("icon-" + i);
            if (vector4i == null) continue;
            if (n >= this.players.size()) {
                return;
            }
            C04199_alC c04199_alC = this.players.get(n);
            while (c04199_alC.isDead()) {
                if (++n >= this.players.size()) {
                    return;
                }
                c04199_alC = this.players.get(n);
            }
            if (l - c04199_alC.aLr() < 1500L) {
                ++n;
                continue;
            }
            double d2 = (double)(vector4i.y() - this.bvj.x() * 2 + 128) / 256.0 * 6.0 * 32.0 + (double)this.bvk.x();
            double d3 = (double)(vector4i.z() - this.bvj.y() * 2 + 128) / 256.0 * 6.0 * 32.0 + (double)this.bvk.y();
            double d4 = (double)(vector4i.w() * 360) / 16.0 + 180.0;
            c04199_alC.a(d4, 500L);
            c04199_alC.aLm().b(d2, 500L);
            c04199_alC.aLm().c(d3, 500L);
            ++n;
        }
    }

    private void a(C02607_Yl c02607_Yl) {
        if (this.bvj != null) {
            return;
        }
        for (int i = 0; i < 128; i += 5) {
            for (int j = 0; j < 128; j += 5) {
                if (c02607_Yl.eb(i + j * 128) != 30) continue;
                int n = i;
                int n2 = j;
                while (c02607_Yl.eb(n - 1 + n2 * 128) == 30) {
                    --n;
                }
                while (c02607_Yl.eb(n + (n2 - 1) * 128) == 30) {
                    --n2;
                }
                int n3 = 0;
                while (c02607_Yl.eb(n + n3 + 1 + n2 * 128) == 30) {
                    ++n3;
                }
                if (n3 == 0 || c02607_Yl.eb(n + (n2 + n3 + 128)) == 30) continue;
                this.bvh = n3;
                this.bvi = n3 * 4 / 3;
                int n4 = n % this.bvi;
                int n5 = n2 % this.bvi;
                if (this.bve == C04146_akC.FLOOR_0 || this.bve == C04146_akC.FLOOR_I) {
                    n4 += this.bvi;
                }
                if (this.bve == C04146_akC.FLOOR_0) {
                    n5 += this.bvi;
                }
                this.bvj = new Vector2i(n4, n5);
                return;
            }
        }
    }

    private void b(C02607_Yl c02607_Yl) {
        Object object;
        int n;
        C04209_alM c04209_alM;
        int n2;
        int n3;
        int n4;
        int n5;
        if (this.bvj.x() <= 0 || this.bvj.y() <= 0) {
            this.bvj = null;
            return;
        }
        for (n5 = 0; n5 < 6; ++n5) {
            for (n4 = 0; n4 < 6; ++n4) {
                int n6;
                n3 = this.bvj.x() + n5 * this.bvi;
                n2 = this.bvj.y() + n4 * this.bvi;
                if (n3 + this.bvh >= 128 || n2 + this.bvh / 2 + 3 >= 128 || (c04209_alM = C04197_alA.bvI.get(n = c02607_Yl.eb(n3 + n2 * 128))) == null) continue;
                Object object2 = this.br(n5, n4);
                boolean bl = object2 == null;
                object = null;
                int n7 = c02607_Yl.eb(n3 + n2 * 128 - 128);
                if (n7 != 0) {
                    object = this.br(n5, n4 - 1);
                }
                int n8 = c02607_Yl.eb(n3 + this.bvh + n2 * 128 + 1);
                int n9 = c02607_Yl.eb(n3 + this.bvi + n2 * 128 - 128);
                if (n8 != 0 && n9 != 0 && object == null) {
                    object = this.br(n5 + 1, n4 - 1);
                }
                if ((n6 = c02607_Yl.eb(n3 - 1 + n2 * 128)) != 0 && object == null) {
                    object = this.br(n5 - 1, n4);
                }
                if (object2 == null && object == null) {
                    object2 = new C04205_alI(this, c04209_alM);
                }
                if (object2 != null) {
                    Object object3;
                    int n10;
                    if (((C04205_alI)object2).aLB() != c04209_alM && (((C04205_alI)object2).aLB() == C04209_alM.UNKNOWN || c04209_alM != C04209_alM.UNKNOWN)) {
                        ((C04205_alI)object2).a(c04209_alM);
                    }
                    if ((n10 = c02607_Yl.eb(n3 + this.bvh / 2 + (n2 + this.bvh / 2 + 3) * 128)) != n && (object3 = C04197_alA.bvJ.get(n10)) != null) {
                        ((C04205_alI)object2).b((C04202_alF)((Object)object3));
                    }
                    if (((C04205_alI)object2).aLH() == C04202_alF.ADJACENT && n10 == n) {
                        ((C04205_alI)object2).b(C04202_alF.OPENED);
                    }
                }
                if (object == object2) continue;
                if (object != null && object2 != null) {
                    this.bva.remove(object);
                    for (Object object3 : ((C04205_alI)object).getComponents()) {
                        ((C04205_alI)object2).c((C04277_amb)object3);
                    }
                }
                if (object2 == null) {
                    object2 = object;
                }
                if (!bl) continue;
                ((C04205_alI)object2).c(C04277_amb.a(n5, n4, this));
            }
        }
        for (n5 = 0; n5 < 6; ++n5) {
            for (n4 = 0; n4 < 6; ++n4) {
                int n11;
                Object object4;
                n3 = this.bvj.x() + n5 * this.bvi;
                n2 = this.bvj.y() + n4 * this.bvi;
                if (n3 >= 128 - this.bvi || n2 >= 128 - this.bvi) continue;
                n = c02607_Yl.eb(n3 + 1 + this.bvh + (n2 + this.bvh / 2) * 128);
                c04209_alM = C04197_alA.bvI.get(n);
                if (c04209_alM != null) {
                    C04205_alI c04205_alI = this.br(n5, n4);
                    object4 = this.br(n5 + 1, n4);
                    if (c04205_alI != null && object4 != null && c04205_alI != object4) {
                        object = this.v(n5, n4, n5 + 1, n4);
                        if (object == null) {
                            object = new C04204_alH(this, c04209_alM, C04277_amb.a(n5, n4, this), C04277_amb.a(n5 + 1, n4, this));
                            this.c((C04204_alH)object);
                            c04205_alI.c((C04204_alH)object);
                            ((C04205_alI)object4).c((C04204_alH)object);
                        }
                        if (((C04204_alH)object).aLB() != c04209_alM) {
                            ((C04204_alH)object).a(c04209_alM);
                        }
                    }
                }
                if ((object4 = C04197_alA.bvI.get(n11 = c02607_Yl.eb(n3 + this.bvh / 2 + (n2 + this.bvh + 1) * 128))) == null) continue;
                object = this.br(n5, n4);
                C04205_alI c04205_alI = this.br(n5, n4 + 1);
                if (object == null || c04205_alI == null || object == c04205_alI) continue;
                C04204_alH c04204_alH = this.v(n5, n4, n5, n4 + 1);
                if (c04204_alH == null) {
                    c04204_alH = new C04204_alH(this, (C04209_alM)((Object)object4), C04277_amb.a(n5, n4, this), C04277_amb.a(n5, n4 + 1, this));
                    this.c(c04204_alH);
                    ((C04205_alI)object).c(c04204_alH);
                    c04205_alI.c(c04204_alH);
                }
                if (c04204_alH.aLB() == object4) continue;
                c04204_alH.a((C04209_alM)((Object)object4));
            }
        }
    }

    public C04205_alI br(int n, int n2) {
        String string = n + "," + n2;
        return this.buX.get(string);
    }

    public C04204_alH v(int n, int n2, int n3, int n4) {
        String string = n + "," + n2 + "," + n3 + "," + n4;
        return this.buY.get(string);
    }

    public void a(C04204_alH c04204_alH) {
        this.buZ.add(c04204_alH);
    }

    public void b(C04204_alH c04204_alH) {
        this.buZ.remove(c04204_alH);
    }

    public Collection<C04204_alH> aKO() {
        return this.buZ;
    }

    public Collection<C04199_alC> aKP() {
        return this.players;
    }

    public void destroy() {
    }

    public void a(C04205_alI c04205_alI, C04277_amb c04277_amb) {
        String string = c04277_amb.aMd() + "," + c04277_amb.aMe();
        this.buX.put(string, c04205_alI);
        this.bva.add(c04205_alI);
    }

    public void b(C04277_amb c04277_amb) {
        String string = c04277_amb.aMd() + "," + c04277_amb.aMe();
        this.buX.remove(string);
    }

    public void c(C04204_alH c04204_alH) {
        String string = c04204_alH.aLC().aMd() + "," + c04204_alH.aLC().aMe() + "," + c04204_alH.aLD().aMd() + "," + c04204_alH.aLD().aMe();
        this.buY.put(string, c04204_alH);
    }

    public Collection<C04205_alI> aKQ() {
        return this.bva;
    }

    public Collection<C04204_alH> aKR() {
        return this.buY.values();
    }

    public Collection<C04205_alI> aKS() {
        if (this.bvb.isEmpty()) {
            return this.aKQ();
        }
        return this.bvb;
    }

    public Collection<C04204_alH> aKT() {
        if (this.bvc.isEmpty()) {
            return this.aKR();
        }
        return this.bvc;
    }

    public int aKU() {
        if (this.bvj == null) {
            switch (this.bve) {
                case FLOOR_0: 
                case FLOOR_I: 
                case FLOOR_II: 
                case FLOOR_III: {
                    return 5;
                }
            }
            return 6;
        }
        return (128 - this.bvj.x) / this.bvi;
    }

    public int aKV() {
        if (this.bvj == null) {
            switch (this.bve) {
                case FLOOR_0: 
                case FLOOR_I: 
                case FLOOR_II: 
                case FLOOR_III: 
                case FLOOR_IV: {
                    return 5;
                }
            }
            return 6;
        }
        return (128 - this.bvj.y) / this.bvi;
    }

    public C04199_alC aKW() {
        if (this.players.isEmpty()) {
            return null;
        }
        return this.players.get(this.players.size() - 1);
    }

    public Optional<C04199_alC> hE(String string) {
        return this.players.stream().filter(c04199_alC -> c04199_alC.fs(false).equals(string)).findAny();
    }

    public Optional<C04199_alC> B(UUID uUID) {
        return this.aKP().stream().filter(c04199_alC -> uUID.equals(c04199_alC.aLy())).findFirst();
    }

    public void aKX() {
        for (C04205_alI c04205_alI : this.aKQ()) {
            if (c04205_alI.aLB() != C04209_alM.BLOOD) continue;
            c04205_alI.b(C04202_alF.CLEARED);
        }
        if (C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().showWatcherDoneAlert.isTrue()) {
            C04083_ait.bhb.a(C06479_u.N07948_a.WATCHER_FINISHED, System.currentTimeMillis());
        }
    }

    public boolean aKY() {
        return this.bvl;
    }

    public void aKZ() {
        if (!this.bvl) {
            C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
            if (c04083_ait.aCK().clearedRoomInfo.isTrue()) {
                this.aLd();
            }
        }
        this.bvl = true;
    }

    public int aLa() {
        return this.bve.ordinal();
    }

    public boolean a(C04198_alB c04198_alB) {
        for (C04205_alI c04205_alI : this.aKQ()) {
            if (c04205_alI.aLB() != C04209_alM.PUZZLE || c04205_alI.aLH() == C04202_alF.ADJACENT || c04205_alI.aLP()) continue;
            c04205_alI.b(c04198_alB);
            return true;
        }
        return false;
    }

    public void aLb() {
        for (C04205_alI c04205_alI : this.aKQ()) {
            if (c04205_alI.aLB() != C04209_alM.PUZZLE || !"Higher or Lower".equals(c04205_alI.aLM())) continue;
            c04205_alI.b(C04202_alF.CLEARED);
            return;
        }
    }

    public double aLc() {
        return this.bvg;
    }

    public void M(long l) {
        Object object;
        for (C04199_alC object2 : this.aKP()) {
            object2.M(l);
        }
        if (l == 0L) {
            this.bvb.clear();
            this.bvc.clear();
            return;
        }
        if (this.bvb.size() < this.bva.size()) {
            this.bvb.clear();
            for (C04205_alI c04205_alI : this.aKQ()) {
                object = new C04205_alI(this, C04209_alM.UNKNOWN);
                ((C04205_alI)object).af(c04205_alI.aLE());
                this.bvb.add((C04205_alI)object);
            }
        }
        if (this.bvc.size() < this.buY.size()) {
            this.bvc.clear();
            for (C04204_alH c04204_alH : this.aKR()) {
                object = new C04204_alH(this, null, c04204_alH.aLC(), c04204_alH.aLD());
                ((C04204_alH)object).af(c04204_alH.aLE());
                this.bvc.add((C04204_alH)object);
            }
        }
        for (C04205_alI c04205_alI : this.bvb) {
            c04205_alI.v(l);
        }
        for (C04204_alH c04204_alH : this.bvc) {
            c04204_alH.v(l);
        }
    }

    public void aLd() {
        for (C04199_alC c04199_alC : this.aKP()) {
            c04199_alC.fr(false);
        }
        C05125_db.jp.b(() -> {
            C02555_Xm c02555_Xm = C06942_ab.a(C01883_LC.b((Object)((Object)C02489_WZ.AQUA) + "[BLC] " + (Object)((Object)C02489_WZ.GRAY) + "Cleared Room Counts:", new Object[0]), C02489_WZ.GRAY);
            C05125_db.minecraft.UQ().f(c02555_Xm);
            for (C04199_alC c04199_alC : this.aKP()) {
                C05125_db.minecraft.UQ().f(c04199_alC.aLw());
            }
        }, 5000L);
    }

    public void aLe() {
        for (C04199_alC c04199_alC : this.aKP()) {
            c04199_alC.fr(true);
        }
    }

    public boolean lw() {
        return false;
    }

    public C04248_alz aLf() {
        return this.buW;
    }

    public void aLg() {
        this.buX.clear();
        this.bva.clear();
        this.buY.clear();
        this.buZ.clear();
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.BiMap
 *  com.google.common.collect.HashBiMap
 *  org.joml.Vector2i
 */
package net.badlion.a;

import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04163_akT;
import net.badlion.a.C04165_akV;
import net.badlion.a.C04198_alB;
import net.badlion.a.C04199_alC;
import net.badlion.a.C04201_alE;
import net.badlion.a.C04202_alF;
import net.badlion.a.C04204_alH;
import net.badlion.a.C04207_alK;
import net.badlion.a.C04208_alL;
import net.badlion.a.C04209_alM;
import net.badlion.a.C04210_alN;
import net.badlion.a.C04212_alP;
import net.badlion.a.C04213_alQ;
import net.badlion.a.C04214_alR;
import net.badlion.a.C04215_alS;
import net.badlion.a.C04216_alT;
import net.badlion.a.C04217_alU;
import net.badlion.a.C04246_alx;
import net.badlion.a.C04277_amb;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06942_ab;
import org.joml.Vector2i;

public class C04205_alI
implements C04165_akV {
    private static final BiMap<String, String> bwk = HashBiMap.create();
    private final C04246_alx btH;
    private final List<C04277_amb> components;
    private final List<C04204_alH> bwl = new ArrayList<C04204_alH>();
    private List<C04214_alR> bwm = new ArrayList<C04214_alR>();
    private C04209_alM type;
    private String roomId;
    private String roomName;
    private int bwn;
    private int bwo;
    private int bvT;
    private C04202_alF bwp;
    private C04198_alB bwq = null;
    private long bwr = -1L;
    private C04199_alC bws = null;
    private String bwt = null;
    private double bwu = 0.0;
    private int bwj = -1;
    private C04207_alK bwv;
    private Vector2i bww;

    public C04205_alI(C04246_alx c04246_alx, C04209_alM c04209_alM) {
        this.btH = c04246_alx;
        this.type = null;
        this.a(c04209_alM);
        this.roomId = null;
        this.roomName = null;
        this.components = new ArrayList<C04277_amb>();
        this.bwp = C04202_alF.OPENED;
        this.bwn = -1;
        this.bwo = -1;
        this.bvT = 0;
        this.bwv = null;
        this.bww = null;
    }

    public void c(C04277_amb c04277_amb) {
        this.bwm.add(new C04212_alP(c04277_amb));
        this.components.add(c04277_amb);
        this.btH.a(this, c04277_amb);
        this.aLS();
    }

    public void d(C04277_amb c04277_amb) {
        this.bwm.add(new C04213_alQ(c04277_amb));
        this.getComponents().remove(c04277_amb);
        this.btH.b(c04277_amb);
        this.aLS();
    }

    public void c(C04204_alH c04204_alH) {
        this.bwl.add(c04204_alH);
    }

    public List<C04204_alH> aLF() {
        return this.bwl;
    }

    public List<C04199_alC> aLG() {
        ArrayList<C04199_alC> arrayList = new ArrayList<C04199_alC>();
        for (C04199_alC c04199_alC : this.btH.aKP()) {
            C04205_alI c04205_alI = c04199_alC.aLl();
            if (!this.equals(c04205_alI)) continue;
            arrayList.add(c04199_alC);
        }
        return arrayList;
    }

    @Override
    public List<String> aKm() {
        ArrayList<String> arrayList = new ArrayList<String>();
        C02489_WZ c02489_WZ = C02489_WZ.WHITE;
        if (this.aLJ() == this.aLK()) {
            c02489_WZ = C02489_WZ.GREEN;
        }
        arrayList.add((Object)((Object)C02489_WZ.WHITE) + this.fu(false));
        arrayList.add((Object)((Object)C02489_WZ.GRAY) + "Type: " + (Object)((Object)this.aLB()) + " " + this.aLI().name);
        if (this.aLK() != 0) {
            if (this.aLK() == -1) {
                arrayList.add((Object)((Object)C02489_WZ.WHITE) + "Secrets: " + (Object)((Object)C02489_WZ.GRAY) + "? / ?");
            } else {
                arrayList.add((Object)((Object)C02489_WZ.WHITE) + "Secrets: " + (Object)((Object)c02489_WZ) + this.aLJ() + (Object)((Object)C02489_WZ.GRAY) + " / " + (Object)((Object)c02489_WZ) + this.aLK());
            }
        }
        if (this.bwt != null) {
            arrayList.add(String.format((Object)((Object)C02489_WZ.WHITE) + "Cleared by: %s in%s %.2fs", new Object[]{(Object)((Object)C02489_WZ.YELLOW) + this.bwt + (Object)((Object)C02489_WZ.GRAY), C02489_WZ.YELLOW, this.bwu}));
        }
        if (this.bws != null) {
            arrayList.add(String.format((Object)((Object)C02489_WZ.WHITE) + "Last in room: %s", (Object)((Object)C02489_WZ.YELLOW) + this.bws.fs(true)));
        }
        return arrayList;
    }

    public C04202_alF aLH() {
        return this.bwp;
    }

    public void b(C04202_alF c04202_alF) {
        if (c04202_alF == this.bwp) {
            return;
        }
        if ((this.type == C04209_alM.PUZZLE || this.type == C04209_alM.TRAP || this.type == C04209_alM.MINIBOSS || this.type == C04209_alM.BLOOD) && c04202_alF == C04202_alF.OPENED) {
            this.bwr = System.currentTimeMillis();
        }
        if (c04202_alF == C04202_alF.COMPLETED && this.bwn != -1) {
            this.bwm.add(new C04217_alU(Math.max(this.bwo, this.bwn), Math.max(this.bwo, this.bwn), this.bvT, this.bwn));
            this.bvT = this.bwn;
        }
        if ((c04202_alF == C04202_alF.COMPLETED || c04202_alF == C04202_alF.CLEARED && this.aLB() != C04209_alM.BLOOD) && this.bwr > 0L) {
            double d2 = (double)(System.currentTimeMillis() - this.bwr) / 1000.0;
            if (this.bws != null) {
                Object object;
                Object object2 = this.bws.fs(true);
                List<C04199_alC> list2 = this.aLG();
                if (list2.size() > 0) {
                    object = new StringBuilder();
                    boolean bl = true;
                    for (C04199_alC c04199_alC : list2) {
                        if (!bl) {
                            ((StringBuilder)object).append(", ");
                        }
                        ((StringBuilder)object).append(c04199_alC.fs(true));
                        bl = false;
                    }
                    object2 = ((StringBuilder)object).toString();
                }
                this.bwt = object2;
                this.bwu = d2;
                object = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
                if (((C04083_ait)object).aCK().roomClearTime.isTrue()) {
                    C02555_Xm c02555_Xm = C06942_ab.a(String.format((Object)((Object)C02489_WZ.AQUA) + "[BLC] " + (Object)((Object)C02489_WZ.GOLD) + "%s" + (Object)((Object)C02489_WZ.GRAY) + " took " + (Object)((Object)C02489_WZ.WHITE) + "%.1fs" + (Object)((Object)C02489_WZ.GRAY) + " to clear " + (Object)((Object)C02489_WZ.WHITE) + "%s", object2, d2, this.fu(false)), C02489_WZ.GRAY);
                    C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
                    if (c02374_UQ != null) {
                        c02374_UQ.f(c02555_Xm);
                    }
                }
            }
            this.bwr = -1L;
        }
        if (!(this.bwp != C04202_alF.OPENED && this.bwp != C04202_alF.ADJACENT || c04202_alF != C04202_alF.CLEARED && c04202_alF != C04202_alF.COMPLETED || this.aLB() == C04209_alM.FAIRY || this.aLB() == C04209_alM.SPAWN)) {
            List<C04199_alC> list = this.aLG();
            C04201_alE c04201_alE = new C04201_alE(list, this);
            for (C04199_alC c04199_alC : list) {
                c04199_alC.a(c04201_alE);
            }
        }
        this.bwm.add(new C04210_alN(this.bwp, c04202_alF));
        this.bwp = c04202_alF;
    }

    public String fu(boolean bl) {
        if (this.type == C04209_alM.MINIBOSS) {
            return "Miniboss";
        }
        if (this.type == C04209_alM.BLOOD) {
            return "Blood";
        }
        if (this.type == C04209_alM.FAIRY) {
            return "Fairy";
        }
        if (this.type == C04209_alM.SPAWN) {
            return "Spawn";
        }
        if (this.roomName == null && !bl) {
            if (this.aLB() != C04209_alM.NORMAL) {
                return "Unknown (" + this.aLB().toString() + ")";
            }
            return "Unknown (" + this.aLI().name + ")";
        }
        return this.roomName;
    }

    public C04208_alL aLI() {
        if (this.getComponents().size() == 1) {
            return C04208_alL.ONE_BY_ONE;
        }
        if (this.getComponents().size() == 2) {
            return C04208_alL.ONE_BY_TWO;
        }
        HashSet<Integer> hashSet = new HashSet<Integer>();
        for (C04277_amb c04277_amb : this.getComponents()) {
            hashSet.add(c04277_amb.aMd());
        }
        if (this.getComponents().size() == 3) {
            if (hashSet.size() == 3 || hashSet.size() == 1) {
                return C04208_alL.ONE_BY_THREE;
            }
            return C04208_alL.L_SHAPE;
        }
        if (this.getComponents().size() == 4) {
            if (hashSet.size() == 4 || hashSet.size() == 1) {
                return C04208_alL.ONE_BY_FOUR;
            }
            return C04208_alL.TWO_BY_TWO;
        }
        return C04208_alL.NONE;
    }

    public int aLJ() {
        return this.bvT;
    }

    public void fz(int n) {
        if (n == this.bvT) {
            return;
        }
        this.bwm.add(new C04217_alU(Math.max(this.bwo, this.bwn), Math.max(this.bwo, this.bwn), this.bvT, n));
        this.bvT = n;
    }

    public int aLK() {
        if (this.bwo == -1) {
            return this.bwn;
        }
        return this.bwo;
    }

    public int aLL() {
        return this.bwn;
    }

    public void fA(int n) {
        if (n == this.bwn) {
            return;
        }
        this.bwm.add(new C04217_alU(Math.max(this.bwo, this.bwn), Math.max(this.bwo, n), this.bvT, this.bvT));
        this.bwn = n;
        if (this.aLH() == C04202_alF.COMPLETED) {
            this.bwm.add(new C04217_alU(Math.max(this.bwo, this.bwn), Math.max(this.bwo, this.bwn), this.bvT, this.bwn));
            this.bvT = this.bwn;
        }
    }

    public String aLM() {
        return this.roomId;
    }

    public String aLN() {
        if ("Redstone-Key-3".equals(this.roomId) && this.aLF().size() > 0 && this.getComponents().size() > 0) {
            C04204_alH c04204_alH = this.aLF().get(0);
            C04277_amb c04277_amb = c04204_alH.aLC();
            C04277_amb c04277_amb2 = this.getComponents().get(0);
            if (c04277_amb.aMd() == c04277_amb2.aMd() && c04277_amb.aMe() == c04277_amb2.aMe()) {
                c04277_amb = c04204_alH.aLD();
            }
            if (c04277_amb.aMd() == c04277_amb2.aMd()) {
                return "Redstone-Key-Vertical-3";
            }
            return "Redstone-Key-Horizontal-3";
        }
        return this.roomId;
    }

    public void hF(String string) {
        if (string.equals(this.roomId)) {
            return;
        }
        this.bwm.add(new C04215_alS(this.roomId, string));
        this.hG(string);
        if ("Blaze-Room-1-Low".equals(string) || "Blaze-Room-1-High".equals(string)) {
            int n = this.aLK();
            int n2 = this.aLJ();
            this.bwo = 1;
            if (this.aLH() == C04202_alF.COMPLETED) {
                this.bvT = this.bwo;
            }
            this.bwm.add(new C04217_alU(n, this.aLK(), n2, this.bvT));
            return;
        }
        String[] stringArray = string.split("-");
        if (stringArray.length >= 1) {
            String string2 = stringArray[stringArray.length - 1];
            try {
                int n = this.aLK();
                int n3 = this.aLJ();
                this.bwo = Integer.parseInt(string2);
                if (this.aLH() == C04202_alF.COMPLETED) {
                    this.bvT = this.bwo;
                }
                this.bwm.add(new C04217_alU(n, this.aLK(), n3, this.bvT));
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
    }

    public void a(C04209_alM c04209_alM) {
        if (this.type == c04209_alM) {
            return;
        }
        if ((c04209_alM == C04209_alM.PUZZLE || c04209_alM == C04209_alM.TRAP || c04209_alM == C04209_alM.MINIBOSS || c04209_alM == C04209_alM.BLOOD) && this.bwp != C04202_alF.ADJACENT) {
            this.bwr = System.currentTimeMillis();
        }
        if (c04209_alM == C04209_alM.BLOOD) {
            this.hF("Blood");
        }
        this.bwm.add(new C04216_alT(this.type, c04209_alM));
        this.type = c04209_alM;
        if (c04209_alM.is0Secrets()) {
            this.bvT = 0;
            this.bwn = 0;
            this.bwo = 0;
        }
    }

    public List<C04277_amb> getComponents() {
        return this.components;
    }

    public void aLO() {
        for (C04277_amb c04277_amb : this.getComponents()) {
            this.btH.b(c04277_amb);
            this.bwm.add(new C04213_alQ(c04277_amb));
        }
        this.components.clear();
    }

    public C04209_alM aLB() {
        return this.type;
    }

    public boolean aLP() {
        return this.bwq != null;
    }

    public void b(C04198_alB c04198_alB) {
        this.bwq = c04198_alB;
        String string = (String)bwk.inverse().get((Object)c04198_alB.getName());
        this.hF(string);
    }

    public void d(C04199_alC c04199_alC) {
        this.bws = c04199_alC;
    }

    public void c(C04202_alF c04202_alF) {
        this.bwp = c04202_alF;
    }

    public void hG(String string) {
        this.roomId = string;
        if (string == null) {
            this.roomName = null;
            return;
        }
        this.roomName = bwk.containsKey((Object)string) ? ((String)bwk.get((Object)string)).trim() : string.replace('-', ' ').replaceFirst(" \\d+$", "");
    }

    public void b(C04209_alM c04209_alM) {
        this.type = c04209_alM;
    }

    public void fB(int n) {
        this.bwo = n;
    }

    public void fC(int n) {
        this.bvT = n;
    }

    public List<C04214_alR> aLE() {
        return this.bwm;
    }

    public void af(List<C04214_alR> list) {
        this.bwm = list;
    }

    public C04207_alK aLQ() {
        return this.bwv;
    }

    public Vector2i aLR() {
        return this.bww;
    }

    public void a(C04207_alK c04207_alK) {
        this.bwv = c04207_alK;
        this.aLS();
    }

    private void aLS() {
        this.bww = C04163_akT.a(this.aLQ(), this.getComponents());
    }

    public void v(long l) {
        while (this.N(l)) {
        }
    }

    private boolean N(long l) {
        C04214_alR c04214_alR;
        if (this.bwj >= 0 && (c04214_alR = this.bwm.get(this.bwj)).getTimestamp() > l) {
            --this.bwj;
            c04214_alR.h(this);
            return true;
        }
        if (this.bwm.size() <= this.bwj + 1) {
            return false;
        }
        c04214_alR = this.bwm.get(this.bwj + 1);
        if (c04214_alR.getTimestamp() < l) {
            ++this.bwj;
            c04214_alR.g(this);
            return true;
        }
        return false;
    }

    public int[] h(int[] nArray) {
        return this.af(nArray[0], nArray[1], nArray[2]);
    }

    public int[] i(int[] nArray) {
        return this.ae(nArray[0], nArray[1], nArray[2]);
    }

    public int[] ae(int n, int n2, int n3) {
        int n4 = 0;
        int n5 = 0;
        switch (this.bwv) {
            case NORTH_WEST: {
                n4 = n - this.bww.x();
                n5 = n3 - this.bww.y();
                break;
            }
            case NORTH_EAST: {
                n4 = n3 - this.bww.y();
                n5 = -(n - this.bww.x());
                break;
            }
            case SOUTH_EAST: {
                n4 = -(n - this.bww.x());
                n5 = -(n3 - this.bww.y());
                break;
            }
            case SOUTH_WEST: {
                n4 = -(n3 - this.bww.y());
                n5 = n - this.bww.x();
            }
        }
        return new int[]{n4, n2, n5};
    }

    public double[] J(double d2, double d3, double d4) {
        double d5 = 0.0;
        double d6 = 0.0;
        switch (this.bwv) {
            case NORTH_WEST: {
                d5 = d2 + (double)this.bww.x();
                d6 = d4 + (double)this.bww.y();
                break;
            }
            case NORTH_EAST: {
                d5 = -(d4 - (double)this.bww.x());
                d6 = d2 + (double)this.bww.y();
                break;
            }
            case SOUTH_EAST: {
                d5 = -(d2 - (double)this.bww.x());
                d6 = -(d4 - (double)this.bww.y());
                break;
            }
            case SOUTH_WEST: {
                d5 = d4 + (double)this.bww.x();
                d6 = -(d2 - (double)this.bww.y());
            }
        }
        return new double[]{d5, d3, d6};
    }

    public int[] af(int n, int n2, int n3) {
        int n4 = 0;
        int n5 = 0;
        switch (this.bwv) {
            case NORTH_WEST: {
                n4 = n + this.bww.x();
                n5 = n3 + this.bww.y();
                break;
            }
            case NORTH_EAST: {
                n4 = -(n3 - this.bww.x());
                n5 = n + this.bww.y();
                break;
            }
            case SOUTH_EAST: {
                n4 = -(n - this.bww.x());
                n5 = -(n3 - this.bww.y());
                break;
            }
            case SOUTH_WEST: {
                n4 = n3 + this.bww.x();
                n5 = -(n - this.bww.y());
            }
        }
        return new int[]{n4, n2, n5};
    }

    public double[] K(double d2, double d3, double d4) {
        double d5 = d2;
        double d6 = d4;
        switch (this.bwv) {
            case NORTH_EAST: {
                d5 = -d4;
                d6 = d2;
                break;
            }
            case SOUTH_EAST: {
                d5 = -d2;
                d6 = -d4;
                break;
            }
            case SOUTH_WEST: {
                d6 = -d2;
                d5 = d4;
            }
        }
        return new double[]{d5, d3, d6};
    }

    public boolean aLT() {
        return this.roomId != null && this.bwv != null && this.bww != null;
    }

    static {
        bwk.put((Object)"Creeper-Room", (Object)"Creeper Beams");
        bwk.put((Object)"Blaze-Room-1-Low", (Object)"Higher Or Lower");
        bwk.put((Object)"Blaze-Room-1-High", (Object)"Higher Or Lower ");
        bwk.put((Object)"Water-Puzzle", (Object)"Water Board");
        bwk.put((Object)"Ice-Path", (Object)"Ice Fill");
        bwk.put((Object)"Ice-Silverfish-Room", (Object)"Ice Path");
        bwk.put((Object)"Three-Chests", (Object)"Three Weirdos");
        bwk.put((Object)"Teleport-Pad-Room", (Object)"Teleport Maze");
        bwk.put((Object)"Trivia-Room", (Object)"Quiz");
        bwk.put((Object)"Tic-Tac-Toe-1", (Object)"Tic Tac Toe");
        bwk.put((Object)"Bomb-Defuse", (Object)"Bomb Defuse");
        bwk.put((Object)"Boxes-Room", (Object)"Boulder");
        bwk.put((Object)"Cross-Cross-1", (Object)"Criss Cross");
        bwk.put((Object)"Mithril-Cave-10", (Object)"Mines");
        bwk.put((Object)"Cavern-8", (Object)"Waterfall");
        bwk.put((Object)"Waterfall-2", (Object)"Watersmall");
        bwk.put((Object)"Trap-Very-Hard-3", (Object)"New Trap");
        bwk.put((Object)"Trap-Hard-4", (Object)"Old Trap");
    }
}


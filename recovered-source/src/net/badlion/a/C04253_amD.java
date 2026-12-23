/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.Reader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02438_Vb;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02536_XT;
import net.badlion.a.C02540_XX;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04254_amE;
import net.badlion.a.C04447_apm;
import net.badlion.a.C04569_asB;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05214_fK;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05231_fb;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C04253_amD
extends C04054_aiQ {
    private static final Logger LOGGER = LogManager.getLogger(C04253_amD.class);
    private static final String bxN = "blc/skyblock/CropMilestones.json";
    private static final Pattern bxO = Pattern.compile(" (?<crop>[\\w ]+) (?<level>\\d+): (?<percent>\\d+(?:.\\d+)?)%");
    private static Map<C02536_XT, Integer[]> bxP = new HashMap<C02536_XT, Integer[]>();
    private final Map<String, Map<C02536_XT, N05406_b>> bxQ = new HashMap<String, Map<C02536_XT, N05406_b>>();
    private C02536_XT bxR = null;
    private boolean bxS = true;
    private int bxT = 0;
    private String bxU = null;
    private boolean bxV;

    private static void aNk() {
        try {
            InputStream inputStream = C07072_x.getResourceAsStream(bxN);
            try (BufferedReader bufferedReader = C07072_x.j(inputStream);){
                bxP = (Map)C05125_db.iR.fromJson((Reader)bufferedReader, new C04254_amE().getType());
            }
        }
        catch (Exception exception) {
            LOGGER.error("An error occurred while trying to load all crop milestones!", (Throwable)exception);
        }
    }

    @C04045_aiH
    private void a(C05214_fK c05214_fK) {
        this.b(c05214_fK);
    }

    @C04045_aiH
    private void a(C05231_fb c05231_fb) {
        this.bxS = true;
    }

    @C04049_aiL(aDU=20)
    private void aNl() {
        this.aNn().ifPresent(N05406_b::aNv);
    }

    @C04045_aiH
    private void e(C05223_fT c05223_fT) {
        if (C04617_asx.getCurrentLocation() == C04617_asx.THE_GARDEN) {
            this.aNm();
            this.aNp();
        }
    }

    public void d(C02540_XX c02540_XX) {
        C02536_XT c02536_XT = c02540_XX.alL();
        if (c02536_XT == C02536_XT.CACTUS) {
            this.e(c02540_XX);
        }
    }

    public void e(C02540_XX c02540_XX) {
        C02536_XT c02536_XT = c02540_XX.alL();
        if (c02536_XT != C02536_XT.NONE) {
            if (this.bxR == c02536_XT) {
                Optional<N05406_b> optional = this.aNn();
                optional.ifPresent(n05406_b -> ((N05406_b)n05406_b).byb++);
            } else {
                this.bxV = true;
                this.bxR = c02536_XT;
            }
        }
    }

    public void axJ() {
        Optional<Map<C02536_XT, N05406_b>> optional = this.aNo();
        if (!optional.isPresent()) {
            return;
        }
        Map<C02536_XT, N05406_b> map = optional.get();
        for (Map.Entry<C02536_XT, N05406_b> entry : map.entrySet()) {
            N05406_b n05406_b = entry.getValue();
            n05406_b.P(n05406_b.bxZ + n05406_b.bya);
        }
        this.bxR = null;
    }

    private void aNm() {
        if (!this.bxS || C04617_asx.getProfileName() == null) {
            return;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        C02438_Vb c02438_Vb = c02374_UQ.Zi();
        if (!(c02438_Vb instanceof C02437_Va)) {
            return;
        }
        String string = C02489_WZ.getTextWithoutFormattingCodes(((C02437_Va)c02438_Vb).ZR());
        if (string != null && string.startsWith("Crop Milestones")) {
            this.bxS = false;
            if (this.aNo().isPresent()) {
                this.aNo().get().clear();
            }
            for (C02444_Vh c02444_Vh : c02438_Vb.getContents()) {
                C02536_XT c02536_XT;
                String string2;
                String[] stringArray;
                if (c02444_Vh == null || c02444_Vh.isEmpty() || (stringArray = (string2 = C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName())).split(" ")).length <= 1) continue;
                String string3 = stringArray[0];
                if (stringArray.length == 3) {
                    string3 = string3 + " " + stringArray[1];
                }
                if ((c02536_XT = C02536_XT.getTypeByName(string3)) == C02536_XT.NONE) continue;
                for (String string4 : c02444_Vh.dB(false)) {
                    String string5 = C02489_WZ.getTextWithoutFormattingCodes(string4);
                    if (!string5.startsWith("Total: ")) continue;
                    try {
                        String string6 = string5.replace("Total: ", "").replace(",", "");
                        long l = Long.parseLong(string6);
                        Optional<N05406_b> optional = this.a(c02536_XT);
                        optional.ifPresent(n05406_b -> n05406_b.P(l));
                    }
                    catch (Exception exception) {}
                }
            }
            this.bxR = null;
        }
    }

    private void b(C05214_fK c05214_fK) {
        int n;
        Optional<Map<C02536_XT, N05406_b>> optional = this.aNo();
        if (!optional.isPresent()) {
            return;
        }
        Map<C02536_XT, N05406_b> map = optional.get();
        if (map.isEmpty()) {
            return;
        }
        C02444_Vh c02444_Vh = c05214_fK.lA();
        C02444_Vh c02444_Vh2 = c05214_fK.lB();
        C02444_Vh c02444_Vh3 = C05125_db.minecraft.UQ().YL();
        boolean bl = false;
        String string = C04569_asB.ag(c02444_Vh3);
        if (string == null) {
            return;
        }
        String string2 = C04569_asB.ag(c02444_Vh);
        if (c02444_Vh2.isEmpty() || c02444_Vh3.isEmpty() || !string.equals(string2)) {
            return;
        }
        String string3 = C04569_asB.ag(c02444_Vh2);
        if (string3 == null) {
            return;
        }
        if (!string3.equals(this.bxU)) {
            this.bxU = string3;
            bl = true;
        }
        if ((n = C04253_amD.P(c02444_Vh2)) == -1) {
            return;
        }
        if (this.bxT != n) {
            if (!bl) {
                Optional<N05406_b> optional2 = this.aNn();
                optional2.ifPresent(n05406_b -> {
                    if (this.bxV) {
                        n05406_b.aNu();
                        this.bxV = false;
                    }
                    n05406_b.O(n - this.bxT);
                });
            }
            this.bxT = n;
        }
    }

    public Optional<N05406_b> aNn() {
        if (this.bxR == null) {
            return Optional.empty();
        }
        return this.a(this.bxR);
    }

    private Optional<N05406_b> a(C02536_XT c02536_XT) {
        Optional<Map<C02536_XT, N05406_b>> optional = this.aNo();
        if (!optional.isPresent()) {
            return Optional.empty();
        }
        Map<C02536_XT, N05406_b> map = optional.get();
        N05406_b n05406_b = map.get((Object)c02536_XT);
        if (n05406_b == null) {
            n05406_b = new N05406_b();
            map.put(c02536_XT, n05406_b);
        }
        return Optional.of(n05406_b);
    }

    private Optional<Map<C02536_XT, N05406_b>> aNo() {
        String string2 = C04617_asx.getProfileName();
        if (string2 == null) {
            return Optional.empty();
        }
        Map map = this.bxQ.computeIfAbsent(string2, string -> new HashMap());
        return Optional.of(map);
    }

    public static int a(C02536_XT c02536_XT, int n) {
        Integer[] integerArray = bxP.get((Object)c02536_XT);
        if (integerArray == null) {
            return 0;
        }
        int n2 = n - 1;
        if (n2 >= 0 && n2 < integerArray.length) {
            return integerArray[n2];
        }
        return 0;
    }

    public static int a(C02536_XT c02536_XT, long l) {
        Integer[] integerArray = bxP.get((Object)c02536_XT);
        if (integerArray == null || integerArray.length == 0) {
            return 0;
        }
        if (l >= (long)integerArray[integerArray.length - 1].intValue()) {
            return -1;
        }
        for (int i = 0; i < integerArray.length; ++i) {
            int n = integerArray[i];
            if ((long)n <= l) continue;
            return i;
        }
        return 0;
    }

    private void aNp() {
        Optional<Map<C02536_XT, N05406_b>> optional = this.aNo();
        if (!optional.isPresent()) {
            return;
        }
        Map<C02536_XT, N05406_b> map = optional.get();
        List<N05405_a> list = this.aNq();
        for (N05405_a n05405_a : list) {
            N05406_b n05406_b = map.get((Object)n05405_a.bxW);
            if (n05406_b == null || n05406_b.byf != 0L) continue;
            long l = n05405_a.aNs();
            long l2 = n05405_a.aNt();
            n05406_b.P(C02524_XH.a(n05406_b.bxZ, l, l2));
        }
    }

    private Optional<N05405_a> b(C02536_XT c02536_XT) {
        return this.aNq().stream().filter(n05405_a -> ((N05405_a)n05405_a).bxW == c02536_XT).findAny();
    }

    private List<N05405_a> aNq() {
        ArrayList<N05405_a> arrayList = new ArrayList<N05405_a>();
        Optional<C04447_apm> optional = C04083_ait.bhB.iA("Crop Milestones");
        if (!optional.isPresent()) {
            return arrayList;
        }
        C04447_apm c04447_apm = optional.get();
        for (String string : c04447_apm.aSL()) {
            try {
                Matcher matcher = bxO.matcher(string);
                if (!matcher.matches()) continue;
                String string2 = matcher.group("crop");
                String string3 = matcher.group("level");
                String string4 = matcher.group("percent");
                double d2 = Double.parseDouble(string4) / 100.0;
                C02536_XT c02536_XT = C02536_XT.getTypeByName(string2);
                if (c02536_XT == C02536_XT.NONE) continue;
                int n = Integer.parseInt(string3);
                int n2 = n == 0 ? 0 : C04253_amD.a(c02536_XT, n);
                int n3 = C04253_amD.a(c02536_XT, n + 1);
                int n4 = n3 - n2;
                long l = (long)((double)n2 + (double)n4 * d2);
                long l2 = (long)((double)n2 + (double)n4 * (d2 + 0.001));
                arrayList.add(new N05405_a(c02536_XT, l, l2));
            }
            catch (NumberFormatException numberFormatException) {}
        }
        return arrayList;
    }

    public static int P(C02444_Vh c02444_Vh) {
        Optional<C02425_VO> optional = c02444_Vh.aaP();
        if (!optional.isPresent()) {
            return -1;
        }
        C02425_VO c02425_VO = optional.get();
        if (!c02425_VO.ej("farmed_cultivating")) {
            return -1;
        }
        return c02425_VO.ek("farmed_cultivating");
    }

    public Optional<C02536_XT> aNr() {
        return Optional.ofNullable(this.bxR);
    }

    @Override
    public boolean isEnabled() {
        boolean bl;
        boolean bl2 = bl = super.isEnabled() && C04617_asx.getCurrentLocation() == C04617_asx.THE_GARDEN && !C04617_asx.isGuesting();
        if (!bl) {
            this.axJ();
        }
        return bl;
    }

    static {
        C04253_amD.aNk();
    }

    public static class N05405_a {
        private final C02536_XT bxW;
        private final long bxX;
        private final long bxY;

        public N05405_a(C02536_XT c02536_XT, long l, long l2) {
            this.bxW = c02536_XT;
            this.bxX = l;
            this.bxY = l2;
        }

        public C02536_XT alL() {
            return this.bxW;
        }

        public long aNs() {
            return this.bxX;
        }

        public long aNt() {
            return this.bxY;
        }
    }

    public static class N05406_b {
        private transient long bxZ = 0L;
        private transient long bya = 0L;
        private transient int byb = 0;
        private transient double byc = 0.0;
        private transient double byd = 0.0;
        private transient int bye = 0;
        private transient long byf = 0L;
        private transient long byg = 0L;

        public void aNu() {
            this.byf = System.currentTimeMillis();
        }

        public void aNv() {
            if (this.byf == 0L || this.byg - this.byf <= 1000L) {
                return;
            }
            long l = this.bxZ + this.bya;
            int n = C04253_amD.a(C04083_ait.biw.bxR, l);
            int n2 = C04253_amD.a(C04083_ait.biw.bxR, n + 1);
            double d2 = (double)(System.currentTimeMillis() - this.byf) / 1000.0;
            double d3 = d2 / 60.0;
            this.byc = d2 == 0.0 ? 0.0 : (double)this.byb / d2;
            double d4 = (double)this.bya / d2;
            this.byd = (double)this.bya / d3;
            this.bye = (int)((double)((long)n2 - l) / d4);
        }

        public void O(long l) {
            this.byg = System.currentTimeMillis();
            this.bya += l;
            Optional optional = C04083_ait.biw.b(C04083_ait.biw.bxR);
            if (!optional.isPresent()) {
                return;
            }
            N05405_a n05405_a = (N05405_a)optional.get();
            if (C04083_ait.biw.bxR != n05405_a.bxW) {
                return;
            }
            long l2 = this.bxZ + this.bya;
            long l3 = n05405_a.aNs();
            long l4 = n05405_a.aNt();
            long l5 = 0L;
            if (l2 < l3) {
                l5 = l3 - l2;
            } else if (l2 > l4) {
                l5 = -(l2 - l4);
            }
            if (System.currentTimeMillis() - this.byf < 5000L) {
                this.bxZ += l5;
            } else {
                this.bya += l5;
            }
        }

        public void P(long l) {
            this.bxZ = l;
            this.bya = 0L;
            this.byb = 0;
            this.byf = 0L;
            this.byg = 0L;
        }

        public double aNw() {
            return Math.min(20.0, this.byc);
        }

        public boolean aNx() {
            return this.byg - this.byf > 1000L;
        }

        public long aNy() {
            return this.bya;
        }

        public long aNz() {
            return this.bxZ + this.bya;
        }

        public int aNA() {
            return this.bye;
        }

        public double aNB() {
            return this.byd;
        }
    }
}


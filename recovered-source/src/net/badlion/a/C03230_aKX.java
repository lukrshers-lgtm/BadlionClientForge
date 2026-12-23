/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.badlion.a;

import com.google.common.base.Predicate;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C03260_aLA;
import net.badlion.a.C03304_aLs;
import net.badlion.a.C03305_aLt;
import net.badlion.a.C03306_aLu;
import net.badlion.a.C03308_aLw;
import net.badlion.a.C03310_aLy;
import net.badlion.a.C03341_aMc;
import net.badlion.a.C03343_aMe;
import net.badlion.a.C03344_aMf;
import net.badlion.a.C03345_aMg;
import net.badlion.a.C03349_aMk;
import net.badlion.a.C03354_aMp;
import net.badlion.a.C03355_aMq;
import net.badlion.a.C03359_aMu;
import net.badlion.a.RenderDirection;

public class C03230_aKX
extends C03343_aMe {
    public static final List<String> cMC = Collections.unmodifiableList(Arrays.asList("00_glass_white", "01_glass_orange", "02_glass_magenta", "03_glass_light_blue", "04_glass_yellow", "05_glass_lime", "06_glass_pink", "07_glass_gray", "08_glass_light_gray", "09_glass_cyan", "10_glass_purple", "11_glass_blue", "12_glass_brown", "13_glass_green", "14_glass_red", "15_glass_black", "20_glass", "21_tinted_glass", "30_bookshelf", "40_sandstone", "41_red_sandstone"));
    private static final Set<RenderDirection> cMD = new HashSet<RenderDirection>(Arrays.asList(RenderDirection.VALUES));
    private static final C03354_aMp<Set<RenderDirection>> cME = (string, n04384_a) -> {
        HashSet<RenderDirection> hashSet = new HashSet<RenderDirection>();
        block0: for (String string2 : C03355_aMq.a(C03355_aMq.cQs).parse(string, n04384_a)) {
            if ("all".equals(string2)) {
                return cMD;
            }
            if ("sides".equals(string2)) {
                hashSet.add(RenderDirection.NORTH);
                hashSet.add(RenderDirection.SOUTH);
                hashSet.add(RenderDirection.EAST);
                hashSet.add(RenderDirection.WEST);
                continue;
            }
            if ("top".equals(string2)) {
                string2 = "up";
            } else if ("bottom".equals(string2)) {
                string2 = "down";
            }
            for (RenderDirection renderDirection : RenderDirection.VALUES) {
                if (!renderDirection.getDisplayName().equalsIgnoreCase(string2)) continue;
                hashSet.add(renderDirection);
                continue block0;
            }
        }
        if (hashSet.isEmpty()) {
            return cMD;
        }
        return hashSet;
    };
    public final C03344_aMf<C03260_aLA> cMF = new C03344_aMf();
    public final C03344_aMf<C03310_aLy> cMG = new C03344_aMf();
    public final C03344_aMf<C03308_aLw> cMH = new C03344_aMf();
    public final C03344_aMf<List<C03345_aMg>> cMI = new C03344_aMf();
    public final C03344_aMf<Integer> cLS = new C03344_aMf<Integer>(0);
    public final C03344_aMf<C03304_aLs> cMJ = new C03344_aMf();
    public final C03344_aMf<C03308_aLw> cMK = new C03344_aMf();
    public final C03344_aMf<List<C03345_aMg>> cML = new C03344_aMf();
    public final C03344_aMf<Set<RenderDirection>> cMM = new C03344_aMf<Set<RenderDirection>>().Y(cMD);
    public final C03344_aMf<Set<String>> cMN = new C03344_aMf();
    public final C03344_aMf<C03349_aMk> cMO = new C03344_aMf();
    private final C03344_aMf<Integer> cMP = new C03344_aMf();
    private final C03344_aMf<Integer> cMQ = new C03344_aMf();
    public final C03344_aMf<Map<Integer, Integer>> cMR = new C03344_aMf<Object>(null);
    public final C03344_aMf<Integer> cMS = new C03344_aMf<Integer>(-1);
    public final C03344_aMf<C03345_aMg> cMT = new C03344_aMf<Object>(null);
    public final C03344_aMf<C03305_aLt> cMU = new C03344_aMf<C03305_aLt>(C03305_aLt.CUTOUT_MIPPED);
    public final C03344_aMf<Boolean> cMV = new C03344_aMf<Boolean>(false);
    public final C03344_aMf<Integer> cMW = new C03344_aMf<Integer>(0);
    public final C03344_aMf<C03359_aMu> cMX = new C03344_aMf<Object>(null);
    public final C03344_aMf<C03306_aLu> cMY = new C03344_aMf<C03306_aLu>(C03306_aLu.NONE);
    public final C03344_aMf<Boolean> cMZ = new C03344_aMf<Boolean>(false);
    public final C03344_aMf<Integer> cNa = new C03344_aMf<Integer>(0);
    public final C03344_aMf<Integer> cNb = new C03344_aMf<Integer>(0);

    @Override
    protected void bED() {
        this.cMF.w(() -> {
            C03310_aLy c03310_aLy = this.cMG.get();
            if (c03310_aLy != null) {
                int n;
                int n2 = n = c03310_aLy.bFb() == null ? 0 : c03310_aLy.bFb().size();
                if (n == 47) {
                    return C03260_aLA.CTM;
                }
                if (n == 5) {
                    return C03260_aLA.CTM_COMPACT;
                }
                if (n == 4) {
                    return C03260_aLA.HORIZONTAL;
                }
                if (n == 1) {
                    return C03260_aLA.TOP;
                }
            }
            return C03260_aLA.UNDEFINED;
        });
        this.a("method", this.cMF, C03355_aMq.q(C03260_aLA.values()));
        this.a("tiles", this.cMG, C03310_aLy.cNy);
        this.cMH.w(() -> {
            try {
                List<C03345_aMg> list = this.cMI.bGt();
                if (list != null && !list.isEmpty()) {
                    return null;
                }
                C03341_aMc.N04384_a n04384_a = this.bGs();
                String string = n04384_a.getFileName();
                if (!string.startsWith("block_")) {
                    return C03308_aLw.cNy.parse(string, null);
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            return null;
        });
        this.a("matchTiles", this.cMH, C03308_aLw.cNy);
        this.cMI.w(() -> {
            C03308_aLw c03308_aLw = this.cMH.bGt();
            if (c03308_aLw != null && !c03308_aLw.isEmpty()) {
                return null;
            }
            try {
                C03341_aMc.N04384_a n04384_a = this.bGs();
                String string = n04384_a.getFileName();
                if (string.startsWith("block_")) {
                    return Collections.singletonList(C03355_aMq.cQx.parse(string.substring("block_".length()), n04384_a));
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            return null;
        });
        this.a("matchBlocks", this.cMI, C03355_aMq.a(C03355_aMq.cQx));
        this.a("weight", this.cLS, C03355_aMq.cQp);
        this.cMJ.w(() -> {
            C03308_aLw c03308_aLw = this.cMH.get();
            if (c03308_aLw != null && !c03308_aLw.isEmpty()) {
                return C03304_aLs.TILE;
            }
            List<C03345_aMg> list = this.cMI.get();
            if (list != null && !list.isEmpty()) {
                return C03304_aLs.BLOCK;
            }
            return C03304_aLs.STATE;
        });
        this.a("connect", this.cMJ, C03355_aMq.q(C03304_aLs.values()));
        this.a("connectTiles", this.cMK, C03308_aLw.cNy);
        this.a("connectBlocks", this.cML, C03355_aMq.a(C03355_aMq.cQx));
        this.a("faces", this.cMM, cME);
        this.a("biomes", this.cMN, C03355_aMq.b(C03355_aMq.cQs));
        this.cMO.w(() -> {
            Integer n = this.cMP.get();
            Integer n2 = this.cMQ.get();
            if (n != null && n2 != null) {
                return new C03349_aMk(n, n2);
            }
            return null;
        });
        this.a("heights", this.cMO, C03355_aMq.cQv);
        this.a("minHeight", this.cMP, C03355_aMq.cQp);
        this.a("maxHeight", this.cMQ, C03355_aMq.cQp);
        this.a("ctm.", this.cMR, C03355_aMq.b(C03355_aMq.cQp, C03355_aMq.cQp));
        this.a("tintIndex", this.cMS, C03355_aMq.cQp);
        this.a("tintBlock", this.cMT, C03355_aMq.cQx);
        this.a("layer", this.cMU, C03355_aMq.q(C03305_aLt.values()));
        this.a("innerSeams", this.cMV, C03355_aMq.cQo);
        this.cMW.b((Predicate<Integer>)((Predicate)n -> n >= 0 && n <= 9));
        this.a("randomLoops", this.cMW, C03355_aMq.cQp);
        this.a("weights", this.cMX, C03355_aMq.cQE);
        this.a("symmetry", this.cMY, C03355_aMq.q(C03306_aLu.values()));
        this.a("linked", this.cMZ, C03355_aMq.cQo);
        this.a("width", this.cNa, C03355_aMq.cQp);
        this.a("height", this.cNb, C03355_aMq.cQp);
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.google.common.collect.Lists
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.joml.Vector3i
 */
package net.badlion.a;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02667_Zs;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04051_aiN;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04145_akB;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04171_akb;
import net.badlion.a.C04175_akf;
import net.badlion.a.C04238_alp;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05162_eL;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05228_fY;
import net.badlion.a.C05244_fo;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06479_u;
import net.badlion.clientcommon.util.C07034_ci;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.joml.Vector3i;

public class C04479_aqR
extends C04054_aiQ {
    private static final long bQr = 5000L;
    private static final Pattern bQs = Pattern.compile("Corrupted (?<relic>\\w+) Relic");
    private final transient Set<N05682_a> bQt = new HashSet<N05682_a>();
    private final transient Map<N05682_a, Long> bQu = new HashMap<N05682_a, Long>();
    private final transient Cache<UUID, N05682_a> bQv;
    private final transient Set<N05682_a> bQw = new HashSet<N05682_a>();
    private final transient Set<C04145_akB> bQx = new HashSet<C04145_akB>();
    private final transient List<N05682_a> bQy = new ArrayList<N05682_a>();
    private transient boolean bQz = false;
    private transient boolean bQA = false;
    private transient N05682_a bQB = null;
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean customDragPrioEnabled = new MutableBoolean(false);
    @C02746_aBQ
    @C04051_aiN
    private String customDragPrioList = "PBRGO";
    @C02746_aBQ
    @C04051_aiN
    private String customDragPrioClasses = "AT";
    private transient String bQC = null;
    @C04045_aiH
    private final transient C04170_aka.N05315_a bQD = new C04170_aka.N05315_a().aHX().a(C04175_akf.STARTS_WITH, "[BOSS] Necron: All this, for nothing").a((C04171_akb c04171_akb, Matcher matcher) -> {
        this.bQz = true;
    });
    @C04045_aiH
    private final transient C04170_aka.N05315_a bQE = new C04170_aka.N05315_a().aHX().a(C04175_akf.ENDS_WITH, "I no longer wish to fight, but I know that will not stop you.").a((C04171_akb c04171_akb, Matcher matcher) -> {
        if (c04171_akb.bqA.startsWith("[BOSS] ")) {
            this.bQA = true;
        }
    });
    @C04045_aiH
    private final transient C04170_aka.N05315_a bQF = new C04170_aka.N05315_a().aHX().b(Pattern.compile("(?<name>\\w+) picked the Corrupted (?<relic>\\w+) Relic!")).a((C04171_akb c04171_akb, Matcher matcher) -> {
        N05682_a n05682_a = N05682_a.from(matcher.group("relic"));
        this.bQt.add(n05682_a);
    });

    public C04479_aqR() {
        this.bQv = Caffeine.newBuilder().expireAfterWrite(5L, TimeUnit.MINUTES).build();
    }

    public C04238_alp<?> G(Runnable runnable) {
        C04083_ait c04083_ait = C04054_aiQ.getSkyblockAddons();
        return new C04238_alp(C01883_LC.b("M7", new Object[0]), this.aDW(), runnable).b(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Dragon HP", new Object[0]), c04083_ait.showM7DragonHp), new C02657_Zi(C01883_LC.b("Dragon Boxes", new Object[0]), c04083_ait.m7p5DragonBoxes), new C02657_Zi(C01883_LC.b("Dragon Near Alert", new Object[0]), c04083_ait.m7ptDragonNearAlert), new C02657_Zi(C01883_LC.b("Dragon Spawn Countdown", new Object[0]), C01883_LC.b("Detection logic from Odtheking", new Object[0]), c04083_ait.m7p5DragonCountdown), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Dragon Spawn Alert", new Object[0]), C01883_LC.b("Detection logic from Odtheking", new Object[0]), c04083_ait.m7p5DragonAlert), this.gv("spawnalert"), runnable).b(c04083_ait.m7p5DragonAlert.isTrue(), new C02667_Zs(C01883_LC.b("Dragon Priorities For Main Group", new Object[0]), C01883_LC.b("Use initials of the colors, default: PBRGO", new Object[0]), this.customDragPrioList, string -> {
            this.customDragPrioList = string;
        }), new C02667_Zs(C01883_LC.b("Dragon Priorities Main Group Classes", new Object[0]), C01883_LC.b("Use initials of the classes, default: AT", new Object[0]), this.customDragPrioClasses, string -> {
            this.customDragPrioClasses = string;
        })), new C02657_Zi(C01883_LC.b("Relic Waypoints", new Object[0]), c04083_ait.m7p5RelicWaypoints), new C02657_Zi(C01883_LC.b("Dimensional Slash Warning", new Object[0]), c04083_ait.m7p5DimensionalSlash).ff("m7p5DimensionalSlash")});
    }

    private void zc() {
        Enum enum_;
        this.bQC = this.customDragPrioList + "|" + this.customDragPrioClasses;
        this.bQy.clear();
        this.bQx.clear();
        for (char c2 : this.customDragPrioList.toCharArray()) {
            enum_ = N05682_a.fromColorChar(Character.toLowerCase(c2));
            if (enum_ == null) continue;
            this.bQy.add((N05682_a)enum_);
        }
        for (char c2 : this.customDragPrioClasses.toCharArray()) {
            enum_ = C04145_akB.fromFirstLetter(Character.toUpperCase(c2));
            if (enum_ == null) continue;
            this.bQx.add((C04145_akB)enum_);
        }
    }

    @C04045_aiH
    private void e(C05223_fT c05223_fT) {
        Object object;
        Object object2;
        if (!(this.customDragPrioList + "|" + this.customDragPrioClasses).equals(this.bQC)) {
            this.zc();
        }
        if (!this.bQz) {
            return;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02374_UQ == null || c02599_Yd == null) {
            return;
        }
        this.bQB = null;
        C02444_Vh c02444_Vh = c02374_UQ.YN().cJ(8);
        if (!c02444_Vh.isEmpty() && ((Matcher)(object2 = bQs.matcher((CharSequence)(object = C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName()))))).matches()) {
            this.bQB = N05682_a.from(((Matcher)object2).group("relic"));
        }
        object = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (((C04083_ait)object).m7ptDragonNearAlert.isTrue()) {
            for (C02367_UJ c02367_UJ : C05125_db.minecraft.kA().getEntities()) {
                boolean bl;
                N05682_a n05682_a;
                if (!c02367_UJ.XE() || (n05682_a = (N05682_a)((Object)this.bQv.getIfPresent((Object)c02367_UJ.WM()))) == null || c02599_Yd.k(C05125_db.minecraft.Vs().T(n05682_a.boxCenter.x(), n05682_a.boxCenter.y(), n05682_a.boxCenter.z())).alX().akL()) continue;
                boolean bl2 = this.bQw.contains((Object)n05682_a);
                boolean bl3 = bl = c02367_UJ.lO() > (double)(n05682_a.boxCenter.x() - 15) && c02367_UJ.lO() < (double)(n05682_a.boxCenter.x() + 15) && c02367_UJ.lP() > (double)(n05682_a.boxCenter.y() - 12) && c02367_UJ.lP() < (double)(n05682_a.boxCenter.y() + 8) && c02367_UJ.lQ() > (double)(n05682_a.boxCenter.z() - 15) && c02367_UJ.lQ() < (double)(n05682_a.boxCenter.z() + 15);
                if (!bl2 && bl) {
                    C04083_ait.bhb.a(C06479_u.N07949_b.DRAGON_NEAR, System.currentTimeMillis());
                    C04083_ait.bhb.gV((Object)((Object)n05682_a) + " dragon near!");
                    C04083_ait.bhb.E(n05682_a.chatColor.getModColor());
                    C04083_ait.bhb.F(n05682_a.chatColor.getModColor());
                }
                if (bl2 == bl) continue;
                if (bl2) {
                    this.bQw.remove((Object)n05682_a);
                    continue;
                }
                this.bQw.add(n05682_a);
            }
        }
    }

    @C04049_aiL(aDU=20)
    private void aJb() {
        if (!this.bQz || !C04617_asx.isInDungeon()) {
            return;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        for (C02367_UJ c02367_UJ : C05125_db.minecraft.kA().getEntities()) {
            if (!c02367_UJ.XE() || this.bQv.getIfPresent((Object)c02367_UJ.WM()) != null) continue;
            N05682_a n05682_a = null;
            boolean bl = false;
            for (C02367_UJ c02367_UJ2 : C05125_db.minecraft.kA().e(c02367_UJ.lO() - 5.0, c02367_UJ.lP() - 5.0, c02367_UJ.lQ() - 5.0, c02367_UJ.lO() + 5.0, c02367_UJ.lP() + 5.0, c02367_UJ.lQ() + 5.0)) {
                String string;
                Matcher matcher;
                if (!c02367_UJ2.WP() || c02367_UJ2.XF() == null || c02367_UJ2.XF().getStackSize() == 0 || c02367_UJ2.XF().isEmpty() || !c02367_UJ2.XF().aaH() || !(matcher = bQs.matcher(string = C02489_WZ.getTextWithoutFormattingCodes(c02367_UJ2.XF().getDisplayName()))).matches()) continue;
                N05682_a n05682_a2 = N05682_a.from(matcher.group("relic"));
                if (n05682_a != null && n05682_a != n05682_a2) {
                    bl = true;
                }
                n05682_a = n05682_a2;
            }
            if (n05682_a == null || bl) continue;
            this.bQv.put((Object)c02367_UJ.WM(), n05682_a);
            this.bQw.add(n05682_a);
        }
    }

    @C04045_aiH
    private void c(C05228_fY c05228_fY) {
        if (!this.bQz) {
            return;
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        float f2 = C05125_db.minecraft.US().akf();
        if (this.bQA) {
            if (c04083_ait.m7p5DragonBoxes.isTrue()) {
                C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
                for (N05682_a n05682_a : N05682_a.values()) {
                    if (c02599_Yd.k(C05125_db.minecraft.Vs().T(n05682_a.boxCenter.x(), n05682_a.boxCenter.y(), n05682_a.boxCenter.z())).alX().akL()) continue;
                    C07034_ci.a((double)(n05682_a.boxCenter.x() - 15), (double)(n05682_a.boxCenter.y() - 12), (double)(n05682_a.boxCenter.z() - 15), 30.0, 20.0, 30.0, n05682_a.color, false, 3.0f, true, f2);
                }
            }
            if (c04083_ait.m7p5DragonCountdown.isTrue()) {
                long l = System.currentTimeMillis();
                for (N05682_a n05682_a : this.bQu.keySet()) {
                    long l2 = this.bQu.get((Object)n05682_a);
                    if (l > l2) continue;
                    double d2 = (double)(l2 - l) / 1000.0;
                    Vector3i vector3i = n05682_a.countdownRenderLocation;
                    C07034_ci.a(vector3i.x(), vector3i.y(), vector3i.z(), String.format(Locale.ROOT, "%.2f", d2) + "s", false, true, false, true, 3.0f);
                }
            }
        } else if (c04083_ait.m7p5RelicWaypoints.isTrue()) {
            for (N05682_a n05682_a : N05682_a.values()) {
                if (this.bQt.contains((Object)n05682_a)) continue;
                C07034_ci.a((double)n05682_a.relicUncollectedLocation.x(), (double)n05682_a.relicUncollectedLocation.y(), (double)n05682_a.relicUncollectedLocation.z(), n05682_a.color, true, f2);
            }
            if (this.bQB != null) {
                Vector3i vector3i = this.bQB.relicHomeLocation;
                C07034_ci.a((double)vector3i.x(), (double)vector3i.y(), (double)vector3i.z(), this.bQB.color, true, f2);
            }
        }
    }

    @C04045_aiH
    private void b(C05244_fo c05244_fo) {
        if (!c05244_fo.lb()) {
            return;
        }
        this.bQz = false;
        this.bQA = false;
        this.bQB = null;
        this.bQt.clear();
        this.bQu.clear();
    }

    public void a(double d2, double d3, double d4, int n, float f2, boolean bl, float f3, float f4, float f5) {
        if (!this.bQz || !this.bQA) {
            return;
        }
        if (n != 20 || d3 != 19.0 || (double)f3 != 2.0 || (double)f4 != 3.0 || (double)f5 != 2.0 || (double)f2 != 0.0 || !bl || d2 % 1.0 != 0.0 || d4 % 1.0 != 0.0) {
            return;
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        long l = System.currentTimeMillis();
        for (N05682_a n05682_a : N05682_a.values()) {
            if (!this.a(n05682_a.particleSpawnBoundingBox, d2, d3, d4) || this.bQu.get((Object)n05682_a) != null && this.bQu.get((Object)n05682_a) >= l - 1000L) continue;
            this.bQu.put(n05682_a, l + 5000L);
            if (!c04083_ait.m7p5DragonAlert.isTrue()) continue;
            Set<N05682_a> set = this.bQu.entrySet().stream().filter(entry -> l < (Long)entry.getValue()).map(Map.Entry::getKey).collect(Collectors.toSet());
            N05682_a n05682_a2 = this.h(set);
            C04083_ait.bhb.a(C06479_u.N07949_b.DRAGON_SPAWNING, System.currentTimeMillis());
            C04083_ait.bhb.gV((Object)((Object)n05682_a2) + " dragon is spawning!");
            C04083_ait.bhb.F(n05682_a2.chatColor.getModColor());
        }
    }

    private N05682_a h(Set<N05682_a> set) {
        for (N05682_a n05682_a : this.aXG()) {
            if (!set.contains((Object)n05682_a)) continue;
            return n05682_a;
        }
        return null;
    }

    private List<N05682_a> aXG() {
        C04145_akB c04145_akB = C04083_ait.bhE.aJB().map(c04246_alx -> c04246_alx.aKW().aJE()).orElse(null);
        if (c04145_akB == null || this.bQx.contains((Object)c04145_akB)) {
            return this.bQy;
        }
        return Lists.reverse(this.bQy);
    }

    @C04045_aiH
    private void a(C05162_eL c05162_eL) {
        if (!this.bQz || !this.bQA) {
            return;
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.m7p5DimensionalSlash.isFalse()) {
            return;
        }
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd == null) {
            return;
        }
        C02541_XY c02541_XY = c02599_Yd.k(c05162_eL.kx());
        if (c02541_XY == null || c02541_XY.akL() || c02541_XY.alX() == null) {
            return;
        }
        if (c02541_XY.alX().alK()) {
            C04083_ait.bhb.a(C06479_u.N07948_a.DIMENSIONAL_SLASH, System.currentTimeMillis());
        }
    }

    private boolean a(int[] nArray, double d2, double d3, double d4) {
        return d2 >= (double)nArray[0] && d2 <= (double)nArray[1] && d3 >= (double)nArray[2] && d3 <= (double)nArray[3] && d4 >= (double)nArray[4] && d4 <= (double)nArray[5];
    }

    private static enum N05682_a {
        ORANGE(new C02797_aCO(-1409483), new Vector3i(90, 21, 56), new Vector3i(92, 0, 56), new Vector3i(57, 6, 42), new int[]{82, 88, 15, 22, 53, 59}, new Vector3i(84, 18, 56), 'o', C02489_WZ.GOLD),
        BLUE(new C02797_aCO(-10254382), new Vector3i(89, 21, 94), new Vector3i(91, 0, 94), new Vector3i(59, 6, 44), new int[]{82, 88, 15, 22, 91, 97}, new Vector3i(84, 18, 95), 'b', C02489_WZ.BLUE),
        PURPLE(new C02797_aCO(-8506177), new Vector3i(56, 21, 130), new Vector3i(56, 0, 132), new Vector3i(54, 6, 41), new int[]{53, 59, 15, 22, 122, 128}, new Vector3i(57, 18, 125), 'p', C02489_WZ.LIGHT_PURPLE),
        GREEN(new C02797_aCO(-13219048), new Vector3i(22, 21, 94), new Vector3i(20, 0, 94), new Vector3i(49, 6, 44), new int[]{23, 29, 15, 22, 91, 97}, new Vector3i(26, 18, 95), 'g', C02489_WZ.GREEN),
        RED(new C02797_aCO(-6411481), new Vector3i(22, 21, 59), new Vector3i(20, 0, 59), new Vector3i(51, 6, 42), new int[]{24, 30, 15, 22, 56, 62}, new Vector3i(27, 18, 60), 'r', C02489_WZ.RED);

        public final Vector3i boxCenter;
        public final Vector3i relicUncollectedLocation;
        public final Vector3i relicHomeLocation;
        public final int[] particleSpawnBoundingBox;
        public final Vector3i countdownRenderLocation;
        public final C02797_aCO color;
        public final char colorChar;
        public final C02489_WZ chatColor;

        private N05682_a(C02797_aCO c02797_aCO, Vector3i vector3i, Vector3i vector3i2, Vector3i vector3i3, int[] nArray, Vector3i vector3i4, char c2, C02489_WZ c02489_WZ) {
            this.color = c02797_aCO;
            this.boxCenter = vector3i;
            this.relicUncollectedLocation = vector3i2;
            this.relicHomeLocation = vector3i3;
            this.particleSpawnBoundingBox = nArray;
            this.countdownRenderLocation = vector3i4;
            this.colorChar = c2;
            this.chatColor = c02489_WZ;
        }

        public static N05682_a from(String string) {
            if ((string = string.toLowerCase(Locale.ROOT).trim()).equals("orange")) {
                return ORANGE;
            }
            if (string.equals("blue")) {
                return BLUE;
            }
            if (string.equals("purple")) {
                return PURPLE;
            }
            if (string.equals("green")) {
                return GREEN;
            }
            return RED;
        }

        public static N05682_a fromColorChar(char c2) {
            for (N05682_a n05682_a : N05682_a.values()) {
                if (n05682_a.colorChar != c2) continue;
                return n05682_a;
            }
            return null;
        }
    }
}


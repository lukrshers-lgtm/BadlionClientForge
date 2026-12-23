/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.codec.binary.Base64
 *  org.joml.Vector2d
 *  org.joml.Vector2dc
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02373_UP;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02426_VP;
import net.badlion.a.C02464_WA;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02513_Wx;
import net.badlion.a.C02514_Wy;
import net.badlion.a.C02515_Wz;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02525_XI;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03208_aKB;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04171_akb;
import net.badlion.a.C04268_amS;
import net.badlion.a.C04301_amz;
import net.badlion.a.C04377_aoV;
import net.badlion.a.C04378_aoW;
import net.badlion.a.C04379_aoX;
import net.badlion.a.C04569_asB;
import net.badlion.a.C04612_ass;
import net.badlion.a.C04614_asu;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04843_axK;
import net.badlion.a.C05125_db;
import net.badlion.a.C05172_eV;
import net.badlion.a.C05219_fP;
import net.badlion.a.C05221_fR;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05228_fY;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06438_J;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06444_b;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06479_u;
import net.badlion.clientcommon.util.C07034_ci;
import org.apache.commons.codec.binary.Base64;
import org.joml.Vector2d;
import org.joml.Vector2dc;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3i;
import org.joml.Vector3ic;
import org.lwjgl.opengl.GL11;

public class C06437_I
extends C04054_aiQ {
    public static boolean bnU = false;
    public static final Map<String, Integer> bnV = new HashMap<String, Integer>();
    private static final Pattern bnW = Pattern.compile("(?<type>Tarantula Broodfather|Revenant Horror|Sven Packmaster|Voidgloom Seraph|Inferno Demonlord|Riftstalker Bloodfiend) (?<level>[IV]+)");
    private static final Pattern ALPHA_NUMERIC_PATTERN = Pattern.compile("[^a-z A-Z:0-9_/'.!\u00a7\\[\\]\u2764]");
    public static final C02797_aCO bnX = new C02797_aCO(-1);
    private static final List<String> bnY = Arrays.asList("CRYSTAL", "ASHEN", "SPIRIT", "AURIC", "IMMUNE");
    private final List<C04268_amS> bnZ = new ArrayList<C04268_amS>();
    private final C04379_aoX boa = new C04379_aoX();
    private boolean bob = false;
    private long boc = -1L;
    private long bod = -1L;
    private long boe = -1L;
    private long bof = -1L;
    private long bog = -1L;
    private C04377_aoV boh;
    private String boi;
    private final List<N07875_d> boj = new ArrayList<N07875_d>();
    private final List<N07876_e> bok = new ArrayList<N07876_e>();
    private final Set<Integer> bol = new HashSet<Integer>();
    private final List<N07872_a> bom = new ArrayList<N07872_a>();
    private final List<N07873_b> bon = new ArrayList<N07873_b>();
    private final Map<Integer, C02797_aCO> boo = new HashMap<Integer, C02797_aCO>();
    private C02367_UJ bop = null;
    private C02367_UJ boq = null;
    private boolean bor = false;
    private long bos = 0L;
    @C04045_aiH
    private final C04170_aka.N05315_a bot = new C04170_aka.N05315_a().aHX().aIa().hq("SLAYER QUEST STARTED!").a((C04171_akb c04171_akb, Matcher matcher) -> {
        this.bod = System.currentTimeMillis();
    });
    @C04045_aiH
    private final C04170_aka.N05315_a bou = new C04170_aka.N05315_a().aHX().aIa().ab(Arrays.asList("SLAYER QUEST COMPLETE!", "NICE! SLAYER BOSS SLAIN!")).a((C04171_akb c04171_akb, Matcher matcher) -> C04083_ait.bhY.d(C06444_b.N07890_b.SLAYER_BOSS));
    @C04045_aiH
    private final C04170_aka.N05315_a bov = new C04170_aka.N05315_a().aHX().aIa().hq("Your Slayer Quest has been cancelled!").a((C04171_akb c04171_akb, Matcher matcher) -> C04083_ait.bhY.d(C06444_b.N07890_b.SLAYER_BOSS));
    @C04045_aiH
    private final C04170_aka.N05315_a bow = new C04170_aka.N05315_a().aHX().aIa().hq("SLAYER QUEST FAILED!").a((C04171_akb c04171_akb, Matcher matcher) -> {
        C04083_ait.bhY.d(C06444_b.N07890_b.SLAYER_BOSS);
        this.aGM();
    });
    @C04045_aiH
    private final C04170_aka.N05315_a boy = new C04170_aka.N05315_a().aHX().aIa().b(Pattern.compile("(?<slayerType>[A-Za-z]+) Slayer LVL \\d - .+")).a((C04171_akb c04171_akb, Matcher matcher) -> {
        this.hf(matcher.group("slayerType"));
        this.bob = true;
    });
    @C04045_aiH
    private final C04170_aka.N05315_a boz = new C04170_aka.N05315_a().aHX().aIa().b(Pattern.compile("(?<slayerType>[A-Za-z]+) Slayer LVL (?<slayerLvl>([0-9.,]*)) - Next LVL in (?<amount>([0-9.,]*)) XP!")).a((C04171_akb c04171_akb, Matcher matcher) -> {
        if (C04083_ait.bhG.bob) {
            this.bob = false;
            return;
        }
        this.hf(matcher.group("slayerType"));
    });

    @C04049_aiL(aDU=5)
    private void aGI() {
        C02515_Wz c02515_Wz;
        C02514_Wy c02514_Wy;
        this.update();
        this.boh = null;
        this.bor = false;
        boolean bl = C05125_db.getInstance().fr().ordinal() >= C02749_aBT.v1_14.ordinal();
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ != null && (c02514_Wy = (c02515_Wz = c02374_UQ.Zc()).dr(1)) != null) {
            List<C02513_Wx> list = c02515_Wz.a(c02514_Wy);
            for (C02513_Wx c02513_Wx : list) {
                String string = c02513_Wx.getPlayerName();
                if (string == null || string.startsWith("#")) continue;
                C02464_WA c02464_WA = c02515_Wz.eq(string);
                String string2 = C02489_WZ.getTextWithoutFormattingCodes(c02464_WA == null ? string : c02464_WA.bd(bl ? "" : c02513_Wx.agi()));
                String string3 = ALPHA_NUMERIC_PATTERN.matcher(string2).replaceAll("");
                Matcher matcher = bnW.matcher(string3);
                if (matcher.matches()) {
                    switch (matcher.group("type")) {
                        case "Revenant Horror": {
                            this.boh = C04377_aoV.REVENANT;
                            break;
                        }
                        case "Tarantula Broodfather": {
                            this.boh = C04377_aoV.TARANTULA;
                            break;
                        }
                        case "Sven Packmaster": {
                            this.boh = C04377_aoV.SVEN;
                            break;
                        }
                        case "Voidgloom Seraph": {
                            this.boh = C04377_aoV.VOIDGLOOM;
                            break;
                        }
                        case "Inferno Demonlord": {
                            this.boh = C04377_aoV.INFERNO_DEMONLORD;
                            break;
                        }
                        case "Riftstalker Bloodfiend": {
                            this.boh = C04377_aoV.RIFTSTALKER_BLOODFIEND;
                        }
                    }
                    this.boi = matcher.group("level");
                }
                if (!"Slay the boss!".equals(string3)) continue;
                this.bor = true;
            }
        }
        if (this.boh != null && this.bor) {
            this.aGJ();
        } else {
            this.bop = null;
            this.boq = null;
        }
    }

    private void aGJ() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        String string = C04569_asB.bbd();
        for (C02367_UJ c02367_UJ : C05125_db.minecraft.kA().getEntities()) {
            String string2;
            String string3;
            if (!c02367_UJ.WP() || !c02367_UJ.WQ() || !(string3 = C02489_WZ.getTextWithoutFormattingCodes(c02367_UJ.WR())).startsWith("Spawned by: ") || !(string2 = string3.split(": ")[1]).equals(string)) continue;
            this.boq = c02367_UJ;
            double d2 = c02367_UJ.lO() - 0.5;
            double d3 = c02367_UJ.lP() - 6.0;
            double d4 = c02367_UJ.lQ() - 0.5;
            double d5 = 1.0;
            double d6 = 5.0;
            C02367_UJ c02367_UJ2 = null;
            double d7 = 100.0;
            for (C02367_UJ c02367_UJ3 : C05125_db.minecraft.kA().e(d2, d3, d4, d2 + d5, d3 + d6, d4 + d5)) {
                double d8;
                switch (this.boh) {
                    case REVENANT: {
                        if (c02367_UJ3.Xj()) break;
                        return;
                    }
                    case TARANTULA: {
                        if (c02367_UJ3.Xq() || c02367_UJ3.Xr()) break;
                        return;
                    }
                    case SVEN: {
                        if (c02367_UJ3.Xp()) break;
                        return;
                    }
                    case VOIDGLOOM: {
                        if (c02367_UJ3.Xo()) break;
                        return;
                    }
                    case INFERNO_DEMONLORD: {
                        if (c02367_UJ3.WU()) break;
                        return;
                    }
                    case RIFTSTALKER_BLOODFIEND: {
                        if (c02367_UJ3.WD() && !c02367_UJ3.lb()) break;
                        return;
                    }
                }
                if (!((d8 = c02367_UJ3.f(c02367_UJ)) < d7)) continue;
                d7 = d8;
                c02367_UJ2 = c02367_UJ3;
            }
            if (c02367_UJ2 == null) continue;
            this.bop = c02367_UJ2;
        }
    }

    public C04377_aoV aGK() {
        return this.boh;
    }

    public String aGL() {
        return this.boi;
    }

    private void hf(String string) {
        C04377_aoV c04377_aoV = C04377_aoV.fromMobType(string);
        if (c04377_aoV != null) {
            C04378_aoW c04378_aoW = C04083_ait.bhr.aFf().slayerData;
            this.boc = System.currentTimeMillis();
            if (this.bod != -1L && this.boi != null) {
                double d2 = 1.0;
                if (C04083_ait.bhM.a(C04301_amz.N05468_c.SLAYER_EXP_BUFF)) {
                    d2 += 0.25;
                }
                C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().aDv().a(c04377_aoV, d2 * (double)bnV.get(this.boi).intValue());
            }
            this.boe = -1L;
            this.bod = -1L;
            this.bof = -1L;
            this.bog = -1L;
            this.boi = null;
            this.a(c04378_aoW.aSq(), c04377_aoV, 1);
            c04378_aoW.a(c04377_aoV);
            C04083_ait.bhr.save();
        }
    }

    private void aGM() {
        this.boe = -1L;
        this.bod = -1L;
        this.boi = null;
    }

    /*
     * Unable to fully structure code
     */
    public void W(List<C04268_amS> var1_1) {
        this.bnZ.removeIf((Predicate<C04268_amS>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, a(net.badlion.a.C04268_amS ), (Lnet/badlion/a/C04268_amS;)Z)());
        this.bnZ.addAll(var1_1);
        var2_2 = C04083_ait.bhr.aFf().slayerData;
        if (var2_2.aSs() == null || this.boc == -1L || System.currentTimeMillis() - this.boc > 30000L) {
            return;
        }
        var3_3 = var2_2.aSr();
        for (C04268_amS var5_5 : this.bnZ) {
            if (var5_5.aOz() < 1 || var5_5.aOy() == null) continue;
            var6_6 = var5_5.aOy().getString("id");
            block11: for (C04614_asu var10_10 : var2_2.aSs().getDrops()) {
                if (!var10_10.getSkyblockID().equals(var6_6)) continue;
                if (var10_10.getExtraId() == null) ** GOTO lbl-1000
                var11_11 = var6_6;
                var12_12 = -1;
                switch (var11_11.hashCode()) {
                    case 2527034: {
                        if (!var11_11.equals("RUNE")) break;
                        var12_12 = 0;
                        break;
                    }
                    case 1968673840: {
                        if (!var11_11.equals("ENCHANTED_BOOK")) break;
                        var12_12 = 1;
                        break;
                    }
                    case -1929101933: {
                        if (!var11_11.equals("POTION")) break;
                        var12_12 = 2;
                    }
                }
                switch (var12_12) {
                    case 0: {
                        var13_13 = var5_5.aOy().en("runes");
                        var14_14 = var13_13.adz();
                        if (var14_14.isEmpty() || !var10_10.getExtraId().equals(var14_14.iterator().next())) {
                            continue block11;
                        }
                        ** GOTO lbl46
                    }
                    case 1: {
                        var13_13 = var5_5.aOy().en("enchantments");
                        if (var13_13 != null && (var14_14 = var13_13.adz()).size() == 1) {
                            var15_15 = var14_14.iterator().next();
                            if (!(var15_15 = var15_15 + ";" + var13_13.ek(var15_15)).equals(var10_10.getExtraId())) {
                                continue block11;
                            }
                        }
                        ** GOTO lbl46
                    }
                    case 2: {
                        var13_13 = var5_5.aOy().n("effects", 10);
                        if (var13_13 != null && var13_13.adB() == 1 && !(var15_15 = (var14_14 = var13_13.cY(0)).getString("effect") + ";" + var14_14.ek("level")).equals(var10_10.getExtraId())) continue block11;
                    }
lbl46:
                    // 4 sources

                    default: lbl-1000:
                    // 2 sources

                    {
                        this.a(var3_3, var10_10, var5_5.aOz());
                    }
                }
            }
        }
        C04083_ait.bhr.save();
        this.bnZ.clear();
    }

    private void update() {
        this.boa.update();
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (C04617_asx.getCurrentLocation() != null && C04617_asx.getCurrentLocation().isInEnd()) {
            Object c02367_UJ2;
            Object object;
            long l = System.currentTimeMillis() - 15000L;
            Object object3 = this.boj.iterator();
            while (object3.hasNext()) {
                boolean bl;
                N07875_d n07875_d = object3.next();
                boolean bl2 = bl = n07875_d.time < l || n07875_d.qw.isDead();
                if (!bl && !n07875_d.boI.isEmpty()) {
                    Iterator object4 = n07875_d.boI.iterator();
                    while (object4.hasNext()) {
                        object = ((N07874_c)object4.next()).boD;
                        c02367_UJ2 = C05125_db.minecraft.kA().k(C05125_db.minecraft.Vs().T(((Vector3i)object).x, ((Vector3i)object).y, ((Vector3i)object).z));
                        if (c02367_UJ2.alX().aay()) continue;
                        object4.remove();
                    }
                }
                if (!bl) continue;
                object3.remove();
            }
            this.bok.removeIf(n07876_e -> ((N07876_e)n07876_e).time < l || ((N07876_e)n07876_e).qw.isDead());
            object3 = C05125_db.minecraft.kA();
            if (object3 == null) {
                return;
            }
            boolean bl = c04083_ait.alertVoidgloomSkull.isTrue();
            for (C02367_UJ list : object3.getEntities()) {
                if (C04617_asx.getCurrentLocation() == null || !C04617_asx.getCurrentLocation().isInEnd() || !list.WP() || !(list.f(C05125_db.minecraft.UQ()) < 100.0) || (object = ((C02373_UP)list).cI(4)).isEmpty() || !object.aaN() || (c02367_UJ2 = object.aaO()) == null) continue;
                String string = null;
                if (C05125_db.getInstance().fr().is1_20_6AndUp()) {
                    C02425_VO c02425_VO;
                    if (c02367_UJ2.ej("components") && c02367_UJ2.en("components").ej("minecraft:profile") && (c02425_VO = c02367_UJ2.en("components").en("minecraft:profile")).ej("properties")) {
                        C02426_VP c02426_VP = c02425_VO.em("properties");
                        if (c02426_VP.adB() == 0) continue;
                        string = c02426_VP.cY(0).getString("value");
                    }
                } else if (c02367_UJ2.ej("SkullOwner")) {
                    string = c02367_UJ2.en("SkullOwner").en("Properties").n("textures", 10).cY(0).getString("Value");
                }
                if (string == null || !(string = new String(Base64.decodeBase64(string))).contains("eb07594e2df273921a77c101d0bfdfa1115abed5b9b2029eb496ceba9bdbb4b3")) continue;
                if (c04083_ait.voidgloomSkullHighlight.isTrue()) {
                    C04083_ait.bhG.v(list);
                }
                if (!bl || C04083_ait.bhb.aFB() != null) continue;
                C04083_ait.bhb.a(C06479_u.N07949_b.VOIDGLOOM_SKULL, System.currentTimeMillis());
                C05125_db.minecraft.UQ().b("random.pop", 1.0f, 1.0f);
            }
        } else {
            Object object;
            Object object5 = this.bom.iterator();
            while (object5.hasNext()) {
                object = object5.next();
                if (!((N07872_a)object).aHa()) continue;
                object5.remove();
            }
            object5 = this.bon.iterator();
            while (object5.hasNext()) {
                object = (N07873_b)object5.next();
                if (!((N07873_b)object).aHa()) continue;
                object5.remove();
            }
            object5 = C05125_db.minecraft.kA();
            object = C05125_db.minecraft.UQ();
            if (object5 == null || object == null) {
                this.bol.clear();
                this.boo.clear();
            } else {
                Iterator<Integer> iterator = this.bol.iterator();
                while (iterator.hasNext()) {
                    int n = iterator.next();
                    C02367_UJ c02367_UJ = object5.ea(n);
                    if (c02367_UJ == null || c02367_UJ.isDead() || c02367_UJ.f((C02367_UJ)object) > 1600.0) {
                        iterator.remove();
                        continue;
                    }
                    if (c04083_ait.colorBlazeSlayer.isTrue()) {
                        List<C02367_UJ> list = c02367_UJ.kA().e(c02367_UJ.lO() - 3.0, c02367_UJ.lP() - 1.0, c02367_UJ.lQ() - 3.0, c02367_UJ.lO() + 3.0, c02367_UJ.lP() + 3.0, c02367_UJ.lQ() + 3.0);
                        for (C02367_UJ c02367_UJ2 : list) {
                            String string;
                            if (!c02367_UJ2.WP() || !c02367_UJ2.WQ() || !bnY.contains(string = C02489_WZ.getTextWithoutFormattingCodes(c02367_UJ2.WR().split(" ")[0]))) continue;
                            switch (string) {
                                case "CRYSTAL": {
                                    this.boo.put(n, C02489_WZ.AQUA.getModColor());
                                    break;
                                }
                                case "ASHEN": {
                                    this.boo.put(n, C02489_WZ.GRAY.getModColor());
                                    break;
                                }
                                case "SPIRIT": {
                                    this.boo.put(n, C02489_WZ.WHITE.getModColor());
                                    break;
                                }
                                case "AURIC": {
                                    this.boo.put(n, C02489_WZ.YELLOW.getModColor());
                                    break;
                                }
                                case "IMMUNE": {
                                    this.boo.remove(n);
                                }
                            }
                        }
                    }
                    int n2 = C02524_XH.w(c02367_UJ.lO());
                    int n3 = C02524_XH.w(c02367_UJ.lP());
                    int n4 = C02524_XH.w(c02367_UJ.lQ());
                    int string = 10;
                    int n5 = 3;
                    int n6 = string * 2;
                    int n7 = n5 + 1;
                    Vector3i vector3i = new Vector3i();
                    HashSet<Integer> hashSet = new HashSet<Integer>();
                    if (this.bop == null || this.bop.zM()) continue;
                    for (int i = 0; i < n6; ++i) {
                        for (int j = 0; j < n7; ++j) {
                            block23: for (int k = 0; k < n6; ++k) {
                                C02541_XY c02541_XY;
                                vector3i.set(n2 - string + i, n3 - n5 + j, n4 - string + k);
                                if (!hashSet.add(vector3i.hashCode()) || !(c02541_XY = C05125_db.minecraft.kA().k(C05125_db.minecraft.Vs().T(vector3i.x, vector3i.y, vector3i.z))).alX().alc()) continue;
                                ArrayList<Vector3i> arrayList = new ArrayList<Vector3i>();
                                arrayList.add(new Vector3i(vector3i.x, vector3i.y, vector3i.z));
                                this.a(arrayList, vector3i.x + 1, vector3i.y, vector3i.z, hashSet, vector3i);
                                this.a(arrayList, vector3i.x - 1, vector3i.y, vector3i.z, hashSet, vector3i);
                                this.a(arrayList, vector3i.x, vector3i.y, vector3i.z + 1, hashSet, vector3i);
                                this.a(arrayList, vector3i.x, vector3i.y, vector3i.z - 1, hashSet, vector3i);
                                if (arrayList.size() < 4) continue;
                                for (N07873_b n07873_b : this.bon) {
                                    if (!n07873_b.boC.equals(arrayList)) continue;
                                    continue block23;
                                }
                                this.bon.add(new N07873_b(n, arrayList, null));
                                if (!c04083_ait.alertFirePit.isTrue()) continue;
                                C04083_ait.bhb.a(C06479_u.N07949_b.FIRE_PIT_ALERT, System.currentTimeMillis());
                            }
                        }
                    }
                }
            }
        }
    }

    private void a(List<Vector3i> list, int n, int n2, int n3, Set<Integer> set, Vector3i vector3i) {
        if (list.size() > 10) {
            return;
        }
        vector3i.set(n, n2, n3);
        if (!set.add(vector3i.hashCode())) {
            return;
        }
        C02541_XY c02541_XY = C05125_db.minecraft.kA().k(C05125_db.minecraft.Vs().T(n, n2, n3));
        if (c02541_XY.alX().alc()) {
            list.add(new Vector3i(n, n2, n3));
            this.a(list, n + 1, n2, n3, set, vector3i);
            this.a(list, n - 1, n2, n3, set, vector3i);
            this.a(list, n, n2, n3 + 1, set, vector3i);
            this.a(list, n, n2, n3 - 1, set, vector3i);
        }
    }

    @C04045_aiH
    private void b(C05228_fY c05228_fY) {
        double d2;
        Vector3i vector3i;
        Object object;
        boolean bl;
        C04617_asx c04617_asx = C04617_asx.getCurrentLocation();
        if (c04617_asx == null) {
            return;
        }
        C04083_ait c04083_ait = C04054_aiQ.getSkyblockAddons();
        float f2 = c05228_fY.lY();
        this.boa.cZ(f2);
        if (c04617_asx.isInEnd()) {
            boolean bl2 = bl = !this.bok.isEmpty();
            if (!bl) {
                for (N07875_d object2 : this.boj) {
                    if (object2.boI.isEmpty()) continue;
                    bl = true;
                    break;
                }
            }
            if (this.bos != 0L) {
                bl = true;
            }
        } else {
            bl = c04617_asx.isInNether() ? !this.bom.isEmpty() || !this.bon.isEmpty() : false;
        }
        if (!bl) {
            return;
        }
        if (c04083_ait.voidgloomBeaconHighlight.isTrue() && !this.boj.isEmpty()) {
            object = new HashSet();
            for (N07875_d n07875_d : this.boj) {
                for (N07874_c n07874_c : n07875_d.aHd()) {
                    if (!object.add(n07874_c)) continue;
                    vector3i = n07874_c.boD;
                    C07034_ci.a((Vector3ic)vector3i, c04083_ait.voidgloomBeaconColor, true, false, f2);
                }
            }
        }
        if (c04083_ait.voidgloomSkullHighlight.isTrue() && !this.bok.isEmpty()) {
            for (N07876_e n07876_e : this.bok) {
                double d3 = n07876_e.qw.lO() - 0.5;
                double d4 = n07876_e.qw.lP() + 0.5;
                d2 = n07876_e.qw.lQ() - 0.5;
                C07034_ci.a(d3, d4, d2, 1.0, 1.0, 1.0, c04083_ait.voidgloomSkullColor, true, false, f2);
            }
        }
        if (c04083_ait.voidgloomBeaconTimer.isTrue()) {
            object = new HashSet();
            for (N07875_d n07875_d : this.boj) {
                for (N07874_c n07874_c : n07875_d.aHd()) {
                    if (!object.add(n07874_c)) continue;
                    vector3i = n07874_c.boD;
                    d2 = (double)vector3i.x + 0.5;
                    double d5 = (double)vector3i.y + 1.2;
                    double d6 = (double)vector3i.z + 0.5;
                    long l = 5000L - (System.currentTimeMillis() - n07874_c.boE);
                    if (l <= 0L) continue;
                    long l2 = l / 10L % 100L;
                    String string = l / 1000L + "." + (l2 < 10L ? "0" : "") + l2;
                    C07034_ci.a(d2, d5 + 0.5, d6, string, false, true, false, true, f2);
                }
            }
        }
        if (c04083_ait.firePillarHighlight.isTrue() && !this.bom.isEmpty()) {
            for (N07872_a n07872_a : this.bom) {
                for (Object object2 : n07872_a.boC) {
                    C07034_ci.a((Vector3ic)object2, c04083_ait.firePillarHighlightColor, true, false, f2);
                }
            }
        }
        if (c04083_ait.firePitHighlight.isTrue() && !this.bon.isEmpty()) {
            for (N07873_b n07873_b : this.bon) {
                for (Object object2 : n07873_b.boC) {
                    C07034_ci.a((Vector3ic)object2, c04083_ait.firePitHighlightColor, true, false, f2);
                }
            }
        }
        if (c04083_ait.voidgloomBeaconBeam.isTrue()) {
            object = new HashSet();
            for (N07875_d n07875_d : this.boj) {
                for (N07874_c n07874_c : n07875_d.aHd()) {
                    if (!object.add(n07874_c)) continue;
                    this.a(n07874_c, c04083_ait.voidgloomBeaconColor, c04083_ait.voidgloomBeaconBeamMode);
                }
            }
        }
        if (this.bos != 0L && this.bop != null && c04083_ait.showVoidgloomLazerTimer.isTrue()) {
            object = String.format("\u00a7a\u00a7lLazer: \u00a7c\u00a7l%.2f", 8.2 - (double)(System.currentTimeMillis() - this.bos) / 1000.0);
            double d7 = this.bop.lO();
            double d8 = this.bop.lP() + 1.2;
            double d9 = this.bop.lQ();
            C07034_ci.a(d7, d8, d9, (String)object, false, true, false, f2);
        }
    }

    private <K> void a(Map<K, Integer> map, K k, int n) {
        map.put(k, map.computeIfAbsent(k, object -> 0) + n);
    }

    public void b(C02367_UJ c02367_UJ, double d2, double d3, double d4) {
        N07875_d n07875_d2 = this.boj.stream().filter(n07875_d -> c02367_UJ == ((N07875_d)n07875_d).qw).findFirst().orElse(null);
        if (n07875_d2 != null) {
            n07875_d2.time = System.currentTimeMillis();
            n07875_d2.boJ = new Vector3d(d2, d3, d4);
            return;
        }
        this.boj.add(new N07875_d(c02367_UJ, new Vector3d(d2, d3, d4), null));
    }

    public void v(C02367_UJ c02367_UJ) {
        for (N07876_e n07876_e : this.bok) {
            if (c02367_UJ != n07876_e.qw) continue;
            return;
        }
        this.bok.add(new N07876_e(c02367_UJ, null));
    }

    private void a(N07874_c n07874_c, C02797_aCO c02797_aCO, C04843_axK.N06148_b n06148_b) {
        N07874_c n07874_c2;
        C05125_db.iW.aew();
        Vector3dc vector3dc = C05125_db.ja.aff();
        double d2 = (double)((N07874_c)n07874_c).boD.x + 0.5 - vector3dc.x() - 0.5;
        double d3 = (double)((N07874_c)n07874_c).boD.y - vector3dc.y();
        double d4 = (double)((N07874_c)n07874_c).boD.z + 0.5 - vector3dc.z() - 0.5;
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        int n = (int)(c02599_Yd.and() - n07874_c.boG);
        n07874_c.boG = c02599_Yd.and();
        if (n > 1) {
            n07874_c2 = n07874_c;
            n07874_c2.boF = n07874_c2.boF - (float)n / 40.0f;
            if (n07874_c.boF < 0.0f) {
                n07874_c.boF = 0.0f;
            }
        }
        n07874_c2 = n07874_c;
        n07874_c2.boF = n07874_c2.boF + 0.025f;
        if (n07874_c.boF > 1.0f) {
            n07874_c.boF = 1.0f;
        }
        float f2 = n07874_c.boF;
        C05125_db.iW.i(516, 0.1f);
        boolean bl = false;
        int n2 = 255 - (int)Math.ceil(d3);
        if (f2 > 0.0f) {
            C02496_Wg c02496_Wg = C05125_db.ja;
            if (n06148_b == C04843_axK.N06148_b.MATRIX) {
                C05125_db.minecraft.UN().q(C04843_axK.cmP);
            } else {
                C05125_db.minecraft.UN().q(C04843_axK.cmO);
            }
            if (!C05125_db.getInstance().fr().is1_17AndUp()) {
                GL11.glTexParameterf((int)3553, (int)10242, (float)10497.0f);
                GL11.glTexParameterf((int)3553, (int)10243, (float)10497.0f);
            }
            C05125_db.iW.adX();
            C05125_db.iW.aek();
            C05125_db.iW.aeb();
            C05125_db.iW.dM(true);
            C05125_db.iW.n(770, 1, 1, 0);
            double d5 = (float)C05125_db.minecraft.kA().and() + C05125_db.minecraft.US().akf();
            double d6 = C02524_XH.x(-d5 * 0.2 - (double)C02524_XH.w(-d5 * 0.1));
            float f3 = (float)c02797_aCO.Ay().getRed() / 255.0f;
            float f4 = (float)c02797_aCO.Ay().getGreen() / 255.0f;
            float f5 = (float)c02797_aCO.Ay().getBlue() / 255.0f;
            double d7 = d5 * 0.025 * -1.5;
            double d8 = 0.5 + C02524_XH.cos(d7 + 2.356194490192345) * 0.2;
            double d9 = 0.5 + C02524_XH.sin(d7 + 2.356194490192345) * 0.2;
            double d10 = 0.5 + C02524_XH.cos(d7 + 0.7853981633974483) * 0.2;
            double d11 = 0.5 + C02524_XH.sin(d7 + 0.7853981633974483) * 0.2;
            double d12 = 0.5 + C02524_XH.cos(d7 + 3.9269908169872414) * 0.2;
            double d13 = 0.5 + C02524_XH.sin(d7 + 3.9269908169872414) * 0.2;
            double d14 = 0.5 + C02524_XH.cos(d7 + 5.497787143782138) * 0.2;
            double d15 = 0.5 + C02524_XH.sin(d7 + 5.497787143782138) * 0.2;
            double d16 = -1.0 + d6;
            double d17 = (double)((float)n2 * f2) * 2.5 + d16;
            if (n06148_b == C04843_axK.N06148_b.BEACON) {
                c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_TEX_COLOR);
                c02496_Wg.A(d2 + d8, d3 + (double)bl, d4 + d9).b(1.0, d17).B(f3, f4, f5, 1.0f).endVertex();
                c02496_Wg.A(d2 + d8, d3 + (double)n2, d4 + d9).b(1.0, d16).B(f3, f4, f5, 1.0f).endVertex();
                c02496_Wg.A(d2 + d10, d3 + (double)n2, d4 + d11).b(0.0, d16).B(f3, f4, f5, 1.0f).endVertex();
                c02496_Wg.A(d2 + d10, d3 + (double)bl, d4 + d11).b(0.0, d17).B(f3, f4, f5, 1.0f).endVertex();
                c02496_Wg.A(d2 + d14, d3 + (double)bl, d4 + d15).b(1.0, d17).B(f3, f4, f5, 1.0f).endVertex();
                c02496_Wg.A(d2 + d14, d3 + (double)n2, d4 + d15).b(1.0, d16).B(f3, f4, f5, 1.0f).endVertex();
                c02496_Wg.A(d2 + d12, d3 + (double)n2, d4 + d13).b(0.0, d16).B(f3, f4, f5, 1.0f).endVertex();
                c02496_Wg.A(d2 + d12, d3 + (double)bl, d4 + d13).b(0.0, d17).B(f3, f4, f5, 1.0f).endVertex();
                c02496_Wg.A(d2 + d10, d3 + (double)bl, d4 + d11).b(1.0, d17).B(f3, f4, f5, 1.0f).endVertex();
                c02496_Wg.A(d2 + d10, d3 + (double)n2, d4 + d11).b(1.0, d16).B(f3, f4, f5, 1.0f).endVertex();
                c02496_Wg.A(d2 + d14, d3 + (double)n2, d4 + d15).b(0.0, d16).B(f3, f4, f5, 1.0f).endVertex();
                c02496_Wg.A(d2 + d14, d3 + (double)bl, d4 + d15).b(0.0, d17).B(f3, f4, f5, 1.0f).endVertex();
                c02496_Wg.A(d2 + d12, d3 + (double)bl, d4 + d13).b(1.0, d17).B(f3, f4, f5, 1.0f).endVertex();
                c02496_Wg.A(d2 + d12, d3 + (double)n2, d4 + d13).b(1.0, d16).B(f3, f4, f5, 1.0f).endVertex();
                c02496_Wg.A(d2 + d8, d3 + (double)n2, d4 + d9).b(0.0, d16).B(f3, f4, f5, 1.0f).endVertex();
                c02496_Wg.A(d2 + d8, d3 + (double)bl, d4 + d9).b(0.0, d17).B(f3, f4, f5, 1.0f).endVertex();
                c02496_Wg.RI();
            }
            C05125_db.iW.aea();
            C05125_db.iW.n(770, 771, 1, 0);
            C05125_db.iW.dM(false);
            double d18 = -1.0 + d6;
            double d19 = (double)((float)n2 * f2) + d18;
            c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_TEX_COLOR);
            c02496_Wg.A(d2 + 0.2, d3 + (double)bl, d4 + 0.2).b(1.0, d19).B(f3, f4, f5, 0.125f).endVertex();
            c02496_Wg.A(d2 + 0.2, d3 + (double)n2, d4 + 0.2).b(1.0, d18).B(f3, f4, f5, 0.125f).endVertex();
            c02496_Wg.A(d2 + 0.8, d3 + (double)n2, d4 + 0.2).b(0.0, d18).B(f3, f4, f5, 0.125f).endVertex();
            c02496_Wg.A(d2 + 0.8, d3 + (double)bl, d4 + 0.2).b(0.0, d19).B(f3, f4, f5, 0.125f).endVertex();
            c02496_Wg.A(d2 + 0.8, d3 + (double)bl, d4 + 0.8).b(1.0, d19).B(f3, f4, f5, 0.125f).endVertex();
            c02496_Wg.A(d2 + 0.8, d3 + (double)n2, d4 + 0.8).b(1.0, d18).B(f3, f4, f5, 0.125f).endVertex();
            c02496_Wg.A(d2 + 0.2, d3 + (double)n2, d4 + 0.8).b(0.0, d18).B(f3, f4, f5, 0.125f).endVertex();
            c02496_Wg.A(d2 + 0.2, d3 + (double)bl, d4 + 0.8).b(0.0, d19).B(f3, f4, f5, 0.125f).endVertex();
            c02496_Wg.A(d2 + 0.8, d3 + (double)bl, d4 + 0.2).b(1.0, d19).B(f3, f4, f5, 0.125f).endVertex();
            c02496_Wg.A(d2 + 0.8, d3 + (double)n2, d4 + 0.2).b(1.0, d18).B(f3, f4, f5, 0.125f).endVertex();
            c02496_Wg.A(d2 + 0.8, d3 + (double)n2, d4 + 0.8).b(0.0, d18).B(f3, f4, f5, 0.125f).endVertex();
            c02496_Wg.A(d2 + 0.8, d3 + (double)bl, d4 + 0.8).b(0.0, d19).B(f3, f4, f5, 0.125f).endVertex();
            c02496_Wg.A(d2 + 0.2, d3 + (double)bl, d4 + 0.8).b(1.0, d19).B(f3, f4, f5, 0.125f).endVertex();
            c02496_Wg.A(d2 + 0.2, d3 + (double)n2, d4 + 0.8).b(1.0, d18).B(f3, f4, f5, 0.125f).endVertex();
            c02496_Wg.A(d2 + 0.2, d3 + (double)n2, d4 + 0.2).b(0.0, d18).B(f3, f4, f5, 0.125f).endVertex();
            c02496_Wg.A(d2 + 0.2, d3 + (double)bl, d4 + 0.2).b(0.0, d19).B(f3, f4, f5, 0.125f).endVertex();
            c02496_Wg.RI();
            C05125_db.iW.adW();
            C05125_db.iW.aen();
            C05125_db.iW.dM(true);
        }
        C05125_db.iW.aex();
    }

    public boolean aGN() {
        return this.boj.stream().anyMatch(n07875_d -> !((N07875_d)n07875_d).boI.isEmpty());
    }

    public N07874_c I(double d2, double d3, double d4) {
        N07874_c n07874_c = null;
        double d5 = Double.MAX_VALUE;
        for (N07875_d n07875_d : this.boj) {
            for (N07874_c n07874_c2 : n07875_d.boI) {
                double d6 = (double)((N07874_c)n07874_c2).boD.x - d2;
                double d7 = (double)((N07874_c)n07874_c2).boD.y - d3;
                double d8 = (double)((N07874_c)n07874_c2).boD.y - d4;
                double d9 = d6 * d6 + d7 * d7 + d8 * d8;
                if (n07874_c != null && !(d9 < d5)) continue;
                n07874_c = n07874_c2;
                d5 = d9;
            }
        }
        return n07874_c;
    }

    public boolean aGO() {
        return !this.bok.isEmpty();
    }

    public void a(C04083_ait c04083_ait, C02367_UJ c02367_UJ, int n, int n2) {
        int n3 = c02367_UJ.WC();
        for (N07872_a n07872_a : this.bom) {
            if (n07872_a.boB != n3) continue;
            n07872_a.b(n, n2, c04083_ait);
            return;
        }
        ArrayList arrayList = new ArrayList(4);
        int n4 = (int)c02367_UJ.lO() - 1;
        int n5 = (int)c02367_UJ.lP();
        int n6 = (int)c02367_UJ.lQ() - 1;
        for (int i = -1; i < 3; ++i) {
            C02541_XY c02541_XY = c02367_UJ.kA().k(C05125_db.minecraft.Vs().T(n4, n5 - i, n6));
            if (!c02541_XY.amj()) continue;
            arrayList.add(new Vector3i(n4, n5 - i, n6));
        }
        if (!arrayList.isEmpty()) {
            this.bom.add(new N07872_a(n3, arrayList, n, n2, null));
        }
    }

    public void w(C02367_UJ c02367_UJ) {
        this.bol.add(c02367_UJ.WC());
    }

    public boolean aGP() {
        return !this.bom.isEmpty();
    }

    public boolean aGQ() {
        return !this.bon.isEmpty();
    }

    public boolean aGR() {
        return this.bor;
    }

    public Optional<C02367_UJ> aGS() {
        return Optional.ofNullable(this.bop);
    }

    public Optional<C02367_UJ> aGT() {
        return Optional.ofNullable(this.boq);
    }

    public Map<Integer, C02797_aCO> aGU() {
        return this.boo;
    }

    public Set<Integer> aGV() {
        return this.bol;
    }

    public long aGW() {
        return this.bod;
    }

    public long aGX() {
        return this.boe;
    }

    public void H(long l) {
        this.boe = l;
    }

    @C04045_aiH
    private void b(C05221_fR c05221_fR) {
        this.boa.b(c05221_fR);
    }

    @C04045_aiH
    private void b(C05172_eV c05172_eV) {
        if (C04617_asx.getCurrentLocation() == null || !C04617_asx.getCurrentLocation().isInEnd()) {
            return;
        }
        if (!c05172_eV.kw().WP() || c05172_eV.kw().XF() == null) {
            return;
        }
        N07875_d n07875_d = null;
        double d2 = Double.POSITIVE_INFINITY;
        for (N07875_d n07875_d2 : this.boj) {
            double d3 = n07875_d2.qw.f(c05172_eV.kw());
            if (!(d3 < d2)) continue;
            d2 = d3;
            n07875_d = n07875_d2;
        }
        if (d2 > 225.0) {
            return;
        }
        n07875_d.aHe().add(new N07877_f(c05172_eV.kw(), n07875_d, null));
    }

    private void aGY() {
        long l = System.currentTimeMillis();
        if (this.bod != -1L && this.boe != -1L) {
            if (this.bof == -1L) {
                this.bof = this.boe - this.bod;
            }
            this.bog = l - this.boe;
        }
        if (!C04617_asx.isOnSkyblock() || this.bod == -1L || this.boe != -1L) {
            return;
        }
        for (C04612_ass.N05863_a n05863_a : C04612_ass.aSz()) {
            if (!n05863_a.baP().equals("Slay the boss!")) continue;
            this.boe = l;
            C04083_ait.bhY.b(C06444_b.N07890_b.SLAYER_BOSS);
            break;
        }
    }

    @C04045_aiH
    private void e(C05223_fT c05223_fT) {
        this.aGY();
        for (N07875_d n07875_d : this.boj) {
            n07875_d.tick();
        }
        if (!C04377_aoV.VOIDGLOOM.equals((Object)this.aGK()) || !this.bor || this.bop == null) {
            return;
        }
        if (this.bop.XQ()) {
            if (this.bos == 0L) {
                this.bos = System.currentTimeMillis();
            }
        } else {
            this.bos = 0L;
        }
    }

    @C04045_aiH
    private void a(C05219_fP c05219_fP) {
        if (c05219_fP.lG() <= 0) {
            return;
        }
        C04378_aoW c04378_aoW = C04083_ait.bhr.aFf().slayerData;
        if (c04378_aoW.aSs() == null || this.boc == -1L || System.currentTimeMillis() - this.boc > 30000L) {
            return;
        }
        Map<C04614_asu, Integer> map = c04378_aoW.aSr();
        for (C04614_asu c04614_asu : c04378_aoW.aSs().getDrops()) {
            if (!c05219_fP.lK().equals(c04614_asu.getSkyblockID())) continue;
            this.a(map, c04614_asu, c05219_fP.lG());
        }
    }

    public long aGZ() {
        return this.bog;
    }

    private static /* synthetic */ boolean a(C04268_amS c04268_amS) {
        return c04268_amS.aOA() > 1000L;
    }

    static {
        bnV.put("I", 5);
        bnV.put("II", 25);
        bnV.put("III", 100);
        bnV.put("IV", 500);
        bnV.put("V", 1500);
    }

    private static class N07873_b {
        private final int boB;
        private final List<Vector3i> boC;

        private N07873_b(int n, List<Vector3i> list) {
            this.boB = n;
            this.boC = list;
        }

        private boolean aHa() {
            C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
            if (c02599_Yd == null) {
                return true;
            }
            C02367_UJ c02367_UJ = c02599_Yd.ea(this.boB);
            if (c02367_UJ == null || c02367_UJ.isDead()) {
                return true;
            }
            boolean bl = false;
            for (Vector3i vector3i : this.boC) {
                if (c02599_Yd.k(C05125_db.minecraft.Vs().T(vector3i.x, vector3i.y, vector3i.z)).alX().alc()) continue;
                bl = true;
            }
            return bl;
        }

        /* synthetic */ N07873_b(int n, List list, C06438_J c06438_J) {
            this(n, list);
        }
    }

    private static class N07872_a {
        private final int boB;
        private final List<Vector3i> boC;
        private int time;
        private int bbS;

        private N07872_a(int n, List<Vector3i> list, int n2, int n3) {
            this.boB = n;
            this.boC = list;
            this.time = n2;
            this.bbS = n3;
        }

        private void b(int n, int n2, C04083_ait c04083_ait) {
            this.time = n;
            this.bbS = n2;
            if (c04083_ait.alertFirePillar.isTrue()) {
                C04083_ait.bhb.a(C06479_u.N07949_b.FIRE_PILLAR_ALERT, System.currentTimeMillis());
                C04083_ait.bhb.gV(C02489_WZ.GOLD.toString() + n + "s " + (Object)((Object)C02489_WZ.RED) + n2 + " hits");
            }
        }

        private boolean aHa() {
            C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
            C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
            if (c02599_Yd == null || c02374_UQ == null) {
                return true;
            }
            C02367_UJ c02367_UJ = c02599_Yd.ea(this.boB);
            if (c02367_UJ == null || c02367_UJ.isDead() || c02367_UJ.f(c02374_UQ) > 1600.0) {
                return true;
            }
            this.boC.removeIf(vector3i -> !c02599_Yd.k(C05125_db.minecraft.Vs().T(vector3i.x, vector3i.y, vector3i.z)).amj());
            return this.boC.isEmpty();
        }

        /* synthetic */ N07872_a(int n, List list, int n2, int n3, C06438_J c06438_J) {
            this(n, list, n2, n3);
        }
    }

    private static class N07876_e {
        private final long time = System.currentTimeMillis();
        private final C02367_UJ qw;

        private N07876_e(C02367_UJ c02367_UJ) {
            this.qw = c02367_UJ;
        }

        /* synthetic */ N07876_e(C02367_UJ c02367_UJ, C06438_J c06438_J) {
            this(c02367_UJ);
        }
    }

    public static class N07874_c {
        private final Vector3i boD;
        private final long boE = System.currentTimeMillis();
        private float boF = 0.0f;
        private long boG = 0L;

        private N07874_c(Vector3i vector3i) {
            this.boD = vector3i;
        }

        public Vector3i aHb() {
            return this.boD;
        }

        public long aHc() {
            return this.boE;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object == null || this.getClass() != object.getClass()) {
                return false;
            }
            N07874_c n07874_c = (N07874_c)object;
            return Objects.equals(this.boD, n07874_c.boD);
        }

        public int hashCode() {
            return Objects.hash(this.boD);
        }

        /* synthetic */ N07874_c(Vector3i vector3i, C06438_J c06438_J) {
            this(vector3i);
        }
    }

    private static class N07877_f {
        private final C02367_UJ qw;
        private final long boK;
        private final N07875_d boL;
        private boolean boM;

        private N07877_f(C02367_UJ c02367_UJ, N07875_d n07875_d) {
            this.qw = c02367_UJ;
            this.boL = n07875_d;
            this.boK = System.currentTimeMillis();
            this.boM = false;
        }

        public boolean aHf() {
            if (!this.boM) {
                if (this.qw.XF() != null && this.qw.XF().kC() != null && this.qw.XF().kC().aay()) {
                    this.boM = true;
                } else if (System.currentTimeMillis() - this.boK > 200L) {
                    return true;
                }
            }
            if (!this.qw.isDead()) {
                return false;
            }
            if (!this.boM) {
                return true;
            }
            C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
            int n = C02524_XH.w(this.qw.lO());
            int n2 = C02524_XH.w(this.qw.lP());
            int n3 = C02524_XH.w(this.qw.lQ());
            C02525_XI c02525_XI = new C02525_XI(0, 0, 0);
            int n4 = 5;
            for (int i = 0; i < n4 * 2; ++i) {
                for (int j = 0; j < n4 * 2; ++j) {
                    for (int k = 0; k < n4 * 2; ++k) {
                        Vector2d vector2d;
                        Vector2d vector2d2;
                        double d2;
                        C02374_UQ c02374_UQ;
                        c02525_XI.Q(n - n4 + i, n2 - n4 + j, n3 - n4 + k);
                        C02541_XY c02541_XY = C05125_db.minecraft.kA().k(c02525_XI);
                        if (!c02541_XY.alX().aay()) continue;
                        Vector3i vector3i = new Vector3i(n - n4 + i, n2 - n4 + j, n3 - n4 + k);
                        N07874_c n07874_c = new N07874_c(vector3i, null);
                        if (!this.boL.aHd().add(n07874_c) || (c02374_UQ = C05125_db.minecraft.UQ()) == null || !c04083_ait.voidgloomBeaconHighlight.isTrue() || !(Math.abs(d2 = (vector2d2 = C03208_aKB.m(c02374_UQ.WN())).angle((Vector2dc)(vector2d = new Vector2d((double)vector3i.x - c02374_UQ.lO(), (double)vector3i.z - c02374_UQ.lQ())))) > 1.5707963267948966)) continue;
                        C04083_ait.bhb.a(C06479_u.N07949_b.VOIDGLOOM_BEACON_BEHIND, System.currentTimeMillis());
                        C05125_db.minecraft.UQ().b("random.pop", 1.0f, 1.0f);
                    }
                }
            }
            return true;
        }

        /* synthetic */ N07877_f(C02367_UJ c02367_UJ, N07875_d n07875_d, C06438_J c06438_J) {
            this(c02367_UJ, n07875_d);
        }
    }

    private static class N07875_d {
        private final C02367_UJ qw;
        private final Set<N07877_f> boH;
        private final Set<N07874_c> boI;
        private long time;
        private Vector3d boJ;

        private N07875_d(C02367_UJ c02367_UJ, Vector3d vector3d) {
            this.qw = c02367_UJ;
            this.time = System.currentTimeMillis();
            this.boJ = vector3d;
            this.boH = new HashSet<N07877_f>();
            this.boI = new HashSet<N07874_c>();
        }

        public void tick() {
            this.boH.removeIf(N07877_f::aHf);
        }

        public Set<N07874_c> aHd() {
            return this.boI;
        }

        public Set<N07877_f> aHe() {
            return this.boH;
        }

        public String toString() {
            return "VoidgloomBeacon{entity=" + this.qw + ", time=" + this.time + ", entityPosition=" + this.boJ + ", thrownBeacons=" + this.boH + ", placedBeacons=" + this.boI + '}';
        }

        /* synthetic */ N07875_d(C02367_UJ c02367_UJ, Vector3d vector3d, C06438_J c06438_J) {
            this(c02367_UJ, vector3d);
        }
    }
}


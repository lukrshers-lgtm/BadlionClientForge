/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 */
package net.badlion.a;

import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04199_alC;
import net.badlion.a.C04202_alF;
import net.badlion.a.C04205_alI;
import net.badlion.a.C04246_alx;
import net.badlion.a.C04278_amc;
import net.badlion.a.C04281_amf;
import net.badlion.a.C04282_amg;
import net.badlion.a.C04283_amh;
import net.badlion.a.C04284_ami;
import net.badlion.a.C04285_amj;
import net.badlion.a.C04288_amm;
import net.badlion.a.C04290_amo;
import net.badlion.a.C04294_ams;
import net.badlion.a.C04295_amt;
import net.badlion.a.C04569_asB;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.Pair;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public class C04280_ame {
    private final C04281_amf bwQ = new C04281_amf(this);
    private final C04282_amg bwR = new C04282_amg(this);
    private final List<int[]> bwS = new ArrayList<int[]>();
    private final C04285_amj bwT;
    private Map<String, List<C04278_amc>> bwU = new HashMap<String, List<C04278_amc>>();
    private Map<String, List<C04278_amc>> bwV = new HashMap<String, List<C04278_amc>>();
    @Nullable
    private C04284_ami bwW = null;
    private C04283_amh bwX = C04283_amh.bxk;
    public C04295_amt bwY = new C04295_amt();
    private boolean bwZ = false;
    private C04278_amc bxa = null;
    private long bxb;

    public C04280_ame() {
        this.bwT = new C04285_amj();
        C05125_db.jp.l(() -> {
            this.bwU = this.bwT.aNb();
            this.bwV = this.bwT.aMZ();
        });
    }

    public void aMv() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        boolean bl = false;
        boolean bl2 = false;
        C04295_amt c04295_amt = new C04295_amt();
        for (C02444_Vh c02444_Vh : c02374_UQ.YN().getContents()) {
            Optional<C02425_VO> optional;
            String string = C04569_asB.ad(c02444_Vh);
            if (string == null) continue;
            if (!bl && (string.equals("ASPECT_OF_THE_END") || string.equals("ASPECT_OF_THE_VOID") || string.equals("NECRONS_BLADE") || string.equals("HYPERION") || string.equals("ASTRAEA") || string.equals("VALKYRIE") || string.equals("SCYLLA"))) {
                bl = true;
            }
            if ((optional = c02444_Vh.aaP()).isPresent() && !bl2 && optional.get().ek("ethermerge") == 1) {
                bl2 = true;
            }
            c04295_amt.O(c02444_Vh);
        }
        boolean bl3 = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().secretRoutesAllowPearling.isTrue();
        this.bwX = new C04283_amh(bl, bl2, bl3);
        this.bwY = c04295_amt;
    }

    public Stream<C04278_amc> aMw() {
        if (!this.aMx()) {
            return Stream.empty();
        }
        List list = this.aMy().filter(c04278_amc -> !c04278_amc.aMp().hidden).filter(c04278_amc -> c04278_amc.a(this.bwX)).filter(c04278_amc -> this.bwY.h((C04278_amc)c04278_amc)).collect(Collectors.toList());
        C04283_amh c04283_amh = list.stream().map(C04278_amc::aMm).reduce(C04283_amh.bxk, C04283_amh::a);
        List list2 = list.stream().filter(c04278_amc -> c04278_amc.aMm().equals(c04283_amh)).collect(Collectors.toList());
        return list.stream().filter(c04278_amc -> c04278_amc.aMm().d(c04283_amh)).filter(c04278_amc -> c04278_amc.aMm().equals(c04283_amh) || !list2.stream().anyMatch(c04278_amc2 -> {
            int[] nArray;
            if (c04278_amc2.aMg() == null || c04278_amc2.aMg().aMV().isEmpty() || c04278_amc.aMg() == null || c04278_amc.aMg().aMV().isEmpty()) {
                return false;
            }
            int[] nArray2 = c04278_amc2.aMg().aMV().get(0);
            return Math.pow(nArray2[0] - (nArray = c04278_amc.aMg().aMV().get(0))[0], 2.0) + Math.pow(nArray2[1] - nArray[1], 2.0) + Math.pow(nArray2[2] - nArray[2], 2.0) < 225.0;
        }));
    }

    private boolean aMx() {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        Optional<C04205_alI> optional = this.aMG();
        if (!optional.isPresent() || !optional.get().aLT()) {
            return false;
        }
        if (!c04083_ait.dungeonRoutesRoomWhitelist.isEmpty() && !c04083_ait.dungeonRoutesRoomWhitelist.contains(optional.get().aLN())) {
            return false;
        }
        return c04083_ait.dungeonRoutesRoomBlacklist.isEmpty() || !c04083_ait.dungeonRoutesRoomBlacklist.contains(optional.get().aLN());
    }

    public Stream<C04278_amc> aMy() {
        return this.fv(false);
    }

    public Stream<C04278_amc> fv(boolean bl) {
        Optional<C04205_alI> optional = this.aMG();
        if (!optional.isPresent() || !optional.get().aLT()) {
            return Stream.empty();
        }
        List<C04278_amc> list = this.bwU.get(optional.get().aLN());
        if (list != null && bl) {
            List<C04278_amc> list2 = this.bwV.get(optional.get().aLN());
            if (list2 != null) {
                list = new ArrayList<C04278_amc>(list);
                list.addAll(list2);
            }
        } else if ((list == null || list.isEmpty()) && this.aMI()) {
            list = this.bwV.get(optional.get().aLN());
        }
        if (list == null) {
            return Stream.empty();
        }
        return list.stream();
    }

    public Stream<C04278_amc> aMz() {
        Optional<C04205_alI> optional = this.aMG();
        if (!optional.isPresent() || !optional.get().aLT()) {
            return Stream.empty();
        }
        List<C04278_amc> list = this.bwU.get(optional.get().aLN());
        if (list == null) {
            return Stream.empty();
        }
        return list.stream();
    }

    public Stream<C04284_ami> aMA() {
        Optional<C04284_ami> optional;
        List<C04294_ams> list;
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.secretRoutesEnabled.isFalse()) {
            return Stream.empty();
        }
        if (this.bwZ) {
            return this.aMy().map(C04278_amc::aMg);
        }
        if (this.aMC().aMP().isPresent()) {
            return Stream.of(this.aMC().aMP().get().aMf());
        }
        if (this.bwW == null) {
            if (this.aMG().map(C04205_alI::aLH).orElse(null) == C04202_alF.COMPLETED) {
                return Stream.empty();
            }
            return this.aMw().map(C04278_amc::aMg);
        }
        if (this.bwW == this.bwW.aMX().aMf() && (list = this.bwW.aMX().aMp().aNc()) != null && (optional = this.ah(list)).isPresent()) {
            return Stream.of(this.bwW, optional.get());
        }
        return Stream.of(this.bwW);
    }

    public Optional<C04284_ami> ah(List<C04294_ams> list) {
        return list.stream().map(c04294_ams -> c04294_ams.a(this)).filter(Optional::isPresent).map(Optional::get).filter(c04284_ami -> c04284_ami.aMX().a(this.bwX)).filter(c04284_ami -> this.bwY.a(c04284_ami.aMX(), (C04284_ami)c04284_ami)).findFirst();
    }

    public boolean aMB() {
        return this.bwZ;
    }

    public C04281_amf aMC() {
        return this.bwQ;
    }

    public C04282_amg aMD() {
        return this.bwR;
    }

    public void a(C04278_amc c04278_amc, String string2, String string3) {
        c04278_amc.setName(string3);
        List list = this.bwU.computeIfAbsent(string2, string -> new ArrayList());
        if (!list.contains(c04278_amc)) {
            list.add(c04278_amc);
        }
        this.bwW = null;
        C04290_amo c04290_amo = new C04290_amo(c04278_amc);
        String string4 = C05125_db.iR.toJson((Object)c04290_amo);
        File file = new File(C05125_db.minecraft.UF(), "BLClient-Skyblock" + File.separator + "Dungeon-Routes" + File.separator + string2 + File.separator);
        file.mkdirs();
        File file2 = new File(C05125_db.minecraft.UF(), "BLClient-Skyblock" + File.separator + "Dungeon-Routes" + File.separator + string2 + File.separator + string3 + ".blcroute");
        int n = 1;
        while (!file2.createNewFile()) {
            c04278_amc.setName(string3 + "-(" + ++n + ")");
            file2 = new File(C05125_db.minecraft.UF(), "BLClient-Skyblock" + File.separator + "Dungeon-Routes" + File.separator + string2 + File.separator + string3 + "-(" + n + ").blcroute");
        }
        FileWriter fileWriter = new FileWriter(file2);
        fileWriter.write(string4);
        fileWriter.close();
    }

    public List<int[]> aME() {
        return this.bwS;
    }

    public void m(int[] nArray) {
        this.a(nArray, false);
    }

    public void a(int[] nArray, boolean bl) {
        if (this.aMC().aMQ()) {
            return;
        }
        C04284_ami c04284_ami = null;
        do {
            c04284_ami = this.bwW;
            this.b(nArray, bl);
        } while (this.bwW != c04284_ami);
    }

    private void b(int[] nArray, boolean bl) {
        this.bwS.add(nArray);
        Optional<C04205_alI> optional = this.aMG();
        if (!optional.isPresent() || !optional.get().aLT()) {
            return;
        }
        int[] nArray2 = optional.get().i(nArray);
        if (this.bwW == null) {
            this.aMw().forEach(c04278_amc -> {
                List<Pair<C04288_amm, int[]>> list = c04278_amc.aMg().aMW();
                if (c04278_amc.aMi().size() > 1 && !list.isEmpty()) {
                    for (Pair<C04288_amm, int[]> pair : list) {
                        int[] nArray2 = pair.getB();
                        if (nArray2[0] != nArray2[0] || nArray2[1] != nArray2[1] || nArray2[2] != nArray2[2]) continue;
                        boolean bl = list.indexOf(pair) == list.size() - 1;
                        this.bwW = c04278_amc.aMi().get(bl ? 1 : 0);
                        break;
                    }
                }
            });
        } else {
            Optional<C04284_ami> optional2;
            List<Object> list;
            C04284_ami c04284_ami = this.bwW;
            if (c04284_ami == c04284_ami.aMX().aMf() && (list = c04284_ami.aMX().aMp().aNc()) != null && (optional2 = this.ah(list)).isPresent()) {
                c04284_ami = optional2.get();
            }
            list = c04284_ami.aMW();
            int n = c04284_ami.getIndex();
            if (n < c04284_ami.aMX().aMi().size() - 1 && !list.isEmpty()) {
                int[] nArray3 = (int[])((Pair)list.get(list.size() - 1)).getB();
                if (nArray3[0] == nArray2[0] && nArray3[1] == nArray2[1] && nArray3[2] == nArray2[2]) {
                    this.bwW = c04284_ami.aMX().aMi().get(n + 1);
                    this.bxb = System.currentTimeMillis();
                } else if (bl) {
                    int[] nArray4 = optional.get().h(nArray3);
                    boolean bl2 = false;
                    for (int[] nArray5 : this.aME()) {
                        if (nArray4[0] != nArray5[0] || nArray4[1] != nArray5[1] || nArray4[2] != nArray5[2]) continue;
                        bl2 = true;
                        break;
                    }
                    C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
                    if (bl2 && c02374_UQ != null) {
                        Vector3i vector3i = new Vector3i(nArray4[0], nArray4[1], nArray4[2]);
                        if (c02374_UQ.a((Vector3ic)vector3i) < 49.0) {
                            this.bwW = c04284_ami.aMX().aMi().get(n + 1);
                            this.bxb = System.currentTimeMillis();
                        }
                    }
                }
            }
        }
    }

    public void aMs() {
        if (this.bwW == null || System.currentTimeMillis() - this.bxb > 1000L) {
            return;
        }
        List<C04294_ams> list = this.bwW.aMY().aNd();
        if (list == null) {
            return;
        }
        Optional<C04284_ami> optional = this.ah(list);
        if (!optional.isPresent()) {
            return;
        }
        this.bwW = optional.get();
    }

    public void aMF() {
        this.bwS.clear();
        this.bwW = null;
    }

    public Optional<C04205_alI> aMG() {
        return C04083_ait.bhE.aJB().map(C04246_alx::aKW).map(C04199_alC::aLl);
    }

    public boolean aMH() {
        this.bwZ = !this.bwZ;
        return this.bwZ;
    }

    public boolean a(String string2, C04278_amc c04278_amc) {
        File file = new File(C05125_db.minecraft.UF(), "BLClient-Skyblock" + File.separator + "Dungeon-Routes" + File.separator + string2 + File.separator + c04278_amc.aMn() + ".blcroute");
        if (!file.exists()) {
            return false;
        }
        List list = this.bwU.computeIfAbsent(string2, string -> new ArrayList());
        list.remove(c04278_amc);
        return file.delete();
    }

    public boolean I(String string2, String string3) {
        File file = new File(C05125_db.minecraft.UF(), "BLClient-Skyblock" + File.separator + "Dungeon-Routes" + File.separator + string2 + File.separator + string3 + ".blcroute");
        if (!file.exists()) {
            return false;
        }
        List list = this.bwU.computeIfAbsent(string2, string -> new ArrayList());
        list.removeIf(c04278_amc -> c04278_amc.aMn().equals(string3));
        return file.delete();
    }

    private boolean aMI() {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.defaultSecretRoutesEnabled.isTrue();
    }

    public Optional<C04278_amc> hH(String string) {
        return this.fv(true).filter(c04278_amc -> c04278_amc.aMn().equals(string)).findFirst();
    }

    public void b(C04278_amc c04278_amc) {
        this.bxa = c04278_amc;
    }

    public Optional<C04278_amc> aMJ() {
        return Optional.ofNullable(this.bxa);
    }

    public Optional<C04284_ami> aMK() {
        return Optional.ofNullable(this.bwW);
    }

    public void f(C04284_ami c04284_ami) {
        this.bwW = c04284_ami;
    }
}


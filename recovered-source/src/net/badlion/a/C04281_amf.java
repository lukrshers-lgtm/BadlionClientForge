/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04205_alI;
import net.badlion.a.C04278_amc;
import net.badlion.a.C04280_ame;
import net.badlion.a.C04284_ami;
import net.badlion.a.C04288_amm;
import net.badlion.a.C04297_amv;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.Pair;
import org.jetbrains.annotations.Nullable;

public class C04281_amf {
    private final C04280_ame bxc;
    private final Map<String, Pair<int[], C04297_amv>> bxd = new HashMap<String, Pair<int[], C04297_amv>>();
    @Nullable
    private C04278_amc bxe = null;

    public C04281_amf(C04280_ame c04280_ame) {
        this.bxc = c04280_ame;
    }

    public void startRecording() {
        this.bxe = new C04278_amc();
        this.bxd.clear();
    }

    public void aML() {
        this.bxe = null;
        this.bxd.clear();
    }

    public Optional<C04278_amc> J(String string, String string2) {
        Optional<C04278_amc> optional = Optional.ofNullable(this.bxe);
        if (this.bxe != null) {
            this.bxe.a(this.aMM());
            C04083_ait.bir.a(this.bxe, string, string2);
            this.bxe = null;
            this.bxd.clear();
        }
        return optional;
    }

    private C04297_amv aMM() {
        C04297_amv c04297_amv = C04297_amv.NONE;
        for (Pair<int[], C04297_amv> pair : this.bxd.values()) {
            int[] nArray = pair.getA();
            C04297_amv c04297_amv2 = pair.getB();
            if (c04297_amv2 != C04297_amv.NONE && c04297_amv == C04297_amv.NONE) {
                c04297_amv = C04297_amv.ANY;
            }
            if (c04297_amv2.ordinal() <= c04297_amv.ordinal() || !this.bxd.containsKey(nArray[0] + 1 + "," + nArray[1] + "," + nArray[2]) && !this.bxd.containsKey(nArray[0] - 1 + "," + nArray[1] + "," + nArray[2]) && !this.bxd.containsKey(nArray[0] + "," + (nArray[1] + 1) + "," + nArray[2]) && !this.bxd.containsKey(nArray[0] + "," + (nArray[1] - 1) + "," + nArray[2]) && !this.bxd.containsKey(nArray[0] + "," + nArray[1] + "," + (nArray[2] + 1)) && !this.bxd.containsKey(nArray[0] + "," + nArray[1] + "," + (nArray[2] - 1))) continue;
            c04297_amv = c04297_amv2;
        }
        return c04297_amv;
    }

    public void a(int[] nArray, C04288_amm c04288_amm) {
        if (this.bxe == null) {
            return;
        }
        C04284_ami c04284_ami = this.bxe.aMf();
        this.a(nArray, c04288_amm, c04284_ami);
    }

    public void a(int[] nArray, C04288_amm c04288_amm, C04284_ami c04284_ami) {
        if (this.bxe == null) {
            return;
        }
        Optional<C04205_alI> optional = this.bxc.aMG();
        if (!optional.isPresent() || !optional.get().aLT()) {
            return;
        }
        int[] nArray2 = optional.get().i(nArray);
        if (c04284_ami.b(c04288_amm, nArray2)) {
            return;
        }
        c04284_ami.a(c04288_amm, nArray2);
        if (c04288_amm.isSectionSeporator()) {
            this.bxe.aMh();
        }
        if (c04288_amm == C04288_amm.ETHERWARP) {
            this.bxe.aMj();
        }
    }

    public void a(C04297_amv c04297_amv, int[] nArray) {
        if (this.bxe == null) {
            return;
        }
        this.bxd.put(nArray[0] + "," + nArray[1] + "," + nArray[2], Pair.of(nArray, c04297_amv));
    }

    public void aMN() {
        if (this.bxe == null) {
            return;
        }
        this.bxe.aMk();
    }

    public void aMO() {
        if (this.bxe == null) {
            return;
        }
        this.bxe.aMl();
    }

    public void KO() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (this.bxe == null || c02374_UQ == null) {
            return;
        }
        Optional<C04205_alI> optional = this.bxc.aMG();
        if (!optional.isPresent() || !optional.get().aLT()) {
            return;
        }
        int[] nArray = new int[]{(int)Math.floor(c02374_UQ.lO()), (int)c02374_UQ.lP(), (int)Math.floor(c02374_UQ.lQ())};
        int[] nArray2 = optional.get().i(nArray);
        this.bxe.aMf().n(nArray2);
    }

    public Optional<C04278_amc> aMP() {
        return Optional.ofNullable(this.bxe);
    }

    public boolean aMQ() {
        return this.bxe != null;
    }

    public Optional<C04284_ami> aMR() {
        return this.aMP().map(C04278_amc::aMf);
    }
}


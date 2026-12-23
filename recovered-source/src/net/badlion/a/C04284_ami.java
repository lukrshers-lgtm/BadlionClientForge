/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import net.badlion.a.C02524_XH;
import net.badlion.a.C04278_amc;
import net.badlion.a.C04288_amm;
import net.badlion.a.C04293_amr;
import net.badlion.clientcommon.util.Pair;

public class C04284_ami {
    private final C04278_amc bxl;
    private List<int[]> bxm = new ArrayList<int[]>();
    private List<Pair<C04288_amm, int[]>> bxn = new ArrayList<Pair<C04288_amm, int[]>>();

    public C04284_ami(C04278_amc c04278_amc) {
        this.bxl = c04278_amc;
    }

    public C04284_ami(C04284_ami c04284_ami, C04278_amc c04278_amc) {
        this.bxl = c04278_amc;
        this.bxm = c04284_ami.bxm.stream().map(object -> (int[])((int[])object).clone()).collect(Collectors.toList());
        this.bxn = c04284_ami.bxn.stream().map(pair -> Pair.of(pair.getA(), ((int[])pair.getB()).clone())).collect(Collectors.toList());
    }

    public void a(C04288_amm c04288_amm, int[] nArray) {
        this.bxn.add(Pair.of(c04288_amm, nArray));
    }

    public void n(int[] nArray) {
        if (!this.bxm.isEmpty()) {
            double d2;
            int[] nArray2 = this.bxm.get(this.bxm.size() - 1);
            if (nArray2[0] == nArray[0] && nArray2[1] == nArray[1] && nArray2[2] == nArray[2]) {
                return;
            }
            if (this.bxm.size() >= 2) {
                int[] nArray3 = this.bxm.get(this.bxm.size() - 2);
                double[] dArray = new double[]{nArray3[0] - nArray2[0], nArray3[1] - nArray2[1], nArray3[2] - nArray2[2]};
                double[] dArray2 = new double[]{nArray3[0] - nArray[0], nArray3[1] - nArray[1], nArray3[2] - nArray[2]};
                for (double[] dArray3 : new double[][]{dArray, dArray2}) {
                    double d3 = Math.sqrt(Math.pow(dArray3[0], 2.0) + Math.pow(dArray3[1], 2.0) + Math.pow(dArray3[2], 2.0));
                    dArray3[0] = dArray3[0] / d3;
                    dArray3[1] = dArray3[1] / d3;
                    dArray3[2] = dArray3[2] / d3;
                }
                if (C02524_XH.F(dArray2[0], dArray[0], 0.01) && C02524_XH.F(dArray2[1], dArray[1], 0.01) && C02524_XH.F(dArray2[2], dArray[2], 0.01)) {
                    nArray2[0] = nArray[0];
                    nArray2[1] = nArray[1];
                    nArray2[2] = nArray[2];
                    return;
                }
            }
            if ((d2 = Math.pow(nArray2[0] - nArray[0], 2.0) + Math.pow(nArray2[1] - nArray[1], 2.0) + Math.pow(nArray2[2] - nArray[2], 2.0)) < 3.61) {
                return;
            }
        }
        this.bxm.add(nArray);
    }

    public List<int[]> aMV() {
        return this.bxm;
    }

    public List<Pair<C04288_amm, int[]>> aMW() {
        return this.bxn;
    }

    public C04278_amc aMX() {
        return this.bxl;
    }

    public void a(DataOutputStream dataOutputStream) {
        dataOutputStream.writeInt(this.bxm.size());
        for (int[] object : this.bxm) {
            dataOutputStream.writeInt(object[0]);
            dataOutputStream.writeInt(object[1]);
            dataOutputStream.writeInt(object[2]);
        }
        dataOutputStream.writeInt(this.bxn.size());
        for (Pair pair : this.bxn) {
            dataOutputStream.writeInt(((C04288_amm)((Object)pair.getA())).ordinal());
            int[] nArray = (int[])pair.getB();
            dataOutputStream.writeInt(nArray[0]);
            dataOutputStream.writeInt(nArray[1]);
            dataOutputStream.writeInt(nArray[2]);
        }
    }

    public static C04284_ami a(DataInputStream dataInputStream, C04278_amc c04278_amc) {
        int n;
        int n2;
        int n3;
        C04284_ami c04284_ami = new C04284_ami(c04278_amc);
        int n4 = dataInputStream.readInt();
        for (n3 = 0; n3 < n4; ++n3) {
            n2 = dataInputStream.readInt();
            n = dataInputStream.readInt();
            int n5 = dataInputStream.readInt();
            c04284_ami.bxm.add(new int[]{n2, n, n5});
        }
        n3 = dataInputStream.readInt();
        for (n2 = 0; n2 < n3; ++n2) {
            n = dataInputStream.readInt();
            C04288_amm c04288_amm = C04288_amm.values()[n];
            int n6 = dataInputStream.readInt();
            int n7 = dataInputStream.readInt();
            int n8 = dataInputStream.readInt();
            c04284_ami.bxn.add(Pair.of(c04288_amm, new int[]{n6, n7, n8}));
        }
        return c04284_ami;
    }

    public boolean b(C04288_amm c04288_amm, int[] nArray) {
        return this.bxn.stream().anyMatch(pair -> pair.getA() == c04288_amm && Arrays.equals((int[])pair.getB(), nArray));
    }

    public int getIndex() {
        return this.bxl.aMi().indexOf(this);
    }

    public C04293_amr aMY() {
        return this.bxl.b(this);
    }
}


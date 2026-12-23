/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import net.badlion.a.C04283_amh;
import net.badlion.a.C04284_ami;
import net.badlion.a.C04288_amm;
import net.badlion.a.C04292_amq;
import net.badlion.a.C04293_amr;
import net.badlion.a.C04297_amv;
import net.badlion.clientcommon.util.Pair;

public class C04278_amc {
    private List<C04284_ami> aaB = new ArrayList<C04284_ami>();
    private C04283_amh requirements = C04283_amh.bxk;
    private C04292_amq meta = new C04292_amq();
    private List<C04293_amr> sectionMetas = new ArrayList<C04293_amr>();
    private String name = "An unnamed route";
    private String bwL = "An Unknown Player";
    private String bwM = "An unnamed route";

    public C04278_amc() {
    }

    public C04278_amc(C04278_amc c04278_amc) {
        this.aaB = c04278_amc.aaB.stream().map(c04284_ami -> new C04284_ami((C04284_ami)c04284_ami, this)).collect(Collectors.toList());
        this.requirements = c04278_amc.requirements;
        this.meta = new C04292_amq(c04278_amc.meta);
        this.sectionMetas = c04278_amc.sectionMetas.stream().map(C04293_amr::new).collect(Collectors.toList());
        this.name = c04278_amc.name;
        this.bwL = c04278_amc.bwL;
        this.bwM = c04278_amc.bwM;
    }

    public boolean a(C04283_amh c04283_amh) {
        return this.requirements.c(c04283_amh);
    }

    public C04284_ami aMf() {
        if (this.aaB.isEmpty()) {
            this.aMh();
        }
        return this.aaB.get(this.aaB.size() - 1);
    }

    public C04284_ami aMg() {
        if (this.aaB.isEmpty()) {
            this.aMh();
        }
        return this.aaB.get(0);
    }

    public void aMh() {
        this.aaB.add(new C04284_ami(this));
    }

    public List<C04284_ami> aMi() {
        return this.aaB;
    }

    public void a(C04297_amv c04297_amv) {
        this.requirements = this.requirements.b(c04297_amv);
    }

    public void aMj() {
        this.requirements = this.requirements.fw(true);
    }

    public void aMk() {
        this.requirements = this.requirements.fx(true);
    }

    public void aMl() {
        this.requirements = this.requirements.fy(true);
    }

    public C04283_amh aMm() {
        return this.requirements;
    }

    public void setName(String string) {
        this.bwM = string;
        String[] stringArray = string.split("-");
        this.bwL = stringArray[0];
        if (stringArray.length > 1) {
            this.name = stringArray[1];
        }
    }

    public String aMn() {
        return this.bwM;
    }

    public String getName() {
        return this.name;
    }

    public String aMo() {
        return this.bwL;
    }

    public void a(DataOutputStream dataOutputStream) {
        dataOutputStream.writeInt(this.aaB.size());
        for (C04284_ami c04284_ami : this.aaB) {
            c04284_ami.a(dataOutputStream);
        }
    }

    public static C04278_amc e(DataInputStream dataInputStream) {
        C04278_amc c04278_amc = new C04278_amc();
        int n = dataInputStream.readInt();
        for (int i = 0; i < n; ++i) {
            C04284_ami c04284_ami = C04284_ami.a(dataInputStream, c04278_amc);
            if (!C04278_amc.a(c04284_ami)) {
                c04278_amc.aaB.add(c04284_ami);
                continue;
            }
            List<C04284_ami> list = C04278_amc.a(c04284_ami, c04278_amc);
            c04278_amc.aaB.addAll(list);
        }
        return c04278_amc;
    }

    private static List<C04284_ami> a(C04284_ami c04284_ami, C04278_amc c04278_amc) {
        ArrayList<C04284_ami> arrayList = new ArrayList<C04284_ami>();
        C04284_ami c04284_ami2 = new C04284_ami(c04278_amc);
        int n = 0;
        for (Pair<C04288_amm, int[]> pair : c04284_ami.aMW()) {
            int n2;
            c04284_ami2.a(pair.getA(), pair.getB());
            if (pair.getA() != C04288_amm.ITEM_DROP || pair.equals(c04284_ami.aMW().get(c04284_ami.aMW().size() - 1))) continue;
            double d2 = 10000.0;
            int n3 = 0;
            for (n2 = n; n2 < c04284_ami.aMV().size(); ++n2) {
                int[] nArray = c04284_ami.aMV().get(n2);
                double d3 = Math.pow(nArray[0] - pair.getB()[0], 2.0) + Math.pow(nArray[1] - pair.getB()[1], 2.0) + Math.pow(nArray[2] - pair.getB()[2], 2.0);
                if (!(d3 < d2)) continue;
                n3 = n2;
                d2 = d3;
            }
            if (d2 > 100.0) continue;
            for (n2 = n; n2 < n3; ++n2) {
                c04284_ami2.n(c04284_ami.aMV().get(n2));
            }
            n = n3;
            arrayList.add(c04284_ami2);
            c04284_ami2 = new C04284_ami(c04278_amc);
        }
        for (int i = n; i < c04284_ami.aMV().size(); ++i) {
            c04284_ami2.n(c04284_ami.aMV().get(i));
        }
        arrayList.add(c04284_ami2);
        return arrayList;
    }

    private static boolean a(C04284_ami c04284_ami) {
        for (Pair<C04288_amm, int[]> pair : c04284_ami.aMW()) {
            if (pair.equals(c04284_ami.aMW().get(c04284_ami.aMW().size() - 1))) {
                return false;
            }
            if (pair.getA() != C04288_amm.ITEM_DROP) continue;
            return true;
        }
        return false;
    }

    public void b(C04283_amh c04283_amh) {
        this.requirements = c04283_amh;
    }

    public C04292_amq aMp() {
        return this.meta;
    }

    public List<C04293_amr> aMq() {
        return this.sectionMetas;
    }

    public void a(C04292_amq c04292_amq) {
        if (c04292_amq == null) {
            c04292_amq = new C04292_amq();
        }
        this.meta = c04292_amq;
    }

    public void ag(List<C04293_amr> list) {
        if (list == null) {
            list = new ArrayList<C04293_amr>();
        }
        this.sectionMetas = list;
    }

    public C04293_amr b(C04284_ami c04284_ami) {
        int n = this.aaB.indexOf(c04284_ami);
        if (n == -1) {
            return C04293_amr.EMPTY;
        }
        while (n >= this.sectionMetas.size()) {
            this.sectionMetas.add(new C04293_amr());
        }
        return this.sectionMetas.get(n);
    }
}


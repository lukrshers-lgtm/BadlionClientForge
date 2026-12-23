/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 *  org.joml.Vector4f
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02839_aDD;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C03445_aOa;
import net.badlion.a.C03447_aOc;
import net.badlion.a.C05125_db;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class C02874_aDm {
    private final C03445_aOa cuK;
    private List<C02874_aDm> subModels;
    private Map<String, C02874_aDm> extraModels;
    private C03374_aNI type;
    private List<C02839_aDD> cuL;
    private String cuM;

    public C02874_aDm(C03445_aOa c03445_aOa) {
        this.cuK = c03445_aOa;
    }

    public void e(C03374_aNI c03374_aNI) {
        Object object;
        this.type = c03374_aNI;
        this.cuL = new ArrayList<C02839_aDD>();
        if (this.cuK.bIB() == null) {
            this.cuL.add(new C02839_aDD(C05125_db.jd.dY(this.bul().get(0)), this.cuK.bIz()));
        } else {
            for (String object22 : this.bul()) {
                this.cuL.add(new C02839_aDD(C05125_db.jd.dY(object22), this.cuK.bIz()));
            }
        }
        String string = this.cuK.bHJ();
        List<C03445_aOa> list = this.cuK.bur();
        if (list != null) {
            this.subModels = new ArrayList<C02874_aDm>();
            object = list.iterator();
            while (object.hasNext()) {
                C03445_aOa c03445_aOa = (C03445_aOa)object.next();
                C02874_aDm c02874_aDm = new C02874_aDm(c03445_aOa);
                c02874_aDm.lz((String)(this.cuM != null ? this.cuM : string));
                c02874_aDm.e(c03374_aNI);
                this.subModels.add(c02874_aDm);
            }
        }
        if ((object = this.cuK.bus()) != null) {
            this.extraModels = new HashMap<String, C02874_aDm>();
            for (Map.Entry entry : object.entrySet()) {
                C03445_aOa c03445_aOa = (C03445_aOa)entry.getValue();
                C02874_aDm c02874_aDm = new C02874_aDm(c03445_aOa);
                c02874_aDm.lz((String)(this.cuM != null ? this.cuM : string));
                c02874_aDm.e(c03374_aNI);
                this.extraModels.put((String)entry.getKey(), c02874_aDm);
            }
        }
    }

    public List<String> bul() {
        C03447_aOc c03447_aOc = this.cuK.bIB();
        boolean bl = this.cuK.bIE();
        String string = this.cuK.bHJ();
        String string2 = this.type.getDirName() == null ? this.type.name().toLowerCase(Locale.US) : this.type.getDirName();
        List<C03445_aOa> list = this.cuK.bur();
        Map<String, C03445_aOa> map = this.cuK.bus();
        if (c03447_aOc == null) {
            String string3;
            String string4 = string3 = bl && (list != null || map != null) ? string + "/" : "";
            if (this.cuM != null && bl) {
                string3 = this.cuM + "/";
            }
            return Collections.singletonList("blc/textures/cosmetics/" + string2 + "/models/" + string3 + string + ".obj");
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        for (int i = 0; i < c03447_aOc.btP(); ++i) {
            arrayList.add("blc/textures/cosmetics/" + string2 + "/models/" + (this.cuM != null && bl ? this.cuM : string) + "/" + string + "_" + i + ".obj");
        }
        return arrayList;
    }

    public float bum() {
        Vector4f vector4f = this.cuK.bIy();
        Vector3f vector3f = this.cuK.bIv();
        if (vector4f != null) {
            C05125_db.iW.A(vector4f.x, vector4f.y, vector4f.z, vector4f.w);
        }
        if (null != vector3f) {
            C05125_db.iW.s(vector3f.x, vector3f.y, vector3f.z);
        }
        if (this.type == C03374_aNI.TAIL || this.type == C03374_aNI.BELT) {
            C05125_db.iW.s(0.0f, -0.6f, -0.13f);
        }
        return this.cuK.getScale();
    }

    public boolean bun() {
        if (this.cuL != null) {
            for (C02839_aDD object : this.cuL) {
                if (object.buP()) continue;
                return false;
            }
            if (this.subModels != null) {
                for (C02874_aDm c02874_aDm : this.subModels) {
                    if (c02874_aDm.bun()) continue;
                    return false;
                }
            }
            if (this.extraModels != null) {
                for (C02874_aDm c02874_aDm : this.extraModels.values()) {
                    if (c02874_aDm.bun()) continue;
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public void buo() {
        this.hT(0);
    }

    public void hT(int n) {
        this.t(n, true);
    }

    public void L(C02797_aCO c02797_aCO) {
        this.a(0, true, c02797_aCO);
    }

    public void t(int n, boolean bl) {
        C03447_aOc c03447_aOc = this.cuK.bIB();
        if (this.cuL != null) {
            if (c03447_aOc != null) {
                int n2 = c03447_aOc.btP();
                n = Math.min(n, n2 - 1);
            } else {
                n = 0;
            }
            n = Math.max(0, Math.min(n, this.cuL.size() - 1));
            this.cuL.get(n).aj(null);
        }
        if (bl) {
            this.hU(n);
        }
    }

    public void a(int n, boolean bl, C02797_aCO c02797_aCO) {
        C03447_aOc c03447_aOc = this.cuK.bIB();
        if (this.cuL != null) {
            if (c03447_aOc != null) {
                int n2 = c03447_aOc.btP();
                n = Math.min(n, n2 - 1);
            } else {
                n = 0;
            }
            this.cuL.get(n).b(null, c02797_aCO);
        }
        if (bl) {
            this.a(n, c02797_aCO);
        }
    }

    public void a(int n, boolean bl, C02804_aCV c02804_aCV) {
        C03447_aOc c03447_aOc = this.cuK.bIB();
        if (this.cuL != null) {
            if (c03447_aOc != null) {
                int n2 = c03447_aOc.btP();
                n = Math.min(n, n2 - 1);
            } else {
                n = 0;
            }
            this.cuL.get(n).aj(c02804_aCV);
        }
        if (bl) {
            this.hU(n);
        }
    }

    public void hU(int n) {
        if (this.subModels != null) {
            for (C02874_aDm c02874_aDm : this.subModels) {
                c02874_aDm.hT(n);
            }
        }
    }

    public void a(int n, C02797_aCO c02797_aCO) {
        if (this.subModels != null) {
            for (C02874_aDm c02874_aDm : this.subModels) {
                c02874_aDm.a(n, true, c02797_aCO);
            }
        }
    }

    public void bup() {
        if (this.cuL != null) {
            for (C02839_aDD object : this.cuL) {
                object.buQ();
            }
        }
        if (this.subModels != null) {
            for (C02874_aDm c02874_aDm : this.subModels) {
                c02874_aDm.bup();
            }
        }
    }

    public C03445_aOa buq() {
        return this.cuK;
    }

    public List<C02874_aDm> bur() {
        return this.subModels;
    }

    public void a(C02874_aDm c02874_aDm) {
        if (this.subModels == null) {
            this.subModels = new LinkedList<C02874_aDm>();
        }
        this.subModels.add(c02874_aDm);
    }

    public Map<String, C02874_aDm> bus() {
        return this.extraModels;
    }

    public C02874_aDm ly(String string) {
        return this.extraModels.get(string);
    }

    public List<C02839_aDD> but() {
        return this.cuL;
    }

    public void lz(String string) {
        this.cuM = string;
    }
}


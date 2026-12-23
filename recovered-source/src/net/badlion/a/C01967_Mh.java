/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3i
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import net.badlion.a.C01900_LT;
import net.badlion.a.C01903_LW;
import net.badlion.a.C01906_LZ;
import net.badlion.a.C01964_Me;
import net.badlion.a.C01965_Mf;
import net.badlion.a.C01974_Mo;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.manager.buffer.C06416_g;
import org.joml.Vector3i;

public class C01967_Mh {
    public void a(C01974_Mo c01974_Mo, C01900_LT c01900_LT, C01964_Me c01964_Me) {
        if (!C05125_db.minecraft.isMainThread()) {
            throw new RuntimeException("World Optimisation must render on main thread");
        }
        c01900_LT.clear();
        C01906_LZ c01906_LZ = c01900_LT.MS();
        Map<Vector3i, C01964_Me.N02782_c> map = c01964_Me.auw[c01906_LZ.ordinal()];
        if (map == null) {
            return;
        }
        if (c01906_LZ == C01906_LZ.TRANSLUCENT) {
            this.a(c01974_Mo, c01964_Me, c01900_LT);
            return;
        }
        HashMap<Vector3i, C01974_Mo> hashMap = new HashMap<Vector3i, C01974_Mo>();
        Function<Vector3i, C01974_Mo> function = vector3i -> c01964_Me.aut.Nu();
        int[] nArray = c01974_Mo.data();
        int n = c01974_Mo.size();
        for (int i = 0; i < n; i += 3) {
            int n2 = nArray[i];
            int n3 = nArray[i + 1];
            int n4 = nArray[i + 2];
            Vector3i vector3i2 = new Vector3i();
            C01965_Mf.a(n2, n3, n4, C01903_LW.atU, vector3i2);
            C01964_Me.N02782_c n02782_c = map.get(vector3i2);
            if (n02782_c == null) continue;
            C01974_Mo c01974_Mo2 = hashMap.computeIfAbsent(vector3i2, function);
            c01974_Mo2.E(n2, n3, n4);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            Vector3i vector3i3 = (Vector3i)entry.getKey();
            this.a(vector3i3, c01906_LZ, (C01974_Mo)entry.getValue(), c01964_Me, c01900_LT);
            c01964_Me.aut.a((C01974_Mo)entry.getValue());
        }
    }

    public void a(C01974_Mo c01974_Mo, C01964_Me c01964_Me, C01900_LT c01900_LT) {
        Vector3i vector3i = null;
        C01974_Mo c01974_Mo2 = c01964_Me.aut.Nu();
        Map<Vector3i, C01964_Me.N02782_c> map = c01964_Me.auw[C01906_LZ.TRANSLUCENT.ordinal()];
        int[] nArray = c01974_Mo.data();
        int n = 0;
        int n2 = c01974_Mo.size();
        while (n < n2) {
            int n3 = nArray[n];
            int n4 = nArray[n + 1];
            int n5 = nArray[n + 2];
            n += 3;
            Vector3i vector3i2 = C01965_Mf.i(n3, n4, n5, C01903_LW.atU);
            if (vector3i == null) {
                vector3i = vector3i2;
            }
            if (!vector3i.equals((Object)vector3i2)) {
                this.a(map.get(vector3i), vector3i, c01974_Mo2, c01900_LT);
                c01974_Mo2.clear();
                vector3i = vector3i2;
            }
            c01974_Mo2.E(n3, n4, n5);
        }
        if (c01974_Mo2.size() != 0) {
            this.a(map.get(vector3i), vector3i, c01974_Mo2, c01900_LT);
        }
        c01964_Me.aut.a(c01974_Mo2);
    }

    public void a(Vector3i vector3i, C01906_LZ c01906_LZ, C01974_Mo c01974_Mo, C01964_Me c01964_Me, C01900_LT c01900_LT) {
        C01964_Me.N02782_c n02782_c = c01964_Me.auw[c01906_LZ.ordinal()].get(vector3i);
        if (n02782_c == null) {
            return;
        }
        C01964_Me.N02780_a n02780_a = n02782_c.Nt();
        boolean bl = false;
        int[] nArray = c01974_Mo.data();
        int n = 0;
        int n2 = c01974_Mo.size();
        while (n < n2) {
            C06416_g.N07840_a n07840_a;
            int n3 = nArray[n];
            int n4 = nArray[n + 1];
            int n5 = nArray[n + 2];
            n += 3;
            C01964_Me.N02781_b n02781_b = n02780_a.s(n3, n4, n5);
            if (n02781_b == null) continue;
            if (!bl) {
                c01900_LT.a(n02782_c.Nr().MC(), -1, vector3i);
                bl = true;
            }
            if ((n07840_a = n02781_b.Np()).MG()) continue;
            c01900_LT.a((int)n07840_a.getSize() / 32 / 4 * 6, 0L, (int)n07840_a.getAddress() / 32);
        }
    }

    public void a(C01964_Me.N02782_c n02782_c, Vector3i vector3i, C01974_Mo c01974_Mo, C01900_LT c01900_LT) {
        if (n02782_c == null) {
            return;
        }
        C01964_Me.N02780_a n02780_a = n02782_c.Nt();
        boolean bl = false;
        int[] nArray = c01974_Mo.data();
        int n = 0;
        int n2 = c01974_Mo.size();
        while (n < n2) {
            C06416_g.N07840_a n07840_a;
            C06416_g.N07840_a n07840_a2;
            int n3 = nArray[n];
            int n4 = nArray[n + 1];
            int n5 = nArray[n + 2];
            n += 3;
            C01964_Me.N02781_b n02781_b = n02780_a.s(n3, n4, n5);
            if (n02781_b == null || (n07840_a2 = n02781_b.Np()) == null || (n07840_a = n02781_b.Nq()) == null) continue;
            C06416_g c06416_g = n02782_c.Nr();
            C06416_g c06416_g2 = n02782_c.Ns();
            if (n07840_a2.MG() || n07840_a.MG()) continue;
            if (!bl) {
                c01900_LT.a(c06416_g.MC(), c06416_g2.Mx(), vector3i);
                bl = true;
            }
            c01900_LT.a((int)n07840_a.getSize() / 4, n07840_a.getAddress(), (int)n07840_a2.getAddress() / 32);
        }
    }
}


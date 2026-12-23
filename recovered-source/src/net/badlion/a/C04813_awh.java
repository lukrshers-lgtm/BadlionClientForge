/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.nio.IntBuffer;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C02537_XU;
import net.badlion.a.C04810_awe;
import net.badlion.a.C04814_awi;
import net.badlion.a.C04816_awk;
import net.badlion.a.C04819_awn;
import net.badlion.a.C04820_awo;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

public class C04813_awh {
    public static final int cjL = 16;
    public static final int cjM = 16;
    public static final int cjN = 48;
    private final Map<C04816_awk, C04820_awo> cjO = new LinkedHashMap<C04816_awk, C04820_awo>();
    private final Set<C04816_awk> cjP = new HashSet<C04816_awk>();
    private final C04814_awi cjQ;

    public C04813_awh(C04810_awe c04810_awe) {
        this.cjQ = new C04814_awi(this, c04810_awe);
    }

    @Nullable
    public C04820_awo a(C04816_awk c04816_awk) {
        return this.cjO.get(c04816_awk);
    }

    public void update() {
        this.cjQ.update();
    }

    public void a(int n, int n2, int n3, int n4, C02537_XU c02537_XU) {
        this.cjQ.d(c02537_XU);
        Iterator<Map.Entry<C04816_awk, C04820_awo>> iterator = this.cjO.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<C04816_awk, C04820_awo> entry = iterator.next();
            C04816_awk c04816_awk = entry.getKey();
            C04820_awo c04820_awo = entry.getValue();
            if (c04816_awk.J(n, n2, n3, n4)) continue;
            iterator.remove();
            c04820_awo.recycle();
        }
        int n5 = n + (n3 - n) / 2;
        int n6 = n2 + (n4 - n2) / 2;
        int n7 = Math.max((n3 - n) / 2, (n4 - n2) / 2);
        C04816_awk c04816_awk = new C04816_awk();
        for (int i = 0; i <= n7; ++i) {
            for (int j = -i; j <= i; ++j) {
                for (int k = -i; k <= i; ++k) {
                    if (Math.abs(j) != i && Math.abs(k) != i) continue;
                    int n8 = j + n5;
                    int n9 = k + n6;
                    if (n8 < n || n8 > n3 || n9 < n2 || n9 > n4) continue;
                    c04816_awk.bG(n8, n9);
                    if (!this.cjP.contains(c04816_awk) && this.cjO.containsKey(c04816_awk)) continue;
                    this.cjQ.c(new C04816_awk(n8, n9));
                }
            }
        }
        this.cjP.clear();
    }

    public void bF(int n, int n2) {
        this.cjP.add(C04816_awk.bH(n, n2));
    }

    public void a(C04816_awk c04816_awk, C04820_awo c04820_awo) {
        this.cjO.put(c04816_awk, c04820_awo);
    }

    public void clear() {
        for (C04820_awo c04820_awo : this.cjO.values()) {
            c04820_awo.recycle();
        }
        this.cjO.clear();
        this.cjQ.clear();
    }

    public void cleanUp() {
        IntBuffer intBuffer = IntBuffer.allocate(this.cjO.size());
        for (C04820_awo c04820_awo : this.cjO.values()) {
            if (c04820_awo.Da() == C04819_awn.cki.Da()) continue;
            intBuffer.put(c04820_awo.Da());
        }
        intBuffer.flip();
        this.cjO.clear();
        this.cjQ.clear();
        GL11.glDeleteTextures((IntBuffer)intBuffer);
    }
}


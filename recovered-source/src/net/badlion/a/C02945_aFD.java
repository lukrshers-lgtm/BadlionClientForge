/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C02018_Nf;
import net.badlion.a.C02944_aFC;
import net.badlion.a.C02946_aFE;
import net.badlion.a.C02947_aFF;
import net.badlion.a.C02948_aFG;
import net.badlion.a.C05125_db;
import org.lwjgl.opengl.GL11;

public class C02945_aFD {
    private final Map<Integer, C02944_aFC> cyG = new HashMap<Integer, C02944_aFC>();
    private final C02946_aFE cyH = C02018_Nf.isSupported() ? new C02948_aFG() : new C02947_aFF();

    public C02944_aFC b(int n, int n2, int n4, float f2) {
        C02944_aFC c02944_aFC = this.cyG.computeIfAbsent(n, n3 -> this.bT(n2, n4));
        if (!c02944_aFC.ei() && c02944_aFC.Cv() != f2) {
            c02944_aFC.av(f2);
            this.cyH.a(n, c02944_aFC);
        }
        return c02944_aFC;
    }

    private C02944_aFC bT(int n, int n2) {
        int n3 = GL11.glGenTextures();
        C05125_db.iW.cw(n3);
        GL11.glTexImage2D((int)3553, (int)0, (int)32856, (int)n, (int)n2, (int)0, (int)6408, (int)5121, (ByteBuffer)null);
        GL11.glTexParameteri((int)3553, (int)10242, (int)33071);
        GL11.glTexParameteri((int)3553, (int)10243, (int)33071);
        GL11.glTexParameteri((int)3553, (int)10241, (int)9728);
        GL11.glTexParameteri((int)3553, (int)10240, (int)9728);
        C05125_db.iW.cw(C05125_db.iW.aeQ());
        return new C02944_aFC(n3, n, n2);
    }

    private void a(C02944_aFC c02944_aFC) {
        GL11.glDeleteTextures((int)c02944_aFC.Da());
    }

    public void cleanUp() {
        this.cyG.values().forEach(this::a);
        this.cyG.clear();
        this.cyH.cleanUp();
    }
}


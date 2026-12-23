/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.SystemUtils
 *  org.joml.Vector3i
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.badlion.a.C01900_LT;
import net.badlion.a.C01906_LZ;
import org.apache.commons.lang3.SystemUtils;
import org.joml.Vector3i;
import org.lwjgl.opengl.GL11;

public class C01963_Md {
    private final List<Vector3i>[] aun = new List[C01906_LZ.VALUES.length];
    private final C01900_LT[] auo = new C01900_LT[C01906_LZ.VALUES.length];

    public C01963_Md() {
        boolean bl = SystemUtils.IS_OS_WINDOWS && GL11.glGetString((int)7937).toLowerCase(Locale.ROOT).contains("nvidia");
        int n = this.aun.length;
        for (int i = 0; i < n; ++i) {
            this.aun[i] = new ArrayList<Vector3i>();
            this.auo[i] = new C01900_LT(C01906_LZ.VALUES[i], bl);
        }
    }

    public List<Vector3i> a(C01906_LZ c01906_LZ) {
        return this.aun[c01906_LZ.ordinal()];
    }

    public C01900_LT b(C01906_LZ c01906_LZ) {
        return this.auo[c01906_LZ.ordinal()];
    }

    public void clearAll() {
        int n = this.aun.length;
        for (int i = 0; i < n; ++i) {
            if (this.aun[i].isEmpty()) continue;
            this.aun[i].clear();
            this.auo[i].clear();
        }
    }
}


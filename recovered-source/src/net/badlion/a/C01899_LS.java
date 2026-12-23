/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3i
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import net.badlion.a.C01900_LT;
import net.badlion.a.C01904_LX;
import net.badlion.a.C01906_LZ;
import net.badlion.a.C01963_Md;
import net.badlion.a.C01964_Me;
import net.badlion.a.C01967_Mh;
import net.badlion.a.C01974_Mo;
import org.joml.Vector3i;

public class C01899_LS
implements C01904_LX {
    private final C01964_Me atx = new C01964_Me();
    private final C01963_Md aty = new C01963_Md();
    private final C01967_Mh atz = new C01967_Mh();
    private final Consumer<Boolean> atA;

    public C01899_LS(Consumer<Boolean> consumer) {
        this.atA = consumer;
    }

    @Override
    public void a(Vector3i vector3i, C01906_LZ c01906_LZ, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int n, int[] nArray) {
        if (byteBuffer != null) {
            this.atx.a(vector3i, c01906_LZ, byteBuffer, nArray);
        }
        if (byteBuffer2 != null) {
            this.atx.a(vector3i, byteBuffer2, n);
        }
    }

    @Override
    public void a(Vector3i vector3i, C01906_LZ c01906_LZ) {
        this.atx.a(vector3i, c01906_LZ);
    }

    @Override
    public void MP() {
        this.atx.Nk();
    }

    @Override
    public void MQ() {
        this.atx.MQ();
    }

    @Override
    public void a(C01974_Mo[] c01974_MoArray) {
        int n = C01906_LZ.VALUES.length;
        for (int i = 0; i < n; ++i) {
            C01906_LZ c01906_LZ = C01906_LZ.VALUES[i];
            C01974_Mo c01974_Mo = c01974_MoArray[i];
            C01900_LT c01900_LT = this.aty.b(c01906_LZ);
            if (c01974_Mo.size() == 0) {
                c01900_LT.clear();
                continue;
            }
            this.atz.a(c01974_Mo, c01900_LT, this.atx);
        }
    }

    @Override
    public void a(C01906_LZ c01906_LZ, int n, double d2, double d3, double d4, boolean bl) {
        if (this.atx.isDirty()) {
            this.atA.accept(false);
            this.atx.Nl();
        }
        this.aty.b(c01906_LZ).a(bl ? -1 : n, d2, d3, d4, bl);
    }

    @Override
    public List<String> MR() {
        return Collections.emptyList();
    }
}


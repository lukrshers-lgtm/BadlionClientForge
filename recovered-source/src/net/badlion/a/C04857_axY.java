/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.zip.Inflater;
import net.badlion.a.C04854_axV;
import net.badlion.a.C04930_ays;

public class C04857_axY {
    private final C04854_axV cnv;
    private final String string;

    public C04857_axY(C04854_axV c04854_axV) {
        this.cnv = c04854_axV;
        boolean bl = c04854_axV.bmC();
        int n = c04854_axV.readInt();
        byte[] byArray = c04854_axV.hv(n);
        if (bl) {
            int n2;
            Inflater inflater = new Inflater();
            inflater.setInput(byArray);
            byte[] byArray2 = new byte[1024];
            byte[] byArray3 = new byte[]{};
            do {
                n2 = inflater.inflate(byArray2, 0, byArray2.length);
                byArray3 = Arrays.copyOf(byArray3, byArray3.length + n2);
                System.arraycopy(byArray2, 0, byArray3, byArray3.length - n2, n2);
            } while (n2 >= byArray2.length);
            this.string = StandardCharsets.UTF_8.decode(ByteBuffer.wrap(byArray3)).toString();
            return;
        }
        this.string = StandardCharsets.UTF_8.decode(ByteBuffer.wrap(byArray)).toString();
    }

    public String readString() {
        boolean bl = this.cnv.bmC();
        long l = this.cnv.bmF();
        long l2 = this.cnv.bmF();
        if (bl) {
            return C04930_ays.cnH.substring((int)l, (int)(l + l2));
        }
        return this.string.substring((int)l, (int)(l + l2));
    }
}


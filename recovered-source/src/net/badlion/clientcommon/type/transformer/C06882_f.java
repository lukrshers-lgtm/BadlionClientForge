/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.objectweb.asm.MethodVisitor
 *  org.objectweb.asm.signature.SignatureReader
 *  org.objectweb.asm.signature.SignatureVisitor
 */
package net.badlion.clientcommon.type.transformer;

import java.util.ArrayList;
import java.util.List;
import net.badlion.clientcommon.type.transformer.C06881_e;
import net.badlion.clientcommon.type.transformer.C06883_g;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.signature.SignatureReader;
import org.objectweb.asm.signature.SignatureVisitor;

public class C06882_f {
    public static N08443_a lT(String string) {
        ArrayList<N08444_b> arrayList = new ArrayList<N08444_b>();
        String[] stringArray = new String[1];
        SignatureReader signatureReader = new SignatureReader(string);
        signatureReader.accept((SignatureVisitor)new C06883_g(327680, arrayList, stringArray));
        return new N08443_a(string, arrayList, stringArray[0]);
    }

    public void a(boolean bl, byte by, char c2, short s, int n, long l, float f2, double d2, C06881_e c06881_e, String[] stringArray) {
        C06882_f.a(this, bl, by, c2, s, n, l, f2, d2, c06881_e, stringArray);
    }

    public static void a(C06882_f c06882_f, boolean bl, byte by, char c2, short s, int n, long l, float f2, double d2, C06881_e c06881_e, String[] stringArray) {
    }

    public static String getClassName(Class clazz) {
        return clazz.getName().replace(".", "/");
    }

    public static enum N08444_b {
        BOOLEAN('Z', 21),
        BYTE('B', 21),
        CHAR('C', 21),
        SHORT('S', 21),
        INT('I', 21),
        LONG('J', 22, 2),
        FLOAT('F', 23),
        DOUBLE('D', 24, 2),
        CLS('L', 25),
        ARRAY('[', 25);

        private char sig;
        private int loadType;
        private int stackIncrement;

        private N08444_b(char c2, int n2) {
            this(c2, n2, 1);
        }

        private N08444_b(char c2, int n2, int n3) {
            this.sig = c2;
            this.loadType = n2;
            this.stackIncrement = n3;
        }

        public static N08444_b fromDescritor(char c2) {
            for (N08444_b n08444_b : N08444_b.values()) {
                if (n08444_b.sig != c2) continue;
                return n08444_b;
            }
            return null;
        }

        public int loadFromStack(MethodVisitor methodVisitor, int n) {
            methodVisitor.visitVarInsn(this.loadType, n);
            return n + this.stackIncrement;
        }
    }

    public static class N08443_a {
        private final String cBY;
        private final List<N08444_b> cBZ;
        private final String cCa;

        public N08443_a(String string, List<N08444_b> list, String string2) {
            this.cBY = string;
            this.cBZ = list;
            this.cCa = string2;
        }

        public String bzO() {
            return this.cBY;
        }

        public List<N08444_b> bzP() {
            return this.cBZ;
        }

        public String bzQ() {
            return this.cCa;
        }
    }
}


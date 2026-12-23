/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sun.jna.Memory
 *  com.sun.jna.Native
 *  com.sun.jna.Pointer
 *  com.sun.jna.Structure
 *  com.sun.jna.Structure$ByReference
 *  com.sun.jna.WString
 *  com.sun.jna.platform.win32.Guid$GUID
 *  com.sun.jna.platform.win32.Kernel32Util
 *  com.sun.jna.platform.win32.WinBase$FILETIME
 *  com.sun.jna.platform.win32.WinCrypt$DATA_BLOB
 *  com.sun.jna.platform.win32.WinDef$HWND
 *  com.sun.jna.ptr.IntByReference
 *  com.sun.jna.ptr.PointerByReference
 *  com.sun.jna.win32.StdCallLibrary
 *  com.sun.jna.win32.W32APIOptions
 *  com.sun.jna.win32.W32APITypeMapper
 */
package net.badlion.clientcommon.cef;

import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.Structure;
import com.sun.jna.WString;
import com.sun.jna.platform.win32.Guid;
import com.sun.jna.platform.win32.Kernel32Util;
import com.sun.jna.platform.win32.WinBase;
import com.sun.jna.platform.win32.WinCrypt;
import com.sun.jna.platform.win32.WinDef;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.PointerByReference;
import com.sun.jna.win32.StdCallLibrary;
import com.sun.jna.win32.W32APIOptions;
import com.sun.jna.win32.W32APITypeMapper;
import java.io.File;
import java.util.Map;

public class WinTrustChecker {
    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static String c(File file) {
        String string = file.toPath().toAbsolutePath().toString();
        if (!file.exists()) {
            System.out.println("File not found: " + string);
            return null;
        }
        Memory memory = new Memory(((long)string.length() + 1L) * (long)Native.WCHAR_SIZE);
        memory.clear();
        memory.setString(0L, string, true);
        IntByReference intByReference = new IntByReference();
        IntByReference intByReference2 = new IntByReference();
        IntByReference intByReference3 = new IntByReference();
        PointerByReference pointerByReference = new PointerByReference();
        boolean bl = f.nE.a(1, (Pointer)memory, 32766, 15, 0, intByReference, intByReference2, intByReference3, pointerByReference, null, null);
        if (!bl) {
            System.out.println("Error when querying certs: " + WinTrustChecker.gM());
            return null;
        }
        System.out.println("Cert encoding: " + intByReference.getValue());
        System.out.println("Cert content: " + intByReference2.getValue());
        System.out.println("Format type: " + intByReference3.getValue());
        System.out.println("Cert context: " + pointerByReference.getValue());
        try {
            String string2;
            a.a a2 = null;
            while ((a2 = f.nE.a(pointerByReference.getValue(), a2 == null ? null : a2.getPointer())) != null) {
                System.out.println("Cert CRL: " + a2.getPointer());
                if (a2.nl.nt == null || (string2 = WinTrustChecker.a(a2.nl.nt).trim()).isEmpty()) continue;
                System.out.println("Cert Subject: " + string2);
                for (String string3 : string2.split(", ")) {
                    if (!string3.startsWith("CN=")) continue;
                    String string4 = string3.substring("CN=".length());
                    System.out.println("Cert Name: " + string4);
                    String string5 = string4;
                    return string5;
                }
            }
            string2 = null;
            return string2;
        }
        finally {
            f.nE.a(pointerByReference.getValue(), 0);
        }
    }

    private static String a(WinCrypt.DATA_BLOB dATA_BLOB) {
        int n = 512;
        boolean bl = W32APIOptions.DEFAULT_OPTIONS == W32APIOptions.UNICODE_OPTIONS;
        Memory memory = new Memory((long)n * (bl ? (long)Native.WCHAR_SIZE : 1L));
        f.nE.a(1, dATA_BLOB, 3, (Pointer)memory, n);
        return memory.getString(0L, bl);
    }

    private static Guid.GUID B(String string) {
        if (string.length() > 38) {
            throw new IllegalArgumentException("Invalid guid length: " + string.length());
        }
        int n = 0;
        char[] cArray = new char[32];
        char[] cArray2 = string.toCharArray();
        byte[] byArray = new byte[16];
        for (char c2 : cArray2) {
            if (c2 == '{' || c2 == '-' || c2 == '}') continue;
            cArray[n++] = c2;
        }
        for (int i = 0; i < 32; i += 2) {
            byArray[i / 2] = (byte)((Character.digit(cArray[i], 16) << 4) + Character.digit(cArray[i + 1], 16) & 0xFF);
        }
        return new Guid.GUID(byArray);
    }

    private static String gM() {
        int n = Native.getLastError();
        return WinTrustChecker.Q(n);
    }

    private static String Q(int n) {
        return Kernel32Util.formatMessageFromLastErrorCode((int)n);
    }

    public static void main(String[] stringArray) {
        String string = "C:\\Users\\scoob\\AppData\\Roaming\\.minecraft\\BLClient-JCEF-Bundle\\jcef_helper.exe";
        String string2 = WinTrustChecker.c(new File(string));
        if (string2 != null) {
            System.out.println("Signed by: " + string2);
        } else {
            System.out.println("File is not signed or signature could not be retrieved.");
        }
    }

    static /* synthetic */ Guid.GUID C(String string) {
        return WinTrustChecker.B(string);
    }

    public static class c
    extends Structure {
        public d nz;
        public e nA;
    }

    public static class e
    extends Structure {
        public int cbData;
        public Pointer pbData;
        public int nD;
    }

    public static class b
    extends Structure {
        public int nn;
        public WinCrypt.DATA_BLOB no;
        public d np;
        public WinCrypt.DATA_BLOB nq;
        public WinBase.FILETIME nr;
        public WinBase.FILETIME ns;
        public WinCrypt.DATA_BLOB nt;
        public c nu;
        public e nv;
        public e nw;
        public int nx;
        public Pointer ny;

        public static class a
        extends b
        implements Structure.ByReference {
        }
    }

    public static class d
    extends Structure {
        public String nB;
        public WinCrypt.DATA_BLOB nC;

        public d() {
            super(W32APITypeMapper.ASCII);
        }
    }

    public static class net.badlion.clientcommon.cef.WinTrustChecker$a
    extends Structure {
        public int ni;
        public Pointer nj;
        public int nk;
        public b.a nl;
        public Pointer nm;

        public static class a
        extends net.badlion.clientcommon.cef.WinTrustChecker$a
        implements Structure.ByReference {
        }
    }

    public static interface g
    extends StdCallLibrary {
        public static final int nF = 1;
        public static final int nG = 1;
        public static final int nH = 2;
        public static final int nI = 3;
        public static final int nJ = 4;
        public static final int nK = 5;
        public static final int nL = 6;
        public static final int nM = 7;
        public static final int nN = 8;
        public static final int nO = 9;
        public static final int nP = 10;
        public static final int nQ = 11;
        public static final int nR = 12;
        public static final int nS = 13;
        public static final int nT = 14;
        public static final int nU = 2;
        public static final int nV = 4;
        public static final int nW = 8;
        public static final int nX = 16;
        public static final int nY = 32;
        public static final int nZ = 64;
        public static final int oa = 128;
        public static final int ob = 256;
        public static final int oc = 512;
        public static final int od = 1024;
        public static final int oe = 2048;
        public static final int og = 4096;
        public static final int oh = 8192;
        public static final int oi = 16384;
        public static final int oj = 16382;
        public static final int ok = 15;
    }

    public static interface f
    extends StdCallLibrary {
        public static final f nE = (f)Native.loadLibrary((String)"Crypt32", f.class, (Map)W32APIOptions.UNICODE_OPTIONS);

        public boolean a(int var1, Pointer var2, int var3, int var4, int var5, IntByReference var6, IntByReference var7, IntByReference var8, PointerByReference var9, PointerByReference var10, PointerByReference var11);

        public boolean a(Pointer var1, int var2);

        public a.a a(Pointer var1, Pointer var2);

        public int a(int var1, WinCrypt.DATA_BLOB var2, int var3, Pointer var4, int var5);
    }

    public static interface h
    extends StdCallLibrary {
        public static final h ol = (h)Native.loadLibrary((String)"wintrust", h.class);
        public static final Guid.GUID om = WinTrustChecker.C("{00AAC56B-CD44-11D0-8CC2-00C04FC295EE}");

        public int a(WinDef.HWND var1, Guid.GUID var2, Structure var3);

        public static class a
        extends Structure {
            public int on = this.size();
            public Pointer oo = null;
            public Pointer op = null;
            public int oq = 2;
            public int or = 0;
            public int os = 1;
            public Pointer ot;
            public int ou = 0;
            public Pointer ov = null;
            public String ow = null;
            public int ox = 64;
            public int oy = 0;

            public a(b b2) {
                this.ot = b2.getPointer();
                this.allocateMemory();
            }
        }

        public static class b
        extends Structure {
            public int on = this.size();
            public WString oz;
            public Pointer oA = null;
            public Pointer oB = null;

            public b(String string) {
                this.oz = new WString(string);
                this.allocateMemory();
            }
        }
    }
}


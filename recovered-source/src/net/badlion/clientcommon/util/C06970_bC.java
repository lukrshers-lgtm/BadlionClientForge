/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import net.badlion.clientcommon.util.C06971_bD;

public class C06970_bC {
    public static N08548_a cHM = new N08548_a(1, true, null);
    public static N08548_a cHN = new N08548_a(1, false, null);
    public static N08548_a cHO = new N08548_a(2, true, null);
    public static N08548_a cHP = new N08548_a(3, false, null);
    public static N08548_a cHQ = new N08548_a(4, true, null);
    public static N08548_a cHR = new N08548_a(4, true, null);
    public static N08548_a cHS = new N08548_a(4, true, null);
    private static final byte[] cHT = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
    private static final int cHU = 1229472850;
    private static final int cHV = 1347179589;
    private static final int cHW = 1951551059;
    private static final int cHX = 1229209940;
    private static final int cHY = 1229278788;
    private static final byte cHZ = 0;
    private static final byte cIa = 2;
    private static final byte cIb = 3;
    private static final byte cIc = 4;
    private static final byte cId = 6;
    private final InputStream cIe;
    private final CRC32 crc;
    private final byte[] buffer;
    private int chunkLength;
    private int cIf;
    private int cIg;
    private int width;
    private int height;
    private int cIh;
    private int cIi;
    private int cIj;
    private byte[] palette;
    private byte[] cIk;
    private byte[] cIl;

    /*
     * Enabled aggressive block sorting
     */
    public C06970_bC(InputStream inputStream) {
        this.cIe = inputStream;
        this.crc = new CRC32();
        this.buffer = new byte[4096];
        this.readFully(this.buffer, 0, cHT.length);
        if (!C06970_bC.j(this.buffer)) {
            throw new IOException("Not a valid PNG file");
        }
        this.iz(1229472850);
        this.bCt();
        this.bCw();
        block5: while (true) {
            this.bCx();
            switch (this.cIf) {
                case 1229209940: {
                    break block5;
                }
                case 1347179589: {
                    this.bCu();
                    break;
                }
                case 1951551059: {
                    this.bCv();
                }
            }
            this.bCw();
        }
        if (this.cIi == 3 && this.palette == null) {
            throw new IOException("Missing PLTE chunk");
        }
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean hasAlpha() {
        return this.cIi == 6 || this.cIk != null || this.cIl != null;
    }

    public boolean bCs() {
        return this.cIi == 6 || this.cIi == 2 || this.cIi == 3;
    }

    public N08548_a a(N08548_a n08548_a) {
        switch (this.cIi) {
            case 2: {
                if (n08548_a == cHS || n08548_a == cHQ || n08548_a == cHR || n08548_a == cHP) {
                    return n08548_a;
                }
                return cHP;
            }
            case 6: {
                if (n08548_a == cHS || n08548_a == cHQ || n08548_a == cHR || n08548_a == cHP) {
                    return n08548_a;
                }
                return cHQ;
            }
            case 0: {
                if (n08548_a == cHN || n08548_a == cHM) {
                    return n08548_a;
                }
                return cHN;
            }
            case 4: {
                return cHO;
            }
            case 3: {
                if (n08548_a == cHS || n08548_a == cHQ || n08548_a == cHR) {
                    return n08548_a;
                }
                return cHQ;
            }
        }
        throw new UnsupportedOperationException("Not yet implemented");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(ByteBuffer byteBuffer, int n, N08548_a n08548_a) {
        int n2 = byteBuffer.position();
        int n3 = (this.width * this.cIh + 7) / 8 * this.cIj;
        byte[] byArray = new byte[n3 + 1];
        byte[] byArray2 = new byte[n3 + 1];
        byte[] byArray3 = this.cIh < 8 ? new byte[this.width + 1] : null;
        Inflater inflater = new Inflater();
        try {
            for (int i = 0; i < this.height; ++i) {
                this.a(inflater, byArray, 0, byArray.length);
                this.d(byArray, byArray2);
                byteBuffer.position(n2 + i * n);
                switch (this.cIi) {
                    case 2: {
                        if (n08548_a == cHS) {
                            this.b(byteBuffer, byArray);
                            break;
                        }
                        if (n08548_a == cHQ) {
                            this.c(byteBuffer, byArray);
                            break;
                        }
                        if (n08548_a == cHR) {
                            this.d(byteBuffer, byArray);
                            break;
                        }
                        if (n08548_a == cHP) {
                            this.a(byteBuffer, byArray);
                            break;
                        }
                        throw new UnsupportedOperationException("Unsupported format for this image");
                    }
                    case 6: {
                        if (n08548_a == cHS) {
                            this.e(byteBuffer, byArray);
                            break;
                        }
                        if (n08548_a == cHQ) {
                            this.a(byteBuffer, byArray);
                            break;
                        }
                        if (n08548_a == cHR) {
                            this.f(byteBuffer, byArray);
                            break;
                        }
                        if (n08548_a == cHP) {
                            this.g(byteBuffer, byArray);
                            break;
                        }
                        throw new UnsupportedOperationException("Unsupported format for this image");
                    }
                    case 0: {
                        if (n08548_a == cHN || n08548_a == cHM) {
                            this.a(byteBuffer, byArray);
                            break;
                        }
                        throw new UnsupportedOperationException("Unsupported format for this image");
                    }
                    case 4: {
                        if (n08548_a == cHO) {
                            this.a(byteBuffer, byArray);
                            break;
                        }
                        throw new UnsupportedOperationException("Unsupported format for this image");
                    }
                    case 3: {
                        switch (this.cIh) {
                            case 8: {
                                byArray3 = byArray;
                                break;
                            }
                            case 4: {
                                this.a(byArray, byArray3);
                                break;
                            }
                            case 2: {
                                this.b(byArray, byArray3);
                                break;
                            }
                            case 1: {
                                this.c(byArray, byArray3);
                                break;
                            }
                            default: {
                                throw new UnsupportedOperationException("Unsupported bitdepth for this image");
                            }
                        }
                        if (n08548_a == cHS) {
                            this.h(byteBuffer, byArray3);
                            break;
                        }
                        if (n08548_a == cHQ) {
                            this.i(byteBuffer, byArray3);
                            break;
                        }
                        if (n08548_a == cHR) {
                            this.j(byteBuffer, byArray3);
                            break;
                        }
                        throw new UnsupportedOperationException("Unsupported format for this image");
                    }
                    default: {
                        throw new UnsupportedOperationException("Not yet implemented");
                    }
                }
                byte[] byArray4 = byArray;
                byArray = byArray2;
                byArray2 = byArray4;
            }
        }
        finally {
            inflater.end();
        }
    }

    private void a(ByteBuffer byteBuffer, byte[] byArray) {
        byteBuffer.put(byArray, 1, byArray.length - 1);
    }

    private void b(ByteBuffer byteBuffer, byte[] byArray) {
        if (this.cIl != null) {
            byte by = this.cIl[1];
            byte by2 = this.cIl[3];
            byte by3 = this.cIl[5];
            int n = byArray.length;
            for (int i = 1; i < n; i += 3) {
                byte by4 = byArray[i];
                byte by5 = byArray[i + 1];
                byte by6 = byArray[i + 2];
                byte by7 = -1;
                if (by4 == by && by5 == by2 && by6 == by3) {
                    by7 = 0;
                }
                byteBuffer.put(by7).put(by6).put(by5).put(by4);
            }
        } else {
            int n = byArray.length;
            for (int i = 1; i < n; i += 3) {
                byteBuffer.put((byte)-1).put(byArray[i + 2]).put(byArray[i + 1]).put(byArray[i]);
            }
        }
    }

    private void c(ByteBuffer byteBuffer, byte[] byArray) {
        if (this.cIl != null) {
            byte by = this.cIl[1];
            byte by2 = this.cIl[3];
            byte by3 = this.cIl[5];
            int n = byArray.length;
            for (int i = 1; i < n; i += 3) {
                byte by4 = byArray[i];
                byte by5 = byArray[i + 1];
                byte by6 = byArray[i + 2];
                byte by7 = -1;
                if (by4 == by && by5 == by2 && by6 == by3) {
                    by7 = 0;
                }
                byteBuffer.put(by4).put(by5).put(by6).put(by7);
            }
        } else {
            int n = byArray.length;
            for (int i = 1; i < n; i += 3) {
                byteBuffer.put(byArray[i]).put(byArray[i + 1]).put(byArray[i + 2]).put((byte)-1);
            }
        }
    }

    private void d(ByteBuffer byteBuffer, byte[] byArray) {
        if (this.cIl != null) {
            byte by = this.cIl[1];
            byte by2 = this.cIl[3];
            byte by3 = this.cIl[5];
            int n = byArray.length;
            for (int i = 1; i < n; i += 3) {
                byte by4 = byArray[i];
                byte by5 = byArray[i + 1];
                byte by6 = byArray[i + 2];
                byte by7 = -1;
                if (by4 == by && by5 == by2 && by6 == by3) {
                    by7 = 0;
                }
                byteBuffer.put(by6).put(by5).put(by4).put(by7);
            }
        } else {
            int n = byArray.length;
            for (int i = 1; i < n; i += 3) {
                byteBuffer.put(byArray[i + 2]).put(byArray[i + 1]).put(byArray[i]).put((byte)-1);
            }
        }
    }

    private void e(ByteBuffer byteBuffer, byte[] byArray) {
        int n = byArray.length;
        for (int i = 1; i < n; i += 4) {
            byteBuffer.put(byArray[i + 3]).put(byArray[i + 2]).put(byArray[i + 1]).put(byArray[i]);
        }
    }

    private void f(ByteBuffer byteBuffer, byte[] byArray) {
        int n = byArray.length;
        for (int i = 1; i < n; i += 4) {
            byteBuffer.put(byArray[i + 2]).put(byArray[i + 1]).put(byArray[i + 0]).put(byArray[i + 3]);
        }
    }

    private void g(ByteBuffer byteBuffer, byte[] byArray) {
        int n = byArray.length;
        for (int i = 1; i < n; i += 4) {
            byteBuffer.put(byArray[i]).put(byArray[i + 1]).put(byArray[i + 2]);
        }
    }

    private void h(ByteBuffer byteBuffer, byte[] byArray) {
        if (this.cIk != null) {
            int n = byArray.length;
            for (int i = 1; i < n; ++i) {
                int n2 = byArray[i] & 0xFF;
                byte by = this.palette[n2 * 3 + 0];
                byte by2 = this.palette[n2 * 3 + 1];
                byte by3 = this.palette[n2 * 3 + 2];
                byte by4 = this.cIk[n2];
                byteBuffer.put(by4).put(by3).put(by2).put(by);
            }
        } else {
            int n = byArray.length;
            for (int i = 1; i < n; ++i) {
                int n3 = byArray[i] & 0xFF;
                byte by = this.palette[n3 * 3 + 0];
                byte by5 = this.palette[n3 * 3 + 1];
                byte by6 = this.palette[n3 * 3 + 2];
                byte by7 = -1;
                byteBuffer.put(by7).put(by6).put(by5).put(by);
            }
        }
    }

    private void i(ByteBuffer byteBuffer, byte[] byArray) {
        if (this.cIk != null) {
            int n = byArray.length;
            for (int i = 1; i < n; ++i) {
                int n2 = byArray[i] & 0xFF;
                byte by = this.palette[n2 * 3 + 0];
                byte by2 = this.palette[n2 * 3 + 1];
                byte by3 = this.palette[n2 * 3 + 2];
                byte by4 = this.cIk[n2];
                byteBuffer.put(by).put(by2).put(by3).put(by4);
            }
        } else {
            int n = byArray.length;
            for (int i = 1; i < n; ++i) {
                int n3 = byArray[i] & 0xFF;
                byte by = this.palette[n3 * 3 + 0];
                byte by5 = this.palette[n3 * 3 + 1];
                byte by6 = this.palette[n3 * 3 + 2];
                byte by7 = -1;
                byteBuffer.put(by).put(by5).put(by6).put(by7);
            }
        }
    }

    private void j(ByteBuffer byteBuffer, byte[] byArray) {
        if (this.cIk != null) {
            int n = byArray.length;
            for (int i = 1; i < n; ++i) {
                int n2 = byArray[i] & 0xFF;
                byte by = this.palette[n2 * 3 + 0];
                byte by2 = this.palette[n2 * 3 + 1];
                byte by3 = this.palette[n2 * 3 + 2];
                byte by4 = this.cIk[n2];
                byteBuffer.put(by3).put(by2).put(by).put(by4);
            }
        } else {
            int n = byArray.length;
            for (int i = 1; i < n; ++i) {
                int n3 = byArray[i] & 0xFF;
                byte by = this.palette[n3 * 3 + 0];
                byte by5 = this.palette[n3 * 3 + 1];
                byte by6 = this.palette[n3 * 3 + 2];
                byte by7 = -1;
                byteBuffer.put(by6).put(by5).put(by).put(by7);
            }
        }
    }

    private void a(byte[] byArray, byte[] byArray2) {
        int n = byArray2.length;
        for (int i = 1; i < n; i += 2) {
            int n2 = byArray[1 + (i >> 1)] & 0xFF;
            switch (n - i) {
                default: {
                    byArray2[i + 1] = (byte)(n2 & 0xF);
                }
                case 1: 
            }
            byArray2[i] = (byte)(n2 >> 4);
        }
    }

    private void b(byte[] byArray, byte[] byArray2) {
        int n = byArray2.length;
        for (int i = 1; i < n; i += 4) {
            int n2 = byArray[1 + (i >> 2)] & 0xFF;
            switch (n - i) {
                default: {
                    byArray2[i + 3] = (byte)(n2 & 3);
                }
                case 3: {
                    byArray2[i + 2] = (byte)(n2 >> 2 & 3);
                }
                case 2: {
                    byArray2[i + 1] = (byte)(n2 >> 4 & 3);
                }
                case 1: 
            }
            byArray2[i] = (byte)(n2 >> 6);
        }
    }

    private void c(byte[] byArray, byte[] byArray2) {
        int n = byArray2.length;
        for (int i = 1; i < n; i += 8) {
            int n2 = byArray[1 + (i >> 3)] & 0xFF;
            switch (n - i) {
                default: {
                    byArray2[i + 7] = (byte)(n2 & 1);
                }
                case 7: {
                    byArray2[i + 6] = (byte)(n2 >> 1 & 1);
                }
                case 6: {
                    byArray2[i + 5] = (byte)(n2 >> 2 & 1);
                }
                case 5: {
                    byArray2[i + 4] = (byte)(n2 >> 3 & 1);
                }
                case 4: {
                    byArray2[i + 3] = (byte)(n2 >> 4 & 1);
                }
                case 3: {
                    byArray2[i + 2] = (byte)(n2 >> 5 & 1);
                }
                case 2: {
                    byArray2[i + 1] = (byte)(n2 >> 6 & 1);
                }
                case 1: 
            }
            byArray2[i] = (byte)(n2 >> 7);
        }
    }

    private void d(byte[] byArray, byte[] byArray2) {
        switch (byArray[0]) {
            case 0: {
                break;
            }
            case 1: {
                this.i(byArray);
                break;
            }
            case 2: {
                this.e(byArray, byArray2);
                break;
            }
            case 3: {
                this.f(byArray, byArray2);
                break;
            }
            case 4: {
                this.g(byArray, byArray2);
                break;
            }
            default: {
                throw new IOException("invalide filter type in scanline: " + byArray[0]);
            }
        }
    }

    private void i(byte[] byArray) {
        int n = this.cIj;
        int n2 = byArray.length;
        for (int i = n + 1; i < n2; ++i) {
            int n3 = i;
            byArray[n3] = (byte)(byArray[n3] + byArray[i - n]);
        }
    }

    private void e(byte[] byArray, byte[] byArray2) {
        int n = this.cIj;
        int n2 = byArray.length;
        for (int i = 1; i < n2; ++i) {
            int n3 = i;
            byArray[n3] = (byte)(byArray[n3] + byArray2[i]);
        }
    }

    private void f(byte[] byArray, byte[] byArray2) {
        int n;
        int n2 = this.cIj;
        for (n = 1; n <= n2; ++n) {
            int n3 = n;
            byArray[n3] = (byte)(byArray[n3] + (byte)((byArray2[n] & 0xFF) >>> 1));
        }
        int n4 = byArray.length;
        while (n < n4) {
            int n5 = n;
            byArray[n5] = (byte)(byArray[n5] + (byte)((byArray2[n] & 0xFF) + (byArray[n - n2] & 0xFF) >>> 1));
            ++n;
        }
    }

    private void g(byte[] byArray, byte[] byArray2) {
        int n;
        int n2 = this.cIj;
        for (n = 1; n <= n2; ++n) {
            int n3 = n;
            byArray[n3] = (byte)(byArray[n3] + byArray2[n]);
        }
        int n4 = byArray.length;
        while (n < n4) {
            int n5;
            int n6;
            int n7 = byArray[n - n2] & 0xFF;
            int n8 = byArray2[n] & 0xFF;
            int n9 = byArray2[n - n2] & 0xFF;
            int n10 = n7 + n8 - n9;
            int n11 = n10 - n7;
            if (n11 < 0) {
                n11 = -n11;
            }
            if ((n6 = n10 - n8) < 0) {
                n6 = -n6;
            }
            if ((n5 = n10 - n9) < 0) {
                n5 = -n5;
            }
            if (n11 <= n6 && n11 <= n5) {
                n9 = n7;
            } else if (n6 <= n5) {
                n9 = n8;
            }
            int n12 = n++;
            byArray[n12] = (byte)(byArray[n12] + (byte)n9);
        }
    }

    private void bCt() {
        this.iA(13);
        this.b(this.buffer, 0, 13);
        this.width = this.readInt(this.buffer, 0);
        this.height = this.readInt(this.buffer, 4);
        this.cIh = this.buffer[8] & 0xFF;
        this.cIi = this.buffer[9] & 0xFF;
        block0 : switch (this.cIi) {
            case 0: {
                if (this.cIh != 8) {
                    throw new IOException("Unsupported bit depth: " + this.cIh);
                }
                this.cIj = 1;
                break;
            }
            case 4: {
                if (this.cIh != 8) {
                    throw new IOException("Unsupported bit depth: " + this.cIh);
                }
                this.cIj = 2;
                break;
            }
            case 2: {
                if (this.cIh != 8) {
                    throw new IOException("Unsupported bit depth: " + this.cIh);
                }
                this.cIj = 3;
                break;
            }
            case 6: {
                if (this.cIh != 8) {
                    throw new IOException("Unsupported bit depth: " + this.cIh);
                }
                this.cIj = 4;
                break;
            }
            case 3: {
                switch (this.cIh) {
                    case 1: 
                    case 2: 
                    case 4: 
                    case 8: {
                        this.cIj = 1;
                        break block0;
                    }
                }
                throw new IOException("Unsupported bit depth: " + this.cIh);
            }
            default: {
                throw new IOException("unsupported color format: " + this.cIi);
            }
        }
        if (this.buffer[10] != 0) {
            throw new IOException("unsupported compression method");
        }
        if (this.buffer[11] != 0) {
            throw new IOException("unsupported filtering method");
        }
        if (this.buffer[12] != 0) {
            throw new IOException("unsupported interlace method");
        }
    }

    private void bCu() {
        int n = this.chunkLength / 3;
        if (n < 1 || n > 256 || this.chunkLength % 3 != 0) {
            throw new IOException("PLTE chunk has wrong length");
        }
        this.palette = new byte[n * 3];
        this.b(this.palette, 0, this.palette.length);
    }

    private void bCv() {
        switch (this.cIi) {
            case 0: {
                this.iA(2);
                this.cIl = new byte[2];
                this.b(this.cIl, 0, 2);
                break;
            }
            case 2: {
                this.iA(6);
                this.cIl = new byte[6];
                this.b(this.cIl, 0, 6);
                break;
            }
            case 3: {
                if (this.palette == null) {
                    throw new IOException("tRNS chunk without PLTE chunk");
                }
                this.cIk = new byte[this.palette.length / 3];
                Arrays.fill(this.cIk, (byte)-1);
                this.b(this.cIk, 0, this.cIk.length);
                break;
            }
        }
    }

    private void bCw() {
        if (this.cIg > 0) {
            this.aN(this.cIg + 4);
        } else {
            this.readFully(this.buffer, 0, 4);
            int n = this.readInt(this.buffer, 0);
            int n2 = (int)this.crc.getValue();
            if (n2 != n) {
                throw new IOException("Invalid CRC");
            }
        }
        this.cIg = 0;
        this.chunkLength = 0;
        this.cIf = 0;
    }

    private void bCx() {
        this.readFully(this.buffer, 0, 8);
        this.chunkLength = this.readInt(this.buffer, 0);
        this.cIf = this.readInt(this.buffer, 4);
        this.cIg = this.chunkLength;
        this.crc.reset();
        this.crc.update(this.buffer, 4, 4);
    }

    private void iz(int n) {
        this.bCx();
        if (this.cIf != n) {
            throw new IOException("Expected chunk: " + Integer.toHexString(n));
        }
    }

    private void iA(int n) {
        if (this.chunkLength != n) {
            throw new IOException("Chunk has wrong size");
        }
    }

    private int b(byte[] byArray, int n, int n2) {
        if (n2 > this.cIg) {
            n2 = this.cIg;
        }
        this.readFully(byArray, n, n2);
        this.crc.update(byArray, n, n2);
        this.cIg -= n2;
        return n2;
    }

    private void a(Inflater inflater) {
        while (this.cIg == 0) {
            this.bCw();
            this.iz(1229209940);
        }
        int n = this.b(this.buffer, 0, this.buffer.length);
        inflater.setInput(this.buffer, 0, n);
    }

    private void a(Inflater inflater, byte[] byArray, int n, int n2) {
        try {
            do {
                int n3;
                if ((n3 = inflater.inflate(byArray, n, n2)) <= 0) {
                    if (inflater.finished()) {
                        throw new EOFException();
                    }
                    if (inflater.needsInput()) {
                        this.a(inflater);
                        continue;
                    }
                    throw new IOException("Can't inflate " + n2 + " bytes");
                }
                n += n3;
                n2 -= n3;
            } while (n2 > 0);
        }
        catch (DataFormatException dataFormatException) {
            throw (IOException)new IOException("inflate error").initCause(dataFormatException);
        }
    }

    private void readFully(byte[] byArray, int n, int n2) {
        int n3;
        do {
            if ((n3 = this.cIe.read(byArray, n, n2)) < 0) {
                throw new EOFException();
            }
            n += n3;
        } while ((n2 -= n3) > 0);
    }

    private int readInt(byte[] byArray, int n) {
        return byArray[n] << 24 | (byArray[n + 1] & 0xFF) << 16 | (byArray[n + 2] & 0xFF) << 8 | byArray[n + 3] & 0xFF;
    }

    private void aN(long l) {
        while (l > 0L) {
            long l2 = this.cIe.skip(l);
            if (l2 < 0L) {
                throw new EOFException();
            }
            l -= l2;
        }
    }

    private static boolean j(byte[] byArray) {
        for (int i = 0; i < cHT.length; ++i) {
            if (byArray[i] == cHT[i]) continue;
            return false;
        }
        return true;
    }

    public static class N08548_a {
        final int numComponents;
        final boolean cIm;

        private N08548_a(int n, boolean bl) {
            this.numComponents = n;
            this.cIm = bl;
        }

        public int getNumComponents() {
            return this.numComponents;
        }

        public boolean bCy() {
            return this.cIm;
        }

        /* synthetic */ N08548_a(int n, boolean bl, C06971_bD c06971_bD) {
            this(n, bl);
        }
    }
}


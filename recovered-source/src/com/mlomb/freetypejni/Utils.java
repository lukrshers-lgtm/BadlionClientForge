/*
 * Decompiled with CFR 0.152.
 */
package com.mlomb.freetypejni;

import java.nio.ByteBuffer;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;

public class Utils {
    public static byte[] loadFileToByteArray(String string) {
        Path path = FileSystems.getDefault().getPath(string, new String[0]);
        byte[] byArray = Files.readAllBytes(path);
        return byArray;
    }

    public static native ByteBuffer newBuffer(int var0);

    public static native void fillBuffer(byte[] var0, ByteBuffer var1, int var2);

    public static native void deleteBuffer(ByteBuffer var0);

    public static class Pointer {
        protected long pointer;

        public Pointer(long l) {
            this.pointer = l;
        }

        public long getPointer() {
            return this.pointer;
        }
    }
}


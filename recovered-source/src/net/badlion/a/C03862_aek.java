/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.nio.ByteBuffer;

public enum C03862_aek {
    BYTE(1, 5121, -128),
    SHORT(2, 5123, Short.MIN_VALUE),
    INTEGER(4, 5125, Integer.MIN_VALUE);

    private static final C03862_aek[] VALUES;
    private final int bytes;
    private final int glType;
    private final int unsignedOffset;

    private C03862_aek(int n2, int n3, int n4) {
        this.bytes = n2;
        this.glType = n3;
        this.unsignedOffset = n4;
    }

    public static C03862_aek minContaining(int n) {
        if (n <= 127 && n >= -128) {
            return BYTE;
        }
        if (n <= Short.MAX_VALUE && n >= Short.MIN_VALUE) {
            return SHORT;
        }
        return INTEGER;
    }

    public static C03862_aek minUnsignedContaining(int n) {
        if (n < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (n <= 255) {
            return BYTE;
        }
        if (n <= 65535) {
            return SHORT;
        }
        return INTEGER;
    }

    public static C03862_aek read(DataInputStream dataInputStream) {
        return VALUES[dataInputStream.readByte()];
    }

    public void write(DataOutputStream dataOutputStream) {
        dataOutputStream.writeByte(this.ordinal());
    }

    public void writeTo(int n, DataOutputStream dataOutputStream) {
        switch (this) {
            case BYTE: {
                dataOutputStream.writeByte(n);
                return;
            }
            case SHORT: {
                dataOutputStream.writeShort(n);
                return;
            }
            case INTEGER: {
                dataOutputStream.writeInt(n);
                return;
            }
        }
        throw new IllegalStateException();
    }

    public int readFrom(DataInputStream dataInputStream) {
        switch (this) {
            case BYTE: {
                return dataInputStream.readByte();
            }
            case SHORT: {
                return dataInputStream.readShort();
            }
            case INTEGER: {
                return dataInputStream.readInt();
            }
        }
        throw new IllegalStateException();
    }

    public void writeToUnsigned(int n, DataOutputStream dataOutputStream) {
        switch (this) {
            case BYTE: {
                dataOutputStream.writeByte(n + this.unsignedOffset);
                return;
            }
            case SHORT: {
                dataOutputStream.writeShort(n + this.unsignedOffset);
                return;
            }
            case INTEGER: {
                dataOutputStream.writeInt(n + this.unsignedOffset);
                return;
            }
        }
        throw new IllegalStateException();
    }

    public int readFromUnsigned(DataInputStream dataInputStream) {
        switch (this) {
            case BYTE: {
                return dataInputStream.readByte() - this.unsignedOffset;
            }
            case SHORT: {
                return dataInputStream.readShort() - this.unsignedOffset;
            }
            case INTEGER: {
                return dataInputStream.readInt() - this.unsignedOffset;
            }
        }
        throw new IllegalStateException();
    }

    public int getBytes() {
        return this.bytes;
    }

    public void put(ByteBuffer byteBuffer, int n) {
        switch (this) {
            case BYTE: {
                byteBuffer.put((byte)n);
                return;
            }
            case SHORT: {
                byteBuffer.putShort((short)n);
                return;
            }
            case INTEGER: {
                byteBuffer.putInt(n);
                return;
            }
        }
        throw new IllegalStateException();
    }

    public int get(ByteBuffer byteBuffer, int n) {
        switch (this) {
            case BYTE: {
                return byteBuffer.get(n);
            }
            case SHORT: {
                return byteBuffer.getShort(n);
            }
            case INTEGER: {
                return byteBuffer.getInt(n);
            }
        }
        throw new IllegalStateException();
    }

    public void putUnsigned(ByteBuffer byteBuffer, int n) {
        switch (this) {
            case BYTE: {
                byteBuffer.put((byte)(n + this.unsignedOffset));
                return;
            }
            case SHORT: {
                byteBuffer.putShort((short)(n + this.unsignedOffset));
                return;
            }
            case INTEGER: {
                byteBuffer.putInt(n);
                return;
            }
        }
        throw new IllegalStateException();
    }

    public int getUnsigned(ByteBuffer byteBuffer, int n) {
        switch (this) {
            case BYTE: {
                return byteBuffer.get(n) - this.unsignedOffset;
            }
            case SHORT: {
                return byteBuffer.getShort(n) - this.unsignedOffset;
            }
            case INTEGER: {
                return byteBuffer.getInt(n);
            }
        }
        throw new IllegalStateException();
    }

    public int getGlType() {
        return this.glType;
    }

    public int unsignedOffset() {
        return this.unsignedOffset;
    }

    static {
        VALUES = C03862_aek.values();
    }
}


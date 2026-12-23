/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.handler.codec.DecoderException
 *  io.netty.handler.codec.EncoderException
 *  io.netty.util.CharsetUtil
 *  org.jetbrains.annotations.ApiStatus$Internal
 *  org.jetbrains.annotations.Nullable
 */
package net.hypixel.modapi.serializer;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.EncoderException;
import io.netty.util.CharsetUtil;
import java.nio.charset.Charset;
import java.util.Optional;
import java.util.UUID;
import java.util.function.BiConsumer;
import java.util.function.Function;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@ApiStatus.Internal
public class PacketSerializer {
    private static final int MAX_BYTES_PER_CHAR_UTF8 = (int)CharsetUtil.getEncoder((Charset)CharsetUtil.UTF_8).maxBytesPerChar();
    private static final int MAX_STRING_LENGTH = Short.MAX_VALUE;
    private final ByteBuf buf;

    public PacketSerializer(ByteBuf byteBuf) {
        this.buf = byteBuf;
    }

    public boolean readBoolean() {
        return this.buf.readBoolean();
    }

    public PacketSerializer writeBoolean(boolean bl) {
        this.buf.writeBoolean(bl);
        return this;
    }

    public int readVarInt() {
        byte by;
        int n = 0;
        int n2 = 0;
        do {
            by = this.buf.readByte();
            n |= (by & 0x7F) << n2++ * 7;
            if (n2 <= 5) continue;
            throw new RuntimeException("VarInt too big");
        } while ((by & 0x80) == 128);
        return n;
    }

    public PacketSerializer writeVarInt(int n) {
        if ((n & 0xFFFFFF80) == 0) {
            this.buf.writeByte(n);
        } else if ((n & 0xFFFFC000) == 0) {
            this.buf.writeShort((n & 0x7F | 0x80) << 8 | n >>> 7 & 0x7F);
        } else if ((n & 0xFFE00000) == 0) {
            this.buf.writeMedium((n & 0x7F | 0x80) << 16 | (n >>> 7 & 0x7F | 0x80) << 8 | n >>> 14 & 0x7F);
        } else if ((n & 0xF0000000) == 0) {
            this.buf.writeInt((n & 0x7F | 0x80) << 24 | (n >>> 7 & 0x7F | 0x80) << 16 | (n >>> 14 & 0x7F | 0x80) << 8 | n >>> 21 & 0x7F);
        } else {
            this.buf.writeInt((n & 0x7F | 0x80) << 24 | (n >>> 7 & 0x7F | 0x80) << 16 | (n >>> 14 & 0x7F | 0x80) << 8 | (n >>> 21 & 0x7F | 0x80));
            this.buf.writeByte(n >>> 28);
        }
        return this;
    }

    public long readLong() {
        return this.buf.readLong();
    }

    public PacketSerializer writeLong(long l) {
        this.buf.writeLong(l);
        return this;
    }

    public double readDouble() {
        return this.buf.readDouble();
    }

    public PacketSerializer writeDouble(double d2) {
        this.buf.writeDouble(d2);
        return this;
    }

    public String readString() {
        return this.readString(Short.MAX_VALUE);
    }

    public String readString(int n) {
        int n2 = n * MAX_BYTES_PER_CHAR_UTF8;
        int n3 = this.readVarInt();
        if (n3 > n2) {
            throw new DecoderException("String too long (length " + n3 + ", max " + n2 + ")");
        }
        if (n3 < 0) {
            throw new DecoderException("String length is less than zero!");
        }
        int n4 = this.buf.readableBytes();
        if (n3 > n4) {
            throw new DecoderException("Not enough readable bytes - bytes: " + n4 + " length: " + n3);
        }
        String string = this.buf.toString(this.buf.readerIndex(), n3, CharsetUtil.UTF_8);
        this.buf.readerIndex(this.buf.readerIndex() + n3);
        if (string.length() > n) {
            throw new DecoderException("String length " + string.length() + " is longer than maximum allowed " + n);
        }
        return string;
    }

    public PacketSerializer writeString(String string) {
        return this.writeString(string, Short.MAX_VALUE);
    }

    public PacketSerializer writeString(String string, int n) {
        if (string.length() > n) {
            throw new EncoderException("String too long (length " + string.length() + ", max " + n + ")");
        }
        int n2 = n * MAX_BYTES_PER_CHAR_UTF8;
        byte[] byArray = string.getBytes(CharsetUtil.UTF_8);
        if (byArray.length > n2) {
            throw new EncoderException("String too long (bytes " + byArray.length + ", max " + n2 + ")");
        }
        this.writeVarInt(byArray.length);
        this.buf.writeBytes(byArray);
        return this;
    }

    public UUID readUuid() {
        return new UUID(this.buf.readLong(), this.buf.readLong());
    }

    public PacketSerializer writeUuid(UUID uUID) {
        this.buf.writeLong(uUID.getMostSignificantBits());
        this.buf.writeLong(uUID.getLeastSignificantBits());
        return this;
    }

    public <T> Optional<T> readOptional(Function<PacketSerializer, T> function) {
        return this.readBoolean() ? Optional.of(function.apply(this)) : Optional.empty();
    }

    @Nullable
    public <T> T readOptionally(Function<PacketSerializer, T> function) {
        return this.readBoolean() ? (T)function.apply(this) : null;
    }

    public <T> PacketSerializer writeOptional(Optional<T> optional, BiConsumer<PacketSerializer, T> biConsumer) {
        return this.writeOptionally(optional.orElse(null), biConsumer);
    }

    public <T> PacketSerializer writeOptionally(@Nullable T t, BiConsumer<PacketSerializer, T> biConsumer) {
        this.writeBoolean(t != null);
        if (t != null) {
            biConsumer.accept(this, (PacketSerializer)t);
        }
        return this;
    }

    public void discardRemaining() {
        this.buf.readerIndex(this.buf.writerIndex());
    }
}


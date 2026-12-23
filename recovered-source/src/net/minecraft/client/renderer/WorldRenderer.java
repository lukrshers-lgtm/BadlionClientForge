/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.primitives.Floats
 *  org.apache.logging.log4j.LogManager
 */
package net.minecraft.client.renderer;

import com.google.common.primitives.Floats;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Comparator;
import net.badlion.clientcommon.util.C06972_bE;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import org.apache.logging.log4j.LogManager;

public class WorldRenderer {
    protected ByteBuffer byteBuffer;
    protected IntBuffer rawIntBuffer;
    private ShortBuffer rawShortBuffer;
    private FloatBuffer rawFloatBuffer;
    protected int vertexCount;
    private VertexFormatElement vertexFormatElement;
    private int vertexFormatIndex;
    private boolean noColor;
    private int drawMode;
    private double xOffset;
    private double yOffset;
    private double zOffset;
    private VertexFormat vertexFormat;
    public boolean isDrawing;
    public BlockPos currentFluid;

    public WorldRenderer(int n) {
        this.byteBuffer = GLAllocation.createDirectByteBuffer(n * 4);
        this.rawIntBuffer = this.byteBuffer.asIntBuffer();
        this.rawShortBuffer = this.byteBuffer.asShortBuffer();
        this.rawFloatBuffer = this.byteBuffer.asFloatBuffer();
    }

    public void growBuffer(int n) {
        if (n > this.rawIntBuffer.remaining()) {
            int n2 = this.byteBuffer.capacity();
            int n3 = n2 % 0x200000;
            int n4 = n3 + (((this.rawIntBuffer.position() + n) * 4 - n3) / 0x200000 + 1) * 0x200000;
            LogManager.getLogger().warn("Needed to grow BufferBuilder buffer: Old size " + n2 + " bytes, new size " + n4 + " bytes.");
            int n5 = this.rawIntBuffer.position();
            ByteBuffer byteBuffer = GLAllocation.createDirectByteBuffer(n4);
            this.byteBuffer.position(0);
            byteBuffer.put(this.byteBuffer);
            byteBuffer.rewind();
            this.byteBuffer = byteBuffer;
            this.rawFloatBuffer = this.byteBuffer.asFloatBuffer().asReadOnlyBuffer();
            this.rawIntBuffer = this.byteBuffer.asIntBuffer();
            this.rawIntBuffer.position(n5);
            this.rawShortBuffer = this.byteBuffer.asShortBuffer();
            this.rawShortBuffer.position(n5 << 1);
        }
    }

    public void sortVertexData(float f2, float f3, float f4) {
        int n = this.vertexCount / 4;
        final float[] fArray = new float[n];
        for (int i = 0; i < n; ++i) {
            fArray[i] = WorldRenderer.getDistanceSq(this.rawFloatBuffer, (float)((double)f2 + this.xOffset), (float)((double)f3 + this.yOffset), (float)((double)f4 + this.zOffset), this.vertexFormat.getIntegerSize(), i * this.vertexFormat.getNextOffset());
        }
        Integer[] integerArray = new Integer[n];
        for (int i = 0; i < integerArray.length; ++i) {
            integerArray[i] = i;
        }
        Arrays.sort(integerArray, new Comparator<Integer>(){

            @Override
            public int compare(Integer n, Integer n2) {
                return Floats.compare((float)fArray[n2], (float)fArray[n]);
            }

            @Override
            public /* synthetic */ int compare(Object object, Object object2) {
                return this.compare((Integer)object, (Integer)object2);
            }
        });
        BitSet bitSet = new BitSet();
        int n2 = this.vertexFormat.getNextOffset();
        int[] nArray = new int[n2];
        int n3 = 0;
        while ((n3 = bitSet.nextClearBit(n3)) < integerArray.length) {
            int n4 = integerArray[n3];
            if (n4 != n3) {
                this.rawIntBuffer.limit(n4 * n2 + n2);
                this.rawIntBuffer.position(n4 * n2);
                this.rawIntBuffer.get(nArray);
                int n5 = n4;
                int n6 = integerArray[n4];
                while (n5 != n3) {
                    this.rawIntBuffer.limit(n6 * n2 + n2);
                    this.rawIntBuffer.position(n6 * n2);
                    IntBuffer intBuffer = this.rawIntBuffer.slice();
                    this.rawIntBuffer.limit(n5 * n2 + n2);
                    this.rawIntBuffer.position(n5 * n2);
                    this.rawIntBuffer.put(intBuffer);
                    bitSet.set(n5);
                    n5 = n6;
                    n6 = integerArray[n6];
                }
                this.rawIntBuffer.limit(n3 * n2 + n2);
                this.rawIntBuffer.position(n3 * n2);
                this.rawIntBuffer.put(nArray);
            }
            bitSet.set(n3);
            ++n3;
        }
    }

    public State getVertexState() {
        this.rawIntBuffer.rewind();
        int n = this.getBufferSize();
        this.rawIntBuffer.limit(n);
        int[] nArray = new int[n];
        this.rawIntBuffer.get(nArray);
        this.rawIntBuffer.limit(this.rawIntBuffer.capacity());
        this.rawIntBuffer.position(n);
        return new State(nArray, new VertexFormat(this.vertexFormat));
    }

    private int getBufferSize() {
        return this.vertexCount * this.vertexFormat.getIntegerSize();
    }

    private static float getDistanceSq(FloatBuffer floatBuffer, float f2, float f3, float f4, int n, int n2) {
        float f5 = floatBuffer.get(n2 + n * 0 + 0);
        float f6 = floatBuffer.get(n2 + n * 0 + 1);
        float f7 = floatBuffer.get(n2 + n * 0 + 2);
        float f8 = floatBuffer.get(n2 + n * 1 + 0);
        float f9 = floatBuffer.get(n2 + n * 1 + 1);
        float f10 = floatBuffer.get(n2 + n * 1 + 2);
        float f11 = floatBuffer.get(n2 + n * 2 + 0);
        float f12 = floatBuffer.get(n2 + n * 2 + 1);
        float f13 = floatBuffer.get(n2 + n * 2 + 2);
        float f14 = floatBuffer.get(n2 + n * 3 + 0);
        float f15 = floatBuffer.get(n2 + n * 3 + 1);
        float f16 = floatBuffer.get(n2 + n * 3 + 2);
        float f17 = (f5 + f8 + f11 + f14) * 0.25f - f2;
        float f18 = (f6 + f9 + f12 + f15) * 0.25f - f3;
        float f19 = (f7 + f10 + f13 + f16) * 0.25f - f4;
        return f17 * f17 + f18 * f18 + f19 * f19;
    }

    public void setVertexState(State state) {
        this.rawIntBuffer.clear();
        this.growBuffer(state.getRawBuffer().length);
        this.rawIntBuffer.put(state.getRawBuffer());
        this.vertexCount = state.getVertexCount();
        this.vertexFormat = new VertexFormat(state.getVertexFormat());
    }

    public void reset() {
        this.vertexCount = 0;
        this.vertexFormatElement = null;
        this.vertexFormatIndex = 0;
    }

    public void begin(int n, VertexFormat vertexFormat) {
        if (this.isDrawing) {
            throw new IllegalStateException("Already building!");
        }
        this.isDrawing = true;
        this.reset();
        this.drawMode = n;
        this.vertexFormat = vertexFormat;
        this.vertexFormatElement = vertexFormat.getElement(this.vertexFormatIndex);
        this.noColor = false;
        this.byteBuffer.limit(this.byteBuffer.capacity());
    }

    public WorldRenderer tex(double d2, double d3) {
        if (C06972_bE.R(this)) {
            C06972_bE.af((float)d2, (float)d3);
            return this;
        }
        int n = this.vertexCount * this.vertexFormat.getNextOffset() + this.vertexFormat.getOffset(this.vertexFormatIndex);
        switch (this.vertexFormatElement.getType()) {
            case FLOAT: {
                this.byteBuffer.putFloat(n, (float)d2);
                this.byteBuffer.putFloat(n + 4, (float)d3);
                break;
            }
            case UINT: 
            case INT: {
                this.byteBuffer.putInt(n, (int)d2);
                this.byteBuffer.putInt(n + 4, (int)d3);
                break;
            }
            case USHORT: 
            case SHORT: {
                this.byteBuffer.putShort(n, (short)d3);
                this.byteBuffer.putShort(n + 2, (short)d2);
                break;
            }
            case UBYTE: 
            case BYTE: {
                this.byteBuffer.put(n, (byte)d3);
                this.byteBuffer.put(n + 1, (byte)d2);
            }
        }
        this.nextVertexFormatIndex();
        return this;
    }

    public WorldRenderer lightmap(int n, int n2) {
        if (C06972_bE.R(this)) {
            C06972_bE.cd(n, n2);
            return this;
        }
        int n3 = this.vertexCount * this.vertexFormat.getNextOffset() + this.vertexFormat.getOffset(this.vertexFormatIndex);
        switch (this.vertexFormatElement.getType()) {
            case FLOAT: {
                this.byteBuffer.putFloat(n3, n);
                this.byteBuffer.putFloat(n3 + 4, n2);
                break;
            }
            case UINT: 
            case INT: {
                this.byteBuffer.putInt(n3, n);
                this.byteBuffer.putInt(n3 + 4, n2);
                break;
            }
            case USHORT: 
            case SHORT: {
                this.byteBuffer.putShort(n3, (short)n2);
                this.byteBuffer.putShort(n3 + 2, (short)n);
                break;
            }
            case UBYTE: 
            case BYTE: {
                this.byteBuffer.put(n3, (byte)n2);
                this.byteBuffer.put(n3 + 1, (byte)n);
            }
        }
        this.nextVertexFormatIndex();
        return this;
    }

    public void putBrightness4(int n, int n2, int n3, int n4) {
        int n5 = (this.vertexCount - 4) * this.vertexFormat.getIntegerSize() + this.vertexFormat.getUvOffsetById(1) / 4;
        int n6 = this.vertexFormat.getNextOffset() >> 2;
        this.rawIntBuffer.put(n5, n);
        this.rawIntBuffer.put(n5 + n6, n2);
        this.rawIntBuffer.put(n5 + n6 * 2, n3);
        this.rawIntBuffer.put(n5 + n6 * 3, n4);
    }

    public void putPosition(double d2, double d3, double d4) {
        int n = this.vertexFormat.getIntegerSize();
        int n2 = (this.vertexCount - 4) * n;
        for (int i = 0; i < 4; ++i) {
            int n3 = n2 + i * n;
            int n4 = n3 + 1;
            int n5 = n4 + 1;
            this.rawIntBuffer.put(n3, Float.floatToRawIntBits((float)(d2 + this.xOffset) + Float.intBitsToFloat(this.rawIntBuffer.get(n3))));
            this.rawIntBuffer.put(n4, Float.floatToRawIntBits((float)(d3 + this.yOffset) + Float.intBitsToFloat(this.rawIntBuffer.get(n4))));
            this.rawIntBuffer.put(n5, Float.floatToRawIntBits((float)(d4 + this.zOffset) + Float.intBitsToFloat(this.rawIntBuffer.get(n5))));
        }
    }

    private int getColorIndex(int n) {
        return ((this.vertexCount - n) * this.vertexFormat.getNextOffset() + this.vertexFormat.getColorOffset()) / 4;
    }

    public void putColorMultiplier(float f2, float f3, float f4, int n) {
        int n2 = this.getColorIndex(n);
        int n3 = -1;
        if (!this.noColor) {
            n3 = this.rawIntBuffer.get(n2);
            if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
                int n4 = (int)((float)(n3 & 0xFF) * f2);
                int n5 = (int)((float)(n3 >> 8 & 0xFF) * f3);
                int n6 = (int)((float)(n3 >> 16 & 0xFF) * f4);
                n3 &= 0xFF000000;
                n3 = n3 | n6 << 16 | n5 << 8 | n4;
            } else {
                int n7 = (int)((float)(n3 >> 24 & 0xFF) * f2);
                int n8 = (int)((float)(n3 >> 16 & 0xFF) * f3);
                int n9 = (int)((float)(n3 >> 8 & 0xFF) * f4);
                n3 &= 0xFF;
                n3 = n3 | n7 << 24 | n8 << 16 | n9 << 8;
            }
        }
        this.rawIntBuffer.put(n2, n3);
    }

    private void putColor(int n, int n2) {
        int n3 = this.getColorIndex(n2);
        int n4 = n >> 16 & 0xFF;
        int n5 = n >> 8 & 0xFF;
        int n6 = n & 0xFF;
        int n7 = n >> 24 & 0xFF;
        this.putColorRGBA(n3, n4, n5, n6, n7);
    }

    public void putColorRGB_F(float f2, float f3, float f4, int n) {
        int n2 = this.getColorIndex(n);
        int n3 = MathHelper.clamp_int((int)(f2 * 255.0f), 0, 255);
        int n4 = MathHelper.clamp_int((int)(f3 * 255.0f), 0, 255);
        int n5 = MathHelper.clamp_int((int)(f4 * 255.0f), 0, 255);
        this.putColorRGBA(n2, n3, n4, n5, 255);
    }

    private void putColorRGBA(int n, int n2, int n3, int n4, int n5) {
        if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
            this.rawIntBuffer.put(n, n5 << 24 | n4 << 16 | n3 << 8 | n2);
        } else {
            this.rawIntBuffer.put(n, n2 << 24 | n3 << 16 | n4 << 8 | n5);
        }
    }

    public void setColorRGBA_I(int n, int n2) {
        int n3 = n >> 16 & 0xFF;
        int n4 = n >> 8 & 0xFF;
        int n5 = n & 0xFF;
        this.putColorRGB_F(n3, n4, n5, n2);
    }

    public void noColor() {
        this.noColor = true;
    }

    public WorldRenderer color(float f2, float f3, float f4, float f5) {
        if (C06972_bE.R(this)) {
            C06972_bE.I(f2, f3, f4, f5);
            return this;
        }
        return this.color((int)(f2 * 255.0f), (int)(f3 * 255.0f), (int)(f4 * 255.0f), (int)(f5 * 255.0f));
    }

    public WorldRenderer color(int n, int n2, int n3, int n4) {
        if (this.noColor) {
            return this;
        }
        int n5 = this.vertexCount * this.vertexFormat.getNextOffset() + this.vertexFormat.getOffset(this.vertexFormatIndex);
        switch (this.vertexFormatElement.getType()) {
            case FLOAT: {
                this.byteBuffer.putFloat(n5, (float)n / 255.0f);
                this.byteBuffer.putFloat(n5 + 4, (float)n2 / 255.0f);
                this.byteBuffer.putFloat(n5 + 8, (float)n3 / 255.0f);
                this.byteBuffer.putFloat(n5 + 12, (float)n4 / 255.0f);
                break;
            }
            case UINT: 
            case INT: {
                this.byteBuffer.putFloat(n5, n);
                this.byteBuffer.putFloat(n5 + 4, n2);
                this.byteBuffer.putFloat(n5 + 8, n3);
                this.byteBuffer.putFloat(n5 + 12, n4);
                break;
            }
            case USHORT: 
            case SHORT: {
                this.byteBuffer.putShort(n5, (short)n);
                this.byteBuffer.putShort(n5 + 2, (short)n2);
                this.byteBuffer.putShort(n5 + 4, (short)n3);
                this.byteBuffer.putShort(n5 + 6, (short)n4);
                break;
            }
            case UBYTE: 
            case BYTE: {
                if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
                    this.byteBuffer.put(n5, (byte)n);
                    this.byteBuffer.put(n5 + 1, (byte)n2);
                    this.byteBuffer.put(n5 + 2, (byte)n3);
                    this.byteBuffer.put(n5 + 3, (byte)n4);
                    break;
                }
                this.byteBuffer.put(n5, (byte)n4);
                this.byteBuffer.put(n5 + 1, (byte)n3);
                this.byteBuffer.put(n5 + 2, (byte)n2);
                this.byteBuffer.put(n5 + 3, (byte)n);
            }
        }
        this.nextVertexFormatIndex();
        return this;
    }

    public void addVertexData(int[] nArray) {
        this.growBuffer(nArray.length);
        this.rawIntBuffer.position(this.getBufferSize());
        this.rawIntBuffer.put(nArray);
        this.vertexCount += nArray.length / this.vertexFormat.getIntegerSize();
    }

    public void endVertex() {
        if (C06972_bE.R(this)) {
            if (C06972_bE.bCA()) {
                this.addParticleInfo(C06972_bE.bCB());
            }
            return;
        }
        ++this.vertexCount;
        this.growBuffer(this.vertexFormat.getIntegerSize());
    }

    public WorldRenderer pos(double d2, double d3, double d4) {
        if (C06972_bE.R(this)) {
            C06972_bE.O((float)d2, (float)d3, (float)d4);
            return this;
        }
        int n = this.vertexCount * this.vertexFormat.getNextOffset() + this.vertexFormat.getOffset(this.vertexFormatIndex);
        switch (this.vertexFormatElement.getType()) {
            case FLOAT: {
                this.byteBuffer.putFloat(n, (float)(d2 + this.xOffset));
                this.byteBuffer.putFloat(n + 4, (float)(d3 + this.yOffset));
                this.byteBuffer.putFloat(n + 8, (float)(d4 + this.zOffset));
                break;
            }
            case UINT: 
            case INT: {
                this.byteBuffer.putInt(n, Float.floatToRawIntBits((float)(d2 + this.xOffset)));
                this.byteBuffer.putInt(n + 4, Float.floatToRawIntBits((float)(d3 + this.yOffset)));
                this.byteBuffer.putInt(n + 8, Float.floatToRawIntBits((float)(d4 + this.zOffset)));
                break;
            }
            case USHORT: 
            case SHORT: {
                this.byteBuffer.putShort(n, (short)(d2 + this.xOffset));
                this.byteBuffer.putShort(n + 2, (short)(d3 + this.yOffset));
                this.byteBuffer.putShort(n + 4, (short)(d4 + this.zOffset));
                break;
            }
            case UBYTE: 
            case BYTE: {
                this.byteBuffer.put(n, (byte)(d2 + this.xOffset));
                this.byteBuffer.put(n + 1, (byte)(d3 + this.yOffset));
                this.byteBuffer.put(n + 2, (byte)(d4 + this.zOffset));
            }
        }
        this.nextVertexFormatIndex();
        return this;
    }

    public void putNormal(float f2, float f3, float f4) {
        int n = (byte)(f2 * 127.0f) & 0xFF;
        int n2 = (byte)(f3 * 127.0f) & 0xFF;
        int n3 = (byte)(f4 * 127.0f) & 0xFF;
        int n4 = n | n2 << 8 | n3 << 16;
        int n5 = this.vertexFormat.getNextOffset() >> 2;
        int n6 = (this.vertexCount - 4) * n5 + this.vertexFormat.getNormalOffset() / 4;
        this.rawIntBuffer.put(n6, n4);
        this.rawIntBuffer.put(n6 + n5, n4);
        this.rawIntBuffer.put(n6 + n5 * 2, n4);
        this.rawIntBuffer.put(n6 + n5 * 3, n4);
    }

    private void nextVertexFormatIndex() {
        ++this.vertexFormatIndex;
        this.vertexFormatIndex %= this.vertexFormat.getElementCount();
        this.vertexFormatElement = this.vertexFormat.getElement(this.vertexFormatIndex);
        if (this.vertexFormatElement.getUsage() == VertexFormatElement.EnumUsage.PADDING) {
            this.nextVertexFormatIndex();
        }
    }

    public WorldRenderer normal(float f2, float f3, float f4) {
        int n = this.vertexCount * this.vertexFormat.getNextOffset() + this.vertexFormat.getOffset(this.vertexFormatIndex);
        switch (this.vertexFormatElement.getType()) {
            case FLOAT: {
                this.byteBuffer.putFloat(n, f2);
                this.byteBuffer.putFloat(n + 4, f3);
                this.byteBuffer.putFloat(n + 8, f4);
                break;
            }
            case UINT: 
            case INT: {
                this.byteBuffer.putInt(n, (int)f2);
                this.byteBuffer.putInt(n + 4, (int)f3);
                this.byteBuffer.putInt(n + 8, (int)f4);
                break;
            }
            case USHORT: 
            case SHORT: {
                this.byteBuffer.putShort(n, (short)((int)f2 * Short.MAX_VALUE & 0xFFFF));
                this.byteBuffer.putShort(n + 2, (short)((int)f3 * Short.MAX_VALUE & 0xFFFF));
                this.byteBuffer.putShort(n + 4, (short)((int)f4 * Short.MAX_VALUE & 0xFFFF));
                break;
            }
            case UBYTE: 
            case BYTE: {
                this.byteBuffer.put(n, (byte)((int)f2 * 127 & 0xFF));
                this.byteBuffer.put(n + 1, (byte)((int)f3 * 127 & 0xFF));
                this.byteBuffer.put(n + 2, (byte)((int)f4 * 127 & 0xFF));
            }
        }
        this.nextVertexFormatIndex();
        return this;
    }

    public void setTranslation(double d2, double d3, double d4) {
        this.xOffset = d2;
        this.yOffset = d3;
        this.zOffset = d4;
    }

    public void finishDrawing() {
        if (!this.isDrawing) {
            throw new IllegalStateException("Not building!");
        }
        this.isDrawing = false;
        this.byteBuffer.position(0);
        this.byteBuffer.limit(this.getBufferSize() * 4);
    }

    public ByteBuffer getByteBuffer() {
        return this.byteBuffer;
    }

    public VertexFormat getVertexFormat() {
        return this.vertexFormat;
    }

    public int getVertexCount() {
        return this.vertexCount;
    }

    public int getDrawMode() {
        return this.drawMode;
    }

    public void putColor4(int n) {
        for (int i = 0; i < 4; ++i) {
            this.putColor(n, i + 1);
        }
    }

    public void putColorRGB_F4(float f2, float f3, float f4) {
        for (int i = 0; i < 4; ++i) {
            this.putColorRGB_F(f2, f3, f4, i + 1);
        }
    }

    public void addParticleInfo(float[] fArray) {
        this.rawFloatBuffer.position(this.getBufferSize());
        this.rawFloatBuffer.put(fArray);
        this.vertexCount += fArray.length / this.vertexFormat.getIntegerSize();
    }

    public static boolean modifiesChunkRendering() {
        return false;
    }

    public class State {
        private final int[] stateRawBuffer;
        private final VertexFormat stateVertexFormat;

        public State(int[] nArray, VertexFormat vertexFormat) {
            this.stateRawBuffer = nArray;
            this.stateVertexFormat = vertexFormat;
        }

        public int[] getRawBuffer() {
            return this.stateRawBuffer;
        }

        public int getVertexCount() {
            return this.stateRawBuffer.length / this.stateVertexFormat.getIntegerSize();
        }

        public VertexFormat getVertexFormat() {
            return this.stateVertexFormat;
        }
    }
}


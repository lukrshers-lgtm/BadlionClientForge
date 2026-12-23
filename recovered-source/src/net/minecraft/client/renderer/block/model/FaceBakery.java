/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.util.vector.Matrix4f
 *  org.lwjgl.util.vector.ReadableVector3f
 *  org.lwjgl.util.vector.Vector3f
 *  org.lwjgl.util.vector.Vector4f
 */
package net.minecraft.client.renderer.block.model;

import net.minecraft.client.renderer.EnumFaceDirection;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.BlockFaceUV;
import net.minecraft.client.renderer.block.model.BlockPartFace;
import net.minecraft.client.renderer.block.model.BlockPartRotation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.ModelRotation;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3i;
import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.ReadableVector3f;
import org.lwjgl.util.vector.Vector3f;
import org.lwjgl.util.vector.Vector4f;

public class FaceBakery {
    private static final float SCALE_ROTATION_22_5 = 1.0f / (float)Math.cos(0.3926991f) - 1.0f;
    private static final float SCALE_ROTATION_GENERAL = 1.0f / (float)Math.cos(0.7853981852531433) - 1.0f;

    public BakedQuad makeBakedQuad(Vector3f vector3f, Vector3f vector3f2, BlockPartFace blockPartFace, TextureAtlasSprite textureAtlasSprite, EnumFacing enumFacing, ModelRotation modelRotation, BlockPartRotation blockPartRotation, boolean bl, boolean bl2) {
        int[] nArray = this.makeQuadVertexData(blockPartFace, textureAtlasSprite, enumFacing, this.getPositionsDiv16(vector3f, vector3f2), modelRotation, blockPartRotation, bl, bl2);
        EnumFacing enumFacing2 = FaceBakery.getFacingFromVertexData(nArray);
        if (bl) {
            this.lockUv(nArray, enumFacing2, blockPartFace.blockFaceUV, textureAtlasSprite);
        }
        if (blockPartRotation == null) {
            this.applyFacing(nArray, enumFacing2);
        }
        return new BakedQuad(nArray, blockPartFace.tintIndex, enumFacing2);
    }

    private int[] makeQuadVertexData(BlockPartFace blockPartFace, TextureAtlasSprite textureAtlasSprite, EnumFacing enumFacing, float[] fArray, ModelRotation modelRotation, BlockPartRotation blockPartRotation, boolean bl, boolean bl2) {
        int[] nArray = new int[28];
        for (int i = 0; i < 4; ++i) {
            this.fillVertexData(nArray, i, enumFacing, blockPartFace, fArray, textureAtlasSprite, modelRotation, blockPartRotation, bl, bl2);
        }
        return nArray;
    }

    private int getFaceShadeColor(EnumFacing enumFacing) {
        float f2 = this.getFaceBrightness(enumFacing);
        int n = MathHelper.clamp_int((int)(f2 * 255.0f), 0, 255);
        return 0xFF000000 | n << 16 | n << 8 | n;
    }

    private float getFaceBrightness(EnumFacing enumFacing) {
        switch (enumFacing) {
            case DOWN: {
                return 0.5f;
            }
            case UP: {
                return 1.0f;
            }
            case NORTH: 
            case SOUTH: {
                return 0.8f;
            }
            case WEST: 
            case EAST: {
                return 0.6f;
            }
        }
        return 1.0f;
    }

    private float[] getPositionsDiv16(Vector3f vector3f, Vector3f vector3f2) {
        float[] fArray = new float[EnumFacing.VALUES.length];
        fArray[EnumFaceDirection.Constants.WEST_INDEX] = vector3f.x / 16.0f;
        fArray[EnumFaceDirection.Constants.DOWN_INDEX] = vector3f.y / 16.0f;
        fArray[EnumFaceDirection.Constants.NORTH_INDEX] = vector3f.z / 16.0f;
        fArray[EnumFaceDirection.Constants.EAST_INDEX] = vector3f2.x / 16.0f;
        fArray[EnumFaceDirection.Constants.UP_INDEX] = vector3f2.y / 16.0f;
        fArray[EnumFaceDirection.Constants.SOUTH_INDEX] = vector3f2.z / 16.0f;
        return fArray;
    }

    private void fillVertexData(int[] nArray, int n, EnumFacing enumFacing, BlockPartFace blockPartFace, float[] fArray, TextureAtlasSprite textureAtlasSprite, ModelRotation modelRotation, BlockPartRotation blockPartRotation, boolean bl, boolean bl2) {
        EnumFacing enumFacing2 = modelRotation.rotateFace(enumFacing);
        int n2 = bl2 ? this.getFaceShadeColor(enumFacing2) : -1;
        EnumFaceDirection.VertexInformation vertexInformation = EnumFaceDirection.getFacing(enumFacing).getVertexInformation(n);
        Vector3f vector3f = new Vector3f(fArray[vertexInformation.xIndex], fArray[vertexInformation.yIndex], fArray[vertexInformation.zIndex]);
        this.rotatePart(vector3f, blockPartRotation);
        int n3 = this.rotateVertex(vector3f, enumFacing, n, modelRotation, bl);
        this.storeVertexData(nArray, n3, n, vector3f, n2, textureAtlasSprite, blockPartFace.blockFaceUV);
    }

    private void storeVertexData(int[] nArray, int n, int n2, Vector3f vector3f, int n3, TextureAtlasSprite textureAtlasSprite, BlockFaceUV blockFaceUV) {
        int n4 = n * 7;
        nArray[n4] = Float.floatToRawIntBits(vector3f.x);
        nArray[n4 + 1] = Float.floatToRawIntBits(vector3f.y);
        nArray[n4 + 2] = Float.floatToRawIntBits(vector3f.z);
        nArray[n4 + 3] = n3;
        nArray[n4 + 4] = Float.floatToRawIntBits(textureAtlasSprite.getInterpolatedU(blockFaceUV.func_178348_a(n2)));
        nArray[n4 + 4 + 1] = Float.floatToRawIntBits(textureAtlasSprite.getInterpolatedV(blockFaceUV.func_178346_b(n2)));
    }

    private void rotatePart(Vector3f vector3f, BlockPartRotation blockPartRotation) {
        if (blockPartRotation != null) {
            Matrix4f matrix4f = this.getMatrixIdentity();
            Vector3f vector3f2 = new Vector3f(0.0f, 0.0f, 0.0f);
            switch (blockPartRotation.axis) {
                case X: {
                    Matrix4f.rotate((float)(blockPartRotation.angle * ((float)Math.PI / 180)), (Vector3f)new Vector3f(1.0f, 0.0f, 0.0f), (Matrix4f)matrix4f, (Matrix4f)matrix4f);
                    vector3f2.set(0.0f, 1.0f, 1.0f);
                    break;
                }
                case Y: {
                    Matrix4f.rotate((float)(blockPartRotation.angle * ((float)Math.PI / 180)), (Vector3f)new Vector3f(0.0f, 1.0f, 0.0f), (Matrix4f)matrix4f, (Matrix4f)matrix4f);
                    vector3f2.set(1.0f, 0.0f, 1.0f);
                    break;
                }
                case Z: {
                    Matrix4f.rotate((float)(blockPartRotation.angle * ((float)Math.PI / 180)), (Vector3f)new Vector3f(0.0f, 0.0f, 1.0f), (Matrix4f)matrix4f, (Matrix4f)matrix4f);
                    vector3f2.set(1.0f, 1.0f, 0.0f);
                }
            }
            if (blockPartRotation.rescale) {
                if (Math.abs(blockPartRotation.angle) == 22.5f) {
                    vector3f2.scale(SCALE_ROTATION_22_5);
                } else {
                    vector3f2.scale(SCALE_ROTATION_GENERAL);
                }
                Vector3f.add((Vector3f)vector3f2, (Vector3f)new Vector3f(1.0f, 1.0f, 1.0f), (Vector3f)vector3f2);
            } else {
                vector3f2.set(1.0f, 1.0f, 1.0f);
            }
            this.rotateScale(vector3f, new Vector3f((ReadableVector3f)blockPartRotation.origin), matrix4f, vector3f2);
        }
    }

    public int rotateVertex(Vector3f vector3f, EnumFacing enumFacing, int n, ModelRotation modelRotation, boolean bl) {
        if (modelRotation == ModelRotation.X0_Y0) {
            return n;
        }
        this.rotateScale(vector3f, new Vector3f(0.5f, 0.5f, 0.5f), modelRotation.getMatrix4d(), new Vector3f(1.0f, 1.0f, 1.0f));
        return modelRotation.rotateVertex(enumFacing, n);
    }

    private void rotateScale(Vector3f vector3f, Vector3f vector3f2, Matrix4f matrix4f, Vector3f vector3f3) {
        Vector4f vector4f = new Vector4f(vector3f.x - vector3f2.x, vector3f.y - vector3f2.y, vector3f.z - vector3f2.z, 1.0f);
        Matrix4f.transform((Matrix4f)matrix4f, (Vector4f)vector4f, (Vector4f)vector4f);
        vector4f.x *= vector3f3.x;
        vector4f.y *= vector3f3.y;
        vector4f.z *= vector3f3.z;
        vector3f.set(vector4f.x + vector3f2.x, vector4f.y + vector3f2.y, vector4f.z + vector3f2.z);
    }

    private Matrix4f getMatrixIdentity() {
        Matrix4f matrix4f = new Matrix4f();
        matrix4f.setIdentity();
        return matrix4f;
    }

    public static EnumFacing getFacingFromVertexData(int[] nArray) {
        Vector3f vector3f = new Vector3f(Float.intBitsToFloat(nArray[0]), Float.intBitsToFloat(nArray[1]), Float.intBitsToFloat(nArray[2]));
        Vector3f vector3f2 = new Vector3f(Float.intBitsToFloat(nArray[7]), Float.intBitsToFloat(nArray[8]), Float.intBitsToFloat(nArray[9]));
        Vector3f vector3f3 = new Vector3f(Float.intBitsToFloat(nArray[14]), Float.intBitsToFloat(nArray[15]), Float.intBitsToFloat(nArray[16]));
        Vector3f vector3f4 = new Vector3f();
        Vector3f vector3f5 = new Vector3f();
        Vector3f vector3f6 = new Vector3f();
        Vector3f.sub((Vector3f)vector3f, (Vector3f)vector3f2, (Vector3f)vector3f4);
        Vector3f.sub((Vector3f)vector3f3, (Vector3f)vector3f2, (Vector3f)vector3f5);
        Vector3f.cross((Vector3f)vector3f5, (Vector3f)vector3f4, (Vector3f)vector3f6);
        float f2 = (float)Math.sqrt(vector3f6.x * vector3f6.x + vector3f6.y * vector3f6.y + vector3f6.z * vector3f6.z);
        vector3f6.x /= f2;
        vector3f6.y /= f2;
        vector3f6.z /= f2;
        EnumFacing enumFacing = null;
        float f3 = 0.0f;
        for (EnumFacing enumFacing2 : EnumFacing.VALUES) {
            Vec3i vec3i = enumFacing2.getDirectionVec();
            Vector3f vector3f7 = new Vector3f((float)vec3i.getX(), (float)vec3i.getY(), (float)vec3i.getZ());
            float f4 = Vector3f.dot((Vector3f)vector3f6, (Vector3f)vector3f7);
            if (!(f4 >= 0.0f) || !(f4 > f3)) continue;
            f3 = f4;
            enumFacing = enumFacing2;
        }
        if (enumFacing == null) {
            return EnumFacing.UP;
        }
        return enumFacing;
    }

    public void lockUv(int[] nArray, EnumFacing enumFacing, BlockFaceUV blockFaceUV, TextureAtlasSprite textureAtlasSprite) {
        for (int i = 0; i < 4; ++i) {
            this.lockVertexUv(i, nArray, enumFacing, blockFaceUV, textureAtlasSprite);
        }
    }

    private void applyFacing(int[] nArray, EnumFacing enumFacing) {
        float f2;
        int n;
        int[] nArray2 = new int[nArray.length];
        System.arraycopy(nArray, 0, nArray2, 0, nArray.length);
        float[] fArray = new float[EnumFacing.VALUES.length];
        fArray[EnumFaceDirection.Constants.WEST_INDEX] = 999.0f;
        fArray[EnumFaceDirection.Constants.DOWN_INDEX] = 999.0f;
        fArray[EnumFaceDirection.Constants.NORTH_INDEX] = 999.0f;
        fArray[EnumFaceDirection.Constants.EAST_INDEX] = -999.0f;
        fArray[EnumFaceDirection.Constants.UP_INDEX] = -999.0f;
        fArray[EnumFaceDirection.Constants.SOUTH_INDEX] = -999.0f;
        for (int i = 0; i < 4; ++i) {
            n = 7 * i;
            float f3 = Float.intBitsToFloat(nArray2[n]);
            float f4 = Float.intBitsToFloat(nArray2[n + 1]);
            f2 = Float.intBitsToFloat(nArray2[n + 2]);
            if (f3 < fArray[EnumFaceDirection.Constants.WEST_INDEX]) {
                fArray[EnumFaceDirection.Constants.WEST_INDEX] = f3;
            }
            if (f4 < fArray[EnumFaceDirection.Constants.DOWN_INDEX]) {
                fArray[EnumFaceDirection.Constants.DOWN_INDEX] = f4;
            }
            if (f2 < fArray[EnumFaceDirection.Constants.NORTH_INDEX]) {
                fArray[EnumFaceDirection.Constants.NORTH_INDEX] = f2;
            }
            if (f3 > fArray[EnumFaceDirection.Constants.EAST_INDEX]) {
                fArray[EnumFaceDirection.Constants.EAST_INDEX] = f3;
            }
            if (f4 > fArray[EnumFaceDirection.Constants.UP_INDEX]) {
                fArray[EnumFaceDirection.Constants.UP_INDEX] = f4;
            }
            if (!(f2 > fArray[EnumFaceDirection.Constants.SOUTH_INDEX])) continue;
            fArray[EnumFaceDirection.Constants.SOUTH_INDEX] = f2;
        }
        EnumFaceDirection enumFaceDirection = EnumFaceDirection.getFacing(enumFacing);
        for (n = 0; n < 4; ++n) {
            int n2 = 7 * n;
            EnumFaceDirection.VertexInformation vertexInformation = enumFaceDirection.getVertexInformation(n);
            f2 = fArray[vertexInformation.xIndex];
            float f5 = fArray[vertexInformation.yIndex];
            float f6 = fArray[vertexInformation.zIndex];
            nArray[n2] = Float.floatToRawIntBits(f2);
            nArray[n2 + 1] = Float.floatToRawIntBits(f5);
            nArray[n2 + 2] = Float.floatToRawIntBits(f6);
            for (int i = 0; i < 4; ++i) {
                int n3 = 7 * i;
                float f7 = Float.intBitsToFloat(nArray2[n3]);
                float f8 = Float.intBitsToFloat(nArray2[n3 + 1]);
                float f9 = Float.intBitsToFloat(nArray2[n3 + 2]);
                if (!MathHelper.epsilonEquals(f2, f7) || !MathHelper.epsilonEquals(f5, f8) || !MathHelper.epsilonEquals(f6, f9)) continue;
                nArray[n2 + 4] = nArray2[n3 + 4];
                nArray[n2 + 4 + 1] = nArray2[n3 + 4 + 1];
            }
        }
    }

    private void lockVertexUv(int n, int[] nArray, EnumFacing enumFacing, BlockFaceUV blockFaceUV, TextureAtlasSprite textureAtlasSprite) {
        int n2 = 7 * n;
        float f2 = Float.intBitsToFloat(nArray[n2]);
        float f3 = Float.intBitsToFloat(nArray[n2 + 1]);
        float f4 = Float.intBitsToFloat(nArray[n2 + 2]);
        if (f2 < -0.1f || f2 >= 1.1f) {
            f2 -= (float)MathHelper.floor_float(f2);
        }
        if (f3 < -0.1f || f3 >= 1.1f) {
            f3 -= (float)MathHelper.floor_float(f3);
        }
        if (f4 < -0.1f || f4 >= 1.1f) {
            f4 -= (float)MathHelper.floor_float(f4);
        }
        float f5 = 0.0f;
        float f6 = 0.0f;
        switch (enumFacing) {
            case DOWN: {
                f5 = f2 * 16.0f;
                f6 = (1.0f - f4) * 16.0f;
                break;
            }
            case UP: {
                f5 = f2 * 16.0f;
                f6 = f4 * 16.0f;
                break;
            }
            case NORTH: {
                f5 = (1.0f - f2) * 16.0f;
                f6 = (1.0f - f3) * 16.0f;
                break;
            }
            case SOUTH: {
                f5 = f2 * 16.0f;
                f6 = (1.0f - f3) * 16.0f;
                break;
            }
            case WEST: {
                f5 = f4 * 16.0f;
                f6 = (1.0f - f3) * 16.0f;
                break;
            }
            case EAST: {
                f5 = (1.0f - f4) * 16.0f;
                f6 = (1.0f - f3) * 16.0f;
            }
        }
        int n3 = blockFaceUV.func_178345_c(n) * 7;
        nArray[n3 + 4] = Float.floatToRawIntBits(textureAtlasSprite.getInterpolatedU(f5));
        nArray[n3 + 4 + 1] = Float.floatToRawIntBits(textureAtlasSprite.getInterpolatedV(f6));
    }
}


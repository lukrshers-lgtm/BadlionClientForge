/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL14
 */
package net.badlion.clientcommon.util;

import java.nio.IntBuffer;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02524_XH;
import net.badlion.a.C05125_db;
import net.badlion.a.RenderDirection;
import org.joml.Vector3f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL14;

public class C06907_T {
    public static double cDY;
    public static double cDZ;
    public static double cEa;
    private static final IntBuffer cEb;
    private static final IntBuffer cEc;
    public static final RenderDirection[] cEd;
    public static final int[] cEe;

    public static void a(int n, int n2, int n3, int[] nArray, C02367_UJ c02367_UJ, int n4, IntBuffer intBuffer, IntBuffer intBuffer2) {
        int n5;
        int n6;
        int n7;
        int n8;
        int n9;
        boolean bl;
        boolean bl2 = bl = C05125_db.getInstance().fr().is1_18AndUp() && C05125_db.jA.ei();
        if (bl) {
            Vector3f vector3f = C05125_db.jA.Sl();
            n9 = C05125_db.minecraft.getGameSettings().agr() * 100 * 16;
            float f2 = vector3f.x * -1.0f * (float)n9;
            float f3 = vector3f.y * -1.0f * (float)n9;
            float f4 = vector3f.z * -1.0f * (float)n9;
            n8 = C02524_XH.w((double)f2 / 16.0);
            n7 = C02524_XH.w((double)f3 / 16.0);
            n6 = C02524_XH.w((double)f4 / 16.0);
        } else {
            float f5 = C05125_db.getInstance().getWrapper().getActiveModProfile().getAnimations().Zu();
            n8 = C02524_XH.w(c02367_UJ.lO() / 16.0);
            n7 = C02524_XH.w((c02367_UJ.lP() + (double)f5) / 16.0);
            n6 = C02524_XH.w(c02367_UJ.lQ() / 16.0);
            if (C05125_db.minecraft.getGameSettings().ahg() > 0) {
                n8 = C02524_XH.w(cDY / 16.0);
                n7 = C02524_XH.w(cDZ / 16.0);
                n6 = C02524_XH.w(cEa / 16.0);
            }
        }
        int n10 = 0;
        if (n == n8) {
            n10 = (byte)(n10 | 1 << C06907_T.f(RenderDirection.EAST));
            n10 = (byte)(n10 | 1 << C06907_T.f(RenderDirection.WEST));
        } else {
            n10 = n < n8 ? (int)((byte)(n10 | 1 << C06907_T.f(RenderDirection.EAST))) : (int)((byte)(n10 | 1 << C06907_T.f(RenderDirection.WEST)));
        }
        if (n3 == n6) {
            n10 = (byte)(n10 | 1 << C06907_T.f(RenderDirection.NORTH));
            n10 = (byte)(n10 | 1 << C06907_T.f(RenderDirection.SOUTH));
        } else {
            n10 = n3 > n6 ? (int)((byte)(n10 | 1 << C06907_T.f(RenderDirection.NORTH))) : (int)((byte)(n10 | 1 << C06907_T.f(RenderDirection.SOUTH)));
        }
        if (n2 == n7) {
            n10 = (byte)(n10 | 1 << C06907_T.f(RenderDirection.UP));
            n10 = (byte)(n10 | 1 << C06907_T.f(RenderDirection.DOWN));
        } else {
            n10 = n7 < n2 ? (int)((byte)(n10 | 1 << C06907_T.f(RenderDirection.DOWN))) : (int)((byte)(n10 | 1 << C06907_T.f(RenderDirection.UP)));
        }
        n9 = 0;
        int n11 = 0;
        int n12 = 0;
        int n13 = -1;
        for (n5 = 0; n5 < 6; ++n5) {
            if ((n10 & 1 << n5) != 0) {
                if (n9 == 0) {
                    n9 = 1;
                    n11 = C06907_T.a(cEd[n5], nArray);
                }
                if (n5 != 5 || (n12 += nArray[n5]) == 0) continue;
                if (n13 == -1) {
                    n13 = intBuffer.position();
                }
                intBuffer.put(n11 + n4);
                intBuffer2.put(n12);
                continue;
            }
            if ((n10 & 1 << n5) != 0 || n9 == 0) continue;
            n9 = 0;
            if (n12 != 0) {
                if (n13 == -1) {
                    n13 = intBuffer.position();
                }
                intBuffer.put(n11 + n4);
                intBuffer2.put(n12);
            }
            n12 = 0;
        }
        n5 = nArray[nArray.length - 1];
        if (n5 != 0) {
            if ((n10 & 1) != 0 && n13 != -1 && nArray[0] != 0) {
                int n14 = intBuffer2.get(n13);
                intBuffer.put(n13, n4);
                intBuffer2.put(n13, n14 + n5);
            } else {
                intBuffer.put(n4);
                intBuffer2.put(n5);
            }
        }
    }

    public static void a(int n, int n2, int n3, int[] nArray, int n4, int n5) {
        if (n4 == 0) {
            return;
        }
        if (C05125_db.minecraft.getGameSettings().ahg() != 0) {
            GL11.glDrawArrays((int)n5, (int)0, (int)n4);
            return;
        }
        IntBuffer intBuffer = cEb;
        IntBuffer intBuffer2 = cEc;
        intBuffer.clear();
        intBuffer2.clear();
        C06907_T.a(n, n2, n3, nArray, C05125_db.minecraft.Vk(), 0, intBuffer, intBuffer2);
        intBuffer.flip();
        intBuffer2.flip();
        GL14.glMultiDrawArrays((int)n5, (IntBuffer)intBuffer, (IntBuffer)intBuffer2);
    }

    public static int f(RenderDirection renderDirection) {
        if (renderDirection == null) {
            return cEd.length;
        }
        return cEe[renderDirection.ordinal()];
    }

    public static int a(RenderDirection renderDirection, int[] nArray) {
        int n = 0;
        int n2 = C06907_T.f(renderDirection);
        for (int i = 0; i < n2; ++i) {
            n += nArray[i];
        }
        return n += nArray[nArray.length - 1];
    }

    static {
        cEb = BufferUtils.createIntBuffer((int)3);
        cEc = BufferUtils.createIntBuffer((int)3);
        RenderDirection[] renderDirectionArray = cEd = new RenderDirection[]{RenderDirection.NORTH, RenderDirection.SOUTH, RenderDirection.EAST, RenderDirection.UP, RenderDirection.WEST, RenderDirection.DOWN};
        int[] nArray = new int[renderDirectionArray.length];
        int n = 0;
        int n2 = renderDirectionArray.length;
        while (n < n2) {
            RenderDirection renderDirection = renderDirectionArray[n];
            nArray[renderDirection.ordinal()] = n++;
        }
        cEe = nArray;
    }
}


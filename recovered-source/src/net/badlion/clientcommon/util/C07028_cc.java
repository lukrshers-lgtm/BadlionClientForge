/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.util;

import java.util.Deque;
import java.util.concurrent.LinkedBlockingDeque;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07029_cd;
import org.lwjgl.opengl.GL11;

public class C07028_cc {
    public static final N08618_a cJf = new N08618_a(-5000, -5000, 0, 0, null);
    private static final Deque<N08618_a> cJg = new LinkedBlockingDeque<N08618_a>();

    public static void V(int n, int n2, int n3, int n4) {
        N08618_a n08618_a;
        if (cJg.isEmpty()) {
            n08618_a = new N08618_a(n, n2, n3, n4, null);
            GL11.glEnable((int)3089);
        } else {
            N08618_a n08618_a2 = cJg.getFirst();
            n08618_a = n08618_a2.W(n, n2, n3, n4);
        }
        cJg.addFirst(n08618_a);
        GL11.glScissor((int)n08618_a.x, (int)(C05125_db.minecraft.UJ() - n08618_a.y - n08618_a.height), (int)n08618_a.width, (int)n08618_a.height);
    }

    public static void bCZ() {
        if (cJg.isEmpty()) {
            throw new IllegalStateException("Scissor stack is empty");
        }
        cJg.removeFirst();
        if (cJg.isEmpty()) {
            GL11.glDisable((int)3089);
        } else {
            N08618_a n08618_a = cJg.getFirst();
            GL11.glScissor((int)n08618_a.x, (int)(C05125_db.minecraft.UJ() - n08618_a.y - n08618_a.height), (int)n08618_a.width, (int)n08618_a.height);
        }
    }

    public static N08618_a bDa() {
        return cJg.peek();
    }

    public static class N08618_a {
        private final int x;
        private final int y;
        private final int width;
        private final int height;

        private N08618_a(int n, int n2, int n3, int n4) {
            this.x = n;
            this.y = n2;
            this.width = n3;
            this.height = n4;
        }

        public N08618_a W(int n, int n2, int n3, int n4) {
            int n5 = this.x;
            int n6 = this.y;
            int n7 = n5 + this.width;
            int n8 = n6 + this.height;
            int n9 = n + n3;
            int n10 = n2 + n4;
            if (n5 < n) {
                n5 = n;
            }
            if (n6 < n2) {
                n6 = n2;
            }
            if (n7 > n9) {
                n7 = n9;
            }
            if (n8 > n10) {
                n8 = n10;
            }
            if ((n7 -= n5) <= 0 || (n8 -= n6) <= 0) {
                return cJf;
            }
            return new N08618_a(n5, n6, n7, n8);
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object == null || this.getClass() != object.getClass()) {
                return false;
            }
            N08618_a n08618_a = (N08618_a)object;
            return this.x == n08618_a.x && this.y == n08618_a.y && this.width == n08618_a.width && this.height == n08618_a.height;
        }

        public int getX() {
            return this.x;
        }

        public int getY() {
            return this.y;
        }

        public int getWidth() {
            return this.width;
        }

        public int getHeight() {
            return this.height;
        }

        /* synthetic */ N08618_a(int n, int n2, int n3, int n4, C07029_cd c07029_cd) {
            this(n, n2, n3, n4);
        }
    }
}


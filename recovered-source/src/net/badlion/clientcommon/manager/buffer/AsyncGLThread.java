/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.clientcommon.manager.buffer;

import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL30;

@C02746_aBQ
public class AsyncGLThread
implements Executor {
    private static int threadId = 1;
    private final Executor thread = Executors.newSingleThreadExecutor(runnable -> new Thread(() -> {
        this.asyncGlWindowAssigned = false;
        try {
            runnable.run();
        }
        finally {
            if (this.asyncGlWindowAssigned && this.asyncGlWindow != 0L) {
                C05125_db.jh.adS();
            }
        }
    }, "AsyncGlThread-" + threadId++));
    private volatile long asyncGlWindow = 0L;
    private boolean asyncGlWindowAssigned = false;

    public void ensureBackgroundGlWindowCreated() {
        if (this.asyncGlWindow != 0L) {
            return;
        }
        this.asyncGlWindow = C05125_db.jh.adR();
    }

    @Override
    public void execute(@NotNull Runnable runnable) {
        this.ensureBackgroundGlWindowCreated();
        this.thread.execute(() -> {
            this.ensureGlContextCreated();
            runnable.run();
        });
    }

    private void ensureGlContextCreated() {
        if (this.asyncGlWindow == 0L) {
            throw new IllegalStateException("Async gl window not created!");
        }
        if (this.asyncGlWindowAssigned) {
            return;
        }
        C05125_db.jh.p(this.asyncGlWindow);
        AsyncGLThread.glBindVertexArray(AsyncGLThread.glGenVertexArrays());
        this.asyncGlWindowAssigned = true;
    }

    public static int glGenBuffers() {
        return GL15.glGenBuffers();
    }

    public static void glBindBuffer(int n, int n2) {
        GL15.glBindBuffer((int)n, (int)n2);
    }

    public static void glBufferData(int n, long l, int n2) {
        GL15.glBufferData((int)n, (long)l, (int)n2);
    }

    public static void glBufferSubData(int n, ByteBuffer byteBuffer) {
        GL15.glBufferSubData((int)n, (long)0L, (ByteBuffer)byteBuffer);
    }

    public static void finish() {
        GL11.glFinish();
    }

    public static void glBindVertexArray(int n) {
        GL30.glBindVertexArray((int)n);
    }

    public static int glGenVertexArrays() {
        return GL30.glGenVertexArrays();
    }
}


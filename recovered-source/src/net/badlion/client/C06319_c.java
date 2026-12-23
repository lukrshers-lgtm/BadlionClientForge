/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.ContextCapabilities
 */
package net.badlion.client;

import org.lwjgl.opengl.ContextCapabilities;

final class C06319_c
implements Runnable {
    C06319_c() {
    }

    @Override
    public void run() {
        try {
            Class.forName(ContextCapabilities.class.getName(), true, ContextCapabilities.class.getClassLoader());
        }
        catch (ClassNotFoundException classNotFoundException) {
            // empty catch block
        }
    }
}


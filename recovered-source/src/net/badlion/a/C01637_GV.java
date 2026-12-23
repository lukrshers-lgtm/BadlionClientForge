/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.concurrent.ThreadFactory;
import org.jetbrains.annotations.NotNull;

final class C01637_GV
implements ThreadFactory {
    C01637_GV() {
    }

    @Override
    public Thread newThread(@NotNull Runnable runnable) {
        return new Thread(runnable, "Mod-Profile-Icon-Browse-Thread");
    }
}


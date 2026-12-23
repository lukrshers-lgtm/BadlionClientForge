/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.FutureCallback
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import com.google.common.util.concurrent.FutureCallback;
import net.badlion.a.C03502_aPe;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class C03503_aPf
implements FutureCallback<Object> {
    final /* synthetic */ Runnable cUT;
    final /* synthetic */ C03502_aPe cUU;

    C03503_aPf(C03502_aPe c03502_aPe, Runnable runnable) {
        this.cUU = c03502_aPe;
        this.cUT = runnable;
    }

    public void onSuccess(@Nullable Object object) {
        if (this.cUT != null) {
            this.cUT.run();
        }
    }

    public void onFailure(@NotNull Throwable throwable) {
    }
}


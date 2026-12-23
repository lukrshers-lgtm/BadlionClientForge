/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.List;
import java.util.Objects;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C04294_ams;
import org.jetbrains.annotations.Nullable;

@C02744_aBO
public class C04292_amq {
    public boolean hidden = false;
    public String swapOnComplete;
    private transient String swapOnCompleteCache;
    private transient List<C04294_ams> swapOnCompleteCacheList;

    public C04292_amq() {
    }

    public C04292_amq(C04292_amq c04292_amq) {
        this.hidden = c04292_amq.hidden;
        this.swapOnComplete = c04292_amq.swapOnComplete;
    }

    @Nullable
    public List<C04294_ams> aNc() {
        if (!Objects.equals(this.swapOnCompleteCache, this.swapOnComplete)) {
            this.swapOnCompleteCacheList = C04294_ams.hN(this.swapOnComplete);
            this.swapOnCompleteCache = this.swapOnComplete;
        }
        return this.swapOnCompleteCacheList;
    }
}


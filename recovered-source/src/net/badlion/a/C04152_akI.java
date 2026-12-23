/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C04153_akJ;
import net.badlion.a.C04474_aqM;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06942_ab;

@C02744_aBO
public class C04152_akI {
    private long shortestTime = 0L;
    private long longestTime = 0L;
    private transient long started;
    private transient long finished;
    private transient long timeFailed;
    private transient boolean failed;
    private transient boolean newRecord;

    public long aJO() {
        return this.shortestTime;
    }

    public long aJP() {
        return this.longestTime;
    }

    public long getStarted() {
        return this.started;
    }

    public void L(long l) {
        this.started = l;
    }

    public boolean isStarted() {
        return this.started > 0L;
    }

    public long aJQ() {
        if (!this.isStarted()) {
            return 0L;
        }
        if (this.isFinished()) {
            return this.aJS();
        }
        if (this.aJT()) {
            return this.aJU();
        }
        return System.currentTimeMillis() - this.started;
    }

    public long aJR() {
        return this.finished;
    }

    public void a(C04153_akJ c04153_akJ, long l) {
        this.finished = l;
        if (l > 0L && C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().enableDungeonTimers.isTrue()) {
            boolean bl;
            long l2 = this.aJS();
            boolean bl2 = bl = this.shortestTime == 0L;
            if (bl || l2 < this.shortestTime) {
                if (!bl && this.longestTime <= 0L) {
                    this.longestTime = this.shortestTime;
                }
                this.shortestTime = l2;
                this.newRecord = true;
                C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
                if (!bl && C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().dungeonTimersNewBestMessage.isTrue() && c02374_UQ != null) {
                    C02555_Xm c02555_Xm = C06942_ab.a(C06942_ab.b("[BLC] ", C02489_WZ.BLUE, 2), C06942_ab.mr("\u00a73" + C01883_LC.b("Reached new best time for {0}: {1}", "\u00a7b\u00a7l" + c04153_akJ.getName() + "\u00a73", "\u00a7f\u00a7l" + C04474_aqM.formatTime(this.shortestTime))));
                    c02374_UQ.f(c02555_Xm);
                    c02374_UQ.b("note.pling", 1.0f, 0.5f);
                }
            } else if (l2 > this.longestTime) {
                this.longestTime = l2;
            }
        }
    }

    public boolean isFinished() {
        return this.finished > 0L;
    }

    public long aJS() {
        return this.finished - this.started;
    }

    public boolean aJT() {
        return this.failed;
    }

    public void fp(boolean bl) {
        this.failed = bl;
        this.timeFailed = bl ? System.currentTimeMillis() : 0L;
    }

    public long aJU() {
        return this.isStarted() ? this.timeFailed - this.started : 0L;
    }

    public boolean aJV() {
        return this.newRecord;
    }

    public boolean isActive() {
        return this.isStarted() && !this.aJT() && !this.isFinished();
    }

    public void d(C04153_akJ c04153_akJ) {
        this.started = 0L;
        this.a(c04153_akJ, 0L);
        this.fp(false);
        this.newRecord = false;
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.Random;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C04833_axA;
import net.badlion.a.C04834_axB;
import net.badlion.a.C04835_axC;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C04884_axz {
    private static final Logger LOGGER = LogManager.getLogger(C04884_axz.class);
    private int cmD = 0;
    private Random random = new Random();

    public void gJ(boolean bl) {
        C04835_axC c04835_axC = new C04835_axC();
        c04835_axC.type = "shuffle";
        c04835_axC.cmA = bl;
        this.a(c04835_axC, C01883_LC.cW("change shuffle"));
    }

    public void blA() {
        C04835_axC c04835_axC = new C04835_axC();
        c04835_axC.type = "previous";
        this.a(c04835_axC, C01883_LC.cW("go to previous song"));
    }

    public void next() {
        C04835_axC c04835_axC = new C04835_axC();
        c04835_axC.type = "skip";
        this.a(c04835_axC, C01883_LC.cW("skip to next song"));
    }

    public void gK(boolean bl) {
        if (bl) {
            C04835_axC c04835_axC = new C04835_axC();
            c04835_axC.type = "start_music";
            this.a(c04835_axC, C01883_LC.cW("unpause"));
        } else {
            C04835_axC c04835_axC = new C04835_axC();
            c04835_axC.type = "stop_music";
            this.a(c04835_axC, C01883_LC.cW("pause"));
        }
    }

    public void kX(String string) {
        C04835_axC c04835_axC = new C04835_axC();
        c04835_axC.type = "repeat";
        c04835_axC.cmz = string;
        this.a(c04835_axC, C01883_LC.cW("change repeat status"));
    }

    public void ht(int n) {
        C04835_axC c04835_axC = new C04835_axC();
        c04835_axC.type = "volume";
        c04835_axC.volume = n;
        this.a(c04835_axC, C01883_LC.cW("change volume"));
    }

    public void seek(int n) {
        C04835_axC c04835_axC = new C04835_axC();
        c04835_axC.type = "seek";
        c04835_axC.cmH = n;
        this.a(c04835_axC, C01883_LC.cW("seek"));
    }

    public void blB() {
        this.cmD = this.random.nextInt(10000);
        C05125_db.jp.l(new C04833_axA(this));
    }

    private void a(C04835_axC c04835_axC, String string) {
        c04835_axC.cmI = this.cmD = this.random.nextInt(10000);
        C05125_db.jp.l(new C04834_axB(this, c04835_axC, string));
    }

    private void kY(String string) {
        C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Spotify Error", new Object[0])).lN(string).a(C03056_aHI.N04018_a.ERROR).byT());
    }

    public int blC() {
        return this.cmD;
    }

    static /* synthetic */ int a(C04884_axz c04884_axz) {
        return c04884_axz.cmD;
    }

    static /* synthetic */ Logger eR() {
        return LOGGER;
    }

    static /* synthetic */ void a(C04884_axz c04884_axz, String string) {
        c04884_axz.kY(string);
    }
}


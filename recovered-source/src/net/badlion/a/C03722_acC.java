/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Queues
 */
package net.badlion.a;

import com.google.common.collect.Queues;
import java.util.Queue;
import net.badlion.a.C03628_aaO;
import net.badlion.a.C03769_acx;
import net.badlion.a.C03770_acy;
import net.badlion.a.C03782_adJ;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C07038_cm;

public class C03722_acC {
    private static final String PREFIX = "&6A&eT &8> &7";
    private final Queue<String> aWi = Queues.newConcurrentLinkedQueue();
    private final Queue<String> aWj = Queues.newConcurrentLinkedQueue();

    public C03769_acx k(String string, Object ... objectArray) {
        return this.b(true, string, objectArray);
    }

    public C03769_acx b(boolean bl, String string, Object ... objectArray) {
        return C03769_acx.a(bl, string, objectArray);
    }

    public C03770_acy fv(String string) {
        return new C03770_acy(this, string);
    }

    public void m(String string, Object ... objectArray) {
        this.n(this.ab(string), objectArray);
    }

    public String ab(String string) {
        return C03628_aaO.aTJ.ab(string);
    }

    public void n(String string, Object ... objectArray) {
        this.o(PREFIX + string, objectArray);
    }

    public void a(String string, String string2, String string3, Object ... objectArray) {
        C03782_adJ.f(C07038_cm.q(PREFIX + string, objectArray), string2, C07038_cm.format(string3));
    }

    public void ata() {
        this.o("&6&m&l----------------------------------", new Object[0]);
    }

    public void o(String string, Object ... objectArray) {
        string = C07038_cm.q(string, objectArray);
        if (this.atd()) {
            this.atb();
            C03782_adJ.f(C06942_ab.mr(string));
        } else {
            this.aWi.add(string);
            C03628_aaO.LOGGER.info("Queued chat message: " + string);
        }
    }

    public void fw(String string) {
        if (string == null) {
            return;
        }
        if (this.atd()) {
            this.atb();
            C05125_db.minecraft.UQ().dP(string);
        } else {
            this.aWj.add(string);
            C03628_aaO.LOGGER.info("Queued command: " + string);
        }
    }

    public void atb() {
        if (this.atd()) {
            while (!this.aWi.isEmpty()) {
                this.o(this.aWi.poll(), new Object[0]);
            }
            while (!this.aWj.isEmpty()) {
                this.fw(this.aWj.poll());
            }
        }
    }

    public void atc() {
        this.aWi.clear();
        this.aWj.clear();
    }

    private boolean atd() {
        return C05125_db.minecraft.UQ() != null;
    }
}


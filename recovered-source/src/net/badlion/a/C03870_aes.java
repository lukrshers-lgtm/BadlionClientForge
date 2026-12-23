/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Semaphore;
import net.badlion.a.C03793_adU;
import net.badlion.a.C03795_adW;
import net.badlion.a.C03796_adX;
import net.badlion.a.C03797_adY;
import net.badlion.a.C03827_aeB;
import net.badlion.a.C03829_aeD;
import net.badlion.a.C03833_aeH;
import net.badlion.a.C03866_aeo;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3dc;

public class C03870_aes {
    private static final Logger LOGGER = LogManager.getLogger(C03870_aes.class);
    private final C03829_aeD aYL;
    private final C03833_aeH aYM;
    private List<C03796_adX> aYN;

    public C03870_aes(C03829_aeD c03829_aeD, C03833_aeH c03833_aeH) {
        this.aYL = c03829_aeD;
        this.aYM = c03833_aeH;
    }

    public void d(Vector3dc vector3dc) {
        this.aYN = this.e(vector3dc);
    }

    public void avc() {
        Iterator<C03796_adX> iterator = this.aYN.iterator();
        while (iterator.hasNext()) {
            Semaphore semaphore = C03793_adU.aXp;
            if (!semaphore.tryAcquire()) {
                return;
            }
            C03796_adX c03796_adX = iterator.next();
            iterator.remove();
            C03827_aeB c03827_aeB2 = this.aYL.e(c03796_adX.auW());
            int n = c03796_adX.auX();
            int n2 = c03827_aeB2.getScale();
            c03827_aeB2.setScale(n);
            boolean bl = this.aYM.b(C05125_db.minecraft.kA().anj().getId(), c03796_adX.auW().auU(), c03796_adX.auW().auV(), 10000L);
            ArrayList<C03827_aeB> arrayList = new ArrayList<C03827_aeB>();
            if (!bl) {
                for (int i = -2; i <= 2; ++i) {
                    for (int j = -2; j <= 2; ++j) {
                        C03795_adW c03795_adW;
                        C03827_aeB c03827_aeB3;
                        if (i == 0 && j == 0 || (c03827_aeB3 = this.aYL.e(c03795_adW = new C03795_adW(c03796_adX.auW().auU() + i, c03796_adX.auW().auV() + j))) == null || c03827_aeB3.getScale() != 0) continue;
                        arrayList.add(c03827_aeB3);
                    }
                }
                arrayList.sort(Comparator.comparingDouble(c03827_aeB -> c03796_adX.auW().a(c03827_aeB.avy().auW())));
            }
            C03793_adU.aXs.execute(() -> {
                try {
                    C03866_aeo c03866_aeo = new C03866_aeo();
                    c03827_aeB2.a(n, bl, this.aYL.auK(), c03866_aeo, this.aYM, 1, this.aYL::isShuttingDown);
                    for (C03827_aeB c03827_aeB2 : arrayList) {
                        if (this.aYL.isShuttingDown()) {
                            return;
                        }
                        int n3 = c03827_aeB2.getScale();
                        if (n3 != 0) continue;
                        try {
                            int n4 = c03827_aeB2.avy().auX();
                            c03827_aeB2.setScale(n4);
                            c03827_aeB2.a(n4, false, this.aYL.auK(), c03866_aeo, this.aYM, 5, this.aYL::isShuttingDown);
                        }
                        catch (C03797_adY c03797_adY) {
                            c03827_aeB2.setScale(n3);
                        }
                    }
                }
                catch (C03797_adY c03797_adY) {
                    c03827_aeB2.setScale(n2);
                }
                catch (Exception exception) {
                    LOGGER.throwing((Throwable)exception);
                }
                finally {
                    semaphore.release();
                }
            });
        }
    }

    private List<C03796_adX> e(Vector3dc vector3dc) {
        ArrayList<C03796_adX> arrayList = new ArrayList<C03796_adX>();
        this.aYL.d((C03827_aeB c03827_aeB) -> {
            if (this.a((C03827_aeB)c03827_aeB)) {
                arrayList.add(c03827_aeB.avy());
            }
        });
        arrayList.sort(Comparator.comparingDouble(c03796_adX -> c03796_adX.c(vector3dc)));
        return arrayList;
    }

    private boolean a(C03827_aeB c03827_aeB) {
        int n;
        C03796_adX c03796_adX = c03827_aeB.avy();
        int n2 = c03796_adX.auX();
        if (n2 != (n = c03796_adX.a(this.aYM))) {
            return true;
        }
        return this.aYM.b(c03796_adX.kA().anj().getId(), c03796_adX.auW().auU(), c03796_adX.auW().auV(), 10000L);
    }
}


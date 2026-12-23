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
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Semaphore;
import net.badlion.a.C03793_adU;
import net.badlion.a.C03796_adX;
import net.badlion.a.C03827_aeB;
import net.badlion.a.C03829_aeD;
import net.badlion.a.C03833_aeH;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3dc;

public class C03832_aeG {
    private static final Logger LOGGER = LogManager.getLogger(C03832_aeG.class);
    private final C03829_aeD aYL;
    private final C03833_aeH aYM;
    private List<C03796_adX> aYN;

    public C03832_aeG(C03829_aeD c03829_aeD, C03833_aeH c03833_aeH) {
        this.aYL = c03829_aeD;
        this.aYM = c03833_aeH;
    }

    public void d(Vector3dc vector3dc) {
        this.aYN = this.g(vector3dc);
    }

    public void avc() {
        Iterator<C03796_adX> iterator = this.aYN.iterator();
        while (iterator.hasNext()) {
            int n;
            C03827_aeB c03827_aeB;
            Semaphore semaphore = C03793_adU.aXm;
            if (!semaphore.tryAcquire()) {
                return;
            }
            try {
                C03796_adX c03796_adX = iterator.next();
                iterator.remove();
                c03827_aeB = this.aYL.e(c03796_adX.auW());
                n = c03796_adX.a(this.aYM);
                c03827_aeB.setScale(n);
            }
            catch (Exception exception) {
                semaphore.release();
                throw exception;
            }
            C03793_adU.aXn.execute(() -> {
                try {
                    c03827_aeB.a(n, this.aYL.auK(), this.aYM, this.aYL::isShuttingDown);
                }
                catch (Exception exception) {
                    LOGGER.throwing((Throwable)exception);
                }
                finally {
                    if (Math.random() > 0.9) {
                        try {
                            Thread.sleep(1L);
                        }
                        catch (InterruptedException interruptedException) {}
                    }
                    semaphore.release();
                }
            });
        }
    }

    private List<C03796_adX> g(Vector3dc vector3dc) {
        ArrayList<C03796_adX> arrayList = new ArrayList<C03796_adX>();
        ArrayList<C03796_adX> arrayList2 = new ArrayList<C03796_adX>();
        this.aYL.d((C03827_aeB c03827_aeB) -> {
            C03796_adX c03796_adX = c03827_aeB.avy();
            int n = c03796_adX.a(this.aYM);
            if (n == 0) {
                return;
            }
            if (c03827_aeB.getScale() != n) {
                if (c03827_aeB.getScale() < n && c03827_aeB.getScale() > 0) {
                    arrayList2.add(c03796_adX);
                } else {
                    arrayList.add(c03796_adX);
                }
            }
        });
        arrayList.sort(Comparator.comparingDouble(c03796_adX -> c03796_adX.c(vector3dc)));
        arrayList2.sort(Comparator.comparingDouble(c03796_adX -> c03796_adX.c(vector3dc)));
        Collections.reverse(arrayList2);
        arrayList2.addAll(arrayList);
        return arrayList2;
    }
}


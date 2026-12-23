/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.zip.Deflater;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C03897_afS;
import net.badlion.a.C03955_agX;
import net.badlion.a.C03958_aga;
import net.badlion.a.C03962_age;
import net.badlion.a.C04078_aio;
import net.badlion.a.C04080_aiq;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C03961_agd {
    private static final Logger LOGGER = LogManager.getLogger(C03961_agd.class);
    private final C03897_afS jC;
    private final BlockingQueue<C04078_aio> bdk = new ArrayBlockingQueue<C04078_aio>(1000);
    protected Set<String> bdl = new HashSet<String>();
    private final Deflater bdm = new Deflater();
    protected final Object bdn = new Object();

    public C03961_agd(C03897_afS c03897_afS) {
        this.jC = c03897_afS;
    }

    public void a(C03958_aga c03958_aga, byte[] byArray) {
        if (byArray == null) {
            LOGGER.warn("Null packet bytes found for packet {}", (Object)c03958_aga);
            return;
        }
        try {
            Object object;
            if (c03958_aga.dv()) {
                return;
            }
            if (c03958_aga.du()) {
                return;
            }
            if (c03958_aga.dz()) {
                return;
            }
            if (c03958_aga.dx() && !((String)(object = c03958_aga.dy())).isEmpty()) {
                this.bdl.add((String)object);
            }
            if (this.jC.compressionThreshold != 0) {
                object = new ByteArrayOutputStream();
                C04080_aiq.a((OutputStream)object, byArray.length);
                if (byArray.length > this.jC.compressionThreshold) {
                    byte[] byArray2 = new byte[1024];
                    this.bdm.setInput(byArray);
                    this.bdm.finish();
                    while (!this.bdm.finished()) {
                        int n = this.bdm.deflate(byArray2);
                        ((ByteArrayOutputStream)object).write(byArray2, 0, n);
                    }
                    this.bdm.reset();
                } else {
                    ((OutputStream)object).write(byArray);
                }
                byArray = ((ByteArrayOutputStream)object).toByteArray();
            }
            if (c03958_aga.dt()) {
                this.jC.compressionThreshold = c03958_aga.getCompressionThreshold();
            }
            this.c(byArray);
        }
        catch (IOException iOException) {
            LOGGER.catching((Throwable)iOException);
        }
    }

    private void c(byte[] byArray) {
        if (this.jC.isRecording()) {
            C04078_aio c04078_aio = new C04078_aio(System.currentTimeMillis() - this.jC.ayA(), byArray);
            if (this.bdk.remainingCapacity() == 0) {
                this.m(true, false);
            }
            this.bdk.add(c04078_aio);
            this.m(false, false);
        }
    }

    protected void m(boolean bl, boolean bl2) {
        C02374_UQ c02374_UQ;
        if (this.bdk.remainingCapacity() > 0 && !bl) {
            return;
        }
        ArrayList arrayList = new ArrayList(1000);
        this.bdk.drainTo(arrayList);
        long l = System.currentTimeMillis();
        C03955_agX c03955_agX = this.jC.bcq;
        if (c03955_agX != null && c03955_agX.beJ == null && (c02374_UQ = C05125_db.minecraft.UQ()) != null) {
            c03955_agX.beJ = c02374_UQ.WM();
            c03955_agX.selfName = c02374_UQ.getName();
        }
        C03897_afS.bcg.submit(new C03962_age(this, arrayList, bl2, l));
    }

    public void azi() {
        this.bdl.clear();
    }

    static /* synthetic */ C03897_afS a(C03961_agd c03961_agd) {
        return c03961_agd.jC;
    }
}


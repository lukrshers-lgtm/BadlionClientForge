/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import java.util.function.Supplier;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.InflaterInputStream;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C03793_adU;
import net.badlion.a.C03794_adV;
import net.badlion.a.C03795_adW;
import net.badlion.a.C03833_aeH;
import net.badlion.a.C03852_aea;
import net.badlion.a.C03866_aeo;
import net.badlion.a.C03869_aer;
import net.badlion.a.C03876_aey;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3dc;

public class C03796_adX {
    private static final Logger LOGGER = LogManager.getLogger(C03796_adX.class);
    private final C03795_adW aXA;
    private final C02599_Yd qA;

    public C03796_adX(C03795_adW c03795_adW) {
        this.aXA = c03795_adW;
        this.qA = C05125_db.minecraft.kA();
    }

    public C03795_adW auW() {
        return this.aXA;
    }

    public double c(Vector3dc vector3dc) {
        return this.aXA.c(vector3dc);
    }

    public int auX() {
        int n = C05125_db.minecraft.getGameSettings().agr();
        C03794_adV c03794_adV = C05125_db.getInstance().getActiveModProfile().getDistantHorizons();
        int n2 = Math.max(0, ((int)Math.sqrt(this.aXA.auT()) - 64 - (n << 4)) / (c03794_adV.auJ() >> 1));
        if (n2 == 0) {
            return 1;
        }
        int n3 = 32 - Integer.numberOfLeadingZeros(n2 - 1);
        int n4 = 33 - Integer.numberOfLeadingZeros(n3 - 1);
        int n5 = 1 << n4;
        return Math.min(n5, 64);
    }

    public void a(C03852_aea c03852_aea, C03833_aeH c03833_aeH) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try (DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream((OutputStream)byteArrayOutputStream, new Deflater(1));
             BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(deflaterOutputStream, 4096);
             DataOutputStream dataOutputStream = new DataOutputStream(bufferedOutputStream);){
            c03852_aea.a(dataOutputStream);
        }
        catch (IOException iOException) {
            throw new RuntimeException(iOException);
        }
        c03833_aeH.a(this.qA.anj().getId(), this.aXA.auU(), this.aXA.auV(), c03852_aea.getScale(), byteArrayOutputStream.toByteArray());
    }

    public C03876_aey a(int n, boolean bl, C03833_aeH c03833_aeH, Supplier<Boolean> supplier, C03795_adW c03795_adW) {
        C03852_aea c03852_aea = this.a(n, c03833_aeH);
        if (c03852_aea == null || supplier.get().booleanValue()) {
            return null;
        }
        return c03852_aea.a(bl, c03795_adW);
    }

    public C03876_aey a(int n, boolean bl, boolean bl2, C03866_aeo c03866_aeo, C03833_aeH c03833_aeH, int n2, Supplier<Boolean> supplier, C03795_adW c03795_adW) {
        C03852_aea c03852_aea2;
        C03852_aea c03852_aea3 = c03852_aea2 = bl ? null : this.a(n, c03833_aeH);
        if (c03852_aea2 == null || supplier.get().booleanValue()) {
            if (c03866_aeo.anj() != this.qA.anj()) {
                throw new IllegalStateException();
            }
            List<C03852_aea> list = new C03869_aer(supplier).a(this, runnable -> C03793_adU.aXt.execute(() -> {
                try {
                    runnable.run();
                }
                catch (Exception exception) {
                    LOGGER.error("Error generating distant chunk mesh", (Throwable)exception);
                }
            }), c03866_aeo, Math.max(1, n - 5), n2);
            if (list != null) {
                for (C03852_aea c03852_aea4 : list) {
                    this.a(c03852_aea4, c03833_aeH);
                }
                c03852_aea2 = list.stream().filter(c03852_aea -> c03852_aea.getScale() == n).findFirst().orElse(null);
            }
        }
        if (c03852_aea2 == null || supplier.get().booleanValue()) {
            return null;
        }
        return c03852_aea2.a(bl2, c03795_adW);
    }

    private C03852_aea a(int n, C03833_aeH c03833_aeH) {
        try {
            byte[] byArray = c03833_aeH.s(this.qA.anj().getId(), this.aXA.auU(), this.aXA.auV(), n);
            if (byArray == null) {
                return null;
            }
            DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(new InflaterInputStream(new ByteArrayInputStream(byArray)), 4096));
            return C03852_aea.c(dataInputStream);
        }
        catch (IOException iOException) {
            return null;
        }
    }

    public int a(C03833_aeH c03833_aeH) {
        return c03833_aeH.t(this.qA.anj().getId(), this.aXA.auU(), this.aXA.auV(), this.auX());
    }

    public C02599_Yd kA() {
        return this.qA;
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.IOUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Stream;
import net.badlion.a.C04305_anC;
import net.badlion.a.C04306_anD;
import net.badlion.clientcommon.util.C07072_x;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C04307_anE
implements C04305_anC<C04306_anD> {
    private static final Logger LOGGER = LogManager.getLogger(C04307_anE.class);
    private final List<C04306_anD> points = new ArrayList<C04306_anD>();

    @Override
    public Stream<C04306_anD> aQa() {
        return this.points.stream();
    }

    public void b(C04306_anD c04306_anD) {
        this.points.add(c04306_anD);
    }

    public Stream<C04306_anD> a(int n, int n2, int n3, double d2) {
        return this.aQa().filter(c04306_anD -> c04306_anD.ag(n, n2, n3) < d2);
    }

    public String aQb() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        dataOutputStream.writeInt(1);
        dataOutputStream.writeInt(this.points.size());
        for (C04306_anD iterator2 : this.points) {
            iterator2.a(dataOutputStream);
        }
        HashSet hashSet = new HashSet();
        for (C04306_anD c04306_anD : this.points) {
            c04306_anD.aPZ().forEach(c04306_anD2 -> {
                Pair<C04306_anD, C04306_anD> pair = Pair.of(c04306_anD, c04306_anD2);
                Pair<C04306_anD, C04306_anD> pair2 = Pair.of(c04306_anD2, c04306_anD);
                if (hashSet.contains(pair) || hashSet.contains(pair2)) {
                    return;
                }
                hashSet.add(pair);
            });
        }
        dataOutputStream.writeInt(hashSet.size());
        Iterator iterator = hashSet.iterator();
        while (iterator.hasNext()) {
            Pair pair = (Pair)iterator.next();
            ((C04306_anD)pair.getA()).a(dataOutputStream);
            ((C04306_anD)pair.getB()).a(dataOutputStream);
        }
        return Base64.getEncoder().encodeToString(byteArrayOutputStream.toByteArray());
    }

    public static C04307_anE ib(String string) {
        C04307_anE c04307_anE = new C04307_anE();
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(Base64.getDecoder().decode(string)));
        int n = dataInputStream.readInt();
        if (n != 1) {
            throw new IOException("Invalid data version!");
        }
        int n2 = dataInputStream.readInt();
        for (int i = 0; i < n2; ++i) {
            c04307_anE.b(C04306_anD.f(dataInputStream));
        }
        HashMap<C04306_anD, C04306_anD> hashMap = new HashMap<C04306_anD, C04306_anD>();
        for (C04306_anD c04306_anD : c04307_anE.points) {
            hashMap.put(c04306_anD, c04306_anD);
        }
        int n3 = dataInputStream.readInt();
        for (int i = 0; i < n3; ++i) {
            C04306_anD c04306_anD = (C04306_anD)hashMap.get(C04306_anD.f(dataInputStream));
            C04306_anD c04306_anD2 = (C04306_anD)hashMap.get(C04306_anD.f(dataInputStream));
            if (c04306_anD == null || c04306_anD2 == null) continue;
            c04306_anD.a(c04306_anD2);
            c04306_anD2.a(c04306_anD);
        }
        return c04307_anE;
    }

    public static C04307_anE ic(String string) {
        try {
            InputStream inputStream = C07072_x.getResourceAsStream("blc/skyblock/pathfinding/" + string + ".blcpf");
            return C04307_anE.ib(IOUtils.toString((InputStream)inputStream));
        }
        catch (IOException | IllegalArgumentException | NullPointerException exception) {
            LOGGER.error("Failed to load pathfinding graph " + string, (Throwable)exception);
            return new C04307_anE();
        }
    }
}


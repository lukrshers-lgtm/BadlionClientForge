/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.File;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import net.badlion.a.C03833_aeH;
import net.badlion.a.C03834_aeI;
import net.badlion.a.C03836_aeK;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C03835_aeJ
implements C03833_aeH {
    private static final Logger LOGGER = LogManager.getLogger(C03835_aeJ.class);
    private final Connection baq;
    private final Path bar;
    private final Map<N04938_a, N04938_a> bas = new HashMap<N04938_a, N04938_a>();
    private final ThreadLocal<PreparedStatement> bat;
    private final ThreadLocal<PreparedStatement> bau;
    private final AtomicBoolean aZZ = new AtomicBoolean(false);

    public C03835_aeJ(Path path) {
        try {
            String string = path.toString();
            if (string.endsWith("/.")) {
                string = string.substring(0, string.length() - 2);
            }
            this.baq = DriverManager.getConnection("jdbc:sqlite:" + string + File.separator + "blcdh.db");
            this.avN();
            this.bat = ThreadLocal.withInitial(() -> {
                try {
                    return this.baq.prepareStatement("SELECT data FROM lod_data WHERE world_id = ? AND region_x = ? AND region_z = ? AND lod_tier = ?");
                }
                catch (SQLException sQLException) {
                    throw new RuntimeException(sQLException);
                }
            });
            this.bau = ThreadLocal.withInitial(() -> {
                try {
                    return this.baq.prepareStatement("SELECT lod_tier FROM lod_data WHERE world_id = ? AND region_x = ? AND region_z = ? AND lod_tier >= ? ORDER BY lod_tier ASC");
                }
                catch (SQLException sQLException) {
                    throw new RuntimeException(sQLException);
                }
            });
            this.avO();
        }
        catch (SQLException sQLException) {
            this.a(sQLException);
            throw new Exception(sQLException);
        }
        this.bar = path;
    }

    private void a(SQLException sQLException) {
        for (Throwable throwable : sQLException) {
            LOGGER.throwing(throwable);
        }
    }

    private void avN() {
        new C03834_aeI(this.baq).avL();
    }

    private synchronized void avO() {
        try (PreparedStatement preparedStatement = this.baq.prepareStatement("SELECT * FROM dirty_lod");){
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                N04938_a n04938_a = new N04938_a(resultSet.getInt("world_id"), resultSet.getInt("region_x"), resultSet.getInt("region_z"), resultSet.getLong("timestamp"), null);
                this.bas.put(n04938_a, n04938_a);
            }
        }
        catch (SQLException sQLException) {
            this.a(sQLException);
        }
    }

    @Override
    public synchronized boolean b(int n, int n2, int n3, long l) {
        if (this.avP()) {
            return false;
        }
        N04938_a n04938_a = this.bas.get(new N04938_a(n, n2, n3, 0L, null));
        return n04938_a != null && System.currentTimeMillis() - n04938_a.timestamp > l;
    }

    private boolean a(N04938_a n04938_a) {
        return this.bas.containsKey(n04938_a);
    }

    @Override
    public synchronized void aa(int n, int n2, int n3) {
        if (this.avP()) {
            return;
        }
        N04938_a n04938_a = new N04938_a(n, n2, n3, System.currentTimeMillis(), null);
        if (this.a(n04938_a)) {
            return;
        }
        this.bas.put(n04938_a, n04938_a);
        try (PreparedStatement preparedStatement = this.baq.prepareStatement("INSERT INTO dirty_lod VALUES (?, ?, ?, ?)");){
            preparedStatement.setInt(1, n);
            preparedStatement.setInt(2, n2);
            preparedStatement.setInt(3, n3);
            preparedStatement.setLong(4, n04938_a.timestamp);
            preparedStatement.executeUpdate();
        }
        catch (SQLException sQLException) {
            this.a(sQLException);
        }
    }

    private synchronized void ab(int n, int n2, int n3) {
        if (this.avP()) {
            return;
        }
        N04938_a n04938_a = new N04938_a(n, n2, n3, 0L, null);
        if (!this.a(n04938_a)) {
            return;
        }
        this.bas.remove(n04938_a);
        try (PreparedStatement preparedStatement = this.baq.prepareStatement("DELETE FROM dirty_lod WHERE world_id = ? AND region_x = ? AND region_z = ?");){
            preparedStatement.setInt(1, n);
            preparedStatement.setInt(2, n2);
            preparedStatement.setInt(3, n3);
            preparedStatement.executeUpdate();
        }
        catch (SQLException sQLException) {
            this.a(sQLException);
        }
    }

    @Override
    public byte[] s(int n, int n2, int n3, int n4) {
        if (this.avP()) {
            return null;
        }
        try {
            PreparedStatement preparedStatement = this.bat.get();
            preparedStatement.setInt(1, n);
            preparedStatement.setInt(2, n2);
            preparedStatement.setInt(3, n3);
            preparedStatement.setInt(4, n4);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                return resultSet.getBytes("data");
            }
        }
        catch (SQLException sQLException) {
            this.a(sQLException);
        }
        return null;
    }

    @Override
    public void a(int n, int n2, int n3, int n4, byte[] byArray) {
        if (this.avP()) {
            return;
        }
        this.ab(n, n2, n3);
        try (PreparedStatement preparedStatement = this.baq.prepareStatement("INSERT OR REPLACE INTO lod_data VALUES (?, ?, ?, ?, ?)");){
            preparedStatement.setInt(1, n);
            preparedStatement.setInt(2, n2);
            preparedStatement.setInt(3, n3);
            preparedStatement.setInt(4, n4);
            preparedStatement.setBytes(5, byArray);
            preparedStatement.executeUpdate();
        }
        catch (SQLException sQLException) {
            this.a(sQLException);
        }
    }

    @Override
    public int t(int n, int n2, int n3, int n4) {
        if (this.avP()) {
            return 0;
        }
        try {
            PreparedStatement preparedStatement = this.bau.get();
            preparedStatement.setInt(1, n);
            preparedStatement.setInt(2, n2);
            preparedStatement.setInt(3, n3);
            preparedStatement.setInt(4, n4);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                return resultSet.getInt("lod_tier");
            }
        }
        catch (SQLException sQLException) {
            this.a(sQLException);
        }
        return 0;
    }

    @Override
    public boolean b(Path path) {
        return this.bar.equals(path);
    }

    private boolean avP() {
        return this.aZZ.get();
    }

    @Override
    public void close() {
        this.aZZ.set(true);
        this.baq.close();
    }

    private static class N04938_a {
        private final int bav;
        private final int x;
        private final int z;
        private final long timestamp;

        private N04938_a(int n, int n2, int n3, long l) {
            this.bav = n;
            this.x = n2;
            this.z = n3;
            this.timestamp = l;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object == null || this.getClass() != object.getClass()) {
                return false;
            }
            N04938_a n04938_a = (N04938_a)object;
            return this.bav == n04938_a.bav && this.x == n04938_a.x && this.z == n04938_a.z;
        }

        public int hashCode() {
            return Objects.hash(this.bav, this.x, this.z);
        }

        /* synthetic */ N04938_a(int n, int n2, int n3, long l, C03836_aeK c03836_aeK) {
            this(n, n2, n3, l);
        }
    }
}


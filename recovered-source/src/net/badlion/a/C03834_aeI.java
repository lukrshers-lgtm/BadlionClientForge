/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class C03834_aeI {
    private final Connection baq;

    public C03834_aeI(Connection connection) {
        this.baq = connection;
    }

    public void avL() {
        int n = this.avM();
        if (n == 3) {
            return;
        }
        this.eS(n);
    }

    private void eS(int n) {
        try (Statement statement = this.baq.createStatement();){
            this.a(statement);
        }
    }

    private void a(Statement statement) {
        this.b(statement);
        statement.execute("DROP TABLE IF EXISTS lod_data");
        statement.execute("CREATE TABLE lod_data (world_id integer,region_x integer,region_z integer,lod_tier integer,data BLOB)");
        statement.execute("CREATE UNIQUE INDEX idx_world_pos_tier ON lod_data (world_id, region_x, region_z, lod_tier)");
        statement.execute("DROP TABLE IF EXISTS dirty_lod");
        statement.execute("CREATE TABLE dirty_lod (world_id integer,region_x integer,region_z integer,timestamp integer)");
        statement.execute("CREATE UNIQUE INDEX idx_world_pos ON dirty_lod (world_id, region_x, region_z)");
    }

    private void b(Statement statement) {
        statement.execute("DROP TABLE IF EXISTS db_version");
        statement.execute("CREATE TABLE db_version (version integer)");
        try (PreparedStatement preparedStatement = this.baq.prepareStatement("INSERT INTO db_version VALUES (?)");){
            preparedStatement.setInt(1, 3);
            preparedStatement.executeUpdate();
        }
    }

    private int avM() {
        if (this.fG("db_version")) {
            try (Statement statement = this.baq.createStatement();){
                int n = statement.executeQuery("SELECT version FROM db_version").getInt("version");
                return n;
            }
        }
        return 0;
    }

    private boolean fG(String string) {
        try (PreparedStatement preparedStatement = this.baq.prepareStatement("SELECT name FROM sqlite_master WHERE type='table' AND name=?");){
            preparedStatement.setString(1, string);
            boolean bl = preparedStatement.executeQuery().next();
            return bl;
        }
    }
}


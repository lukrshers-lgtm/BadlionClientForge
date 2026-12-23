/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.FileAttribute;
import java.util.Objects;
import net.badlion.a.C02537_XU;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07011_br;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class C04812_awg {
    public static final String cjI = "$ServerMapWorld$";
    @NotNull
    private final String cjJ;
    @Nullable
    private final Path cjK;

    public C04812_awg(@NotNull String string) {
        String string2 = this.cjJ = string.equals(cjI) ? cjI : C07011_br.mA(string);
        if (this.bjU()) {
            this.cjK = Paths.get(C05125_db.minecraft.UF().getAbsolutePath(), "BLClient-Map", this.cjJ);
            if (Files.notExists(this.cjK, new LinkOption[0])) {
                try {
                    Files.createDirectories(this.cjK, new FileAttribute[0]);
                }
                catch (IOException iOException) {
                    throw new IllegalStateException("Failed to make map data directory " + this.cjK);
                }
            }
        } else {
            this.cjK = null;
        }
    }

    @NotNull
    public Path d(C02537_XU c02537_XU, int n, int n2) {
        Objects.requireNonNull(this.cjK);
        return this.cjK.resolve(c02537_XU.getId() + "_" + n + "," + n2 + ".gz");
    }

    public boolean bjU() {
        return !this.cjJ.equals(cjI);
    }

    public int hashCode() {
        return this.cjJ.hashCode();
    }

    public boolean equals(Object object) {
        return object instanceof C04812_awg && ((C04812_awg)object).cjJ.equals(this.cjJ);
    }
}


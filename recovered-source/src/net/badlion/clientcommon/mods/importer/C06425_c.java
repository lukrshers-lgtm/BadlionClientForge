/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.importer;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.FileVisitor;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.List;
import net.badlion.clientcommon.mods.importer.C06424_b;

class C06425_c
implements FileVisitor<Path> {
    final /* synthetic */ List aSP;
    final /* synthetic */ C06424_b aSQ;

    C06425_c(C06424_b c06424_b, List list) {
        this.aSQ = c06424_b;
        this.aSP = list;
    }

    public FileVisitResult a(Path path, BasicFileAttributes basicFileAttributes) {
        return FileVisitResult.CONTINUE;
    }

    public FileVisitResult b(Path path, BasicFileAttributes basicFileAttributes) {
        C06424_b.access$000().debug("Visiting file {}", (Object)path);
        if (C06424_b.a(this.aSQ).equals(path.getFileName().toString())) {
            this.aSP.add(path);
        }
        return FileVisitResult.CONTINUE;
    }

    public FileVisitResult a(Path path, IOException iOException) {
        return FileVisitResult.CONTINUE;
    }

    public FileVisitResult b(Path path, IOException iOException) {
        return FileVisitResult.CONTINUE;
    }

    @Override
    public /* synthetic */ FileVisitResult postVisitDirectory(Object object, IOException iOException) {
        return this.b((Path)object, iOException);
    }

    @Override
    public /* synthetic */ FileVisitResult visitFileFailed(Object object, IOException iOException) {
        return this.a((Path)object, iOException);
    }

    @Override
    public /* synthetic */ FileVisitResult visitFile(Object object, BasicFileAttributes basicFileAttributes) {
        return this.b((Path)object, basicFileAttributes);
    }

    @Override
    public /* synthetic */ FileVisitResult preVisitDirectory(Object object, BasicFileAttributes basicFileAttributes) {
        return this.a((Path)object, basicFileAttributes);
    }
}


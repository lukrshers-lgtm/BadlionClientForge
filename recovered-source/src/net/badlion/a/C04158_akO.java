/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.FileVisitor;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.List;
import net.badlion.a.C04157_akN;

class C04158_akO
implements FileVisitor<Path> {
    final /* synthetic */ List btF;
    final /* synthetic */ C04157_akN btG;

    C04158_akO(C04157_akN c04157_akN, List list) {
        this.btG = c04157_akN;
        this.btF = list;
    }

    public FileVisitResult a(Path path, BasicFileAttributes basicFileAttributes) {
        return FileVisitResult.CONTINUE;
    }

    public FileVisitResult b(Path path, BasicFileAttributes basicFileAttributes) {
        if (path.getFileName().toString().endsWith(".lion")) {
            this.btF.add(path);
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


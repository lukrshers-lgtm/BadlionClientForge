/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.FilenameUtils
 */
package net.badlion.a;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.FileVisitor;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.text.ParseException;
import java.util.Date;
import net.badlion.a.C03729_acJ;
import net.badlion.a.C03779_adG;
import org.apache.commons.io.FilenameUtils;

class C03730_acK
implements FileVisitor<Path> {
    final /* synthetic */ C03729_acJ aWt;

    C03730_acK(C03729_acJ c03729_acJ) {
        this.aWt = c03729_acJ;
    }

    public FileVisitResult a(Path path, BasicFileAttributes basicFileAttributes) {
        return path.equals(C03729_acJ.a(this.aWt).aus()) ? FileVisitResult.CONTINUE : FileVisitResult.SKIP_SUBTREE;
    }

    public FileVisitResult b(Path path, BasicFileAttributes basicFileAttributes) {
        Date date;
        String string = FilenameUtils.removeExtension((String)path.getFileName().toString());
        try {
            date = C03729_acJ.aty().parse(string);
        }
        catch (ParseException parseException) {
            return FileVisitResult.CONTINUE;
        }
        new C03779_adG(date).aul();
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


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  org.apache.commons.io.filefilter.DirectoryFileFilter
 */
package net.minecraft.client.resources;

import com.google.common.collect.Sets;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.client.resources.AbstractResourcePack;
import org.apache.commons.io.filefilter.DirectoryFileFilter;

public class FolderResourcePack
extends AbstractResourcePack {
    public FolderResourcePack(File file) {
        super(file);
    }

    @Override
    protected InputStream getInputStreamByNameIfExists(String string) {
        File file = new File(this.resourcePackFile, string);
        if (file.isFile()) {
            return new BufferedInputStream(new FileInputStream(file));
        }
        return null;
    }

    @Override
    protected InputStream getInputStreamByName(String string) {
        return new BufferedInputStream(new FileInputStream(new File(this.resourcePackFile, string)));
    }

    @Override
    protected boolean hasResourceName(String string) {
        return new File(this.resourcePackFile, string).isFile();
    }

    @Override
    public Set<String> getResourceDomains() {
        HashSet hashSet = Sets.newHashSet();
        File file = new File(this.resourcePackFile, "assets/");
        if (file.isDirectory()) {
            for (File file2 : file.listFiles((FileFilter)DirectoryFileFilter.DIRECTORY)) {
                String string = FolderResourcePack.getRelativeName(file, file2);
                if (!string.equals(string.toLowerCase())) {
                    this.logNameNotLowercase(string);
                    continue;
                }
                hashSet.add(string.substring(0, string.length() - 1));
            }
        }
        return hashSet;
    }
}


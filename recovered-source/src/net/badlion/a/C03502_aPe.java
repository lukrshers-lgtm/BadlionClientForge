/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.FutureCallback
 *  com.google.common.util.concurrent.Futures
 */
package net.badlion.a;

import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import net.badlion.a.C02462_Vz;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02475_WL;
import net.badlion.a.C03503_aPf;
import net.badlion.a.C03564_aQn;
import net.badlion.clientcommon.util.C07072_x;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.FileResourcePack;
import net.minecraft.client.resources.ResourcePackListEntry;
import net.minecraft.client.resources.ResourcePackRepository;

public class C03502_aPe
implements C02462_Vz {
    private final ResourcePackRepository cUS;

    public C03502_aPe(ResourcePackRepository resourcePackRepository) {
        this.cUS = resourcePackRepository;
    }

    @Override
    public List<C02475_WL> acD() {
        ArrayList<C02475_WL> arrayList = new ArrayList<C02475_WL>();
        for (ResourcePackRepository.Entry entry : this.cUS.getRepositoryEntries()) {
            arrayList.add(new C03564_aQn(entry));
        }
        return arrayList;
    }

    @Override
    public List<C02475_WL> acE() {
        return this.acD();
    }

    @Override
    public List<C02475_WL> acF() {
        ArrayList<C02475_WL> arrayList = new ArrayList<C02475_WL>();
        for (ResourcePackRepository.Entry entry : this.cUS.getRepositoryEntriesAll()) {
            arrayList.add(new C03564_aQn(entry));
        }
        return arrayList;
    }

    @Override
    public File acG() {
        return this.cUS.getDirResourcepacks();
    }

    @Override
    public boolean D(List<C02475_WL> list) {
        List<C02475_WL> list2 = this.acD();
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); ++i) {
            if (((C03564_aQn)list.get(i)).bJE().equals(((C03564_aQn)list2.get(i)).bJE())) continue;
            return false;
        }
        return true;
    }

    @Override
    public void E(List<C02475_WL> list) {
        LinkedList<ResourcePackRepository.Entry> linkedList = new LinkedList<ResourcePackRepository.Entry>();
        for (C02475_WL c02475_WL : list) {
            linkedList.add(((C03564_aQn)c02475_WL).bJE());
        }
        this.cUS.setRepositories(linkedList);
    }

    @Override
    public String acH() {
        return ResourcePackListEntry.field_183020_d.getFormattedText();
    }

    @Override
    public void acI() {
        this.cUS.updateRepositoryEntriesAll();
    }

    @Override
    public void a(File file, Runnable runnable) {
        ResourcePackRepository resourcePackRepository = this.cUS;
        C07072_x.M(resourcePackRepository.resourcePackInstance);
        resourcePackRepository.resourcePackInstance = new FileResourcePack(file);
        Futures.addCallback(Minecraft.getMinecraft().scheduleResourcesRefresh(), (FutureCallback)new C03503_aPf(this, runnable));
    }

    @Override
    public File acJ() {
        return this.cUS.dirServerResourcepacks;
    }

    @Override
    public boolean acK() {
        return false;
    }

    public ResourcePackRepository bJm() {
        return this.cUS;
    }

    @Override
    public boolean p(C02474_WK c02474_WK) {
        return false;
    }
}


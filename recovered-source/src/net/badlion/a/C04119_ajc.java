/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.badlion.a.C02454_Vr;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07049_cx;
import org.jetbrains.annotations.NotNull;

public abstract class C04119_ajc
implements C02454_Vr.N03326_a {
    private final String bcc;
    private final C07049_cx<String[]> bja;
    private final List<String> commandAliases;

    public C04119_ajc(String string, String ... stringArray) {
        this(string, (C07049_cx<String[]>)null, stringArray);
    }

    public C04119_ajc(String string, C07049_cx<String[]> c07049_cx, String ... stringArray) {
        this.bcc = string;
        this.bja = c07049_cx;
        this.commandAliases = new ArrayList<String>(Arrays.asList(stringArray));
    }

    @Override
    public String getCommandName() {
        return this.bcc;
    }

    @Override
    public int abL() {
        return 0;
    }

    @Override
    public String abM() {
        return "/" + this.getCommandName();
    }

    @Override
    public List<String> abN() {
        return this.commandAliases;
    }

    @Override
    public void i(String[] stringArray) {
        if (this.bja != null) {
            this.bja.update(stringArray);
        }
    }

    @Override
    @NotNull
    public List<String> j(String[] stringArray) {
        return new ArrayList<String>();
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && C04617_asx.isOnSkyblock();
    }
}


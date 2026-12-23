/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.Collections;
import java.util.List;
import net.badlion.a.C03628_aaO;
import net.badlion.a.C03722_acC;
import net.badlion.a.C03723_acD;
import org.jetbrains.annotations.NotNull;

public class C03726_acG
extends C03723_acD {
    private boolean aWo;

    public boolean ate() {
        return this.aWo;
    }

    public void eL(boolean bl) {
        this.aWo = bl;
    }

    @Override
    public String getCommandName() {
        return "limbo";
    }

    @Override
    public int abL() {
        return 0;
    }

    @Override
    public String abM() {
        return "/limbo";
    }

    @Override
    public List<String> abN() {
        return Collections.emptyList();
    }

    @Override
    public void k(String[] stringArray) {
        C03722_acC c03722_acC = C03628_aaO.aTA;
        if (C03628_aaO.aTF.atB()) {
            this.aWo = true;
            c03722_acC.fw("/\u00a7");
        } else {
            c03722_acC.n("&cYou must be on Hypixel to use this command!", new Object[0]);
        }
    }

    @Override
    @NotNull
    public List<String> j(String[] stringArray) {
        return Collections.emptyList();
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}


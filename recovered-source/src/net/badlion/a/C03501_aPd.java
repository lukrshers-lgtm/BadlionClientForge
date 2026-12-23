/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.badlion.a;

import com.google.common.base.Predicate;
import java.util.Collection;
import net.badlion.a.C02461_Vy;
import net.badlion.a.C02473_WJ;
import net.badlion.a.C02474_WK;
import net.badlion.a.C03562_aQl;
import net.badlion.a.C03563_aQm;
import net.minecraft.client.resources.IResourceManager;

public class C03501_aPd
implements C02461_Vy {
    private final IResourceManager cUR;

    public C03501_aPd(IResourceManager iResourceManager) {
        this.cUR = iResourceManager;
    }

    @Override
    public C02473_WJ o(C02474_WK c02474_WK) {
        try {
            return new C03562_aQl(this.cUR.getResource(((C03563_aQm)c02474_WK).getResourceLocation()));
        }
        catch (Exception exception) {
            return null;
        }
    }

    @Override
    public Collection<C02474_WK> a(String string, Predicate<String> predicate) {
        return null;
    }
}


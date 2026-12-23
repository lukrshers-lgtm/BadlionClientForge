/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Iterator;
import java.util.concurrent.Callable;
import net.badlion.a.C05125_db;
import net.badlion.a.C06241_ye;
import net.badlion.a.C06247_yk;

final class C06248_yl
implements Callable<C06247_yk> {
    C06248_yl() {
    }

    public C06247_yk zb() {
        String string = C05125_db.getInstance().getWrapper().getMenu();
        C06247_yk.access$000().info(string);
        if (!string.contains("error")) {
            C06241_ye c06241_ye;
            C06247_yk c06247_yk = (C06247_yk)C05125_db.iR.fromJson(string, C06247_yk.class);
            Iterator<C06241_ye> iterator = c06247_yk.mainImagePanels.iterator();
            while (iterator.hasNext()) {
                c06241_ye = iterator.next();
                if (c06241_ye == null) {
                    iterator.remove();
                    continue;
                }
                c06241_ye.init();
            }
            iterator = c06247_yk.subImagePanels.iterator();
            while (iterator.hasNext()) {
                c06241_ye = iterator.next();
                if (c06241_ye == null) {
                    iterator.remove();
                    continue;
                }
                c06241_ye.init();
            }
            iterator = c06247_yk.bottomRightPanels.iterator();
            while (iterator.hasNext()) {
                c06241_ye = iterator.next();
                if (c06241_ye == null) {
                    iterator.remove();
                    continue;
                }
                c06241_ye.init();
            }
            C06247_yk.imagePanels = c06247_yk;
            return c06247_yk;
        }
        return null;
    }

    @Override
    public /* synthetic */ Object call() {
        return this.zb();
    }
}


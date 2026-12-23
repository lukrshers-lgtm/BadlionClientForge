/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C05125_db;
import net.badlion.a.C06241_ye;
import net.badlion.a.C06248_yl;
import net.badlion.clientcommon.util.C06947_ag;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

@C02744_aBO
public class C06247_yk {
    private static final Logger LOGGER = LogManager.getLogger(C06247_yk.class);
    @Nullable
    public static C06247_yk imagePanels;
    public static C06947_ag<C06247_yk> future;
    public final List<C06241_ye> mainImagePanels = new ArrayList<C06241_ye>();
    public final List<C06241_ye> subImagePanels = new ArrayList<C06241_ye>();
    public final List<C06241_ye> bottomRightPanels = new ArrayList<C06241_ye>();

    public static void yZ() {
        future = C05125_db.jp.b(new C06248_yl());
    }

    public static Optional<C06241_ye> za() {
        C06247_yk c06247_yk = imagePanels;
        if (c06247_yk != null && c06247_yk.mainImagePanels.size() > 0) {
            return Optional.of(c06247_yk.mainImagePanels.get(0));
        }
        return Optional.empty();
    }

    static /* synthetic */ Logger access$000() {
        return LOGGER;
    }
}


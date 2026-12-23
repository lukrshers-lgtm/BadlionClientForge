/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.commons.lang3.SystemUtils
 *  org.lwjgl.input.Keyboard
 */
package net.badlion.a;

import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;
import java.util.function.Function;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C05125_db;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.SystemUtils;
import org.lwjgl.input.Keyboard;

public class C02521_XE
extends C02565_Xw {
    public static Function<Integer, Integer> aOl;

    @Override
    public C02565_Xw.N03455_a dL(int n) {
        C02565_Xw.N03455_a n03455_a = (C02565_Xw.N03455_a)((Object)aOf.inverse().get((Object)n));
        if (n03455_a != null) {
            return n03455_a;
        }
        return C02565_Xw.N03455_a.KEY_UNKNOWN;
    }

    @Override
    public int j(C02565_Xw.N03455_a n03455_a) {
        if (n03455_a == null) {
            return 0;
        }
        if (n03455_a == C02565_Xw.N03455_a.KEY_LALT) {
            n03455_a = C02565_Xw.N03455_a.KEY_LMENU;
        } else if (n03455_a == C02565_Xw.N03455_a.KEY_RALT) {
            n03455_a = C02565_Xw.N03455_a.KEY_RMENU;
        }
        Integer n = (Integer)aOf.get((Object)n03455_a);
        if (n != null) {
            return n;
        }
        return 0;
    }

    @Override
    public boolean k(C02565_Xw.N03455_a n03455_a) {
        if (n03455_a == null || n03455_a == C02565_Xw.N03455_a.KEY_UNKNOWN) {
            return false;
        }
        if (n03455_a == C02565_Xw.N03455_a.KEY_LALT) {
            n03455_a = C02565_Xw.N03455_a.KEY_LMENU;
        } else if (n03455_a == C02565_Xw.N03455_a.KEY_RALT) {
            n03455_a = C02565_Xw.N03455_a.KEY_RMENU;
        }
        if (n03455_a.name().startsWith("KEY_MOUSE")) {
            return C05125_db.minecraft.isKeyDown((Integer)aOf.get((Object)n03455_a));
        }
        return Keyboard.isKeyDown((int)((Integer)aOf.get((Object)n03455_a)));
    }

    @Override
    public String getClipboard() {
        try {
            Transferable transferable = Toolkit.getDefaultToolkit().getSystemClipboard().getContents(null);
            if (transferable != null && transferable.isDataFlavorSupported(DataFlavor.stringFlavor)) {
                return (String)transferable.getTransferData(DataFlavor.stringFlavor);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return "";
    }

    @Override
    public void eH(String string) {
        if (!StringUtils.isEmpty((CharSequence)string)) {
            try {
                StringSelection stringSelection = new StringSelection(string);
                Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection, null);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

    @Override
    public boolean l(C02565_Xw.N03455_a n03455_a) {
        return n03455_a == C02565_Xw.N03455_a.KEY_LCONTROL || n03455_a == C02565_Xw.N03455_a.KEY_RCONTROL;
    }

    @Override
    public boolean m(C02565_Xw.N03455_a n03455_a) {
        return n03455_a == C02565_Xw.N03455_a.KEY_LMENU || n03455_a == C02565_Xw.N03455_a.KEY_RMENU;
    }

    @Override
    public boolean n(C02565_Xw.N03455_a n03455_a) {
        return n03455_a == C02565_Xw.N03455_a.KEY_LSHIFT || n03455_a == C02565_Xw.N03455_a.KEY_RSHIFT;
    }

    @Override
    public boolean dM(int n) {
        throw new UnsupportedOperationException("This function is only available for versions of minecraft supporting GLFW");
    }

    @Override
    public int dN(int n) {
        if (SystemUtils.IS_OS_WINDOWS && aOl != null) {
            return aOl.apply(n);
        }
        return 0;
    }
}


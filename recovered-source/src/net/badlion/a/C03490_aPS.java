/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import net.badlion.a.C02507_Wr;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C03572_aQv;
import net.minecraft.client.gui.inventory.GuiEditSign;
import net.minecraft.tileentity.TileEntitySign;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class C03490_aPS
implements C02507_Wr {
    private final GuiEditSign cWb;

    public C03490_aPS(GuiEditSign guiEditSign) {
        this.cWb = guiEditSign;
    }

    @Override
    public C02555_Xm[] afI() {
        ArrayList<C03572_aQv> arrayList = new ArrayList<C03572_aQv>();
        for (int i = 0; i < this.cWb.tileSign.signText.length; ++i) {
            arrayList.add(new C03572_aQv(this.cWb.tileSign.signText[i]));
        }
        return arrayList.toArray(new C02555_Xm[0]);
    }

    @Override
    public void a(C02555_Xm[] c02555_XmArray) {
        int n;
        TileEntitySign tileEntitySign = this.cWb.tileSign;
        for (n = 0; n < c02555_XmArray.length; ++n) {
            tileEntitySign.signText[n] = ((C03572_aQv)c02555_XmArray[n]).bJI();
        }
        for (n = 0; n < 4; ++n) {
            tileEntitySign.formattedText[n] = null;
            tileEntitySign.unformattedText[n] = null;
        }
    }

    @Override
    public void do(int n) {
        this.cWb.tileSign.lineBeingEdited = n;
    }

    @Override
    public int afJ() {
        return this.cWb.tileSign.lineBeingEdited;
    }

    @Override
    public void close() {
        this.cWb.onGuiClosed();
    }
}


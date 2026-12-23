/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04717_aur;
import net.badlion.a.C04722_auw;
import net.badlion.clientcommon.util.C07049_cx;

class C04720_auu
implements C07049_cx<String> {
    final /* synthetic */ C04722_auw chN;
    final /* synthetic */ String chO;
    final /* synthetic */ String[] chP;
    final /* synthetic */ Enum[] chQ;
    final /* synthetic */ C04717_aur chM;

    C04720_auu(C04717_aur c04717_aur, C04722_auw c04722_auw, String string, String[] stringArray, Enum[] enumArray) {
        this.chM = c04717_aur;
        this.chN = c04722_auw;
        this.chO = string;
        this.chP = stringArray;
        this.chQ = enumArray;
    }

    public void av(String string) {
        this.chN.gE(string.equals(this.chO));
        if (!this.chN.biG()) {
            int n = 0;
            for (String string2 : this.chP) {
                if (string.equals(string2)) {
                    this.chN.b(this.chQ[n]);
                    break;
                }
                ++n;
            }
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}


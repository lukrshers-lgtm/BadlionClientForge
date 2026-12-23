/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.C03270_aLK;
import net.badlion.a.C03341_aMc$N04384_a;
import net.badlion.a.C03354_aMp;
import net.badlion.a.C03355_aMq;

class C03271_aLL
implements C03354_aMp<Map<K, V>> {
    final /* synthetic */ C03354_aMp cOD;
    final /* synthetic */ C03354_aMp cOE;
    final /* synthetic */ C03270_aLK cOF;

    C03271_aLL(C03270_aLK c03270_aLK, C03354_aMp c03354_aMp, C03354_aMp c03354_aMp2) {
        this.cOF = c03270_aLK;
        this.cOD = c03354_aMp;
        this.cOE = c03354_aMp2;
    }

    public Map<K, V> g(String string, C03341_aMc$N04384_a c03341_aMc$N04384_a) {
        if (string == null) {
            return null;
        }
        switch (string) {
            case "map.snow": {
                string = "map.white";
                break;
            }
            case "map.adobe": {
                string = "map.orange";
                break;
            }
            case "map.silver": {
                string = "map.light_gray";
                break;
            }
            case "map.lightBlue": {
                string = "map.light_blue";
                break;
            }
            case "sheep.silver": {
                string = "sheep.light_gray";
                break;
            }
            case "sheep.lightBlue": {
                string = "sheep.light_blue";
                break;
            }
            case "collar.silver": {
                string = "collar.light_gray";
                break;
            }
            case "collar.lightBlue": {
                string = "collar.light_blue";
                break;
            }
            case "dye.silver": {
                string = "dye.light_gray";
                break;
            }
            case "dye.lightBlue": {
                string = "dye.light_blue";
            }
        }
        return C03355_aMq.b(this.cOD, this.cOE).parse(string, c03341_aMc$N04384_a);
    }

    @Override
    public /* synthetic */ Object parse(String string, C03341_aMc$N04384_a c03341_aMc$N04384_a) {
        return this.g(string, c03341_aMc$N04384_a);
    }
}


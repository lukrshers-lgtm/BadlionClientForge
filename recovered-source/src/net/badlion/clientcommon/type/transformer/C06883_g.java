/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.objectweb.asm.signature.SignatureVisitor
 */
package net.badlion.clientcommon.type.transformer;

import java.util.List;
import net.badlion.clientcommon.type.transformer.C06882_f;
import net.badlion.clientcommon.type.transformer.C06884_h;
import org.objectweb.asm.signature.SignatureVisitor;

final class C06883_g
extends SignatureVisitor {
    boolean cBU;
    final /* synthetic */ List cBV;
    final /* synthetic */ String[] cBW;

    C06883_g(int n, List list, String[] stringArray) {
        this.cBV = list;
        this.cBW = stringArray;
        super(n);
        this.cBU = false;
    }

    public void visitClassType(String string) {
        System.out.println("Visit class: " + string);
        if (this.cBU) {
            this.cBV.add(C06882_f.N08444_b.ARRAY);
            this.cBU = false;
        } else {
            this.cBV.add(C06882_f.N08444_b.CLS);
        }
        super.visitClassType(string);
    }

    public SignatureVisitor visitArrayType() {
        System.out.println("Visit Array");
        this.cBU = true;
        return super.visitArrayType();
    }

    public void visitBaseType(char c) {
        System.out.println("Param type: " + c);
        if (this.cBU) {
            this.cBV.add(C06882_f.N08444_b.ARRAY);
            this.cBU = false;
        } else {
            this.cBV.add(C06882_f.N08444_b.fromDescritor(c));
        }
        super.visitBaseType(c);
    }

    public SignatureVisitor visitReturnType() {
        return new C06884_h(this, 327680);
    }
}


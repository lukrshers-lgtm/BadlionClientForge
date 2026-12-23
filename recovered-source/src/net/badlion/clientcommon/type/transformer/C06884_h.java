/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.objectweb.asm.signature.SignatureVisitor
 */
package net.badlion.clientcommon.type.transformer;

import net.badlion.clientcommon.type.transformer.C06883_g;
import org.objectweb.asm.signature.SignatureVisitor;

class C06884_h
extends SignatureVisitor {
    final /* synthetic */ C06883_g cBX;

    C06884_h(C06883_g c06883_g, int n) {
        this.cBX = c06883_g;
        super(n);
    }

    public void visitBaseType(char c) {
        this.cBX.cBW[0] = String.valueOf(c);
        super.visitBaseType(c);
    }

    public void visitClassType(String string) {
        this.cBX.cBW[0] = string;
        super.visitClassType(string);
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.objectweb.asm.Label
 *  org.objectweb.asm.MethodVisitor
 */
package net.badlion.a;

import java.util.regex.Pattern;
import net.badlion.clientcommon.type.transformer.C06881_e;
import net.badlion.clientcommon.type.transformer.C06882_f;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodVisitor;

public class C03197_aJr
extends MethodVisitor {
    private C06881_e cCb;
    private int access;
    private Class cBS;
    public Class cCc;

    public C03197_aJr(int n, MethodVisitor methodVisitor) {
        super(n, methodVisitor);
    }

    public void a(C06881_e c06881_e, int n, Class clazz) {
        this.cCb = c06881_e;
        this.access = n;
        this.cBS = clazz;
    }

    public void visitCode() {
        if (this.cCc == null) {
            throw new RuntimeException("NO HOOK CLASS FOUND FOR CLASS VISITOR: " + this.cBS.getName() + " " + this.cCb.getSignature());
        }
        if (this.cCb.getName().equals("<init>")) {
            throw new RuntimeException("Invalid method type visitor (constructor): " + this.cBS.getName() + " " + this.cCb.getSignature());
        }
        super.visitCode();
        this.bzR();
        this.mv.visitMethodInsn(184, C06882_f.getClassName(this.cCc), "hook", this.bzS(), false);
        Label label = new Label();
        this.mv.visitJumpInsn(153, label);
        this.mv.visitInsn(177);
        this.mv.visitLabel(label);
        this.mv.visitFrame(3, 0, null, 0, null);
    }

    private void bzR() {
        C06882_f.N08443_a n08443_a = C06882_f.lT(this.cCb.getSignature());
        int n = 0;
        if ((this.access & 8) == 0) {
            this.mv.visitVarInsn(25, 0);
            ++n;
        }
        for (C06882_f.N08444_b n08444_b : n08443_a.bzP()) {
            n = n08444_b.loadFromStack(this.mv, n);
        }
    }

    private String bzS() {
        StringBuilder stringBuilder = new StringBuilder("(");
        if ((this.access & 8) == 0) {
            stringBuilder.append("L").append(C06882_f.getClassName(this.cBS)).append(";");
        }
        String string = this.cCb.getSignature().split(Pattern.quote("("))[1].split(Pattern.quote(")"))[0];
        stringBuilder.append(string);
        stringBuilder.append(")Z");
        return stringBuilder.toString();
    }
}


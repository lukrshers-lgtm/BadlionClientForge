/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.objectweb.asm.Handle
 *  org.objectweb.asm.Label
 *  org.objectweb.asm.MethodVisitor
 */
package net.badlion.clientcommon.type.transformer;

import org.objectweb.asm.Handle;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodVisitor;

public class C06878_b
extends MethodVisitor {
    protected boolean arJ = false;

    public C06878_b(int n, MethodVisitor methodVisitor) {
        super(n, methodVisitor);
    }

    public void visitFrame(int n, int n2, Object[] objectArray, int n3, Object[] objectArray2) {
        if (!this.arJ) {
            super.visitFrame(n, n2, objectArray, n3, objectArray2);
        }
    }

    public void visitInsn(int n) {
        if (!this.arJ) {
            super.visitInsn(n);
        }
    }

    public void visitIntInsn(int n, int n2) {
        if (!this.arJ) {
            super.visitIntInsn(n, n2);
        }
    }

    public void visitVarInsn(int n, int n2) {
        if (!this.arJ) {
            super.visitVarInsn(n, n2);
        }
    }

    public void visitTypeInsn(int n, String string) {
        if (!this.arJ) {
            super.visitTypeInsn(n, string);
        }
    }

    public void visitTryCatchBlock(Label label, Label label2, Label label3, String string) {
        if (!this.arJ) {
            super.visitTryCatchBlock(label, label2, label3, string);
        }
    }

    public void visitFieldInsn(int n, String string, String string2, String string3) {
        if (!this.arJ) {
            super.visitFieldInsn(n, string, string2, string3);
        }
    }

    public void visitMethodInsn(int n, String string, String string2, String string3) {
        if (!this.arJ) {
            super.visitMethodInsn(n, string, string2, string3);
        }
    }

    public void visitMethodInsn(int n, String string, String string2, String string3, boolean bl) {
        if (!this.arJ) {
            super.visitMethodInsn(n, string, string2, string3, bl);
        }
    }

    public void visitInvokeDynamicInsn(String string, String string2, Handle handle, Object ... objectArray) {
        if (!this.arJ) {
            super.visitInvokeDynamicInsn(string, string2, handle, objectArray);
        }
    }

    public void visitJumpInsn(int n, Label label) {
        if (!this.arJ) {
            super.visitJumpInsn(n, label);
        }
    }

    public void visitLabel(Label label) {
        if (!this.arJ) {
            super.visitLabel(label);
        }
    }

    public void visitLdcInsn(Object object) {
        if (!this.arJ) {
            super.visitLdcInsn(object);
        }
    }

    public void visitLocalVariable(String string, String string2, String string3, Label label, Label label2, int n) {
        if (!this.arJ) {
            super.visitLocalVariable(string, string2, string3, label, label2, n);
        }
    }

    public void visitLineNumber(int n, Label label) {
        if (!this.arJ) {
            super.visitLineNumber(n, label);
        }
    }

    public void visitIincInsn(int n, int n2) {
        if (!this.arJ) {
            super.visitIincInsn(n, n2);
        }
    }

    public void visitMaxs(int n, int n2) {
        if (!this.arJ) {
            super.visitMaxs(n, n2);
        }
    }

    public void visitEnd() {
        if (!this.arJ) {
            super.visitEnd();
        }
    }
}


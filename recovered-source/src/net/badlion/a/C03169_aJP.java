/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Objects;
import java.util.Stack;
import net.badlion.a.C03171_aJR;
import net.badlion.a.C03175_aJV;
import net.badlion.a.C03176_aJW;
import net.badlion.a.C03177_aJX;
import net.badlion.a.C03237_aKe;
import net.badlion.a.C03238_aKf;
import net.badlion.a.C03239_aKg;

public class C03169_aJP
extends C03237_aKe<N04186_a, C03171_aJR> {
    private final Stack<Object> stack = new Stack();
    private final C03176_aJW cJZ;

    public C03169_aJP(C03176_aJW c03176_aJW) {
        this.cJZ = c03176_aJW;
    }

    @Override
    protected void reset() {
        this.stack.clear();
    }

    @Override
    protected void a(C03177_aJX<C03171_aJR> c03177_aJX, int n) {
        C03171_aJR c03171_aJR = c03177_aJX.UA().get(n);
        switch (c03171_aJR.bDF()) {
            case MULTIPLY: {
                float f2 = this.b(c03171_aJR);
                float f3 = this.b(c03171_aJR);
                this.stack.push(Float.valueOf(f3 * f2));
                break;
            }
            case DIVIDE: {
                float f4 = this.b(c03171_aJR);
                float f5 = this.b(c03171_aJR);
                this.stack.push(Float.valueOf(f5 / f4));
                break;
            }
            case SUBTRACT: {
                float f6 = this.b(c03171_aJR);
                float f7 = this.b(c03171_aJR);
                this.stack.push(Float.valueOf(f7 - f6));
                break;
            }
            case ADD: {
                float f8 = this.b(c03171_aJR);
                float f9 = this.b(c03171_aJR);
                this.stack.push(Float.valueOf(f9 + f8));
                break;
            }
            case MODULO: {
                float f10 = this.b(c03171_aJR);
                float f11 = this.b(c03171_aJR);
                this.stack.push(Float.valueOf(f11 % f10));
                break;
            }
            case AND: {
                boolean bl = this.c(c03171_aJR);
                boolean bl2 = this.c(c03171_aJR);
                this.stack.push(bl2 && bl);
                break;
            }
            case OR: {
                boolean bl = this.c(c03171_aJR);
                boolean bl3 = this.c(c03171_aJR);
                this.stack.push(bl3 || bl);
                break;
            }
            case GREATER_EQUAL: {
                float f12 = this.b(c03171_aJR);
                float f13 = this.b(c03171_aJR);
                this.stack.push(f13 >= f12);
                break;
            }
            case LESS_EQUAL: {
                float f14 = this.b(c03171_aJR);
                float f15 = this.b(c03171_aJR);
                this.stack.push(f15 <= f14);
                break;
            }
            case EQUAL: {
                this.stack.push(Objects.equals(this.d(c03171_aJR), this.d(c03171_aJR)));
                break;
            }
            case GREATER: {
                float f16 = this.b(c03171_aJR);
                float f17 = this.b(c03171_aJR);
                this.stack.push(f17 > f16);
                break;
            }
            case LESS: {
                float f18 = this.b(c03171_aJR);
                float f19 = this.b(c03171_aJR);
                this.stack.push(f19 < f18);
                break;
            }
            case NOT_EQUAL: {
                this.stack.push(!Objects.equals(this.d(c03171_aJR), this.d(c03171_aJR)));
                break;
            }
            case INVERT: {
                boolean bl = this.c(c03171_aJR);
                this.stack.push(!bl);
                break;
            }
            case PUSH_IDENTIFIER: {
                String string = (String)c03171_aJR.bDG()[0];
                try {
                    Object object = this.cJZ.mJ(string);
                    this.stack.push(object);
                    break;
                }
                catch (C03175_aJV c03175_aJV) {
                    throw this.a(c03171_aJR, c03175_aJV.getMessage(), true);
                }
            }
            case FUNCTION: {
                this.a(c03171_aJR);
                break;
            }
            case PUSH_FLOAT: {
                float f20 = ((Float)c03171_aJR.bDG()[0]).floatValue();
                this.stack.push(Float.valueOf(f20));
                break;
            }
            default: {
                throw new C03238_aKf("Unknown instruction type: " + (Object)((Object)c03171_aJR.bDF()));
            }
        }
    }

    private void a(C03171_aJR c03171_aJR) {
        String string = (String)c03171_aJR.bDG()[0];
        int n = (Integer)c03171_aJR.bDG()[1];
        Object[] objectArray = new Object[n];
        for (int i = 0; i < n; ++i) {
            if (this.stack.isEmpty()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(i);
                for (int j = 0; j < i; ++j) {
                    if (j == 0) {
                        stringBuilder.append(" [");
                    }
                    stringBuilder.append(objectArray[j]).append(", ");
                    if (j != i - 1) continue;
                    stringBuilder.append("]");
                }
                throw this.a(c03171_aJR, "Expected " + n + " values on the stack for function '" + string + "', got " + stringBuilder, false);
            }
            objectArray[n - 1 - i] = this.d(c03171_aJR);
        }
        try {
            Object object = this.cJZ.r(string, objectArray);
            this.stack.push(object);
        }
        catch (C03175_aJV c03175_aJV) {
            throw this.a(c03171_aJR, c03175_aJV.getMessage(), true);
        }
    }

    private float b(C03171_aJR c03171_aJR) {
        Object object = this.d(c03171_aJR);
        if (!(object instanceof Float)) {
            throw this.a(c03171_aJR, "Invalid value on stack, expected float, got " + object.getClass().getName() + "(" + object + ")", true);
        }
        return ((Float)object).floatValue();
    }

    private boolean c(C03171_aJR c03171_aJR) {
        Object object = this.d(c03171_aJR);
        if (!(object instanceof Boolean)) {
            throw this.a(c03171_aJR, "Invalid value on stack, expected boolean, got " + object.getClass().getName() + "(" + object + ")", true);
        }
        return (Boolean)object;
    }

    private Object d(C03171_aJR c03171_aJR) {
        if (this.stack.isEmpty()) {
            throw this.a(c03171_aJR, "Empty stack", false);
        }
        Object object = this.stack.pop();
        if (object == null) {
            throw this.a(c03171_aJR, "Invalid value on stack expected non-null, got null", true);
        }
        return object;
    }

    private C03238_aKf a(C03171_aJR c03171_aJR, String string, boolean bl) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Instruction: ").append(c03171_aJR.toString()).append(", ");
        stringBuilder.append(string);
        if (bl) {
            stringBuilder.append("\n");
            stringBuilder.append("Stack: ");
            if (this.stack.isEmpty()) {
                stringBuilder.append("empty");
            } else {
                for (Object e2 : this.stack) {
                    stringBuilder.append(e2).append(", ");
                }
                stringBuilder.setLength(stringBuilder.length() - 2);
            }
        }
        return new C03238_aKf(stringBuilder.toString());
    }

    protected N04186_a bDE() {
        if (this.stack.isEmpty()) {
            throw new C03238_aKf("Stack is empty at end of evaluation");
        }
        Object object = this.stack.pop();
        if (!this.stack.isEmpty()) {
            throw new C03238_aKf("Stack has more than one element at end of evaluation");
        }
        if (object == null) {
            throw new C03239_aKg("Null value on stack");
        }
        if (object instanceof Boolean) {
            return new N04186_a((Boolean)object);
        }
        if (object instanceof Float) {
            return new N04186_a((Float)object);
        }
        throw new C03239_aKg("Unresolvable result '" + object + "' (" + object.getClass().getName() + ")");
    }

    @Override
    protected /* synthetic */ Object getResult() {
        return this.bDE();
    }

    public static class N04186_a {
        public final Boolean cKb;
        public final Float cKc;

        public N04186_a(Boolean bl) {
            this.cKb = bl;
            this.cKc = null;
        }

        public N04186_a(Float f2) {
            this.cKb = null;
            this.cKc = f2;
        }
    }
}


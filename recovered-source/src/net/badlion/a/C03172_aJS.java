/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02744_aBO;
import net.badlion.a.C03171_aJR;
import net.badlion.a.C03241_aKi;
import net.badlion.a.C03243_aKk;

public class C03172_aJS
implements C03241_aKi<String, N04191_a> {
    private static C03243_aKk<String> cKe = C03243_aKk.o("*", "/", "%").p((String[])new String[]{"+", "-"}).p((String[])new String[]{">", "<", ">=", "<="}).p((String[])new String[]{"==", "!="}).p((String[])new String[]{"&&"}).p((String[])new String[]{"||"});
    private final String value;
    private final N04191_a cKf;

    public C03172_aJS(String string, N04191_a n04191_a) {
        this.value = string;
        this.cKf = n04191_a;
    }

    public C03172_aJS(char c2, N04191_a n04191_a) {
        this(String.valueOf(c2), n04191_a);
    }

    @Override
    public String getValue() {
        return this.value;
    }

    public N04191_a bDH() {
        return this.cKf;
    }

    public String toString() {
        return this.cKf.name() + "(" + this.value + ")";
    }

    public int bDI() {
        return cKe.U(this.value);
    }

    public C03171_aJR bDJ() {
        if (this.cKf != N04191_a.OPERATOR) {
            return null;
        }
        switch (this.getValue()) {
            case "*": {
                return new C03171_aJR(C03171_aJR.N04189_a.MULTIPLY);
            }
            case "/": {
                return new C03171_aJR(C03171_aJR.N04189_a.DIVIDE);
            }
            case "-": {
                return new C03171_aJR(C03171_aJR.N04189_a.SUBTRACT);
            }
            case "+": {
                return new C03171_aJR(C03171_aJR.N04189_a.ADD);
            }
            case "%": {
                return new C03171_aJR(C03171_aJR.N04189_a.MODULO);
            }
            case "&&": {
                return new C03171_aJR(C03171_aJR.N04189_a.AND);
            }
            case "||": {
                return new C03171_aJR(C03171_aJR.N04189_a.OR);
            }
            case ">=": {
                return new C03171_aJR(C03171_aJR.N04189_a.GREATER_EQUAL);
            }
            case "<=": {
                return new C03171_aJR(C03171_aJR.N04189_a.LESS_EQUAL);
            }
            case "==": {
                return new C03171_aJR(C03171_aJR.N04189_a.EQUAL);
            }
            case ">": {
                return new C03171_aJR(C03171_aJR.N04189_a.GREATER);
            }
            case "<": {
                return new C03171_aJR(C03171_aJR.N04189_a.LESS);
            }
            case "!=": {
                return new C03171_aJR(C03171_aJR.N04189_a.NOT_EQUAL);
            }
        }
        return null;
    }

    @Override
    public /* synthetic */ Object getType() {
        return this.bDH();
    }

    @C02744_aBO
    public static enum N04191_a {
        OPERATOR,
        OPEN_PARENTHESIS,
        CLOSE_PARENTHESIS,
        COMMA,
        NEGATE,
        INVERT,
        NUMBER,
        IDENTIFIER;

    }
}


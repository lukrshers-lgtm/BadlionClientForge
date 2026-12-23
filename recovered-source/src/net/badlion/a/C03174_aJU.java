/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import net.badlion.a.C03172_aJS;
import net.badlion.a.C03240_aKh;
import net.badlion.a.C03242_aKj;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C03174_aJU
implements C03240_aKh<C03172_aJS> {
    private static final Logger LOGGER = LogManager.getLogger(C03174_aJU.class);
    private static final Pattern cKg = Pattern.compile("[\\w\\.]");
    private static final Pattern cKh = Pattern.compile("[a-zA-Z]");

    @Override
    public List<C03172_aJS> mI(String string) {
        ArrayList<C03172_aJS> arrayList = new ArrayList<C03172_aJS>();
        String string2 = null;
        int n = 0;
        while (n < string.length()) {
            C03172_aJS c03172_aJS;
            int n2;
            char c2 = string.charAt(n);
            if (Character.isWhitespace(c2)) {
                ++n;
                continue;
            }
            int n3 = 32;
            for (n2 = n + 1; n2 < string.length(); ++n2) {
                char c3 = string.charAt(n2);
                n3 = c3;
                if (!Character.isWhitespace(c3)) break;
            }
            C03172_aJS c03172_aJS2 = arrayList.isEmpty() ? null : (C03172_aJS)arrayList.get(arrayList.size() - 1);
            switch (c2) {
                case '+': 
                case '-': {
                    if (c03172_aJS2 == null) {
                        if (c2 == '-') {
                            c03172_aJS = new C03172_aJS(c2, C03172_aJS.N04191_a.NEGATE);
                            break;
                        }
                        c03172_aJS = null;
                        break;
                    }
                    if (c03172_aJS2.bDH() == C03172_aJS.N04191_a.NUMBER || c03172_aJS2.bDH() == C03172_aJS.N04191_a.IDENTIFIER || c03172_aJS2.bDH() == C03172_aJS.N04191_a.CLOSE_PARENTHESIS) {
                        c03172_aJS = new C03172_aJS(c2, C03172_aJS.N04191_a.OPERATOR);
                        break;
                    }
                    if (c2 == '-') {
                        c03172_aJS = new C03172_aJS(c2, C03172_aJS.N04191_a.NEGATE);
                        break;
                    }
                    c03172_aJS = null;
                    break;
                }
                case '%': 
                case '*': 
                case '/': {
                    this.a(string, n, n, c03172_aJS2);
                    c03172_aJS = new C03172_aJS(c2, C03172_aJS.N04191_a.OPERATOR);
                    break;
                }
                case '<': 
                case '>': {
                    if (n3 == 61) {
                        c03172_aJS = new C03172_aJS(c2 + "=", C03172_aJS.N04191_a.OPERATOR);
                        ++n2;
                    } else {
                        c03172_aJS = new C03172_aJS(c2, C03172_aJS.N04191_a.OPERATOR);
                    }
                    this.a(string, n, n2, c03172_aJS2);
                    break;
                }
                case '=': {
                    if (n3 != 61) {
                        throw C03242_aKj.b(string, n, "Invalid token, expected '=='");
                    }
                    c03172_aJS = new C03172_aJS("==", C03172_aJS.N04191_a.OPERATOR);
                    this.a(string, n, ++n2, c03172_aJS2);
                    break;
                }
                case '!': {
                    C03172_aJS c03172_aJS3;
                    if (n3 == 61) {
                        c03172_aJS = new C03172_aJS("!=", C03172_aJS.N04191_a.OPERATOR);
                        ++n2;
                        if (c03172_aJS2 == null) break;
                        this.a(string, n, n2, c03172_aJS2);
                        break;
                    }
                    try {
                        c03172_aJS3 = this.J(string, n2);
                    }
                    catch (Exception exception) {
                        c03172_aJS3 = null;
                    }
                    if (c03172_aJS3 != null && c03172_aJS3.bDH() != C03172_aJS.N04191_a.IDENTIFIER && string.charAt(n2) != '(') {
                        throw C03242_aKj.b(string, n, "Invalid token, expected a '(' or an identifier after '!'");
                    }
                    c03172_aJS = new C03172_aJS('!', C03172_aJS.N04191_a.INVERT);
                    break;
                }
                case '|': {
                    if (n3 != 124) {
                        throw C03242_aKj.b(string, n, "Invalid token, expected '||'");
                    }
                    c03172_aJS = new C03172_aJS("||", C03172_aJS.N04191_a.OPERATOR);
                    this.a(string, n, ++n2, c03172_aJS2);
                    break;
                }
                case '&': {
                    if (n3 != 38) {
                        throw C03242_aKj.b(string, n, "Invalid token, expected '&&'");
                    }
                    c03172_aJS = new C03172_aJS("&&", C03172_aJS.N04191_a.OPERATOR);
                    this.a(string, n, ++n2, c03172_aJS2);
                    break;
                }
                case '(': {
                    if (string2 != null && string2.contains(".")) {
                        throw C03242_aKj.b(string, n, "Invalid token");
                    }
                    if (c03172_aJS2 != null && (c03172_aJS2.bDH() == C03172_aJS.N04191_a.CLOSE_PARENTHESIS || c03172_aJS2.bDH() == C03172_aJS.N04191_a.NUMBER)) {
                        throw C03242_aKj.b(string, n, "Unexpected token");
                    }
                    c03172_aJS = new C03172_aJS(c2, C03172_aJS.N04191_a.OPEN_PARENTHESIS);
                    break;
                }
                case ')': {
                    if (c03172_aJS2 != null && (c03172_aJS2.bDH() == C03172_aJS.N04191_a.OPEN_PARENTHESIS || c03172_aJS2.bDH() == C03172_aJS.N04191_a.COMMA || c03172_aJS2.bDH() == C03172_aJS.N04191_a.OPERATOR || c03172_aJS2.bDH() == C03172_aJS.N04191_a.NEGATE || c03172_aJS2.bDH() == C03172_aJS.N04191_a.INVERT)) {
                        throw C03242_aKj.b(string, n, "Unexpected token");
                    }
                    c03172_aJS = new C03172_aJS(c2, C03172_aJS.N04191_a.CLOSE_PARENTHESIS);
                    break;
                }
                case ',': {
                    this.a(string, n, n, c03172_aJS2);
                    c03172_aJS = new C03172_aJS(c2, C03172_aJS.N04191_a.COMMA);
                    break;
                }
                default: {
                    boolean bl;
                    c03172_aJS = this.J(string, n);
                    if (c03172_aJS == null) {
                        throw C03242_aKj.b(string, n, "Invalid identifier/number");
                    }
                    n2 += c03172_aJS.getValue().length() - 1;
                    boolean bl2 = bl = c03172_aJS2 == null || c03172_aJS2.bDH() == C03172_aJS.N04191_a.OPERATOR || c03172_aJS2.bDH() == C03172_aJS.N04191_a.OPEN_PARENTHESIS || c03172_aJS2.bDH() == C03172_aJS.N04191_a.COMMA || c03172_aJS.bDH() == C03172_aJS.N04191_a.IDENTIFIER && c03172_aJS2.bDH() == C03172_aJS.N04191_a.INVERT || c03172_aJS.bDH() == C03172_aJS.N04191_a.NUMBER && c03172_aJS2.bDH() == C03172_aJS.N04191_a.NEGATE;
                    if (bl) break;
                    throw C03242_aKj.a(string, n, n2, "Unexpected identifier/number");
                }
            }
            if (c03172_aJS != null) {
                string2 = c03172_aJS.bDH() != C03172_aJS.N04191_a.IDENTIFIER ? null : c03172_aJS.getValue();
                arrayList.add(c03172_aJS);
            } else {
                LOGGER.warn("Skipping token '{}' at index {} in '{}'", (Object)Character.valueOf(c2), (Object)n, (Object)string);
            }
            n = n2;
        }
        return arrayList;
    }

    private void a(String string, int n, int n2, C03172_aJS c03172_aJS) {
        if (c03172_aJS == null || c03172_aJS.bDH() != C03172_aJS.N04191_a.NUMBER && c03172_aJS.bDH() != C03172_aJS.N04191_a.IDENTIFIER && c03172_aJS.bDH() != C03172_aJS.N04191_a.CLOSE_PARENTHESIS) {
            throw C03242_aKj.a(string, n, n2, "Unexpected token");
        }
    }

    private C03172_aJS J(String string, int n) {
        boolean bl = false;
        String string2 = this.K(string, n);
        if (string2 == null) {
            string2 = this.L(string, n);
            bl = true;
        }
        if (string2 == null) {
            return null;
        }
        return new C03172_aJS(string2, bl ? C03172_aJS.N04191_a.IDENTIFIER : C03172_aJS.N04191_a.NUMBER);
    }

    private String K(String string, int n) {
        char c2;
        StringBuilder stringBuilder = new StringBuilder();
        boolean bl = false;
        for (int i = n; i < string.length() && !Character.isWhitespace(c2 = string.charAt(i)); ++i) {
            if (c2 == '.') {
                if (bl || i == n) {
                    throw C03242_aKj.a(string, n, i, "Invalid token");
                }
                bl = true;
            } else if (!Character.isDigit(c2)) break;
            stringBuilder.append(c2);
        }
        if (stringBuilder.length() == 0) {
            return null;
        }
        return stringBuilder.toString();
    }

    private String L(String string, int n) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = n; i < string.length(); ++i) {
            char c2 = string.charAt(i);
            String string2 = String.valueOf(c2);
            if (i == n && !cKh.matcher(string2).matches()) {
                throw C03242_aKj.a(string, n, i, "Invalid identifier token");
            }
            if (i != n && !cKg.matcher(string2).matches()) break;
            stringBuilder.append(c2);
        }
        if (stringBuilder.length() == 0) {
            return null;
        }
        return stringBuilder.toString();
    }
}


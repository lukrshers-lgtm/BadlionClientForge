/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Optional;
import java.util.Queue;
import java.util.regex.Pattern;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02524_XH;
import net.badlion.a.C04608_aso;

public class C04607_asn {
    private static final Pattern bWC = Pattern.compile("[ _,]");
    private static final Pattern bWD = Pattern.compile("[0-9.]");
    private static final Pattern bWE = Pattern.compile("[\\(\\)]");
    private static final Pattern bWF = Pattern.compile("[\\(\\)0-9 _.,kmbtKMBT+\\-*/x^%]");
    private static final HashMap<String, Double> bWG = new HashMap();
    private static final DecimalFormat bWH = (DecimalFormat)DecimalFormat.getInstance(Locale.ROOT).clone();

    public static String aq(double d2) {
        if (C02524_XH.F(d2, 0.0, 1.0E-8) || Math.abs(d2) >= 1.0E12) {
            return bWH.format(d2);
        }
        if (C02524_XH.F(d2 % 1.0, 0.0, 1.0E-8)) {
            char c2 = DecimalFormatSymbols.getInstance().getDecimalSeparator();
            return String.format("%,f", d2).split("\\" + c2)[0];
        }
        return String.format("%,f", d2).replaceAll("0+$", "");
    }

    public static double jX(String string) {
        try {
            LinkedList<String> linkedList = new LinkedList<String>();
            for (String string2 : string.toLowerCase(Locale.ROOT).split("")) {
                if (bWC.matcher(string2).matches()) continue;
                linkedList.add(string2);
            }
            Queue<N05855_d> queue = C04607_asn.a(linkedList);
            N05852_a n05852_a = C04607_asn.b(queue);
            return n05852_a.baF();
        }
        catch (Exception exception) {
            return Double.NaN;
        }
    }

    public static Optional<Double> jY(String string) {
        String string2 = bWF.matcher(string).replaceAll("");
        if (!string2.isEmpty()) {
            return Optional.empty();
        }
        double d2 = C04607_asn.jX(string);
        if (Double.isNaN(d2)) {
            return Optional.empty();
        }
        return Optional.of(d2);
    }

    public static String jZ(String string) {
        Double d2;
        boolean bl = (string = string.replaceAll(" ", "")).endsWith("=");
        if (bl) {
            string = string.substring(0, string.length() - 1);
        }
        if ((d2 = (Double)C04607_asn.jY(string).orElse(null)) == null) {
            return "";
        }
        String string2 = C04607_asn.aq(d2);
        return (bl ? " " : (Object)((Object)C02489_WZ.GRAY) + " = ") + (Object)((Object)C02489_WZ.GREEN) + string2;
    }

    private static Queue<N05855_d> a(Queue<String> queue) {
        LinkedList<N05855_d> linkedList = new LinkedList<N05855_d>();
        N05855_d n05855_d = null;
        while (!queue.isEmpty()) {
            Object object;
            Object object2;
            String string = queue.remove();
            char c2 = string.charAt(0);
            if (bWG.containsKey(string)) {
                object2 = linkedList.removeLast();
                object = new ArrayList<Object>();
                ((ArrayList)object).add(object2);
                if (((N05855_d)object2).baG() == N05856_e.GROUP && ((N05855_d)object2).getValue().equals(")")) {
                    int n = 1;
                    while (n > 0 && !linkedList.isEmpty()) {
                        N05855_d n05855_d2 = linkedList.removeLast();
                        ((ArrayList)object).add(n05855_d2);
                        if (n05855_d2.baG() == N05856_e.GROUP && n05855_d2.getValue().equals(")")) {
                            ++n;
                        }
                        if (n05855_d2.baG() != N05856_e.GROUP || !n05855_d2.getValue().equals("(")) continue;
                        --n;
                    }
                }
                Collections.reverse(object);
                if (linkedList.peekLast() != null && linkedList.peekLast().baG() == N05856_e.GROUP && linkedList.peekLast().getValue().equals(")")) {
                    linkedList.add(new N05855_d("*", N05856_e.OPERATION));
                }
                linkedList.add(new N05855_d("(", N05856_e.GROUP));
                linkedList.addAll((Collection<N05855_d>)object);
                linkedList.add(new N05855_d("*", N05856_e.OPERATION));
                linkedList.add(new N05855_d(bWG.get(string)));
                n05855_d = new N05855_d(")", N05856_e.GROUP);
                linkedList.add(n05855_d);
                continue;
            }
            if (bWD.matcher(string).matches()) {
                object2 = new StringBuilder();
                ((StringBuilder)object2).append(c2);
                while (!queue.isEmpty() && bWD.matcher(queue.peek()).matches()) {
                    ((StringBuilder)object2).append(queue.remove());
                }
                object = ((StringBuilder)object2).toString();
                if (n05855_d != null && n05855_d.getValue().equals(")")) {
                    linkedList.add(new N05855_d("*", N05856_e.OPERATION));
                }
                n05855_d = new N05855_d((String)object, N05856_e.NUMBER);
                linkedList.add(n05855_d);
                continue;
            }
            if (bWE.matcher(string).matches()) {
                if (n05855_d != null && n05855_d.getValue().equals(")") && string.equals("(")) {
                    linkedList.add(new N05855_d("*", N05856_e.OPERATION));
                }
                if (n05855_d != null && n05855_d.baG() == N05856_e.NUMBER && string.equals("(")) {
                    linkedList.add(new N05855_d("*", N05856_e.OPERATION));
                }
                n05855_d = new N05855_d(string, N05856_e.GROUP);
                linkedList.add(n05855_d);
                continue;
            }
            n05855_d = new N05855_d(string, N05856_e.OPERATION);
            linkedList.add(n05855_d);
        }
        return linkedList;
    }

    private static N05852_a b(Queue<N05855_d> queue) {
        return N05852_a.c(queue);
    }

    static {
        bWG.put("k", 1000.0);
        bWG.put("m", 1000000.0);
        bWG.put("b", 1.0E9);
        bWG.put("t", 1.0E12);
        bWH.applyPattern("#.#####E0");
    }

    private static class N05854_c
    extends N05852_a {
        private N05855_d bWN;

        public N05854_c(double d2) {
            super(null);
            this.bWN = new N05855_d(d2);
        }

        public N05854_c(N05855_d n05855_d) {
            super(null);
            this.bWN = n05855_d;
        }

        @Override
        public double baF() {
            return this.bWN.baH();
        }
    }

    private static class N05853_b
    extends N05852_a {
        public N05852_a bWJ = null;
        public N05852_a bWK = null;
        public N05855_d bWL = null;
        public boolean bWM = false;

        private N05853_b() {
            super(null);
        }

        @Override
        public double baF() {
            String string = this.bWL.getValue();
            if (this.bWJ == null) {
                if (string.equals("+") || string.equals("-")) {
                    this.bWJ = new N05854_c(0.0);
                } else {
                    return Double.NaN;
                }
            }
            double d2 = this.bWJ.baF();
            double d3 = this.bWK.baF();
            if (string.equals("+")) {
                return d2 + d3;
            }
            if (string.equals("-")) {
                return d2 - d3;
            }
            if (string.equals("*") || string.equals("x")) {
                return d2 * d3;
            }
            if (string.equals("/")) {
                return d2 / d3;
            }
            if (string.equals("%")) {
                return d2 % d3;
            }
            if (string.equals("^")) {
                return Math.pow(d2, d3);
            }
            return Double.NaN;
        }

        public int getPriority() {
            String string = this.bWL.getValue();
            if (string.equals("+")) {
                return 1;
            }
            if (string.equals("-")) {
                return 1;
            }
            if (string.equals("*") || string.equals("x")) {
                return 2;
            }
            if (string.equals("/")) {
                return 2;
            }
            if (string.equals("%")) {
                return 2;
            }
            if (string.equals("^")) {
                return 3;
            }
            return 0;
        }

        /* synthetic */ N05853_b(C04608_aso c04608_aso) {
            this();
        }
    }

    private static abstract class N05852_a {
        private N05852_a() {
        }

        public static N05852_a c(Queue<N05855_d> queue) {
            if (queue.size() == 0) {
                return new N05854_c(Double.NaN);
            }
            ArrayList<N05852_a> arrayList = new ArrayList<N05852_a>();
            while (!queue.isEmpty()) {
                arrayList.add(N05852_a.d(queue));
            }
            boolean bl = true;
            while (arrayList.size() > 1 && bl) {
                int n = -1;
                int n2 = -1;
                for (int i = 0; i < arrayList.size(); ++i) {
                    N05852_a n05852_a = (N05852_a)arrayList.get(i);
                    if (!(n05852_a instanceof N05853_b)) continue;
                    N05853_b n05853_b = (N05853_b)n05852_a;
                    int n3 = n05853_b.getPriority();
                    if (i == 0 || arrayList.get(i - 1) instanceof N05853_b && !((N05853_b)arrayList.get((int)(i - 1))).bWM) {
                        n3 = 4;
                    }
                    if (n3 <= n2 || n05853_b.bWM) continue;
                    n = i;
                    n2 = n3;
                }
                bl = n != -1;
                if (!bl) continue;
                N05853_b n05853_b = (N05853_b)arrayList.get(n);
                if (n <= arrayList.size() - 2) {
                    n05853_b.bWK = (N05852_a)arrayList.get(n + 1);
                    arrayList.remove(n + 1);
                }
                if (n >= 1) {
                    n05853_b.bWJ = (N05852_a)arrayList.get(n - 1);
                    if (n05853_b.bWJ instanceof N05853_b && !((N05853_b)n05853_b.bWJ).bWM) {
                        n05853_b.bWJ = null;
                    } else {
                        arrayList.remove(n - 1);
                    }
                }
                n05853_b.bWM = true;
            }
            return (N05852_a)arrayList.get(0);
        }

        private static N05852_a d(Queue<N05855_d> queue) {
            N05855_d n05855_d = queue.remove();
            switch (n05855_d.baG()) {
                case OPERATION: {
                    N05853_b n05853_b = new N05853_b(null);
                    n05853_b.bWL = n05855_d;
                    return n05853_b;
                }
                case NUMBER: {
                    return new N05854_c(n05855_d);
                }
                case GROUP: {
                    LinkedList<N05855_d> linkedList = new LinkedList<N05855_d>();
                    int n = 1;
                    while (n > 0) {
                        N05855_d n05855_d2 = queue.remove();
                        if (n05855_d2.getValue().equals(")") && --n == 0) continue;
                        if (n05855_d2.getValue().equals("(")) {
                            ++n;
                        }
                        linkedList.add(n05855_d2);
                    }
                    return N05852_a.c(linkedList);
                }
            }
            return new N05854_c(Double.NaN);
        }

        public abstract double baF();

        /* synthetic */ N05852_a(C04608_aso c04608_aso) {
            this();
        }
    }

    private static class N05855_d {
        private String value = "";
        private N05856_e bWO;
        private Double bWP = Double.NaN;

        public N05855_d(String string, N05856_e n05856_e) {
            this.value = string;
            this.bWO = n05856_e;
            if (this.bWO == N05856_e.NUMBER) {
                this.bWP = Double.parseDouble(string);
            }
        }

        public N05855_d(double d2) {
            this.bWO = N05856_e.NUMBER;
            this.bWP = d2;
        }

        public String getValue() {
            return this.value;
        }

        public N05856_e baG() {
            return this.bWO;
        }

        public double baH() {
            return this.bWP;
        }
    }

    private static enum N05856_e {
        NUMBER,
        GROUP,
        OPERATION;

    }
}


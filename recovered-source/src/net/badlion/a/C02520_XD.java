/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;

public class C02520_XD {
    public static final Map<String, Integer> aOi = new HashMap<String, Integer>();
    public static final Map<Integer, Integer> aOj = new HashMap<Integer, Integer>();
    public static final Map<Integer, Integer> aOk = new HashMap<Integer, Integer>();

    private static void r(String string, int n) {
        C02520_XD.d(string, n, -1);
    }

    private static void d(String string, int n, int n2) {
        aOi.put(string, n2);
        aOj.put(n2, n);
        aOk.put(n, n2);
    }

    public static int eI(String string) {
        Integer n = aOi.get(string);
        return n == null ? -1 : n;
    }

    public static int dR(int n) {
        Integer n2 = aOj.get(n);
        return n2 == null ? -1 : n2;
    }

    public static int dS(int n) {
        Integer n2 = aOk.get(n);
        return n2 == null ? -1 : n2;
    }

    static {
        C02520_XD.d("key.keyboard.unknown", -1, 0);
        C02520_XD.d("key.mouse.left", -100, -100);
        C02520_XD.d("key.mouse.right", -99, -99);
        C02520_XD.d("key.mouse.middle", -98, -98);
        C02520_XD.d("key.mouse.4", -97, -97);
        C02520_XD.d("key.mouse.5", -96, -96);
        C02520_XD.d("key.mouse.6", -95, -95);
        C02520_XD.d("key.mouse.7", -94, -94);
        C02520_XD.d("key.mouse.8", -93, -93);
        C02520_XD.d("key.keyboard.0", 48, 11);
        C02520_XD.d("key.keyboard.1", 49, 2);
        C02520_XD.d("key.keyboard.2", 50, 3);
        C02520_XD.d("key.keyboard.3", 51, 4);
        C02520_XD.d("key.keyboard.4", 52, 5);
        C02520_XD.d("key.keyboard.5", 53, 6);
        C02520_XD.d("key.keyboard.6", 54, 7);
        C02520_XD.d("key.keyboard.7", 55, 8);
        C02520_XD.d("key.keyboard.8", 56, 9);
        C02520_XD.d("key.keyboard.9", 57, 10);
        C02520_XD.d("key.keyboard.a", 65, 30);
        C02520_XD.d("key.keyboard.b", 66, 48);
        C02520_XD.d("key.keyboard.c", 67, 46);
        C02520_XD.d("key.keyboard.d", 68, 32);
        C02520_XD.d("key.keyboard.e", 69, 18);
        C02520_XD.d("key.keyboard.f", 70, 33);
        C02520_XD.d("key.keyboard.g", 71, 34);
        C02520_XD.d("key.keyboard.h", 72, 35);
        C02520_XD.d("key.keyboard.i", 73, 23);
        C02520_XD.d("key.keyboard.j", 74, 36);
        C02520_XD.d("key.keyboard.k", 75, 37);
        C02520_XD.d("key.keyboard.l", 76, 38);
        C02520_XD.d("key.keyboard.m", 77, 50);
        C02520_XD.d("key.keyboard.n", 78, 49);
        C02520_XD.d("key.keyboard.o", 79, 24);
        C02520_XD.d("key.keyboard.p", 80, 25);
        C02520_XD.d("key.keyboard.q", 81, 16);
        C02520_XD.d("key.keyboard.r", 82, 19);
        C02520_XD.d("key.keyboard.s", 83, 31);
        C02520_XD.d("key.keyboard.t", 84, 20);
        C02520_XD.d("key.keyboard.u", 85, 22);
        C02520_XD.d("key.keyboard.v", 86, 47);
        C02520_XD.d("key.keyboard.w", 87, 17);
        C02520_XD.d("key.keyboard.x", 88, 45);
        C02520_XD.d("key.keyboard.y", 89, 21);
        C02520_XD.d("key.keyboard.z", 90, 44);
        C02520_XD.d("key.keyboard.f1", 290, 59);
        C02520_XD.d("key.keyboard.f2", 291, 60);
        C02520_XD.d("key.keyboard.f3", 292, 61);
        C02520_XD.d("key.keyboard.f4", 293, 62);
        C02520_XD.d("key.keyboard.f5", 294, 63);
        C02520_XD.d("key.keyboard.f6", 295, 64);
        C02520_XD.d("key.keyboard.f7", 296, 65);
        C02520_XD.d("key.keyboard.f8", 297, 66);
        C02520_XD.d("key.keyboard.f9", 298, 67);
        C02520_XD.d("key.keyboard.f10", 299, 68);
        C02520_XD.d("key.keyboard.f11", 300, 87);
        C02520_XD.d("key.keyboard.f12", 301, 88);
        C02520_XD.d("key.keyboard.f13", 302, 100);
        C02520_XD.d("key.keyboard.f14", 303, 101);
        C02520_XD.d("key.keyboard.f15", 304, 102);
        C02520_XD.d("key.keyboard.f16", 305, 103);
        C02520_XD.d("key.keyboard.f17", 306, 104);
        C02520_XD.d("key.keyboard.f18", 307, 105);
        C02520_XD.d("key.keyboard.f19", 308, 113);
        C02520_XD.r("key.keyboard.f20", 309);
        C02520_XD.r("key.keyboard.f21", 310);
        C02520_XD.r("key.keyboard.f22", 311);
        C02520_XD.r("key.keyboard.f23", 312);
        C02520_XD.r("key.keyboard.f24", 313);
        C02520_XD.r("key.keyboard.f25", 314);
        C02520_XD.d("key.keyboard.num.lock", 282, 69);
        C02520_XD.d("key.keyboard.keypad.0", 320, 82);
        C02520_XD.d("key.keyboard.keypad.1", 321, 79);
        C02520_XD.d("key.keyboard.keypad.2", 322, 80);
        C02520_XD.d("key.keyboard.keypad.3", 323, 81);
        C02520_XD.d("key.keyboard.keypad.4", 324, 75);
        C02520_XD.d("key.keyboard.keypad.5", 325, 76);
        C02520_XD.d("key.keyboard.keypad.6", 326, 77);
        C02520_XD.d("key.keyboard.keypad.7", 327, 71);
        C02520_XD.d("key.keyboard.keypad.8", 328, 72);
        C02520_XD.d("key.keyboard.keypad.9", 329, 73);
        C02520_XD.d("key.keyboard.keypad.add", 334, 78);
        C02520_XD.d("key.keyboard.keypad.decimal", 330, 83);
        C02520_XD.d("key.keyboard.keypad.enter", 335, 156);
        C02520_XD.d("key.keyboard.keypad.equal", 336, 141);
        C02520_XD.d("key.keyboard.keypad.multiply", 332, 55);
        C02520_XD.d("key.keyboard.keypad.divide", 331, 181);
        C02520_XD.d("key.keyboard.keypad.subtract", 333, 74);
        C02520_XD.d("key.keyboard.down", 264, 208);
        C02520_XD.d("key.keyboard.left", 263, 203);
        C02520_XD.d("key.keyboard.right", 262, 205);
        C02520_XD.d("key.keyboard.up", 265, 200);
        C02520_XD.d("key.keyboard.apostrophe", 39, 40);
        C02520_XD.d("key.keyboard.backslash", 92, 43);
        C02520_XD.d("key.keyboard.comma", 44, 51);
        C02520_XD.d("key.keyboard.equal", 61, 13);
        C02520_XD.d("key.keyboard.grave.accent", 96, 41);
        C02520_XD.d("key.keyboard.left.bracket", 91, 26);
        C02520_XD.d("key.keyboard.minus", 45, 12);
        C02520_XD.d("key.keyboard.period", 46, 52);
        C02520_XD.d("key.keyboard.right.bracket", 93, 27);
        C02520_XD.d("key.keyboard.semicolon", 59, 39);
        C02520_XD.d("key.keyboard.slash", 47, 53);
        C02520_XD.d("key.keyboard.space", 32, 57);
        C02520_XD.d("key.keyboard.tab", 258, 15);
        C02520_XD.d("key.keyboard.left.alt", 342, 56);
        C02520_XD.d("key.keyboard.left.control", 341, 29);
        C02520_XD.d("key.keyboard.left.shift", 340, 42);
        C02520_XD.d("key.keyboard.left.win", 343, 219);
        C02520_XD.d("key.keyboard.right.alt", 346, 184);
        C02520_XD.d("key.keyboard.right.control", 345, 157);
        C02520_XD.d("key.keyboard.right.shift", 344, 54);
        C02520_XD.d("key.keyboard.right.win", 347, 220);
        C02520_XD.d("key.keyboard.enter", 257, 28);
        C02520_XD.d("key.keyboard.escape", 256, 1);
        C02520_XD.d("key.keyboard.backspace", 259, 14);
        C02520_XD.d("key.keyboard.delete", 261, 211);
        C02520_XD.d("key.keyboard.end", 269, 207);
        C02520_XD.d("key.keyboard.home", 268, 199);
        C02520_XD.d("key.keyboard.insert", 260, 210);
        C02520_XD.d("key.keyboard.page.down", 267, 209);
        C02520_XD.d("key.keyboard.page.up", 266, 201);
        C02520_XD.d("key.keyboard.caps.lock", 280, 58);
        C02520_XD.r("key.keyboard.pause", 284);
        C02520_XD.d("key.keyboard.scroll.lock", 281, 70);
        C02520_XD.r("key.keyboard.menu", 348);
        C02520_XD.r("key.keyboard.print.screen", 283);
        C02520_XD.r("key.keyboard.world.1", 161);
        C02520_XD.r("key.keyboard.world.2", 162);
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.BiMap
 *  com.google.common.collect.HashBiMap
 */
package net.badlion.a;

import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import java.util.HashMap;
import net.badlion.a.C02746_aBQ;

public abstract class C02565_Xw {
    public static final BiMap<N03455_a, Integer> aOf = HashBiMap.create();
    public static final BiMap<N03455_a, Integer> aOg = HashBiMap.create();
    public static final BiMap<N03455_a, N03455_a> aOh = HashBiMap.create();
    @C02746_aBQ
    public static final HashMap<String, String> KEYNAME_TO_KEYCHAR = new HashMap();

    public abstract int j(N03455_a var1);

    public abstract N03455_a dL(int var1);

    public abstract boolean k(N03455_a var1);

    public abstract String getClipboard();

    public abstract void eH(String var1);

    public abstract boolean l(N03455_a var1);

    public abstract boolean m(N03455_a var1);

    public abstract boolean n(N03455_a var1);

    public abstract boolean dM(int var1);

    public abstract int dN(int var1);

    static {
        KEYNAME_TO_KEYCHAR.put("UNKNOWN", "Unknown");
        KEYNAME_TO_KEYCHAR.put("ESCAPE", "Esc");
        KEYNAME_TO_KEYCHAR.put("1", "1");
        KEYNAME_TO_KEYCHAR.put("2", "2");
        KEYNAME_TO_KEYCHAR.put("3", "3");
        KEYNAME_TO_KEYCHAR.put("4", "4");
        KEYNAME_TO_KEYCHAR.put("5", "5");
        KEYNAME_TO_KEYCHAR.put("6", "6");
        KEYNAME_TO_KEYCHAR.put("7", "7");
        KEYNAME_TO_KEYCHAR.put("8", "8");
        KEYNAME_TO_KEYCHAR.put("9", "9");
        KEYNAME_TO_KEYCHAR.put("0", "0");
        KEYNAME_TO_KEYCHAR.put("MINUS", "-");
        KEYNAME_TO_KEYCHAR.put("EQUALS", "=");
        KEYNAME_TO_KEYCHAR.put("BACK", "Back");
        KEYNAME_TO_KEYCHAR.put("TAB", "Tab");
        KEYNAME_TO_KEYCHAR.put("Q", "Q");
        KEYNAME_TO_KEYCHAR.put("W", "W");
        KEYNAME_TO_KEYCHAR.put("E", "E");
        KEYNAME_TO_KEYCHAR.put("R", "R");
        KEYNAME_TO_KEYCHAR.put("T", "T");
        KEYNAME_TO_KEYCHAR.put("Y", "Y");
        KEYNAME_TO_KEYCHAR.put("U", "U");
        KEYNAME_TO_KEYCHAR.put("I", "I");
        KEYNAME_TO_KEYCHAR.put("O", "O");
        KEYNAME_TO_KEYCHAR.put("P", "P");
        KEYNAME_TO_KEYCHAR.put("LBRACKET", "[");
        KEYNAME_TO_KEYCHAR.put("RBRACKET", "]");
        KEYNAME_TO_KEYCHAR.put("RETURN", "Return");
        KEYNAME_TO_KEYCHAR.put("LCONTROL", "L Control");
        KEYNAME_TO_KEYCHAR.put("A", "A");
        KEYNAME_TO_KEYCHAR.put("S", "S");
        KEYNAME_TO_KEYCHAR.put("D", "D");
        KEYNAME_TO_KEYCHAR.put("F", "F");
        KEYNAME_TO_KEYCHAR.put("G", "G");
        KEYNAME_TO_KEYCHAR.put("H", "H");
        KEYNAME_TO_KEYCHAR.put("J", "J");
        KEYNAME_TO_KEYCHAR.put("K", "K");
        KEYNAME_TO_KEYCHAR.put("L", "L");
        KEYNAME_TO_KEYCHAR.put("SEMICOLON", ";");
        KEYNAME_TO_KEYCHAR.put("APOSTROPHE", "'");
        KEYNAME_TO_KEYCHAR.put("GRAVE", "`");
        KEYNAME_TO_KEYCHAR.put("LSHIFT", "L Shift");
        KEYNAME_TO_KEYCHAR.put("BACKSLASH", "\\");
        KEYNAME_TO_KEYCHAR.put("Z", "Z");
        KEYNAME_TO_KEYCHAR.put("X", "X");
        KEYNAME_TO_KEYCHAR.put("C", "C");
        KEYNAME_TO_KEYCHAR.put("V", "V");
        KEYNAME_TO_KEYCHAR.put("B", "B");
        KEYNAME_TO_KEYCHAR.put("N", "N");
        KEYNAME_TO_KEYCHAR.put("M", "M");
        KEYNAME_TO_KEYCHAR.put("COMMA", ",");
        KEYNAME_TO_KEYCHAR.put("PERIOD", ".");
        KEYNAME_TO_KEYCHAR.put("SLASH", "/");
        KEYNAME_TO_KEYCHAR.put("RSHIFT", "R Shift");
        KEYNAME_TO_KEYCHAR.put("MULTIPLY", "Num *");
        KEYNAME_TO_KEYCHAR.put("LMENU", "L Menu");
        KEYNAME_TO_KEYCHAR.put("SPACE", "Space");
        KEYNAME_TO_KEYCHAR.put("CAPS_LOCK", "Caps");
        KEYNAME_TO_KEYCHAR.put("CAPITAL", "Caps");
        KEYNAME_TO_KEYCHAR.put("F1", "F1");
        KEYNAME_TO_KEYCHAR.put("F2", "F2");
        KEYNAME_TO_KEYCHAR.put("F3", "F3");
        KEYNAME_TO_KEYCHAR.put("F4", "F4");
        KEYNAME_TO_KEYCHAR.put("F5", "F5");
        KEYNAME_TO_KEYCHAR.put("F6", "F6");
        KEYNAME_TO_KEYCHAR.put("F7", "F7");
        KEYNAME_TO_KEYCHAR.put("F8", "F8");
        KEYNAME_TO_KEYCHAR.put("F9", "F9");
        KEYNAME_TO_KEYCHAR.put("F10", "F10");
        KEYNAME_TO_KEYCHAR.put("NUMLOCK", "Num Lock");
        KEYNAME_TO_KEYCHAR.put("SCROLL", "Scroll Lock");
        KEYNAME_TO_KEYCHAR.put("NUMPAD7", "Num 7");
        KEYNAME_TO_KEYCHAR.put("NUMPAD8", "Num 8");
        KEYNAME_TO_KEYCHAR.put("NUMPAD9", "Num 9");
        KEYNAME_TO_KEYCHAR.put("SUBTRACT", "Num -");
        KEYNAME_TO_KEYCHAR.put("NUMPAD4", "Num 4");
        KEYNAME_TO_KEYCHAR.put("NUMPAD5", "Num 5");
        KEYNAME_TO_KEYCHAR.put("NUMPAD6", "Num 6");
        KEYNAME_TO_KEYCHAR.put("ADD", "Num +");
        KEYNAME_TO_KEYCHAR.put("NUMPAD1", "Num 1");
        KEYNAME_TO_KEYCHAR.put("NUMPAD2", "Num 2");
        KEYNAME_TO_KEYCHAR.put("NUMPAD3", "Num 3");
        KEYNAME_TO_KEYCHAR.put("NUMPAD0", "Num 0");
        KEYNAME_TO_KEYCHAR.put("DECIMAL", "Num .");
        KEYNAME_TO_KEYCHAR.put("F11", "F11");
        KEYNAME_TO_KEYCHAR.put("F12", "F12");
        KEYNAME_TO_KEYCHAR.put("F13", "F13");
        KEYNAME_TO_KEYCHAR.put("F14", "F14");
        KEYNAME_TO_KEYCHAR.put("F15", "F15");
        KEYNAME_TO_KEYCHAR.put("F16", "F16");
        KEYNAME_TO_KEYCHAR.put("F17", "F17");
        KEYNAME_TO_KEYCHAR.put("F18", "F18");
        KEYNAME_TO_KEYCHAR.put("KANA", "Kana");
        KEYNAME_TO_KEYCHAR.put("F19", "F19");
        KEYNAME_TO_KEYCHAR.put("CONVERT", "Convert");
        KEYNAME_TO_KEYCHAR.put("NOCONVERT", "No Convert");
        KEYNAME_TO_KEYCHAR.put("YEN", "Yen");
        KEYNAME_TO_KEYCHAR.put("NUMPADEQUALS", "Num =");
        KEYNAME_TO_KEYCHAR.put("CIRCUMFLEX", "Circumflex");
        KEYNAME_TO_KEYCHAR.put("AT", "@");
        KEYNAME_TO_KEYCHAR.put("COLON", ":");
        KEYNAME_TO_KEYCHAR.put("UNDERLINE", "_");
        KEYNAME_TO_KEYCHAR.put("KANJI", "Kanji");
        KEYNAME_TO_KEYCHAR.put("STOP", "Stop");
        KEYNAME_TO_KEYCHAR.put("AX", "AX");
        KEYNAME_TO_KEYCHAR.put("UNLABELED", "Unlabeled");
        KEYNAME_TO_KEYCHAR.put("NUMPADENTER", "Num Enter");
        KEYNAME_TO_KEYCHAR.put("RCONTROL", "R Control");
        KEYNAME_TO_KEYCHAR.put("SECTION", "Section");
        KEYNAME_TO_KEYCHAR.put("NUMPADCOMMA", "Num ,");
        KEYNAME_TO_KEYCHAR.put("DIVIDE", "Num /");
        KEYNAME_TO_KEYCHAR.put("PRINT_SCREEN", "Print Screen");
        KEYNAME_TO_KEYCHAR.put("RMENU", "R Menu");
        KEYNAME_TO_KEYCHAR.put("FUNCTION", "Function");
        KEYNAME_TO_KEYCHAR.put("PAUSE", "Pause");
        KEYNAME_TO_KEYCHAR.put("HOME", "Home");
        KEYNAME_TO_KEYCHAR.put("UP", "Up");
        KEYNAME_TO_KEYCHAR.put("LEFT", "Left");
        KEYNAME_TO_KEYCHAR.put("RIGHT", "Right");
        KEYNAME_TO_KEYCHAR.put("END", "End");
        KEYNAME_TO_KEYCHAR.put("DOWN", "Down");
        KEYNAME_TO_KEYCHAR.put("INSERT", "Insert");
        KEYNAME_TO_KEYCHAR.put("DELETE", "Del");
        KEYNAME_TO_KEYCHAR.put("CLEAR", "Clear");
        KEYNAME_TO_KEYCHAR.put("LWIN", "L Win");
        KEYNAME_TO_KEYCHAR.put("RWIN", "R Win");
        KEYNAME_TO_KEYCHAR.put("APPS", "Apps");
        KEYNAME_TO_KEYCHAR.put("POWER", "Power");
        KEYNAME_TO_KEYCHAR.put("SLEEP", "Sleep");
        KEYNAME_TO_KEYCHAR.put("PAGE_UP", "Page Up");
        KEYNAME_TO_KEYCHAR.put("PAGE_DOWN", "Page Down");
        KEYNAME_TO_KEYCHAR.put("MOUSE LEFT", "Mouse Left");
        KEYNAME_TO_KEYCHAR.put("MOUSE RIGHT", "Mouse Right");
        KEYNAME_TO_KEYCHAR.put("MOUSE MIDDLE", "Mouse Middle");
        KEYNAME_TO_KEYCHAR.put("MOUSE 4", "Mouse 4");
        KEYNAME_TO_KEYCHAR.put("MOUSE 5", "Mouse 5");
        KEYNAME_TO_KEYCHAR.put("MOUSE 6", "Mouse 6");
        KEYNAME_TO_KEYCHAR.put("MOUSE 7", "Mouse 7");
        KEYNAME_TO_KEYCHAR.put("MOUSE 8", "Mouse 8");
        KEYNAME_TO_KEYCHAR.put("unknown", "UNKNOWN");
        KEYNAME_TO_KEYCHAR.put("a", "a");
        KEYNAME_TO_KEYCHAR.put("b", "b");
        KEYNAME_TO_KEYCHAR.put("c", "c");
        KEYNAME_TO_KEYCHAR.put("d", "d");
        KEYNAME_TO_KEYCHAR.put("e", "e");
        KEYNAME_TO_KEYCHAR.put("f", "f");
        KEYNAME_TO_KEYCHAR.put("g", "g");
        KEYNAME_TO_KEYCHAR.put("h", "h");
        KEYNAME_TO_KEYCHAR.put("i", "i");
        KEYNAME_TO_KEYCHAR.put("j", "j");
        KEYNAME_TO_KEYCHAR.put("k", "k");
        KEYNAME_TO_KEYCHAR.put("l", "l");
        KEYNAME_TO_KEYCHAR.put("m", "m");
        KEYNAME_TO_KEYCHAR.put("n", "n");
        KEYNAME_TO_KEYCHAR.put("o", "o");
        KEYNAME_TO_KEYCHAR.put("p", "p");
        KEYNAME_TO_KEYCHAR.put("q", "q");
        KEYNAME_TO_KEYCHAR.put("r", "r");
        KEYNAME_TO_KEYCHAR.put("s", "s");
        KEYNAME_TO_KEYCHAR.put("t", "t");
        KEYNAME_TO_KEYCHAR.put("u", "u");
        KEYNAME_TO_KEYCHAR.put("v", "v");
        KEYNAME_TO_KEYCHAR.put("w", "w");
        KEYNAME_TO_KEYCHAR.put("x", "x");
        KEYNAME_TO_KEYCHAR.put("y", "y");
        KEYNAME_TO_KEYCHAR.put("z", "z");
        KEYNAME_TO_KEYCHAR.put("f1", "F1");
        KEYNAME_TO_KEYCHAR.put("f2", "F2");
        KEYNAME_TO_KEYCHAR.put("f3", "F3");
        KEYNAME_TO_KEYCHAR.put("f4", "F4");
        KEYNAME_TO_KEYCHAR.put("f5", "F5");
        KEYNAME_TO_KEYCHAR.put("f6", "F6");
        KEYNAME_TO_KEYCHAR.put("f7", "F7");
        KEYNAME_TO_KEYCHAR.put("f8", "F8");
        KEYNAME_TO_KEYCHAR.put("f9", "F9");
        KEYNAME_TO_KEYCHAR.put("f10", "F10");
        KEYNAME_TO_KEYCHAR.put("f11", "F11");
        KEYNAME_TO_KEYCHAR.put("f12", "F12");
        KEYNAME_TO_KEYCHAR.put("f13", "F13");
        KEYNAME_TO_KEYCHAR.put("f14", "F14");
        KEYNAME_TO_KEYCHAR.put("f15", "F15");
        KEYNAME_TO_KEYCHAR.put("f16", "F16");
        KEYNAME_TO_KEYCHAR.put("f17", "F17");
        KEYNAME_TO_KEYCHAR.put("f18", "F18");
        KEYNAME_TO_KEYCHAR.put("f19", "F19");
        KEYNAME_TO_KEYCHAR.put("f20", "F20");
        KEYNAME_TO_KEYCHAR.put("f21", "F21");
        KEYNAME_TO_KEYCHAR.put("f22", "F22");
        KEYNAME_TO_KEYCHAR.put("f23", "F23");
        KEYNAME_TO_KEYCHAR.put("f24", "F24");
        KEYNAME_TO_KEYCHAR.put("f25", "F25");
        KEYNAME_TO_KEYCHAR.put("keypad.0", "Num 0");
        KEYNAME_TO_KEYCHAR.put("keypad.1", "Num 1");
        KEYNAME_TO_KEYCHAR.put("keypad.2", "Num 2");
        KEYNAME_TO_KEYCHAR.put("keypad.3", "Num 3");
        KEYNAME_TO_KEYCHAR.put("keypad.4", "Num 4");
        KEYNAME_TO_KEYCHAR.put("keypad.5", "Num 5");
        KEYNAME_TO_KEYCHAR.put("keypad.6", "Num 6");
        KEYNAME_TO_KEYCHAR.put("keypad.7", "Num 7");
        KEYNAME_TO_KEYCHAR.put("keypad.8", "Num 8");
        KEYNAME_TO_KEYCHAR.put("keypad.9", "Num 9");
        KEYNAME_TO_KEYCHAR.put("keypad.add", "Num +");
        KEYNAME_TO_KEYCHAR.put("keypad.decimal", "Num .");
        KEYNAME_TO_KEYCHAR.put("keypad.enter", "Num Enter");
        KEYNAME_TO_KEYCHAR.put("keypad.equal", "Num =");
        KEYNAME_TO_KEYCHAR.put("keypad.multiply", "Num *");
        KEYNAME_TO_KEYCHAR.put("keypad.divide", "Num /");
        KEYNAME_TO_KEYCHAR.put("keypad.subtract", "Num -");
        KEYNAME_TO_KEYCHAR.put("down", "Down");
        KEYNAME_TO_KEYCHAR.put("left", "Left");
        KEYNAME_TO_KEYCHAR.put("right", "Right");
        KEYNAME_TO_KEYCHAR.put("up", "Up");
        KEYNAME_TO_KEYCHAR.put("apostrophe", "'");
        KEYNAME_TO_KEYCHAR.put("backslash", "\\");
        KEYNAME_TO_KEYCHAR.put("comma", ",");
        KEYNAME_TO_KEYCHAR.put("equal", "=");
        KEYNAME_TO_KEYCHAR.put("grave.accent", "`");
        KEYNAME_TO_KEYCHAR.put("left.bracket", "[");
        KEYNAME_TO_KEYCHAR.put("minus", "-");
        KEYNAME_TO_KEYCHAR.put("period", ".");
        KEYNAME_TO_KEYCHAR.put("right.bracket", "]");
        KEYNAME_TO_KEYCHAR.put("semicolon", ";");
        KEYNAME_TO_KEYCHAR.put("slash", "/");
        KEYNAME_TO_KEYCHAR.put("space", "Space");
        KEYNAME_TO_KEYCHAR.put("tab", "Tab");
        KEYNAME_TO_KEYCHAR.put("left.alt", "L Alt");
        KEYNAME_TO_KEYCHAR.put("left.control", "L Control");
        KEYNAME_TO_KEYCHAR.put("left.shift", "L Shift");
        KEYNAME_TO_KEYCHAR.put("left.win", "L Win");
        KEYNAME_TO_KEYCHAR.put("right.alt", "R Alt");
        KEYNAME_TO_KEYCHAR.put("right.control", "R Control");
        KEYNAME_TO_KEYCHAR.put("right.shift", "R Shift");
        KEYNAME_TO_KEYCHAR.put("right.win", "R Win");
        KEYNAME_TO_KEYCHAR.put("enter", "Enter");
        KEYNAME_TO_KEYCHAR.put("escape", "Esc");
        KEYNAME_TO_KEYCHAR.put("backspace", "Backspace");
        KEYNAME_TO_KEYCHAR.put("delete", "Del");
        KEYNAME_TO_KEYCHAR.put("end", "End");
        KEYNAME_TO_KEYCHAR.put("home", "Home");
        KEYNAME_TO_KEYCHAR.put("insert", "Insert");
        KEYNAME_TO_KEYCHAR.put("page.down", "Page Down");
        KEYNAME_TO_KEYCHAR.put("page.up", "Page Up");
        KEYNAME_TO_KEYCHAR.put("caps.lock", "Caps");
        KEYNAME_TO_KEYCHAR.put("pause", "Pause");
        KEYNAME_TO_KEYCHAR.put("scroll.lock", "Scroll Lock");
        KEYNAME_TO_KEYCHAR.put("menu", "Menu");
        KEYNAME_TO_KEYCHAR.put("print.screen", "Print Screen");
        KEYNAME_TO_KEYCHAR.put("world.1", "World 1");
        KEYNAME_TO_KEYCHAR.put("world.2", "World 2");
        KEYNAME_TO_KEYCHAR.put("mouse.left", "MOUSE LEFT");
        KEYNAME_TO_KEYCHAR.put("mouse.right", "MOUSE RIGHT");
        KEYNAME_TO_KEYCHAR.put("mouse.middle", "MOUSE MIDDLE");
        KEYNAME_TO_KEYCHAR.put("mouse.4", "MOUSE 4");
        KEYNAME_TO_KEYCHAR.put("mouse.5", "MOUSE 5");
        KEYNAME_TO_KEYCHAR.put("mouse.6", "MOUSE 6");
        KEYNAME_TO_KEYCHAR.put("mouse.7", "MOUSE 7");
        KEYNAME_TO_KEYCHAR.put("mouse.8", "MOUSE 8");
        aOf.put((Object)N03455_a.KEY_UNKNOWN, (Object)0);
        aOf.put((Object)N03455_a.KEY_ESCAPE, (Object)1);
        aOf.put((Object)N03455_a.KEY_1, (Object)2);
        aOf.put((Object)N03455_a.KEY_2, (Object)3);
        aOf.put((Object)N03455_a.KEY_3, (Object)4);
        aOf.put((Object)N03455_a.KEY_4, (Object)5);
        aOf.put((Object)N03455_a.KEY_5, (Object)6);
        aOf.put((Object)N03455_a.KEY_6, (Object)7);
        aOf.put((Object)N03455_a.KEY_7, (Object)8);
        aOf.put((Object)N03455_a.KEY_8, (Object)9);
        aOf.put((Object)N03455_a.KEY_9, (Object)10);
        aOf.put((Object)N03455_a.KEY_0, (Object)11);
        aOf.put((Object)N03455_a.KEY_MINUS, (Object)12);
        aOf.put((Object)N03455_a.KEY_EQUALS, (Object)13);
        aOf.put((Object)N03455_a.KEY_BACK, (Object)14);
        aOf.put((Object)N03455_a.KEY_TAB, (Object)15);
        aOf.put((Object)N03455_a.KEY_Q, (Object)16);
        aOf.put((Object)N03455_a.KEY_W, (Object)17);
        aOf.put((Object)N03455_a.KEY_E, (Object)18);
        aOf.put((Object)N03455_a.KEY_R, (Object)19);
        aOf.put((Object)N03455_a.KEY_T, (Object)20);
        aOf.put((Object)N03455_a.KEY_Y, (Object)21);
        aOf.put((Object)N03455_a.KEY_U, (Object)22);
        aOf.put((Object)N03455_a.KEY_I, (Object)23);
        aOf.put((Object)N03455_a.KEY_O, (Object)24);
        aOf.put((Object)N03455_a.KEY_P, (Object)25);
        aOf.put((Object)N03455_a.KEY_LBRACKET, (Object)26);
        aOf.put((Object)N03455_a.KEY_RBRACKET, (Object)27);
        aOf.put((Object)N03455_a.KEY_RETURN, (Object)28);
        aOf.put((Object)N03455_a.KEY_LCONTROL, (Object)29);
        aOf.put((Object)N03455_a.KEY_A, (Object)30);
        aOf.put((Object)N03455_a.KEY_S, (Object)31);
        aOf.put((Object)N03455_a.KEY_D, (Object)32);
        aOf.put((Object)N03455_a.KEY_F, (Object)33);
        aOf.put((Object)N03455_a.KEY_G, (Object)34);
        aOf.put((Object)N03455_a.KEY_H, (Object)35);
        aOf.put((Object)N03455_a.KEY_J, (Object)36);
        aOf.put((Object)N03455_a.KEY_K, (Object)37);
        aOf.put((Object)N03455_a.KEY_L, (Object)38);
        aOf.put((Object)N03455_a.KEY_SEMICOLON, (Object)39);
        aOf.put((Object)N03455_a.KEY_APOSTROPHE, (Object)40);
        aOf.put((Object)N03455_a.KEY_GRAVE, (Object)41);
        aOf.put((Object)N03455_a.KEY_LSHIFT, (Object)42);
        aOf.put((Object)N03455_a.KEY_BACKSLASH, (Object)43);
        aOf.put((Object)N03455_a.KEY_Z, (Object)44);
        aOf.put((Object)N03455_a.KEY_X, (Object)45);
        aOf.put((Object)N03455_a.KEY_C, (Object)46);
        aOf.put((Object)N03455_a.KEY_V, (Object)47);
        aOf.put((Object)N03455_a.KEY_B, (Object)48);
        aOf.put((Object)N03455_a.KEY_N, (Object)49);
        aOf.put((Object)N03455_a.KEY_M, (Object)50);
        aOf.put((Object)N03455_a.KEY_COMMA, (Object)51);
        aOf.put((Object)N03455_a.KEY_PERIOD, (Object)52);
        aOf.put((Object)N03455_a.KEY_SLASH, (Object)53);
        aOf.put((Object)N03455_a.KEY_RSHIFT, (Object)54);
        aOf.put((Object)N03455_a.KEY_MULTIPLY, (Object)55);
        aOf.put((Object)N03455_a.KEY_LMENU, (Object)56);
        aOf.put((Object)N03455_a.KEY_SPACE, (Object)57);
        aOf.put((Object)N03455_a.KEY_CAPS_LOCK, (Object)58);
        aOf.put((Object)N03455_a.KEY_F1, (Object)59);
        aOf.put((Object)N03455_a.KEY_F2, (Object)60);
        aOf.put((Object)N03455_a.KEY_F3, (Object)61);
        aOf.put((Object)N03455_a.KEY_F4, (Object)62);
        aOf.put((Object)N03455_a.KEY_F5, (Object)63);
        aOf.put((Object)N03455_a.KEY_F6, (Object)64);
        aOf.put((Object)N03455_a.KEY_F7, (Object)65);
        aOf.put((Object)N03455_a.KEY_F8, (Object)66);
        aOf.put((Object)N03455_a.KEY_F9, (Object)67);
        aOf.put((Object)N03455_a.KEY_F10, (Object)68);
        aOf.put((Object)N03455_a.KEY_NUM_LOCK, (Object)69);
        aOf.put((Object)N03455_a.KEY_SCROLL_LOCK, (Object)70);
        aOf.put((Object)N03455_a.KEY_NUMPAD7, (Object)71);
        aOf.put((Object)N03455_a.KEY_NUMPAD8, (Object)72);
        aOf.put((Object)N03455_a.KEY_NUMPAD9, (Object)73);
        aOf.put((Object)N03455_a.KEY_SUBTRACT, (Object)74);
        aOf.put((Object)N03455_a.KEY_NUMPAD4, (Object)75);
        aOf.put((Object)N03455_a.KEY_NUMPAD5, (Object)76);
        aOf.put((Object)N03455_a.KEY_NUMPAD6, (Object)77);
        aOf.put((Object)N03455_a.KEY_ADD, (Object)78);
        aOf.put((Object)N03455_a.KEY_NUMPAD1, (Object)79);
        aOf.put((Object)N03455_a.KEY_NUMPAD2, (Object)80);
        aOf.put((Object)N03455_a.KEY_NUMPAD3, (Object)81);
        aOf.put((Object)N03455_a.KEY_NUMPAD0, (Object)82);
        aOf.put((Object)N03455_a.KEY_DECIMAL, (Object)83);
        aOf.put((Object)N03455_a.KEY_F11, (Object)87);
        aOf.put((Object)N03455_a.KEY_F12, (Object)88);
        aOf.put((Object)N03455_a.KEY_F13, (Object)100);
        aOf.put((Object)N03455_a.KEY_F14, (Object)101);
        aOf.put((Object)N03455_a.KEY_F15, (Object)102);
        aOf.put((Object)N03455_a.KEY_F16, (Object)103);
        aOf.put((Object)N03455_a.KEY_F17, (Object)104);
        aOf.put((Object)N03455_a.KEY_F18, (Object)105);
        aOf.put((Object)N03455_a.KEY_KANA, (Object)112);
        aOf.put((Object)N03455_a.KEY_F19, (Object)113);
        aOf.put((Object)N03455_a.KEY_CONVERT, (Object)121);
        aOf.put((Object)N03455_a.KEY_NOCONVERT, (Object)123);
        aOf.put((Object)N03455_a.KEY_YEN, (Object)125);
        aOf.put((Object)N03455_a.KEY_NUMPADEQUALS, (Object)141);
        aOf.put((Object)N03455_a.KEY_CIRCUMFLEX, (Object)144);
        aOf.put((Object)N03455_a.KEY_AT, (Object)145);
        aOf.put((Object)N03455_a.KEY_COLON, (Object)146);
        aOf.put((Object)N03455_a.KEY_UNDERLINE, (Object)147);
        aOf.put((Object)N03455_a.KEY_KANJI, (Object)148);
        aOf.put((Object)N03455_a.KEY_STOP, (Object)149);
        aOf.put((Object)N03455_a.KEY_AX, (Object)150);
        aOf.put((Object)N03455_a.KEY_UNLABELED, (Object)151);
        aOf.put((Object)N03455_a.KEY_NUMPADENTER, (Object)156);
        aOf.put((Object)N03455_a.KEY_RCONTROL, (Object)157);
        aOf.put((Object)N03455_a.KEY_SECTION, (Object)167);
        aOf.put((Object)N03455_a.KEY_NUMPADCOMMA, (Object)179);
        aOf.put((Object)N03455_a.KEY_DIVIDE, (Object)181);
        aOf.put((Object)N03455_a.KEY_PRINT_SCREEN, (Object)183);
        aOf.put((Object)N03455_a.KEY_RMENU, (Object)184);
        aOf.put((Object)N03455_a.KEY_FUNCTION, (Object)196);
        aOf.put((Object)N03455_a.KEY_PAUSE, (Object)197);
        aOf.put((Object)N03455_a.KEY_HOME, (Object)199);
        aOf.put((Object)N03455_a.KEY_UP, (Object)200);
        aOf.put((Object)N03455_a.KEY_LEFT, (Object)203);
        aOf.put((Object)N03455_a.KEY_RIGHT, (Object)205);
        aOf.put((Object)N03455_a.KEY_END, (Object)207);
        aOf.put((Object)N03455_a.KEY_DOWN, (Object)208);
        aOf.put((Object)N03455_a.KEY_INSERT, (Object)210);
        aOf.put((Object)N03455_a.KEY_DELETE, (Object)211);
        aOf.put((Object)N03455_a.KEY_CLEAR, (Object)218);
        aOf.put((Object)N03455_a.KEY_LWIN, (Object)219);
        aOf.put((Object)N03455_a.KEY_RWIN, (Object)220);
        aOf.put((Object)N03455_a.KEY_APPS, (Object)221);
        aOf.put((Object)N03455_a.KEY_POWER, (Object)222);
        aOf.put((Object)N03455_a.KEY_SLEEP, (Object)223);
        aOf.put((Object)N03455_a.KEY_PAGE_UP, (Object)201);
        aOf.put((Object)N03455_a.KEY_PAGE_DOWN, (Object)209);
        aOf.put((Object)N03455_a.KEY_MOUSE_LEFT, (Object)-100);
        aOf.put((Object)N03455_a.KEY_MOUSE_RIGHT, (Object)-99);
        aOf.put((Object)N03455_a.KEY_MOUSE_MIDDLE, (Object)-98);
        aOf.put((Object)N03455_a.KEY_MOUSE_4, (Object)-97);
        aOf.put((Object)N03455_a.KEY_MOUSE_5, (Object)-96);
        aOf.put((Object)N03455_a.KEY_MOUSE_6, (Object)-95);
        aOf.put((Object)N03455_a.KEY_MOUSE_7, (Object)-94);
        aOf.put((Object)N03455_a.KEY_MOUSE_8, (Object)-93);
        aOg.put((Object)N03455_a.KEY_UNKNOWN, (Object)0);
        aOg.put((Object)N03455_a.KEY_SPACE, (Object)32);
        aOg.put((Object)N03455_a.KEY_APOSTROPHE, (Object)39);
        aOg.put((Object)N03455_a.KEY_COMMA, (Object)44);
        aOg.put((Object)N03455_a.KEY_MINUS, (Object)45);
        aOg.put((Object)N03455_a.KEY_PERIOD, (Object)46);
        aOg.put((Object)N03455_a.KEY_SLASH, (Object)47);
        aOg.put((Object)N03455_a.KEY_0, (Object)48);
        aOg.put((Object)N03455_a.KEY_1, (Object)49);
        aOg.put((Object)N03455_a.KEY_2, (Object)50);
        aOg.put((Object)N03455_a.KEY_3, (Object)51);
        aOg.put((Object)N03455_a.KEY_4, (Object)52);
        aOg.put((Object)N03455_a.KEY_5, (Object)53);
        aOg.put((Object)N03455_a.KEY_6, (Object)54);
        aOg.put((Object)N03455_a.KEY_7, (Object)55);
        aOg.put((Object)N03455_a.KEY_8, (Object)56);
        aOg.put((Object)N03455_a.KEY_9, (Object)57);
        aOg.put((Object)N03455_a.KEY_SEMICOLON, (Object)59);
        aOg.put((Object)N03455_a.KEY_EQUALS, (Object)61);
        aOg.put((Object)N03455_a.KEY_A, (Object)65);
        aOg.put((Object)N03455_a.KEY_B, (Object)66);
        aOg.put((Object)N03455_a.KEY_C, (Object)67);
        aOg.put((Object)N03455_a.KEY_D, (Object)68);
        aOg.put((Object)N03455_a.KEY_E, (Object)69);
        aOg.put((Object)N03455_a.KEY_F, (Object)70);
        aOg.put((Object)N03455_a.KEY_G, (Object)71);
        aOg.put((Object)N03455_a.KEY_H, (Object)72);
        aOg.put((Object)N03455_a.KEY_I, (Object)73);
        aOg.put((Object)N03455_a.KEY_J, (Object)74);
        aOg.put((Object)N03455_a.KEY_K, (Object)75);
        aOg.put((Object)N03455_a.KEY_L, (Object)76);
        aOg.put((Object)N03455_a.KEY_M, (Object)77);
        aOg.put((Object)N03455_a.KEY_N, (Object)78);
        aOg.put((Object)N03455_a.KEY_O, (Object)79);
        aOg.put((Object)N03455_a.KEY_P, (Object)80);
        aOg.put((Object)N03455_a.KEY_Q, (Object)81);
        aOg.put((Object)N03455_a.KEY_R, (Object)82);
        aOg.put((Object)N03455_a.KEY_S, (Object)83);
        aOg.put((Object)N03455_a.KEY_T, (Object)84);
        aOg.put((Object)N03455_a.KEY_U, (Object)85);
        aOg.put((Object)N03455_a.KEY_V, (Object)86);
        aOg.put((Object)N03455_a.KEY_W, (Object)87);
        aOg.put((Object)N03455_a.KEY_X, (Object)88);
        aOg.put((Object)N03455_a.KEY_Y, (Object)89);
        aOg.put((Object)N03455_a.KEY_Z, (Object)90);
        aOg.put((Object)N03455_a.KEY_LBRACKET, (Object)91);
        aOg.put((Object)N03455_a.KEY_BACKSLASH, (Object)92);
        aOg.put((Object)N03455_a.KEY_RBRACKET, (Object)93);
        aOg.put((Object)N03455_a.KEY_GRAVE, (Object)96);
        aOg.put((Object)N03455_a.KEY_ESCAPE, (Object)256);
        aOg.put((Object)N03455_a.KEY_RETURN, (Object)257);
        aOg.put((Object)N03455_a.KEY_TAB, (Object)258);
        aOg.put((Object)N03455_a.KEY_BACK, (Object)259);
        aOg.put((Object)N03455_a.KEY_INSERT, (Object)260);
        aOg.put((Object)N03455_a.KEY_DELETE, (Object)261);
        aOg.put((Object)N03455_a.KEY_RIGHT, (Object)262);
        aOg.put((Object)N03455_a.KEY_LEFT, (Object)263);
        aOg.put((Object)N03455_a.KEY_DOWN, (Object)264);
        aOg.put((Object)N03455_a.KEY_UP, (Object)265);
        aOg.put((Object)N03455_a.KEY_PAGE_UP, (Object)266);
        aOg.put((Object)N03455_a.KEY_PAGE_DOWN, (Object)267);
        aOg.put((Object)N03455_a.KEY_HOME, (Object)268);
        aOg.put((Object)N03455_a.KEY_END, (Object)269);
        aOg.put((Object)N03455_a.KEY_CAPS_LOCK, (Object)280);
        aOg.put((Object)N03455_a.KEY_SCROLL_LOCK, (Object)281);
        aOg.put((Object)N03455_a.KEY_NUM_LOCK, (Object)282);
        aOg.put((Object)N03455_a.KEY_PRINT_SCREEN, (Object)283);
        aOg.put((Object)N03455_a.KEY_PAUSE, (Object)284);
        aOg.put((Object)N03455_a.KEY_F1, (Object)290);
        aOg.put((Object)N03455_a.KEY_F2, (Object)291);
        aOg.put((Object)N03455_a.KEY_F3, (Object)292);
        aOg.put((Object)N03455_a.KEY_F4, (Object)293);
        aOg.put((Object)N03455_a.KEY_F5, (Object)294);
        aOg.put((Object)N03455_a.KEY_F6, (Object)295);
        aOg.put((Object)N03455_a.KEY_F7, (Object)296);
        aOg.put((Object)N03455_a.KEY_F8, (Object)297);
        aOg.put((Object)N03455_a.KEY_F9, (Object)298);
        aOg.put((Object)N03455_a.KEY_F10, (Object)299);
        aOg.put((Object)N03455_a.KEY_F11, (Object)300);
        aOg.put((Object)N03455_a.KEY_F12, (Object)301);
        aOg.put((Object)N03455_a.KEY_F13, (Object)302);
        aOg.put((Object)N03455_a.KEY_F14, (Object)303);
        aOg.put((Object)N03455_a.KEY_F15, (Object)304);
        aOg.put((Object)N03455_a.KEY_F16, (Object)305);
        aOg.put((Object)N03455_a.KEY_F17, (Object)306);
        aOg.put((Object)N03455_a.KEY_F18, (Object)307);
        aOg.put((Object)N03455_a.KEY_F19, (Object)308);
        aOg.put((Object)N03455_a.KEY_NUMPAD0, (Object)320);
        aOg.put((Object)N03455_a.KEY_NUMPAD1, (Object)321);
        aOg.put((Object)N03455_a.KEY_NUMPAD2, (Object)322);
        aOg.put((Object)N03455_a.KEY_NUMPAD3, (Object)323);
        aOg.put((Object)N03455_a.KEY_NUMPAD4, (Object)324);
        aOg.put((Object)N03455_a.KEY_NUMPAD5, (Object)325);
        aOg.put((Object)N03455_a.KEY_NUMPAD6, (Object)326);
        aOg.put((Object)N03455_a.KEY_NUMPAD7, (Object)327);
        aOg.put((Object)N03455_a.KEY_NUMPAD8, (Object)328);
        aOg.put((Object)N03455_a.KEY_NUMPAD9, (Object)329);
        aOg.put((Object)N03455_a.KEY_DECIMAL, (Object)330);
        aOg.put((Object)N03455_a.KEY_DIVIDE, (Object)331);
        aOg.put((Object)N03455_a.KEY_MULTIPLY, (Object)332);
        aOg.put((Object)N03455_a.KEY_SUBTRACT, (Object)333);
        aOg.put((Object)N03455_a.KEY_ADD, (Object)334);
        aOg.put((Object)N03455_a.KEY_NUMPADENTER, (Object)335);
        aOg.put((Object)N03455_a.KEY_NUMPADEQUALS, (Object)336);
        aOg.put((Object)N03455_a.KEY_LSHIFT, (Object)340);
        aOg.put((Object)N03455_a.KEY_LCONTROL, (Object)341);
        aOg.put((Object)N03455_a.KEY_LALT, (Object)342);
        aOg.put((Object)N03455_a.KEY_LMENU, (Object)343);
        aOg.put((Object)N03455_a.KEY_RSHIFT, (Object)344);
        aOg.put((Object)N03455_a.KEY_RCONTROL, (Object)345);
        aOg.put((Object)N03455_a.KEY_RALT, (Object)346);
        aOg.put((Object)N03455_a.KEY_RMENU, (Object)347);
        aOg.put((Object)N03455_a.KEY_MOUSE_LEFT, (Object)-100);
        aOg.put((Object)N03455_a.KEY_MOUSE_RIGHT, (Object)-99);
        aOg.put((Object)N03455_a.KEY_MOUSE_MIDDLE, (Object)-98);
        aOg.put((Object)N03455_a.KEY_MOUSE_4, (Object)-97);
        aOg.put((Object)N03455_a.KEY_MOUSE_5, (Object)-96);
        aOg.put((Object)N03455_a.KEY_MOUSE_6, (Object)-95);
        aOg.put((Object)N03455_a.KEY_MOUSE_7, (Object)-94);
        aOg.put((Object)N03455_a.KEY_MOUSE_8, (Object)-93);
        aOh.put((Object)N03455_a.KEY_LWIN, (Object)N03455_a.KEY_LMENU);
        aOh.put((Object)N03455_a.KEY_LMENU, (Object)N03455_a.KEY_LALT);
        aOh.put((Object)N03455_a.KEY_RMENU, (Object)N03455_a.KEY_RALT);
    }

    public static enum N03455_a {
        KEY_UNKNOWN,
        KEY_ESCAPE,
        KEY_1,
        KEY_2,
        KEY_3,
        KEY_4,
        KEY_5,
        KEY_6,
        KEY_7,
        KEY_8,
        KEY_9,
        KEY_0,
        KEY_MINUS,
        KEY_EQUALS,
        KEY_BACK,
        KEY_TAB,
        KEY_Q,
        KEY_W,
        KEY_E,
        KEY_R,
        KEY_T,
        KEY_Y,
        KEY_U,
        KEY_I,
        KEY_O,
        KEY_P,
        KEY_LBRACKET,
        KEY_RBRACKET,
        KEY_RETURN,
        KEY_LCONTROL,
        KEY_A,
        KEY_S,
        KEY_D,
        KEY_F,
        KEY_G,
        KEY_H,
        KEY_J,
        KEY_K,
        KEY_L,
        KEY_SEMICOLON,
        KEY_APOSTROPHE,
        KEY_GRAVE,
        KEY_LSHIFT,
        KEY_BACKSLASH,
        KEY_Z,
        KEY_X,
        KEY_C,
        KEY_V,
        KEY_B,
        KEY_N,
        KEY_M,
        KEY_COMMA,
        KEY_PERIOD,
        KEY_SLASH,
        KEY_RSHIFT,
        KEY_MULTIPLY,
        KEY_LALT,
        KEY_LMENU,
        KEY_SPACE,
        KEY_CAPS_LOCK,
        KEY_F1,
        KEY_F2,
        KEY_F3,
        KEY_F4,
        KEY_F5,
        KEY_F6,
        KEY_F7,
        KEY_F8,
        KEY_F9,
        KEY_F10,
        KEY_NUM_LOCK,
        KEY_SCROLL_LOCK,
        KEY_NUMPAD7,
        KEY_NUMPAD8,
        KEY_NUMPAD9,
        KEY_SUBTRACT,
        KEY_NUMPAD4,
        KEY_NUMPAD5,
        KEY_NUMPAD6,
        KEY_ADD,
        KEY_NUMPAD1,
        KEY_NUMPAD2,
        KEY_NUMPAD3,
        KEY_NUMPAD0,
        KEY_DECIMAL,
        KEY_F11,
        KEY_F12,
        KEY_F13,
        KEY_F14,
        KEY_F15,
        KEY_F16,
        KEY_F17,
        KEY_F18,
        KEY_KANA,
        KEY_F19,
        KEY_CONVERT,
        KEY_NOCONVERT,
        KEY_YEN,
        KEY_NUMPADEQUALS,
        KEY_CIRCUMFLEX,
        KEY_AT,
        KEY_COLON,
        KEY_UNDERLINE,
        KEY_KANJI,
        KEY_STOP,
        KEY_AX,
        KEY_UNLABELED,
        KEY_NUMPADENTER,
        KEY_RCONTROL,
        KEY_SECTION,
        KEY_NUMPADCOMMA,
        KEY_DIVIDE,
        KEY_PRINT_SCREEN,
        KEY_RALT,
        KEY_RMENU,
        KEY_FUNCTION,
        KEY_PAUSE,
        KEY_HOME,
        KEY_UP,
        KEY_LEFT,
        KEY_RIGHT,
        KEY_END,
        KEY_DOWN,
        KEY_INSERT,
        KEY_DELETE,
        KEY_CLEAR,
        KEY_LWIN,
        KEY_RWIN,
        KEY_APPS,
        KEY_POWER,
        KEY_SLEEP,
        KEY_PAGE_UP,
        KEY_PAGE_DOWN,
        KEY_MOUSE_LEFT,
        KEY_MOUSE_RIGHT,
        KEY_MOUSE_MIDDLE,
        KEY_MOUSE_4,
        KEY_MOUSE_5,
        KEY_MOUSE_6,
        KEY_MOUSE_7,
        KEY_MOUSE_8;

    }
}


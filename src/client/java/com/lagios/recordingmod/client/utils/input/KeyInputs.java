package com.lagios.recordingmod.client.utils.input;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.KeyMapping.Category;

import java.util.HashMap;
import java.util.Map;

public class KeyInputs {

    private final String translationKey;
    private final Category category;
    private final Map<String, KeyMapping> cache = new HashMap<>();

    public KeyInputs(String translationKey, Category category) {
        this.translationKey = translationKey;
        this.category = category;
    }

    private KeyMapping reg(String name, int code) {
        return cache.computeIfAbsent(name, k ->
            KeyBindingHelper.registerKeyBinding(new KeyMapping(
                translationKey + "." + k,
                InputConstants.Type.KEYSYM,
                code,
                category
            ))
        );
    }

    public KeyMapping saveState() { return reg("save_state", InputConstants.KEY_Y); }
    public KeyMapping reloadState() { return reg("reload_state", InputConstants.KEY_P); }

    // letters
    public KeyMapping a() { return reg("a", InputConstants.KEY_A); }
    public KeyMapping b() { return reg("b", InputConstants.KEY_B); }
    public KeyMapping c() { return reg("c", InputConstants.KEY_C); }
    public KeyMapping d() { return reg("d", InputConstants.KEY_D); }
    public KeyMapping e() { return reg("e", InputConstants.KEY_E); }
    public KeyMapping f() { return reg("f", InputConstants.KEY_F); }
    public KeyMapping g() { return reg("g", InputConstants.KEY_G); }
    public KeyMapping h() { return reg("h", InputConstants.KEY_H); }
    public KeyMapping i() { return reg("i", InputConstants.KEY_I); }
    public KeyMapping j() { return reg("j", InputConstants.KEY_J); }
    public KeyMapping k() { return reg("k", InputConstants.KEY_K); }
    public KeyMapping l() { return reg("l", InputConstants.KEY_L); }
    public KeyMapping m() { return reg("m", InputConstants.KEY_M); }
    public KeyMapping n() { return reg("n", InputConstants.KEY_N); }
    public KeyMapping o() { return reg("o", InputConstants.KEY_O); }
    public KeyMapping p() { return reg("p", InputConstants.KEY_P); }
    public KeyMapping q() { return reg("q", InputConstants.KEY_Q); }
    public KeyMapping r() { return reg("r", InputConstants.KEY_R); }
    public KeyMapping s() { return reg("s", InputConstants.KEY_S); }
    public KeyMapping t() { return reg("t", InputConstants.KEY_T); }
    public KeyMapping u() { return reg("u", InputConstants.KEY_U); }
    public KeyMapping v() { return reg("v", InputConstants.KEY_V); }
    public KeyMapping w() { return reg("w", InputConstants.KEY_W); }
    public KeyMapping x() { return reg("x", InputConstants.KEY_X); }
    public KeyMapping y() { return reg("y", InputConstants.KEY_Y); }
    public KeyMapping z() { return reg("z", InputConstants.KEY_Z); }

    // digits
    public KeyMapping num0() { return reg("0", InputConstants.KEY_0); }
    public KeyMapping num1() { return reg("1", InputConstants.KEY_1); }
    public KeyMapping num2() { return reg("2", InputConstants.KEY_2); }
    public KeyMapping num3() { return reg("3", InputConstants.KEY_3); }
    public KeyMapping num4() { return reg("4", InputConstants.KEY_4); }
    public KeyMapping num5() { return reg("5", InputConstants.KEY_5); }
    public KeyMapping num6() { return reg("6", InputConstants.KEY_6); }
    public KeyMapping num7() { return reg("7", InputConstants.KEY_7); }
    public KeyMapping num8() { return reg("8", InputConstants.KEY_8); }
    public KeyMapping num9() { return reg("9", InputConstants.KEY_9); }

    // function keys
    public KeyMapping f1()  { return reg("f1",  InputConstants.KEY_F1); }
    public KeyMapping f2()  { return reg("f2",  InputConstants.KEY_F2); }
    public KeyMapping f3()  { return reg("f3",  InputConstants.KEY_F3); }
    public KeyMapping f4()  { return reg("f4",  InputConstants.KEY_F4); }
    public KeyMapping f5()  { return reg("f5",  InputConstants.KEY_F5); }
    public KeyMapping f6()  { return reg("f6",  InputConstants.KEY_F6); }
    public KeyMapping f7()  { return reg("f7",  InputConstants.KEY_F7); }
    public KeyMapping f8()  { return reg("f8",  InputConstants.KEY_F8); }
    public KeyMapping f9()  { return reg("f9",  InputConstants.KEY_F9); }
    public KeyMapping f10() { return reg("f10", InputConstants.KEY_F10); }
    public KeyMapping f11() { return reg("f11", InputConstants.KEY_F11); }
    public KeyMapping f12() { return reg("f12", InputConstants.KEY_F12); }

    // arrows
    public KeyMapping up()    { return reg("up",    InputConstants.KEY_UP); }
    public KeyMapping down()  { return reg("down",  InputConstants.KEY_DOWN); }
    public KeyMapping left()  { return reg("left",  InputConstants.KEY_LEFT); }
    public KeyMapping right() { return reg("right", InputConstants.KEY_RIGHT); }

    // common named keys
    public KeyMapping space()     { return reg("space",     InputConstants.KEY_SPACE); }
    public KeyMapping enter()     { return reg("enter",     InputConstants.KEY_RETURN); }
    public KeyMapping escape()    { return reg("escape",    InputConstants.KEY_ESCAPE); }
    public KeyMapping tab()       { return reg("tab",       InputConstants.KEY_TAB); }
    public KeyMapping backspace() { return reg("backspace", InputConstants.KEY_BACKSPACE); }
    public KeyMapping del()       { return reg("delete",    InputConstants.KEY_DELETE); }
    public KeyMapping insert()    { return reg("insert",    InputConstants.KEY_INSERT); }
    public KeyMapping home()      { return reg("home",      InputConstants.KEY_HOME); }
    public KeyMapping end()       { return reg("end",       InputConstants.KEY_END); }
    public KeyMapping pageUp()    { return reg("pageup",    InputConstants.KEY_PAGEUP); }
    public KeyMapping pageDown()  { return reg("pagedown",  InputConstants.KEY_PAGEDOWN); }
    public KeyMapping leftShift()   { return reg("left_shift",   InputConstants.KEY_LSHIFT); }
    public KeyMapping rightShift()  { return reg("right_shift",  InputConstants.KEY_RSHIFT); }
    public KeyMapping leftControl() { return reg("left_control", InputConstants.KEY_LCONTROL); }
    public KeyMapping rightControl(){ return reg("right_control",InputConstants.KEY_RCONTROL); }
    public KeyMapping leftAlt()     { return reg("left_alt",     InputConstants.KEY_LALT); }
    public KeyMapping rightAlt()    { return reg("right_alt",    InputConstants.KEY_RALT); }

    // punctuation
    public KeyMapping apostrophe() { return reg("apostrophe", InputConstants.KEY_APOSTROPHE); }
    public KeyMapping comma()      { return reg("comma",      InputConstants.KEY_COMMA); }
    public KeyMapping period()     { return reg("period",     InputConstants.KEY_PERIOD); }
    public KeyMapping semicolon()  { return reg("semicolon",  InputConstants.KEY_SEMICOLON); }
    public KeyMapping slash()      { return reg("slash",      InputConstants.KEY_SLASH); }
    public KeyMapping backslash()  { return reg("backslash",  InputConstants.KEY_BACKSLASH); }
    public KeyMapping minus()      { return reg("minus",      InputConstants.KEY_MINUS); }
    public KeyMapping equals()     { return reg("equals",     InputConstants.KEY_EQUALS); }
    public KeyMapping grave()      { return reg("grave",      InputConstants.KEY_GRAVE); }
    public KeyMapping lBracket()   { return reg("lbracket",   InputConstants.KEY_LBRACKET); }
    public KeyMapping rBracket()   { return reg("rbracket",   InputConstants.KEY_RBRACKET); }
}
package com.jieli.jl_rcsp.model.device;

import D0.c;
import android.graphics.Color;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class LightControlInfo {
    public static final int LIGHT_MODE_COLOURFUL = 0;
    public static final int LIGHT_MODE_SCENE = 2;
    public static final int LIGHT_MODE_TWINKLE = 1;
    public static final int SCENE_MODE_BEAUTIFUL_SUNSET = 10;
    public static final int SCENE_MODE_BLUE_BREATHING = 8;
    public static final int SCENE_MODE_CANDLELIGHT = 2;
    public static final int SCENE_MODE_COLORFUL_BREATHING = 5;
    public static final int SCENE_MODE_GREEN_BREATHING = 7;
    public static final int SCENE_MODE_GREEN_MOOD = 9;
    public static final int SCENE_MODE_HEARTBEAT = 1;
    public static final int SCENE_MODE_MUSIC_RHYTHM = 11;
    public static final int SCENE_MODE_NIGHT_LIGHT = 3;
    public static final int SCENE_MODE_RAINBOW = 0;
    public static final int SCENE_MODE_RED_BREATHING = 6;
    public static final int SCENE_MODE_STAGE = 4;
    public static final int STATE_OFF = 0;
    public static final int STATE_ON = 1;
    public static final int STATE_SETTING = 2;
    public static final int TWINKLE_FREQ_BREATHE = 2;
    public static final int TWINKLE_FREQ_FAST = 0;
    public static final int TWINKLE_FREQ_MUSIC = 3;
    public static final int TWINKLE_FREQ_SLOW = 1;
    public static final int TWINKLE_MODE_BLUE = 6;
    public static final int TWINKLE_MODE_COLORFUL = 0;
    public static final int TWINKLE_MODE_CYAN = 5;
    public static final int TWINKLE_MODE_GREEN = 4;
    public static final int TWINKLE_MODE_ORANGE = 2;
    public static final int TWINKLE_MODE_PURPLE = 7;
    public static final int TWINKLE_MODE_RED = 1;
    public static final int TWINKLE_MODE_YELLOW = 3;
    private int color;
    private int hue;
    private int lightMode;
    private int luminance;
    private int saturation;
    private int sceneMode;
    private int switchState;
    private int twinkleFreq;
    private int twinkleMode;

    public int getColor() {
        return this.color;
    }

    public int getHue() {
        return this.hue;
    }

    public int getLightMode() {
        return this.lightMode;
    }

    public int getLuminance() {
        return this.luminance;
    }

    public int getSaturation() {
        return this.saturation;
    }

    public int getSceneMode() {
        return this.sceneMode;
    }

    public int getSwitchState() {
        return this.switchState;
    }

    public int getTwinkleFreq() {
        return this.twinkleFreq;
    }

    public int getTwinkleMode() {
        return this.twinkleMode;
    }

    public LightControlInfo setColor(int i3) {
        this.color = i3;
        return this;
    }

    public LightControlInfo setHue(int i3) {
        this.hue = i3;
        return this;
    }

    public LightControlInfo setLightMode(int i3) {
        this.lightMode = i3;
        return this;
    }

    public LightControlInfo setLuminance(int i3) {
        this.luminance = i3;
        return this;
    }

    public LightControlInfo setSaturation(int i3) {
        this.saturation = i3;
        return this;
    }

    public LightControlInfo setSceneMode(int i3) {
        this.sceneMode = i3;
        return this;
    }

    public LightControlInfo setSwitchState(int i3) {
        this.switchState = i3;
        return this;
    }

    public LightControlInfo setTwinkleFreq(int i3) {
        this.twinkleFreq = i3;
        return this;
    }

    public LightControlInfo setTwinkleMode(int i3) {
        this.twinkleMode = i3;
        return this;
    }

    public byte[] toByteArray() {
        int i3 = this.switchState | (this.lightMode << 2);
        byte[] bArrInt2byte2 = CHexConver.int2byte2(this.hue);
        byte[] bArr = {CHexConver.intToByte(i3), CHexConver.intToByte(Color.red(this.color)), CHexConver.intToByte(Color.green(this.color)), CHexConver.intToByte(Color.blue(this.color)), CHexConver.intToByte(this.twinkleMode), CHexConver.intToByte(this.twinkleFreq), CHexConver.intToByte(this.sceneMode), 0, 0, CHexConver.intToByte(this.saturation), CHexConver.intToByte(this.luminance)};
        System.arraycopy(bArrInt2byte2, 0, bArr, 7, bArrInt2byte2.length);
        return bArr;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("LightControlInfo{switchState=");
        sb2.append(this.switchState);
        sb2.append(", lightMode=");
        sb2.append(this.lightMode);
        sb2.append(", color=");
        sb2.append(this.color);
        sb2.append(", twinkleMode=");
        sb2.append(this.twinkleMode);
        sb2.append(", twinkleFreq=");
        sb2.append(this.twinkleFreq);
        sb2.append(", hue=");
        sb2.append(this.hue);
        sb2.append(", saturation=");
        sb2.append(this.saturation);
        sb2.append(", luminance=");
        return c.m(sb2, this.luminance, '}');
    }
}

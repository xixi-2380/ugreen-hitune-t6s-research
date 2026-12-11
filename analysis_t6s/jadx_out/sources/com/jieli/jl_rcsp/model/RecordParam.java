package com.jieli.jl_rcsp.model;

import D0.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class RecordParam {
    public static final int SAMPLE_RATE_16K = 16;
    public static final int SAMPLE_RATE_8K = 8;
    public static final int VAD_WAY_DEVICE = 0;
    public static final int VAD_WAY_SDK = 1;
    public static final int VOICE_TYPE_OPUS = 2;
    public static final int VOICE_TYPE_PCM = 0;
    public static final int VOICE_TYPE_SPEEX = 1;
    private final int sampleRate;
    private final int vadWay;
    private final int voiceType;

    public RecordParam(int i3, int i10, int i11) {
        this.voiceType = i3;
        this.sampleRate = i10;
        this.vadWay = i11;
    }

    public int getSampleRate() {
        return this.sampleRate;
    }

    public int getVadWay() {
        return this.vadWay;
    }

    public int getVoiceType() {
        return this.voiceType;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("RecordParam{voiceType=");
        sb2.append(this.voiceType);
        sb2.append(", sampleRate=");
        sb2.append(this.sampleRate);
        sb2.append(", vadWay=");
        return c.m(sb2, this.vadWay, '}');
    }
}

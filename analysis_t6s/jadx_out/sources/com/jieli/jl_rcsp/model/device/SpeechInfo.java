package com.jieli.jl_rcsp.model.device;

import D0.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class SpeechInfo {
    private int audioFormat;
    private int channel;
    private int haveVad;
    private int sampleRate;

    public int getAudioFormat() {
        return this.audioFormat;
    }

    public int getChannel() {
        return this.channel;
    }

    public int getHaveVad() {
        return this.haveVad;
    }

    public int getSampleRate() {
        return this.sampleRate;
    }

    public void setAudioFormat(int i3) {
        this.audioFormat = i3;
    }

    public void setChannel(int i3) {
        this.channel = i3;
    }

    public void setHaveVad(int i3) {
        this.haveVad = i3;
    }

    public void setSampleRate(int i3) {
        this.sampleRate = i3;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("SpeechInfo{haveVad=");
        sb2.append(this.haveVad);
        sb2.append(", channel=");
        sb2.append(this.channel);
        sb2.append(", sampleRate=");
        sb2.append(this.sampleRate);
        sb2.append(", audioFormat=");
        return c.m(sb2, this.audioFormat, '}');
    }
}

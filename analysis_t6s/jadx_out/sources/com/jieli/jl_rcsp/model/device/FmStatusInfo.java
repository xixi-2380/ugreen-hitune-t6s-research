package com.jieli.jl_rcsp.model.device;

import D0.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class FmStatusInfo {
    private int channel;
    private float freq;
    private boolean isPlay;
    private int mode;

    public FmStatusInfo() {
    }

    public int getChannel() {
        return this.channel;
    }

    public float getFreq() {
        return this.freq;
    }

    public int getMode() {
        return this.mode;
    }

    public boolean isPlay() {
        return this.isPlay;
    }

    public void setChannel(int i3) {
        this.channel = i3;
    }

    public void setFreq(float f10) {
        this.freq = f10;
    }

    public void setMode(int i3) {
        this.mode = i3;
    }

    public void setPlay(boolean z10) {
        this.isPlay = z10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("FmStatusInfo{isPlay=");
        sb2.append(this.isPlay);
        sb2.append(", channel=");
        sb2.append(this.channel);
        sb2.append(", freq=");
        sb2.append(this.freq);
        sb2.append(", mode=");
        return c.m(sb2, this.mode, '}');
    }

    public FmStatusInfo(boolean z10, int i3, float f10, int i10) {
        setMode(i10);
        setChannel(i3);
        setFreq(f10);
        setPlay(z10);
    }
}

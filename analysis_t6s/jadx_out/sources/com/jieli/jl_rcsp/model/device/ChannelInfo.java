package com.jieli.jl_rcsp.model.device;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ChannelInfo {
    private float freq;
    private int index;

    public ChannelInfo() {
    }

    public float getFreq() {
        return this.freq;
    }

    public int getIndex() {
        return this.index;
    }

    public void setFreq(float f10) {
        this.freq = f10;
    }

    public void setIndex(int i3) {
        this.index = i3;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ChannelInfo{index=");
        sb2.append(this.index);
        sb2.append(", freq=");
        return d1.q(sb2, this.freq, '}');
    }

    public ChannelInfo(int i3, float f10) {
        setIndex(i3);
        setFreq(f10);
    }
}

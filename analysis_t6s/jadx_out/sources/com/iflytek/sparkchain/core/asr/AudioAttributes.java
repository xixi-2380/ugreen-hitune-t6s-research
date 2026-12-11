package com.iflytek.sparkchain.core.asr;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class AudioAttributes {
    private int sampleRate = 16000;
    private String encoding = "raw";
    private int channels = 1;
    private int bitdepth = 16;
    private int frameSize = 0;

    public int getBitdepth() {
        return this.bitdepth;
    }

    public int getChannels() {
        return this.channels;
    }

    public String getEncoding() {
        return this.encoding;
    }

    public int getFrameSize() {
        return this.frameSize;
    }

    public int getSampleRate() {
        return this.sampleRate;
    }

    public void setBitdepth(int i3) {
        this.bitdepth = i3;
    }

    public void setChannels(int i3) {
        this.channels = i3;
    }

    public void setEncoding(String str) {
        this.encoding = str;
    }

    public void setFrameSize(int i3) {
        this.frameSize = i3;
    }

    public void setSampleRate(int i3) {
        this.sampleRate = i3;
    }
}

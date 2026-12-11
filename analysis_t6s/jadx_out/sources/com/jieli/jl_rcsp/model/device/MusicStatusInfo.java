package com.jieli.jl_rcsp.model.device;

import D0.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class MusicStatusInfo {
    private int currentDev;
    private int currentTime;
    private boolean isPlay;
    private int totalTime;

    public MusicStatusInfo() {
    }

    public int getCurrentDev() {
        return this.currentDev;
    }

    public int getCurrentTime() {
        return this.currentTime;
    }

    public int getTotalTime() {
        return this.totalTime;
    }

    public boolean isPlay() {
        return this.isPlay;
    }

    public void setCurrentDev(int i3) {
        this.currentDev = i3;
    }

    public void setCurrentTime(int i3) {
        this.currentTime = i3;
    }

    public void setPlay(boolean z10) {
        this.isPlay = z10;
    }

    public void setTotalTime(int i3) {
        this.totalTime = i3;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("MusicStatusInfo{isPlay=");
        sb2.append(this.isPlay);
        sb2.append(", currentTime=");
        sb2.append(this.currentTime);
        sb2.append(", totalTime=");
        sb2.append(this.totalTime);
        sb2.append(", currentDev=");
        return c.m(sb2, this.currentDev, '}');
    }

    public MusicStatusInfo(boolean z10, int i3, int i10, int i11) {
        setPlay(z10);
        setCurrentTime(i3);
        setTotalTime(i10);
        setCurrentDev(i11);
    }
}

package com.jieli.jl_rcsp.model.device;

import D0.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class PlayModeInfo {
    private int playMode;

    public PlayModeInfo(int i3) {
        setPlayMode(i3);
    }

    public int getPlayMode() {
        return this.playMode;
    }

    public void setPlayMode(int i3) {
        this.playMode = i3;
    }

    public String toString() {
        return c.m(new StringBuilder("PlayModeInfo{playMode="), this.playMode, '}');
    }
}

package com.jieli.jl_rcsp.model.device;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class WatchSettingInfo {
    private int mask;

    public WatchSettingInfo(int i3) {
        this.mask = i3;
    }

    public boolean isSupport(int i3) {
        return ((this.mask >> i3) & 1) == 1;
    }

    public void setMask(int i3) {
        this.mask = i3;
    }
}

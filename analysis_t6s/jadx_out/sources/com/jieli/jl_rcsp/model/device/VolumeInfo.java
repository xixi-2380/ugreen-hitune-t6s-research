package com.jieli.jl_rcsp.model.device;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class VolumeInfo {
    private int maxVol;
    private boolean supportVolumeSync;
    private int volume;

    public VolumeInfo() {
        this(0, 0);
    }

    public int getMaxVol() {
        return this.maxVol;
    }

    public int getVolume() {
        return this.volume;
    }

    public boolean isSupportVolumeSync() {
        return this.supportVolumeSync;
    }

    public void setMaxVol(int i3) {
        this.maxVol = i3;
    }

    public void setSupportVolumeSync(boolean z10) {
        this.supportVolumeSync = z10;
    }

    public void setVolume(int i3) {
        this.volume = i3;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("VolumeInfo{maxVol=");
        sb2.append(this.maxVol);
        sb2.append(", volume=");
        sb2.append(this.volume);
        sb2.append(", supportVolumeSync=");
        return d1.u(sb2, this.supportVolumeSync, '}');
    }

    public VolumeInfo(int i3) {
        this(0, i3);
    }

    public VolumeInfo(int i3, int i10) {
        this.supportVolumeSync = false;
        setMaxVol(i3);
        setVolume(i10);
    }

    public VolumeInfo(int i3, int i10, boolean z10) {
        this.supportVolumeSync = false;
        setMaxVol(i3);
        setVolume(i10);
        setSupportVolumeSync(z10);
    }
}

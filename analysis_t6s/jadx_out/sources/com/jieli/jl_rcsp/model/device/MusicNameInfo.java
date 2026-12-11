package com.jieli.jl_rcsp.model.device;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class MusicNameInfo {
    private int cluster;
    private String name;

    public MusicNameInfo() {
    }

    public int getCluster() {
        return this.cluster;
    }

    public String getName() {
        return this.name;
    }

    public void setCluster(int i3) {
        this.cluster = i3;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("MusicNameInfo{cluster=");
        sb2.append(this.cluster);
        sb2.append(", name='");
        return d1.p(this.name, "'}", sb2);
    }

    public MusicNameInfo(int i3, String str) {
        setCluster(i3);
        setName(str);
    }
}

package com.jieli.jl_filebrowse.bean;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class FileChangeInfo {
    private final int cluster;
    private final int devHandle;
    private final String filePath;
    private final int op;

    public FileChangeInfo(int i3, int i10, int i11, String str) {
        this.devHandle = i3;
        this.op = i10;
        this.cluster = i11;
        this.filePath = str;
    }

    public int getCluster() {
        return this.cluster;
    }

    public final int getDevHandle() {
        return this.devHandle;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public int getOp() {
        return this.op;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("FileChangeInfo{devHandle=");
        sb2.append(this.devHandle);
        sb2.append(", op=");
        sb2.append(this.op);
        sb2.append(", cluster=");
        sb2.append(this.cluster);
        sb2.append(", filePath='");
        return d1.p(this.filePath, "'}", sb2);
    }
}

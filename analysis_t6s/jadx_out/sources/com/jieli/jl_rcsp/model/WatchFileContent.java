package com.jieli.jl_rcsp.model;

import D0.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class WatchFileContent {
    private final short crc;
    private final long fileSize;

    public WatchFileContent(long j, short s10) {
        this.fileSize = j;
        this.crc = s10;
    }

    public short getCrc() {
        return this.crc;
    }

    public long getFileSize() {
        return this.fileSize;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("WatchFileContent{fileSize=");
        sb2.append(this.fileSize);
        sb2.append(", crc=");
        return c.m(sb2, this.crc, '}');
    }
}

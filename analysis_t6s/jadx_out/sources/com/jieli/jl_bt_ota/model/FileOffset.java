package com.jieli.jl_bt_ota.model;

import D0.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class FileOffset {
    private final int len;
    private final int offset;

    public FileOffset(int i3, int i10) {
        this.offset = i3;
        this.len = i10;
    }

    public int getLen() {
        return this.len;
    }

    public int getOffset() {
        return this.offset;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("FileOffset{offset=");
        sb2.append(this.offset);
        sb2.append(", len=");
        return c.m(sb2, this.len, '}');
    }
}

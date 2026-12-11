package com.jieli.jl_rcsp.model;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class HealthDataQuery {
    private final int mask;
    private final byte[] param;
    private final int version;

    public HealthDataQuery(int i3, int i10, byte[] bArr) {
        this.version = i3;
        this.mask = i10;
        this.param = bArr;
    }

    public int getMask() {
        return this.mask;
    }

    public byte[] getParam() {
        return this.param;
    }

    public int getVersion() {
        return this.version;
    }

    public String toString() {
        return "HealthDataQuery{version=" + this.version + ", mask=" + this.mask + ", param=" + Arrays.toString(this.param) + '}';
    }
}

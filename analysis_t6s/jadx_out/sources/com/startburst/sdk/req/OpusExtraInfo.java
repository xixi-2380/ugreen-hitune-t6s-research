package com.startburst.sdk.req;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class OpusExtraInfo {
    private boolean decodeOpus;
    private int opusInputPackageSize;
    private int opusOutputPackageSize;

    public int getOpusInputPackageSize() {
        return this.opusInputPackageSize;
    }

    public int getOpusOutputPackageSize() {
        return this.opusOutputPackageSize;
    }

    public boolean isDecodeOpus() {
        return this.decodeOpus;
    }

    public void setDecodeOpus(boolean z10) {
        this.decodeOpus = z10;
    }

    public void setOpusInputPackageSize(int i3) {
        this.opusInputPackageSize = i3;
    }

    public void setOpusOutputPackageSize(int i3) {
        this.opusOutputPackageSize = i3;
    }
}

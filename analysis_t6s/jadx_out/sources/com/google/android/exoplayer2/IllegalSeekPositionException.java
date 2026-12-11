package com.google.android.exoplayer2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class IllegalSeekPositionException extends IllegalStateException {
    public final long positionMs;
    public final i0 timeline;
    public final int windowIndex;

    public IllegalSeekPositionException(i0 i0Var, int i3, long j) {
        this.timeline = i0Var;
        this.windowIndex = i3;
        this.positionMs = j;
    }
}

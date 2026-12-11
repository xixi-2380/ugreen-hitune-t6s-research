package androidx.media3.common;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class IllegalSeekPositionException extends IllegalStateException {
    public final long positionMs;
    public final c timeline;
    public final int windowIndex;

    public IllegalSeekPositionException(c cVar, int i3, long j) {
        this.timeline = cVar;
        this.windowIndex = i3;
        this.positionMs = j;
    }
}

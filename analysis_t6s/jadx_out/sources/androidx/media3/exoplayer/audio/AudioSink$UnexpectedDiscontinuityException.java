package androidx.media3.exoplayer.audio;

import androidx.compose.foundation.text.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class AudioSink$UnexpectedDiscontinuityException extends Exception {
    public final long actualPresentationTimeUs;
    public final long expectedPresentationTimeUs;

    /* JADX WARN: Illegal instructions before constructor call */
    public AudioSink$UnexpectedDiscontinuityException(long j, long j2) {
        StringBuilder sbV = o.v(j2, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
        sbV.append(j);
        super(sbV.toString());
        this.actualPresentationTimeUs = j;
        this.expectedPresentationTimeUs = j2;
    }
}

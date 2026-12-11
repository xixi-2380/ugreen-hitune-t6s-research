package androidx.media3.exoplayer.audio;

import androidx.media3.common.a;
import androidx.media3.common.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class AudioSink$InitializationException extends Exception {
    public final int audioTrackState;
    public final a format;
    public final boolean isRecoverable;

    /* JADX WARN: Illegal instructions before constructor call */
    public AudioSink$InitializationException(int i3, int i10, int i11, int i12, int i13, a aVar, boolean z10, Exception exc) {
        StringBuilder sbL = d.l(i3, i10, "AudioTrack init failed ", " Config(", ", ");
        d.B(sbL, i11, ", ", i12, ", ");
        sbL.append(i13);
        sbL.append(") ");
        sbL.append(aVar);
        sbL.append(z10 ? " (recoverable)" : "");
        this(sbL.toString(), i3, aVar, z10, exc);
    }

    public AudioSink$InitializationException(String str, int i3, a aVar, boolean z10, Throwable th) {
        super(str, th);
        this.audioTrackState = i3;
        this.isRecoverable = z10;
        this.format = aVar;
    }
}

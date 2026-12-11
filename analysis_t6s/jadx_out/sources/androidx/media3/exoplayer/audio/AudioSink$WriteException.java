package androidx.media3.exoplayer.audio;

import androidx.media3.common.a;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class AudioSink$WriteException extends Exception {
    public final int errorCode;
    public final a format;
    public final boolean isRecoverable;

    public AudioSink$WriteException(int i3, a aVar, boolean z10) {
        super(B.b(i3, "AudioTrack write failed: "));
        this.isRecoverable = z10;
        this.errorCode = i3;
        this.format = aVar;
    }
}

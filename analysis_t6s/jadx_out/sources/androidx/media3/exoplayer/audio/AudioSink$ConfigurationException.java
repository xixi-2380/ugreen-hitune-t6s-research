package androidx.media3.exoplayer.audio;

import androidx.media3.common.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class AudioSink$ConfigurationException extends Exception {
    public final a format;

    public AudioSink$ConfigurationException(Throwable th, a aVar) {
        super(th);
        this.format = aVar;
    }

    public AudioSink$ConfigurationException(String str, a aVar) {
        super(str);
        this.format = aVar;
    }
}

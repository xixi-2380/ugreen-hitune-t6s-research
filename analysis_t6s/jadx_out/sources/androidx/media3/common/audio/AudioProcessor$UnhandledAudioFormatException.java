package androidx.media3.common.audio;

import G0.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class AudioProcessor$UnhandledAudioFormatException extends Exception {
    public final a inputAudioFormat;

    public AudioProcessor$UnhandledAudioFormatException(a aVar) {
        this("Unhandled input format:", aVar);
    }

    public AudioProcessor$UnhandledAudioFormatException(String str, a aVar) {
        super(str + " " + aVar);
        this.inputAudioFormat = aVar;
    }
}

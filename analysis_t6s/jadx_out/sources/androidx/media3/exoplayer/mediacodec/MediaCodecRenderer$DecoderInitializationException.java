package androidx.media3.exoplayer.mediacodec;

import L0.a;
import android.media.MediaCodec;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class MediaCodecRenderer$DecoderInitializationException extends Exception {
    private static final int CUSTOM_ERROR_CODE_BASE = -50000;
    private static final int DECODER_QUERY_ERROR = -49998;
    private static final int NO_SUITABLE_DECODER_ERROR = -49999;
    public final a codecInfo;
    public final String diagnosticInfo;
    public final MediaCodecRenderer$DecoderInitializationException fallbackDecoderInitializationException;
    public final String mimeType;
    public final boolean secureDecoderRequired;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MediaCodecRenderer$DecoderInitializationException(androidx.media3.common.a aVar, Throwable th, boolean z10, int i3) {
        this("Decoder init failed: [" + i3 + "], " + aVar, th, null, z10, null, buildCustomDiagnosticInfo(i3), null);
        aVar.getClass();
    }

    private static String buildCustomDiagnosticInfo(int i3) {
        return "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_" + (i3 < 0 ? "neg_" : "") + Math.abs(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MediaCodecRenderer$DecoderInitializationException copyWithFallbackException(MediaCodecRenderer$DecoderInitializationException mediaCodecRenderer$DecoderInitializationException) {
        return new MediaCodecRenderer$DecoderInitializationException(getMessage(), getCause(), this.mimeType, this.secureDecoderRequired, this.codecInfo, this.diagnosticInfo, mediaCodecRenderer$DecoderInitializationException);
    }

    public MediaCodecRenderer$DecoderInitializationException(androidx.media3.common.a aVar, Throwable th, boolean z10, a aVar2) {
        StringBuilder sb2 = new StringBuilder("Decoder init failed: ");
        aVar2.getClass();
        sb2.append((String) null);
        sb2.append(", ");
        sb2.append(aVar);
        String string = sb2.toString();
        aVar.getClass();
        this(string, th, null, z10, aVar2, th instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) th).getDiagnosticInfo() : null, null);
    }

    private MediaCodecRenderer$DecoderInitializationException(String str, Throwable th, String str2, boolean z10, a aVar, String str3, MediaCodecRenderer$DecoderInitializationException mediaCodecRenderer$DecoderInitializationException) {
        super(str, th);
        this.mimeType = str2;
        this.secureDecoderRequired = z10;
        this.codecInfo = aVar;
        this.diagnosticInfo = str3;
        this.fallbackDecoderInitializationException = mediaCodecRenderer$DecoderInitializationException;
    }
}

package com.google.android.exoplayer2.mediacodec;

import C4.G;
import android.media.MediaCodec;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.android.exoplayer2.C1155y;
import p030c4.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class MediaCodecRenderer$DecoderInitializationException extends Exception {
    private static final int CUSTOM_ERROR_CODE_BASE = -50000;
    private static final int DECODER_QUERY_ERROR = -49998;
    private static final int NO_SUITABLE_DECODER_ERROR = -49999;
    public final c codecInfo;
    public final String diagnosticInfo;
    public final MediaCodecRenderer$DecoderInitializationException fallbackDecoderInitializationException;
    public final String mimeType;
    public final boolean secureDecoderRequired;

    public MediaCodecRenderer$DecoderInitializationException(C1155y c1155y, Throwable th, boolean z10, int i3) {
        String strValueOf = String.valueOf(c1155y);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 36);
        sb2.append("Decoder init failed: [");
        sb2.append(i3);
        sb2.append("], ");
        sb2.append(strValueOf);
        this(sb2.toString(), th, c1155y.f20969l, z10, null, buildCustomDiagnosticInfo(i3), null);
    }

    private static String buildCustomDiagnosticInfo(int i3) {
        String str = i3 < 0 ? "neg_" : "";
        int iAbs = Math.abs(i3);
        StringBuilder sb2 = new StringBuilder(str.length() + 71);
        sb2.append("com.google.android.exoplayer2.mediacodec.MediaCodecRenderer_");
        sb2.append(str);
        sb2.append(iAbs);
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MediaCodecRenderer$DecoderInitializationException copyWithFallbackException(MediaCodecRenderer$DecoderInitializationException mediaCodecRenderer$DecoderInitializationException) {
        return new MediaCodecRenderer$DecoderInitializationException(getMessage(), getCause(), this.mimeType, this.secureDecoderRequired, this.codecInfo, this.diagnosticInfo, mediaCodecRenderer$DecoderInitializationException);
    }

    private static String getDiagnosticInfoV21(Throwable th) {
        if (th instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) th).getDiagnosticInfo();
        }
        return null;
    }

    public MediaCodecRenderer$DecoderInitializationException(C1155y c1155y, Throwable th, boolean z10, c cVar) {
        String str = cVar.f13985a;
        String strValueOf = String.valueOf(c1155y);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + AbstractC1141j.b(23, str));
        sb2.append("Decoder init failed: ");
        sb2.append(str);
        sb2.append(", ");
        sb2.append(strValueOf);
        this(sb2.toString(), th, c1155y.f20969l, z10, cVar, G.f575a >= 21 ? getDiagnosticInfoV21(th) : null, null);
    }

    private MediaCodecRenderer$DecoderInitializationException(String str, Throwable th, String str2, boolean z10, c cVar, String str3, MediaCodecRenderer$DecoderInitializationException mediaCodecRenderer$DecoderInitializationException) {
        super(str, th);
        this.mimeType = str2;
        this.secureDecoderRequired = z10;
        this.codecInfo = cVar;
        this.diagnosticInfo = str3;
        this.fallbackDecoderInitializationException = mediaCodecRenderer$DecoderInitializationException;
    }
}

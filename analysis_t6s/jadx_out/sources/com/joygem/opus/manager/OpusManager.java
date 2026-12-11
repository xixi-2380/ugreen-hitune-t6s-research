package com.joygem.opus.manager;

import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0017\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u0000 02\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JH\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007H\u0086 ¢\u0006\u0004\b\f\u0010\rJH\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007H\u0086 ¢\u0006\u0004\b\u000e\u0010\rJ \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0086 ¢\u0006\u0004\b\u0010\u0010\u0011J<\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007H\u0086 ¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u000fH\u0086 ¢\u0006\u0004\b\u001b\u0010\u001cJ \u0010\u001d\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0086 ¢\u0006\u0004\b\u001d\u0010\u0011J<\u0010!\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u000f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0086 ¢\u0006\u0004\b!\u0010\"J\u0018\u0010#\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u000fH\u0086 ¢\u0006\u0004\b#\u0010\u001cJ\u001d\u0010%\u001a\u00020$2\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b%\u0010&J-\u0010'\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u001a¢\u0006\u0004\b)\u0010\u0003J\u001d\u0010*\u001a\u00020$2\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b*\u0010&J/\u0010+\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010 \u001a\u00020\u0007¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u001a¢\u0006\u0004\b-\u0010\u0003J\r\u0010.\u001a\u00020\u001a¢\u0006\u0004\b.\u0010\u0003R\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010/R\u0016\u0010\u001e\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010/¨\u00061"}, d2 = {"Lcom/joygem/opus/manager/OpusManager;", "", "<init>", "()V", "", "opusPath", "pcmPath", "", "channels", "sampleRate", "packetSize", "frameSize", "nativeDecodeOpusFile", "(Ljava/lang/String;Ljava/lang/String;IIII)Ljava/lang/String;", "nativeEncodePcmFile", "", "initEncoder", "(II)J", "encoderHandle", "", "pcm", "", "encoded", "maxDataBytes", "encode", "(J[S[BII)I", "Lkotlin/m;", "destroyEncoder", "(J)V", "initDecoder", "decoderHandle", "opus", "decodeFec", "decode", "(J[B[SII)I", "destroyDecoder", "", "initializeEncoder", "(II)Z", "encodeData", "([S[BII)I", "releaseEncoder", "initializeDecoder", "decodeData", "([B[SII)I", "releaseDecoder", "release", "J", "Companion", "JoygemOpus_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class OpusManager {
    private long decoderHandle;
    private long encoderHandle;

    static {
        try {
            System.loadLibrary("jgopus");
            System.out.println((Object) "==========Opus library loaded successfully===========");
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static /* synthetic */ int decodeData$default(OpusManager opusManager, byte[] bArr, short[] sArr, int i3, int i10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            i10 = 0;
        }
        return opusManager.decodeData(bArr, sArr, i3, i10);
    }

    public static /* synthetic */ String nativeDecodeOpusFile$default(OpusManager opusManager, String str, String str2, int i3, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            i3 = 1;
        }
        int i14 = i3;
        if ((i13 & 8) != 0) {
            i10 = 16000;
        }
        int i15 = i10;
        if ((i13 & 16) != 0) {
            i11 = 40;
        }
        int i16 = i11;
        if ((i13 & 32) != 0) {
            i12 = 320;
        }
        return opusManager.nativeDecodeOpusFile(str, str2, i14, i15, i16, i12);
    }

    public static /* synthetic */ String nativeEncodePcmFile$default(OpusManager opusManager, String str, String str2, int i3, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            i3 = 1;
        }
        int i14 = i3;
        if ((i13 & 8) != 0) {
            i10 = 16000;
        }
        int i15 = i10;
        if ((i13 & 16) != 0) {
            i11 = 40;
        }
        int i16 = i11;
        if ((i13 & 32) != 0) {
            i12 = 320;
        }
        return opusManager.nativeEncodePcmFile(str, str2, i14, i15, i16, i12);
    }

    public final native int decode(long decoderHandle, byte[] opus, short[] pcm, int frameSize, int decodeFec);

    public final int decodeData(byte[] opus, short[] pcm, int frameSize, int decodeFec) {
        h.g(opus, "opus");
        h.g(pcm, "pcm");
        long j = this.decoderHandle;
        if (j != 0) {
            return decode(j, opus, pcm, frameSize, decodeFec);
        }
        throw new IllegalStateException("Decoder not initialized");
    }

    public final native void destroyDecoder(long decoderHandle);

    public final native void destroyEncoder(long encoderHandle);

    public final native int encode(long encoderHandle, short[] pcm, byte[] encoded, int frameSize, int maxDataBytes);

    public final int encodeData(short[] pcm, byte[] encoded, int frameSize, int maxDataBytes) {
        h.g(pcm, "pcm");
        h.g(encoded, "encoded");
        long j = this.encoderHandle;
        if (j != 0) {
            return encode(j, pcm, encoded, frameSize, maxDataBytes);
        }
        throw new IllegalStateException("Encoder not initialized");
    }

    public final native long initDecoder(int sampleRate, int channels);

    public final native long initEncoder(int sampleRate, int channels);

    public final boolean initializeDecoder(int sampleRate, int channels) {
        long jInitDecoder = initDecoder(sampleRate, channels);
        this.decoderHandle = jInitDecoder;
        return jInitDecoder != 0;
    }

    public final boolean initializeEncoder(int sampleRate, int channels) {
        long jInitEncoder = initEncoder(sampleRate, channels);
        this.encoderHandle = jInitEncoder;
        return jInitEncoder != 0;
    }

    public final native String nativeDecodeOpusFile(String opusPath, String pcmPath, int channels, int sampleRate, int packetSize, int frameSize);

    public final native String nativeEncodePcmFile(String pcmPath, String opusPath, int channels, int sampleRate, int packetSize, int frameSize);

    public final void release() {
        releaseEncoder();
        releaseDecoder();
    }

    public final void releaseDecoder() {
        long j = this.decoderHandle;
        if (j != 0) {
            destroyDecoder(j);
            this.decoderHandle = 0L;
        }
    }

    public final void releaseEncoder() {
        long j = this.encoderHandle;
        if (j != 0) {
            destroyEncoder(j);
            this.encoderHandle = 0L;
        }
    }
}

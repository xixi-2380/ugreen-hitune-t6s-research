package com.startburst.sdk.api;

import androidx.media3.common.d;
import p058e3.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseOpusDecoder implements IOpusDecoder {
    private static final float MAX_16_BIT_VALUE = 32768.0f;
    private static final String TAG = "BaseOpusDecoder";
    private DecoderStateListener decoderStateListener;
    private PcmDataListener pcmDataListener;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class DecoderConfig {
        public int sampleRate = 16000;
        public int numChannels = 2;
        public int encodedFrameLength = 80;
        public int originalSamplesPerFrame = 320;
        public int bitDepth = 16;
        public int totalDataLength = -1;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface DecoderStateListener {
        void onDecoderError(int i3, int i10, int i11, String str);

        void onDecoderSucceeded(int i3, int i10);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface PcmDataListener {
        void onIntensityData(int i3, float[][] fArr);

        void onStereoData(int i3, int i10, byte[] bArr);
    }

    public void clearListeners() {
        this.pcmDataListener = null;
        this.decoderStateListener = null;
    }

    @Override // com.startburst.sdk.api.IOpusDecoder
    public abstract void decode(DecoderConfig decoderConfig, int i3, int i10, byte[] bArr);

    public void fireDecoderError(int i3, int i10, int i11, String str) {
        DecoderStateListener decoderStateListener = this.decoderStateListener;
        if (decoderStateListener != null) {
            decoderStateListener.onDecoderError(i3, i10, i11, str);
        }
    }

    public void fireDecoderSuccess(int i3, int i10) {
        DecoderStateListener decoderStateListener = this.decoderStateListener;
        if (decoderStateListener != null) {
            decoderStateListener.onDecoderSucceeded(i3, i10);
        }
    }

    public void onDecodedPCMData(int i3, int i10, int i11, byte[] bArr) {
        StringBuilder sbL = d.l(i3, i10, "onDecodedPCMData channelCount=", ", requestId=", ", index=");
        sbL.append(i11);
        sbL.append(", pcmdata.length=");
        int i12 = 0;
        a.c(sbL, bArr != null ? bArr.length : 0, TAG);
        if (i3 == 1) {
            int length = bArr.length;
            Me.d dVar = new Me.d() { // from class: com.startburst.sdk.api.BaseOpusDecoder.1
                @Override // Me.d
                public void onPcmIntensity(int i13, float[][] fArr) {
                    if (BaseOpusDecoder.this.pcmDataListener != null) {
                        BaseOpusDecoder.this.pcmDataListener.onIntensityData(i13, fArr);
                    }
                }

                @Override // Me.d
                public void onError(String str) {
                }
            };
            if (bArr.length < 2) {
                dVar.onError("单声道PCM数据无效");
                return;
            }
            int length2 = bArr.length / 2;
            float[] fArr = new float[length2];
            while (i12 < length2) {
                int i13 = i12 * 2;
                fArr[i12] = Math.abs((int) ((short) ((bArr[i13] & 255) | (bArr[i13 + 1] << 8)))) / MAX_16_BIT_VALUE;
                i12++;
            }
            dVar.onPcmIntensity(1, new float[][]{p289y3.a.e(fArr, length)});
            return;
        }
        if (i3 == 2) {
            int length3 = bArr.length;
            Me.d dVar2 = new Me.d() { // from class: com.startburst.sdk.api.BaseOpusDecoder.2
                @Override // Me.d
                public void onPcmIntensity(int i14, float[][] fArr2) {
                    if (BaseOpusDecoder.this.pcmDataListener != null) {
                        BaseOpusDecoder.this.pcmDataListener.onIntensityData(i14, fArr2);
                    }
                }

                @Override // Me.d
                public void onError(String str) {
                }
            };
            if (bArr.length < 4) {
                dVar2.onError("立体声PCM数据无效");
            } else {
                int length4 = bArr.length / 4;
                float[] fArr2 = new float[length4];
                float[] fArr3 = new float[length4];
                while (i12 < length4) {
                    int i14 = i12 * 4;
                    short s10 = (short) ((bArr[i14 + 1] << 8) | (bArr[i14] & 255));
                    short s11 = (short) ((bArr[i14 + 2] & 255) | (bArr[i14 + 3] << 8));
                    fArr2[i12] = Math.abs((int) s10) / MAX_16_BIT_VALUE;
                    fArr3[i12] = Math.abs((int) s11) / MAX_16_BIT_VALUE;
                    i12++;
                }
                dVar2.onPcmIntensity(2, new float[][]{p289y3.a.e(fArr2, length3), p289y3.a.e(new float[][]{fArr2, fArr3}[1], length3)});
            }
            PcmDataListener pcmDataListener = this.pcmDataListener;
            if (pcmDataListener != null) {
                pcmDataListener.onStereoData(i10, i11, bArr);
            }
        }
    }

    public void setDecoderStateListener(DecoderStateListener decoderStateListener) {
        this.decoderStateListener = decoderStateListener;
    }

    public void setPCMDataListener(PcmDataListener pcmDataListener) {
        this.pcmDataListener = pcmDataListener;
    }
}

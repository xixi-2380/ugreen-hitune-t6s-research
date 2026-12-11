package com.iflytek.sparkchain.core.media.record;

import com.iflytek.sparkchain.core.media.speech.SpeechError;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class PcmRecorder extends com.iflytek.sparkchain.media.record.PcmRecorder {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface PcmRecordListener {
        void onDecibel(int i3);

        void onError(SpeechError speechError);

        void onRecordBuffer(byte[] bArr, int i3, int i10);

        void onRecordReleased();

        void onRecordStarted(boolean z10);
    }

    public PcmRecorder(com.iflytek.sparkchain.media.record.PcmRecorder.Builder builder, PcmRecordListener pcmRecordListener) {
        super(builder, pcmRecordListener);
    }
}

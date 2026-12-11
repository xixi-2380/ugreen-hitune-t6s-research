package com.joygem.opus.operate;

import com.joygem.opus.OpusOperate;
import com.joygem.opus.manager.OpusController;
import com.joygem.opus.manager.OpusDecodeStreamCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0003J\r\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0003R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/joygem/opus/operate/DecodeOpusDataToPcmDataOperate;", "", "<init>", "()V", "", "sampleRate", "", "channels", "frameSize", "Lcom/joygem/opus/manager/OpusDecodeStreamCallback;", "opusDecodeStreamCallback", "Lkotlin/m;", "startDecodeOpusToPcmDataTask", "(JIILcom/joygem/opus/manager/OpusDecodeStreamCallback;)V", "", "opusData", "putOpusDataToDecodeTask", "([B)V", "stopDecodeOpusToPcmDataTask", "release", "Lcom/joygem/opus/manager/OpusController;", "opusController", "Lcom/joygem/opus/manager/OpusController;", "JoygemOpus_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DecodeOpusDataToPcmDataOperate {
    public static final DecodeOpusDataToPcmDataOperate INSTANCE = new DecodeOpusDataToPcmDataOperate();
    private static OpusController opusController;

    private DecodeOpusDataToPcmDataOperate() {
    }

    public static /* synthetic */ void startDecodeOpusToPcmDataTask$default(DecodeOpusDataToPcmDataOperate decodeOpusDataToPcmDataOperate, long j, int i3, int i10, OpusDecodeStreamCallback opusDecodeStreamCallback, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j = 16000;
        }
        long j2 = j;
        if ((i11 & 2) != 0) {
            i3 = 1;
        }
        int i12 = i3;
        if ((i11 & 4) != 0) {
            i10 = 960;
        }
        decodeOpusDataToPcmDataOperate.startDecodeOpusToPcmDataTask(j2, i12, i10, opusDecodeStreamCallback);
    }

    public final void putOpusDataToDecodeTask(byte[] opusData) {
        h.g(opusData, "opusData");
        OpusController opusController2 = opusController;
        if (opusController2 != null) {
            opusController2.putOpusDataStream(opusData);
        }
    }

    public final void release() {
        OpusOperate.INSTANCE.showLog("=============== DecodeOpusDataToPcmDataOperate release ===============");
        stopDecodeOpusToPcmDataTask();
        OpusController opusController2 = opusController;
        if (opusController2 != null) {
            opusController2.release();
        }
    }

    public final void startDecodeOpusToPcmDataTask(long sampleRate, int channels, int frameSize, OpusDecodeStreamCallback opusDecodeStreamCallback) {
        h.g(opusDecodeStreamCallback, "opusDecodeStreamCallback");
        OpusController opusController2 = new OpusController();
        opusController = opusController2;
        opusController2.startDecodeOpusToPcmDataTask(sampleRate, channels, frameSize, opusDecodeStreamCallback);
    }

    public final void stopDecodeOpusToPcmDataTask() {
        OpusController opusController2 = opusController;
        if (opusController2 != null) {
            opusController2.stopDecodeOpusToPcmDataTask();
        }
    }
}

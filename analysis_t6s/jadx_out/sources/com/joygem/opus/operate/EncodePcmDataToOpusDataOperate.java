package com.joygem.opus.operate;

import com.joygem.opus.OpusOperate;
import com.joygem.opus.manager.OpusController;
import com.joygem.opus.manager.OpusEncodeStreamCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0003J\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0003R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/joygem/opus/operate/EncodePcmDataToOpusDataOperate;", "", "<init>", "()V", "", "sampleRate", "", "channels", "frameSize", "packetSize", "Lcom/joygem/opus/manager/OpusEncodeStreamCallback;", "opusEncodeStreamCallback", "Lkotlin/m;", "startEncodePcmToOpusDataTask", "(JIIILcom/joygem/opus/manager/OpusEncodeStreamCallback;)V", "", "pcmData", "putPcmDataToEncodeTask", "([B)V", "stopEncodePcmToOpusDataTask", "release", "Lcom/joygem/opus/manager/OpusController;", "opusController", "Lcom/joygem/opus/manager/OpusController;", "currentEncodeChannels", "I", "JoygemOpus_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class EncodePcmDataToOpusDataOperate {
    public static final EncodePcmDataToOpusDataOperate INSTANCE = new EncodePcmDataToOpusDataOperate();
    private static volatile int currentEncodeChannels = 1;
    private static OpusController opusController;

    private EncodePcmDataToOpusDataOperate() {
    }

    public static /* synthetic */ void startEncodePcmToOpusDataTask$default(EncodePcmDataToOpusDataOperate encodePcmDataToOpusDataOperate, long j, int i3, int i10, int i11, OpusEncodeStreamCallback opusEncodeStreamCallback, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            j = 16000;
        }
        long j2 = j;
        if ((i12 & 2) != 0) {
            i3 = 1;
        }
        int i13 = i3;
        if ((i12 & 4) != 0) {
            i10 = 320;
        }
        int i14 = i10;
        if ((i12 & 8) != 0) {
            i11 = 40;
        }
        encodePcmDataToOpusDataOperate.startEncodePcmToOpusDataTask(j2, i13, i14, i11, opusEncodeStreamCallback);
    }

    public final void putPcmDataToEncodeTask(byte[] pcmData) {
        OpusController opusController2;
        h.g(pcmData, "pcmData");
        if (pcmData.length == 0 || (opusController2 = opusController) == null) {
            return;
        }
        opusController2.putPcmDataStream(pcmData);
    }

    public final void release() {
        OpusOperate.INSTANCE.showLog("=============== EncodePcmDataToOpusDataOperate release ===============");
        stopEncodePcmToOpusDataTask();
        OpusController opusController2 = opusController;
        if (opusController2 != null) {
            opusController2.release();
        }
    }

    public final void startEncodePcmToOpusDataTask(long sampleRate, int channels, int frameSize, int packetSize, OpusEncodeStreamCallback opusEncodeStreamCallback) {
        h.g(opusEncodeStreamCallback, "opusEncodeStreamCallback");
        opusController = new OpusController();
        currentEncodeChannels = channels;
        OpusController opusController2 = opusController;
        if (opusController2 != null) {
            opusController2.startEncodePcmToOpusDataTask(sampleRate, channels, frameSize, packetSize, opusEncodeStreamCallback);
        }
    }

    public final void stopEncodePcmToOpusDataTask() {
        OpusController opusController2 = opusController;
        if (opusController2 != null) {
            opusController2.stopEncodePcmToOpusDataTask();
        }
    }
}

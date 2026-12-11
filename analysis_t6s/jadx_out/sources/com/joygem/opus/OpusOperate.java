package com.joygem.opus;

import android.util.Log;
import com.joygem.opus.listener.LogPrintListener;
import com.joygem.opus.manager.OpusDecodeStreamCallback;
import com.joygem.opus.manager.OpusEncodeStreamCallback;
import com.joygem.opus.manager.OpusSwitchFileCallback;
import com.joygem.opus.operate.DecodeOpusDataToPcmDataOperate;
import com.joygem.opus.operate.DecodeOpusFileToPcmFileOperate;
import com.joygem.opus.operate.EncodePcmDataToOpusDataOperate;
import com.joygem.opus.operate.EncodePcmFileToOpusFileOperate;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJM\u0010\u0016\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017JM\u0010\u0018\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0017J3\u0010\u001b\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\b¢\u0006\u0004\b!\u0010\u0003JM\u0010\"\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\"\u0010\u0017JM\u0010#\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b#\u0010\u0017J=\u0010&\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00102\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u001d¢\u0006\u0004\b)\u0010 J\r\u0010*\u001a\u00020\b¢\u0006\u0004\b*\u0010\u0003J\u0015\u0010,\u001a\u00020\b2\u0006\u0010+\u001a\u00020\u000b¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\b¢\u0006\u0004\b.\u0010\u0003R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010/R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u00100¨\u00061"}, d2 = {"Lcom/joygem/opus/OpusOperate;", "", "<init>", "()V", "", "isPrintLog", "Lcom/joygem/opus/listener/LogPrintListener;", "logPrintListener", "Lkotlin/m;", "setIsPrintLog", "(ZLcom/joygem/opus/listener/LogPrintListener;)V", "", "opusFile", "pcmFile", "", "sampleRate", "", "channels", "frameSize", "packetSize", "Lcom/joygem/opus/manager/OpusSwitchFileCallback;", "opusSwitchFileCallback", "decodeOpusFileToPcmFile", "(Ljava/lang/String;Ljava/lang/String;JIIILcom/joygem/opus/manager/OpusSwitchFileCallback;)V", "nativeDecodeOpusFileToPcmFile", "Lcom/joygem/opus/manager/OpusDecodeStreamCallback;", "opusDecodeStreamCallback", "startDecodeOpusToPcmDataTask", "(JIILcom/joygem/opus/manager/OpusDecodeStreamCallback;)V", "", "opusData", "putOpusDataToDecodeTask", "([B)V", "stopDecodeOpusToPcmDataTask", "encodePcmFileToOpusFile", "nativeEncodePcmFileToOpusFile", "Lcom/joygem/opus/manager/OpusEncodeStreamCallback;", "opusEncodeStreamCallback", "startEncodePcmToOpusDataTask", "(JIIILcom/joygem/opus/manager/OpusEncodeStreamCallback;)V", "pcmData", "putPcmDataToEncodeTask", "stopEncodePcmToOpusDataTask", "msg", "showLog", "(Ljava/lang/String;)V", "release", "Z", "Lcom/joygem/opus/listener/LogPrintListener;", "JoygemOpus_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class OpusOperate {
    public static final OpusOperate INSTANCE = new OpusOperate();
    private static volatile boolean isPrintLog;
    private static LogPrintListener logPrintListener;

    private OpusOperate() {
    }

    public static /* synthetic */ void decodeOpusFileToPcmFile$default(OpusOperate opusOperate, String str, String str2, long j, int i3, int i10, int i11, OpusSwitchFileCallback opusSwitchFileCallback, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            j = 16000;
        }
        opusOperate.decodeOpusFileToPcmFile(str, str2, j, (i12 & 8) != 0 ? 1 : i3, (i12 & 16) != 0 ? 960 : i10, (i12 & 32) != 0 ? 40 : i11, opusSwitchFileCallback);
    }

    public static /* synthetic */ void encodePcmFileToOpusFile$default(OpusOperate opusOperate, String str, String str2, long j, int i3, int i10, int i11, OpusSwitchFileCallback opusSwitchFileCallback, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            j = 16000;
        }
        opusOperate.encodePcmFileToOpusFile(str, str2, j, (i12 & 8) != 0 ? 1 : i3, (i12 & 16) != 0 ? 320 : i10, (i12 & 32) != 0 ? 40 : i11, opusSwitchFileCallback);
    }

    public static /* synthetic */ void nativeDecodeOpusFileToPcmFile$default(OpusOperate opusOperate, String str, String str2, long j, int i3, int i10, int i11, OpusSwitchFileCallback opusSwitchFileCallback, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            j = 16000;
        }
        opusOperate.nativeDecodeOpusFileToPcmFile(str, str2, j, (i12 & 8) != 0 ? 1 : i3, (i12 & 16) != 0 ? 960 : i10, (i12 & 32) != 0 ? 40 : i11, opusSwitchFileCallback);
    }

    public static /* synthetic */ void nativeEncodePcmFileToOpusFile$default(OpusOperate opusOperate, String str, String str2, long j, int i3, int i10, int i11, OpusSwitchFileCallback opusSwitchFileCallback, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            j = 16000;
        }
        opusOperate.nativeEncodePcmFileToOpusFile(str, str2, j, (i12 & 8) != 0 ? 1 : i3, (i12 & 16) != 0 ? 320 : i10, (i12 & 32) != 0 ? 40 : i11, opusSwitchFileCallback);
    }

    public static /* synthetic */ void startDecodeOpusToPcmDataTask$default(OpusOperate opusOperate, long j, int i3, int i10, OpusDecodeStreamCallback opusDecodeStreamCallback, int i11, Object obj) {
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
        opusOperate.startDecodeOpusToPcmDataTask(j2, i12, i10, opusDecodeStreamCallback);
    }

    public static /* synthetic */ void startEncodePcmToOpusDataTask$default(OpusOperate opusOperate, long j, int i3, int i10, int i11, OpusEncodeStreamCallback opusEncodeStreamCallback, int i12, Object obj) {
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
        opusOperate.startEncodePcmToOpusDataTask(j2, i13, i14, i11, opusEncodeStreamCallback);
    }

    public final void decodeOpusFileToPcmFile(String opusFile, String pcmFile, long sampleRate, int channels, int frameSize, int packetSize, OpusSwitchFileCallback opusSwitchFileCallback) {
        h.g(opusFile, "opusFile");
        h.g(pcmFile, "pcmFile");
        h.g(opusSwitchFileCallback, "opusSwitchFileCallback");
        DecodeOpusFileToPcmFileOperate.INSTANCE.decodeOpusFileToPcmFile(opusFile, pcmFile, sampleRate, channels, frameSize, packetSize, opusSwitchFileCallback);
    }

    public final void encodePcmFileToOpusFile(String pcmFile, String opusFile, long sampleRate, int channels, int frameSize, int packetSize, OpusSwitchFileCallback opusSwitchFileCallback) {
        h.g(pcmFile, "pcmFile");
        h.g(opusFile, "opusFile");
        h.g(opusSwitchFileCallback, "opusSwitchFileCallback");
        EncodePcmFileToOpusFileOperate.INSTANCE.encodePcmFileToOpusFile(pcmFile, opusFile, sampleRate, channels, frameSize, packetSize, opusSwitchFileCallback);
    }

    public final void nativeDecodeOpusFileToPcmFile(String opusFile, String pcmFile, long sampleRate, int channels, int frameSize, int packetSize, OpusSwitchFileCallback opusSwitchFileCallback) {
        h.g(opusFile, "opusFile");
        h.g(pcmFile, "pcmFile");
        h.g(opusSwitchFileCallback, "opusSwitchFileCallback");
        DecodeOpusFileToPcmFileOperate.INSTANCE.nativeDecodeOpusFileToPcmFile(opusFile, pcmFile, sampleRate, channels, frameSize, packetSize, opusSwitchFileCallback);
    }

    public final void nativeEncodePcmFileToOpusFile(String pcmFile, String opusFile, long sampleRate, int channels, int frameSize, int packetSize, OpusSwitchFileCallback opusSwitchFileCallback) {
        h.g(pcmFile, "pcmFile");
        h.g(opusFile, "opusFile");
        h.g(opusSwitchFileCallback, "opusSwitchFileCallback");
        EncodePcmFileToOpusFileOperate.INSTANCE.nativeEncodePcmFileToOpusFile(pcmFile, opusFile, sampleRate, channels, frameSize, packetSize, opusSwitchFileCallback);
    }

    public final void putOpusDataToDecodeTask(byte[] opusData) {
        h.g(opusData, "opusData");
        DecodeOpusDataToPcmDataOperate.INSTANCE.putOpusDataToDecodeTask(opusData);
    }

    public final void putPcmDataToEncodeTask(byte[] pcmData) {
        h.g(pcmData, "pcmData");
        EncodePcmDataToOpusDataOperate.INSTANCE.putPcmDataToEncodeTask(pcmData);
    }

    public final void release() {
        showLog("=============== release ===============");
        DecodeOpusDataToPcmDataOperate.INSTANCE.release();
        EncodePcmDataToOpusDataOperate.INSTANCE.release();
        EncodePcmFileToOpusFileOperate.INSTANCE.release();
        DecodeOpusFileToPcmFileOperate.INSTANCE.release();
    }

    public final void setIsPrintLog(boolean isPrintLog2, LogPrintListener logPrintListener2) {
        isPrintLog = isPrintLog2;
        logPrintListener = logPrintListener2;
    }

    public final void showLog(String msg) {
        h.g(msg, "msg");
        if (isPrintLog) {
            Log.e("OpusOperate", msg);
            LogPrintListener logPrintListener2 = logPrintListener;
            if (logPrintListener2 != null) {
                logPrintListener2.onLogPrint("OpusOperate: ".concat(msg));
            }
        }
    }

    public final void startDecodeOpusToPcmDataTask(long sampleRate, int channels, int frameSize, OpusDecodeStreamCallback opusDecodeStreamCallback) {
        h.g(opusDecodeStreamCallback, "opusDecodeStreamCallback");
        DecodeOpusDataToPcmDataOperate.INSTANCE.startDecodeOpusToPcmDataTask(sampleRate, channels, frameSize, opusDecodeStreamCallback);
    }

    public final void startEncodePcmToOpusDataTask(long sampleRate, int channels, int frameSize, int packetSize, OpusEncodeStreamCallback opusEncodeStreamCallback) {
        h.g(opusEncodeStreamCallback, "opusEncodeStreamCallback");
        EncodePcmDataToOpusDataOperate.INSTANCE.startEncodePcmToOpusDataTask(sampleRate, channels, frameSize, packetSize, opusEncodeStreamCallback);
    }

    public final void stopDecodeOpusToPcmDataTask() {
        DecodeOpusDataToPcmDataOperate.INSTANCE.release();
    }

    public final void stopEncodePcmToOpusDataTask() {
        EncodePcmDataToOpusDataOperate.INSTANCE.release();
    }
}

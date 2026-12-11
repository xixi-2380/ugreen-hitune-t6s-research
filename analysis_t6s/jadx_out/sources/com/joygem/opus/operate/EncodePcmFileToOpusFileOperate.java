package com.joygem.opus.operate;

import com.joygem.opus.OpusOperate;
import com.joygem.opus.manager.OpusController;
import com.joygem.opus.manager.OpusSwitchFileCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JM\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011JM\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0011J\r\u0010\u0013\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0003R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/joygem/opus/operate/EncodePcmFileToOpusFileOperate;", "", "<init>", "()V", "", "pcmFile", "opusFile", "", "sampleRate", "", "channels", "frameSize", "packetSize", "Lcom/joygem/opus/manager/OpusSwitchFileCallback;", "opusSwitchFileCallback", "Lkotlin/m;", "nativeEncodePcmFileToOpusFile", "(Ljava/lang/String;Ljava/lang/String;JIIILcom/joygem/opus/manager/OpusSwitchFileCallback;)V", "encodePcmFileToOpusFile", "release", "Lcom/joygem/opus/manager/OpusController;", "opusController", "Lcom/joygem/opus/manager/OpusController;", "JoygemOpus_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class EncodePcmFileToOpusFileOperate {
    public static final EncodePcmFileToOpusFileOperate INSTANCE = new EncodePcmFileToOpusFileOperate();
    private static OpusController opusController = new OpusController();

    private EncodePcmFileToOpusFileOperate() {
    }

    public static /* synthetic */ void encodePcmFileToOpusFile$default(EncodePcmFileToOpusFileOperate encodePcmFileToOpusFileOperate, String str, String str2, long j, int i3, int i10, int i11, OpusSwitchFileCallback opusSwitchFileCallback, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            j = 16000;
        }
        encodePcmFileToOpusFileOperate.encodePcmFileToOpusFile(str, str2, j, (i12 & 8) != 0 ? 1 : i3, (i12 & 16) != 0 ? 320 : i10, (i12 & 32) != 0 ? 40 : i11, opusSwitchFileCallback);
    }

    public static /* synthetic */ void nativeEncodePcmFileToOpusFile$default(EncodePcmFileToOpusFileOperate encodePcmFileToOpusFileOperate, String str, String str2, long j, int i3, int i10, int i11, OpusSwitchFileCallback opusSwitchFileCallback, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            j = 16000;
        }
        encodePcmFileToOpusFileOperate.nativeEncodePcmFileToOpusFile(str, str2, j, (i12 & 8) != 0 ? 1 : i3, (i12 & 16) != 0 ? 320 : i10, (i12 & 32) != 0 ? 40 : i11, opusSwitchFileCallback);
    }

    public final void encodePcmFileToOpusFile(String pcmFile, String opusFile, long sampleRate, int channels, int frameSize, int packetSize, OpusSwitchFileCallback opusSwitchFileCallback) {
        h.g(pcmFile, "pcmFile");
        h.g(opusFile, "opusFile");
        h.g(opusSwitchFileCallback, "opusSwitchFileCallback");
        OpusController opusController2 = opusController;
        if (opusController2 != null) {
            opusController2.encodePcmFileToOpusFile(pcmFile, opusFile, sampleRate, channels, frameSize, packetSize, opusSwitchFileCallback);
        }
    }

    public final void nativeEncodePcmFileToOpusFile(String pcmFile, String opusFile, long sampleRate, int channels, int frameSize, int packetSize, OpusSwitchFileCallback opusSwitchFileCallback) {
        h.g(pcmFile, "pcmFile");
        h.g(opusFile, "opusFile");
        h.g(opusSwitchFileCallback, "opusSwitchFileCallback");
        OpusController opusController2 = opusController;
        if (opusController2 != null) {
            opusController2.nativeEncodePcmFileToOpusFile(pcmFile, opusFile, sampleRate, channels, frameSize, packetSize, opusSwitchFileCallback);
        }
    }

    public final void release() {
        OpusOperate.INSTANCE.showLog("=============== EncodePcmFileToOpusFileOperate release ===============");
        OpusController opusController2 = opusController;
        if (opusController2 != null) {
            opusController2.release();
        }
    }
}

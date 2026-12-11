package com.joygem.ai.operate;

import com.joygem.ai.JoyGemOperate;
import com.joygem.opus.OpusOperate;
import com.joygem.opus.manager.OpusSwitchFileCallback;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/joygem/ai/operate/OpusToPcmOperate;", "", "<init>", "()V", "", "opusFilePath", "pcmFilePath", "", "channels", "Lcom/joygem/opus/manager/OpusSwitchFileCallback;", "opusSwitchFileCallback", "Lkotlin/m;", "switchOpusToPcmFile", "(Ljava/lang/String;Ljava/lang/String;ILcom/joygem/opus/manager/OpusSwitchFileCallback;)V", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class OpusToPcmOperate {
    public static final OpusToPcmOperate INSTANCE = new OpusToPcmOperate();

    private OpusToPcmOperate() {
    }

    public final void switchOpusToPcmFile(String opusFilePath, String pcmFilePath, int channels, OpusSwitchFileCallback opusSwitchFileCallback) {
        h.g(opusFilePath, "opusFilePath");
        h.g(pcmFilePath, "pcmFilePath");
        h.g(opusSwitchFileCallback, "opusSwitchFileCallback");
        JoyGemOperate joyGemOperate = JoyGemOperate.INSTANCE;
        joyGemOperate.showLog("switchOpusToPcmFile ".concat(opusFilePath));
        File file = new File(pcmFilePath);
        if (!file.exists()) {
            file.createNewFile();
        }
        joyGemOperate.showLog("switchOpusToPcmFile " + channels + " 通道 ===================================");
        OpusOperate.nativeDecodeOpusFileToPcmFile$default(OpusOperate.INSTANCE, opusFilePath, pcmFilePath, 0L, channels, 0, channels * 40, opusSwitchFileCallback, 20, null);
    }
}

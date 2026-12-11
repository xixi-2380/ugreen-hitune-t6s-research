package com.iflytek.sparkchain.core.media.record;

import com.iflytek.sparkchain.media.RecorderHelper;
import com.iflytek.sparkchain.media.SimplePlayerHelper;
import com.iflytek.sparkchain.media.player.SimplePlayer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class IFlyAudioManager extends RecorderHelper {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Holder {
        private static IFlyAudioManager instance = new IFlyAudioManager();

        private Holder() {
        }
    }

    public static IFlyAudioManager getInst() {
        return Holder.instance;
    }

    @Deprecated
    public void initPcmRecorder(com.iflytek.sparkchain.media.record.PcmRecorder.Builder builder, PcmRecorder.PcmRecordListener pcmRecordListener) {
        RecorderHelper.getInst().init(RecorderHelper.genFrom(builder), RecorderHelper.genFrom(pcmRecordListener));
    }

    @Deprecated
    public void pausePlay() {
        SimplePlayerHelper.getInst().pause();
    }

    @Deprecated
    public void playerInit(String str, SimplePlayer.PlayerListener playerListener) {
        SimplePlayerHelper.getInst().init(str, playerListener);
    }

    @Deprecated
    public void startPcmPlay() {
        SimplePlayerHelper.getInst().play();
    }

    @Deprecated
    public void stopPlay() {
        SimplePlayerHelper.getInst().stop();
    }

    @Deprecated
    public void playerInit(byte[] bArr, SimplePlayer.PlayerListener playerListener) {
        SimplePlayerHelper.getInst().init(bArr, playerListener);
    }
}

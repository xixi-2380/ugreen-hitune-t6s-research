package com.iflytek.sparkchain.core.media.player;

import com.iflytek.sparkchain.media.PcmPlayerHelper;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class IFlyPcmPlayerManager extends PcmPlayerHelper {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Holder {
        private static IFlyPcmPlayerManager instance = new IFlyPcmPlayerManager();

        private Holder() {
        }
    }

    private IFlyPcmPlayerManager() {
    }

    public static IFlyPcmPlayerManager getInst() {
        return Holder.instance;
    }
}

package com.iflytek.sparkchain.core.media.player;

import android.content.Context;
import com.iflytek.sparkchain.core.media.speech.SpeechError;
import com.iflytek.sparkchain.media.player.b;
import com.iflytek.sparkchain.media.record.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class PcmPlayer extends b {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface PcmPlayerListener {
        void onError(SpeechError speechError);

        void onPaused();

        void onPercent(int i3, int i10, int i11);

        void onResume();

        void onStoped();
    }

    public PcmPlayer(Context context) {
        super(context);
    }

    public boolean play(a aVar, PcmPlayerListener pcmPlayerListener) {
        setListener(pcmPlayerListener);
        return play(aVar);
    }

    public boolean rePlay(a aVar, PcmPlayerListener pcmPlayerListener) {
        super.setState(0);
        return play(aVar, pcmPlayerListener);
    }

    public PcmPlayer(Context context, int i3, boolean z10, boolean z11, boolean z12) {
        super(context, i3, z10, z11, z12);
    }
}

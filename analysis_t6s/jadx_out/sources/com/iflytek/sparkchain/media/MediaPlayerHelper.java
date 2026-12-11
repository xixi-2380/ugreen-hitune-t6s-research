package com.iflytek.sparkchain.media;

import android.content.Context;
import com.iflytek.sparkchain.media.player.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface MediaPlayerHelper {
    void init(Context context, c cVar);

    boolean isPlaying();

    void pause();

    void play();

    void release();

    void resume();

    void stop();
}

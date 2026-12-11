package com.luck.picture.lib.engine;

import android.content.Context;
import android.view.View;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnPlayerListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public interface VideoPlayerEngine<T> {
    void addPlayListener(OnPlayerListener onPlayerListener);

    void destroy(T t3);

    boolean isPlaying(T t3);

    View onCreateVideoPlayer(Context context);

    void onPause(T t3);

    void onPlayerAttachedToWindow(T t3);

    void onPlayerDetachedFromWindow(T t3);

    void onResume(T t3);

    void onStarPlayer(T t3, LocalMedia localMedia);

    void removePlayListener(OnPlayerListener onPlayerListener);
}

package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface LottieAnimationViewManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void pause(T t3);

    void play(T t3, int i3, int i10);

    void reset(T t3);

    void resume(T t3);

    void setAutoPlay(T t3, boolean z10);

    void setCacheComposition(T t3, boolean z10);

    void setColorFilters(T t3, ReadableArray readableArray);

    void setDummy(T t3, ReadableMap readableMap);

    void setEnableMergePathsAndroidForKitKatAndAbove(T t3, boolean z10);

    void setEnableSafeModeAndroid(T t3, boolean z10);

    void setHardwareAccelerationAndroid(T t3, boolean z10);

    void setImageAssetsFolder(T t3, String str);

    void setLoop(T t3, boolean z10);

    void setProgress(T t3, float f10);

    void setRenderMode(T t3, String str);

    void setResizeMode(T t3, String str);

    void setSourceDotLottieURI(T t3, String str);

    void setSourceJson(T t3, String str);

    void setSourceName(T t3, String str);

    void setSourceURL(T t3, String str);

    void setSpeed(T t3, double d10);

    void setTextFiltersAndroid(T t3, ReadableArray readableArray);

    void setTextFiltersIOS(T t3, ReadableArray readableArray);
}

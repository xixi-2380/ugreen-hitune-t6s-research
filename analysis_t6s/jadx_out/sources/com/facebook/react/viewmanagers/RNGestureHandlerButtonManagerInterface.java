package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface RNGestureHandlerButtonManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setBorderColor(T t3, Integer num);

    void setBorderStyle(T t3, String str);

    void setBorderWidth(T t3, float f10);

    void setBorderless(T t3, boolean z10);

    void setEnabled(T t3, boolean z10);

    void setExclusive(T t3, boolean z10);

    void setForeground(T t3, boolean z10);

    void setRippleColor(T t3, Integer num);

    void setRippleRadius(T t3, int i3);

    void setTouchSoundDisabled(T t3, boolean z10);
}

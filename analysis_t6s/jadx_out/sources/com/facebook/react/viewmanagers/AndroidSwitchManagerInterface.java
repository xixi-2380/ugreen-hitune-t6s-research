package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface AndroidSwitchManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setDisabled(T t3, boolean z10);

    void setEnabled(T t3, boolean z10);

    void setNativeValue(T t3, boolean z10);

    void setOn(T t3, boolean z10);

    void setThumbColor(T t3, Integer num);

    void setThumbTintColor(T t3, Integer num);

    void setTrackColorForFalse(T t3, Integer num);

    void setTrackColorForTrue(T t3, Integer num);

    void setTrackTintColor(T t3, Integer num);

    void setValue(T t3, boolean z10);
}

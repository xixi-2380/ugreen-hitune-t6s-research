package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface ModalHostViewManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setAllowSwipeDismissal(T t3, boolean z10);

    void setAnimated(T t3, boolean z10);

    void setAnimationType(T t3, String str);

    void setHardwareAccelerated(T t3, boolean z10);

    void setIdentifier(T t3, int i3);

    void setNavigationBarTranslucent(T t3, boolean z10);

    void setPresentationStyle(T t3, String str);

    void setStatusBarTranslucent(T t3, boolean z10);

    void setSupportedOrientations(T t3, ReadableArray readableArray);

    void setTransparent(T t3, boolean z10);

    void setVisible(T t3, boolean z10);
}

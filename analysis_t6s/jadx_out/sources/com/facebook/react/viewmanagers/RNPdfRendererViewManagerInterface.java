package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface RNPdfRendererViewManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setDistanceBetweenPages(T t3, float f10);

    void setMaxPageResolution(T t3, float f10);

    void setParams(T t3, ReadableMap readableMap);
}

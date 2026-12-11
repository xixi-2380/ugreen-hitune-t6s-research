package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface AndroidSwipeRefreshLayoutManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setColors(T t3, ReadableArray readableArray);

    void setEnabled(T t3, boolean z10);

    void setNativeRefreshing(T t3, boolean z10);

    void setProgressBackgroundColor(T t3, Integer num);

    void setProgressViewOffset(T t3, float f10);

    void setRefreshing(T t3, boolean z10);

    void setSize(T t3, String str);
}

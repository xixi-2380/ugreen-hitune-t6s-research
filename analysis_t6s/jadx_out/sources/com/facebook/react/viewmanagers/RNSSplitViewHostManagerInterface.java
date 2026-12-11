package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface RNSSplitViewHostManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setColumnMetrics(T t3, ReadableMap readableMap);

    void setDisplayModeButtonVisibility(T t3, String str);

    void setOrientation(T t3, String str);

    void setPreferredDisplayMode(T t3, String str);

    void setPreferredSplitBehavior(T t3, String str);

    void setPresentsWithGesture(T t3, boolean z10);

    void setPrimaryEdge(T t3, String str);

    void setShowInspector(T t3, boolean z10);

    void setShowSecondaryToggleButton(T t3, boolean z10);
}

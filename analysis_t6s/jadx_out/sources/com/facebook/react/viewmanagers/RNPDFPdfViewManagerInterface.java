package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface RNPDFPdfViewManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setEnableAnnotationRendering(T t3, boolean z10);

    void setEnableAntialiasing(T t3, boolean z10);

    void setEnableDoubleTapZoom(T t3, boolean z10);

    void setEnablePaging(T t3, boolean z10);

    void setEnableRTL(T t3, boolean z10);

    void setFitPolicy(T t3, int i3);

    void setHorizontal(T t3, boolean z10);

    void setMaxScale(T t3, float f10);

    void setMinScale(T t3, float f10);

    void setNativePage(T t3, int i3);

    void setPage(T t3, int i3);

    void setPassword(T t3, String str);

    void setPath(T t3, String str);

    void setScale(T t3, float f10);

    void setScrollEnabled(T t3, boolean z10);

    void setShowsHorizontalScrollIndicator(T t3, boolean z10);

    void setShowsVerticalScrollIndicator(T t3, boolean z10);

    void setSinglePage(T t3, boolean z10);

    void setSpacing(T t3, int i3);
}

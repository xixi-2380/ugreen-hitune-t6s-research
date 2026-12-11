package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface AndroidProgressBarManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setAnimating(T t3, boolean z10);

    void setColor(T t3, Integer num);

    void setIndeterminate(T t3, boolean z10);

    void setProgress(T t3, double d10);

    void setStyleAttr(T t3, String str);

    void setTestID(T t3, String str);

    void setTypeAttr(T t3, String str);
}

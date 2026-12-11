package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface AndroidDrawerLayoutManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void closeDrawer(T t3);

    void openDrawer(T t3);

    void setDrawerBackgroundColor(T t3, Integer num);

    void setDrawerLockMode(T t3, String str);

    void setDrawerPosition(T t3, String str);

    void setDrawerWidth(T t3, Float f10);

    void setKeyboardDismissMode(T t3, String str);

    void setStatusBarBackgroundColor(T t3, Integer num);
}

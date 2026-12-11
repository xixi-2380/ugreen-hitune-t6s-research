package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface RNSScreenStackHeaderConfigManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setBackButtonDisplayMode(T t3, String str);

    void setBackButtonInCustomView(T t3, boolean z10);

    void setBackTitle(T t3, String str);

    void setBackTitleFontFamily(T t3, String str);

    void setBackTitleFontSize(T t3, int i3);

    void setBackTitleVisible(T t3, boolean z10);

    void setBackgroundColor(T t3, Integer num);

    void setBlurEffect(T t3, String str);

    void setColor(T t3, Integer num);

    void setDirection(T t3, String str);

    void setDisableBackButtonMenu(T t3, boolean z10);

    void setHeaderLeftBarButtonItems(T t3, ReadableArray readableArray);

    void setHeaderRightBarButtonItems(T t3, ReadableArray readableArray);

    void setHidden(T t3, boolean z10);

    void setHideBackButton(T t3, boolean z10);

    void setHideShadow(T t3, boolean z10);

    void setLargeTitle(T t3, boolean z10);

    void setLargeTitleBackgroundColor(T t3, Integer num);

    void setLargeTitleColor(T t3, Integer num);

    void setLargeTitleFontFamily(T t3, String str);

    void setLargeTitleFontSize(T t3, int i3);

    void setLargeTitleFontWeight(T t3, String str);

    void setLargeTitleHideShadow(T t3, boolean z10);

    void setTitle(T t3, String str);

    void setTitleColor(T t3, Integer num);

    void setTitleFontFamily(T t3, String str);

    void setTitleFontSize(T t3, int i3);

    void setTitleFontWeight(T t3, String str);

    void setTopInsetEnabled(T t3, boolean z10);

    void setTranslucent(T t3, boolean z10);
}

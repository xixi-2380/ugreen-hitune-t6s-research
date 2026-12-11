package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface RNSSearchBarManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void blur(T t3);

    void cancelSearch(T t3);

    void clearText(T t3);

    void focus(T t3);

    void setAllowToolbarIntegration(T t3, boolean z10);

    void setAutoCapitalize(T t3, String str);

    void setAutoFocus(T t3, boolean z10);

    void setBarTintColor(T t3, Integer num);

    void setCancelButtonText(T t3, String str);

    void setDisableBackButtonOverride(T t3, boolean z10);

    void setHeaderIconColor(T t3, Integer num);

    void setHideNavigationBar(T t3, String str);

    void setHideWhenScrolling(T t3, boolean z10);

    void setHintTextColor(T t3, Integer num);

    void setInputType(T t3, String str);

    void setObscureBackground(T t3, String str);

    void setPlaceholder(T t3, String str);

    void setPlacement(T t3, String str);

    void setShouldShowHintSearchIcon(T t3, boolean z10);

    void setText(T t3, String str);

    void setTextColor(T t3, Integer num);

    void setTintColor(T t3, Integer num);

    void toggleCancelButton(T t3, boolean z10);
}

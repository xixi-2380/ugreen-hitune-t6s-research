package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface RNSBottomTabsManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setControlNavigationStateInJS(T t3, boolean z10);

    void setTabBarBackgroundColor(T t3, Integer num);

    void setTabBarControllerMode(T t3, String str);

    void setTabBarItemActiveIndicatorColor(T t3, Integer num);

    void setTabBarItemActiveIndicatorEnabled(T t3, boolean z10);

    void setTabBarItemIconColor(T t3, Integer num);

    void setTabBarItemIconColorActive(T t3, Integer num);

    void setTabBarItemLabelVisibilityMode(T t3, String str);

    void setTabBarItemRippleColor(T t3, Integer num);

    void setTabBarItemTitleFontColor(T t3, Integer num);

    void setTabBarItemTitleFontColorActive(T t3, Integer num);

    void setTabBarItemTitleFontFamily(T t3, String str);

    void setTabBarItemTitleFontSize(T t3, float f10);

    void setTabBarItemTitleFontSizeActive(T t3, float f10);

    void setTabBarItemTitleFontStyle(T t3, String str);

    void setTabBarItemTitleFontWeight(T t3, String str);

    void setTabBarMinimizeBehavior(T t3, String str);

    void setTabBarTintColor(T t3, Integer num);
}

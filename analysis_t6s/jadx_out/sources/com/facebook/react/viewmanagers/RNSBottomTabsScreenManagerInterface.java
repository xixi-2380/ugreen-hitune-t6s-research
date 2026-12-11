package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface RNSBottomTabsScreenManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setBadgeValue(T t3, String str);

    void setBottomScrollEdgeEffect(T t3, String str);

    void setDrawableIconResourceName(T t3, String str);

    void setIconImageSource(T t3, ReadableMap readableMap);

    void setIconSfSymbolName(T t3, String str);

    void setIconType(T t3, String str);

    void setImageIconResource(T t3, ReadableMap readableMap);

    void setIsFocused(T t3, boolean z10);

    void setLeftScrollEdgeEffect(T t3, String str);

    void setOrientation(T t3, String str);

    void setOverrideScrollViewContentInsetAdjustmentBehavior(T t3, boolean z10);

    void setRightScrollEdgeEffect(T t3, String str);

    void setScrollEdgeAppearance(T t3, Dynamic dynamic);

    void setSelectedIconImageSource(T t3, ReadableMap readableMap);

    void setSelectedIconSfSymbolName(T t3, String str);

    void setSpecialEffects(T t3, ReadableMap readableMap);

    void setStandardAppearance(T t3, Dynamic dynamic);

    void setSystemItem(T t3, String str);

    void setTabBarItemBadgeBackgroundColor(T t3, Integer num);

    void setTabBarItemBadgeTextColor(T t3, Integer num);

    void setTabKey(T t3, String str);

    void setTitle(T t3, String str);

    void setTopScrollEdgeEffect(T t3, String str);
}

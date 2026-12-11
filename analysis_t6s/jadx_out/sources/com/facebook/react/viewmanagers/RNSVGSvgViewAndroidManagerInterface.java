package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface RNSVGSvgViewAndroidManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setAccessible(T t3, boolean z10);

    void setAlign(T t3, String str);

    void setBackfaceVisibility(T t3, String str);

    void setBbHeight(T t3, Dynamic dynamic);

    void setBbWidth(T t3, Dynamic dynamic);

    void setBorderBlockColor(T t3, Integer num);

    void setBorderBlockEndColor(T t3, Integer num);

    void setBorderBlockStartColor(T t3, Integer num);

    void setBorderBottomColor(T t3, Integer num);

    void setBorderBottomEndRadius(T t3, Dynamic dynamic);

    void setBorderBottomLeftRadius(T t3, Dynamic dynamic);

    void setBorderBottomRightRadius(T t3, Dynamic dynamic);

    void setBorderBottomStartRadius(T t3, Dynamic dynamic);

    void setBorderColor(T t3, Integer num);

    void setBorderEndColor(T t3, Integer num);

    void setBorderEndEndRadius(T t3, Dynamic dynamic);

    void setBorderEndStartRadius(T t3, Dynamic dynamic);

    void setBorderLeftColor(T t3, Integer num);

    void setBorderRadius(T t3, Dynamic dynamic);

    void setBorderRightColor(T t3, Integer num);

    void setBorderStartColor(T t3, Integer num);

    void setBorderStartEndRadius(T t3, Dynamic dynamic);

    void setBorderStartStartRadius(T t3, Dynamic dynamic);

    void setBorderStyle(T t3, String str);

    void setBorderTopColor(T t3, Integer num);

    void setBorderTopEndRadius(T t3, Dynamic dynamic);

    void setBorderTopLeftRadius(T t3, Dynamic dynamic);

    void setBorderTopRightRadius(T t3, Dynamic dynamic);

    void setBorderTopStartRadius(T t3, Dynamic dynamic);

    void setColor(T t3, Integer num);

    void setFocusable(T t3, boolean z10);

    void setHasTVPreferredFocus(T t3, boolean z10);

    void setHitSlop(T t3, Dynamic dynamic);

    void setMeetOrSlice(T t3, int i3);

    void setMinX(T t3, float f10);

    void setMinY(T t3, float f10);

    void setNativeBackgroundAndroid(T t3, ReadableMap readableMap);

    void setNativeForegroundAndroid(T t3, ReadableMap readableMap);

    void setNeedsOffscreenAlphaCompositing(T t3, boolean z10);

    void setNextFocusDown(T t3, int i3);

    void setNextFocusForward(T t3, int i3);

    void setNextFocusLeft(T t3, int i3);

    void setNextFocusRight(T t3, int i3);

    void setNextFocusUp(T t3, int i3);

    void setPointerEvents(T t3, String str);

    void setRemoveClippedSubviews(T t3, boolean z10);

    void setVbHeight(T t3, float f10);

    void setVbWidth(T t3, float f10);
}

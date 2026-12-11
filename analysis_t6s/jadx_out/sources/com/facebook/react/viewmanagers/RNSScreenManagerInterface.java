package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface RNSScreenManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setActivityState(T t3, float f10);

    void setBottomScrollEdgeEffect(T t3, String str);

    void setCustomAnimationOnSwipe(T t3, boolean z10);

    void setFullScreenSwipeEnabled(T t3, String str);

    void setFullScreenSwipeShadowEnabled(T t3, boolean z10);

    void setGestureEnabled(T t3, boolean z10);

    void setGestureResponseDistance(T t3, ReadableMap readableMap);

    void setHideKeyboardOnSwipe(T t3, boolean z10);

    void setHomeIndicatorHidden(T t3, boolean z10);

    void setLeftScrollEdgeEffect(T t3, String str);

    void setNativeBackButtonDismissalEnabled(T t3, boolean z10);

    void setNavigationBarColor(T t3, Integer num);

    void setNavigationBarHidden(T t3, boolean z10);

    void setNavigationBarTranslucent(T t3, boolean z10);

    void setPreventNativeDismiss(T t3, boolean z10);

    void setReplaceAnimation(T t3, String str);

    void setRightScrollEdgeEffect(T t3, String str);

    void setScreenId(T t3, String str);

    void setScreenOrientation(T t3, String str);

    void setSheetAllowedDetents(T t3, ReadableArray readableArray);

    void setSheetCornerRadius(T t3, float f10);

    void setSheetElevation(T t3, int i3);

    void setSheetExpandsWhenScrolledToEdge(T t3, boolean z10);

    void setSheetGrabberVisible(T t3, boolean z10);

    void setSheetInitialDetent(T t3, int i3);

    void setSheetLargestUndimmedDetent(T t3, int i3);

    void setStackAnimation(T t3, String str);

    void setStackPresentation(T t3, String str);

    void setStatusBarAnimation(T t3, String str);

    void setStatusBarColor(T t3, Integer num);

    void setStatusBarHidden(T t3, boolean z10);

    void setStatusBarStyle(T t3, String str);

    void setStatusBarTranslucent(T t3, boolean z10);

    void setSwipeDirection(T t3, String str);

    void setTopScrollEdgeEffect(T t3, String str);

    void setTransitionDuration(T t3, int i3);
}

package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface RNCWebViewManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void clearCache(T t3, boolean z10);

    void clearFormData(T t3);

    void clearHistory(T t3);

    void goBack(T t3);

    void goForward(T t3);

    void injectJavaScript(T t3, String str);

    void loadUrl(T t3, String str);

    void postMessage(T t3, String str);

    void reload(T t3);

    void requestFocus(T t3);

    void setAllowFileAccess(T t3, boolean z10);

    void setAllowFileAccessFromFileURLs(T t3, boolean z10);

    void setAllowUniversalAccessFromFileURLs(T t3, boolean z10);

    void setAllowingReadAccessToURL(T t3, String str);

    void setAllowsAirPlayForMediaPlayback(T t3, boolean z10);

    void setAllowsBackForwardNavigationGestures(T t3, boolean z10);

    void setAllowsFullscreenVideo(T t3, boolean z10);

    void setAllowsInlineMediaPlayback(T t3, boolean z10);

    void setAllowsLinkPreview(T t3, boolean z10);

    void setAllowsPictureInPictureMediaPlayback(T t3, boolean z10);

    void setAllowsProtectedMedia(T t3, boolean z10);

    void setAndroidLayerType(T t3, String str);

    void setApplicationNameForUserAgent(T t3, String str);

    void setAutoManageStatusBarEnabled(T t3, boolean z10);

    void setAutomaticallyAdjustContentInsets(T t3, boolean z10);

    void setBasicAuthCredential(T t3, ReadableMap readableMap);

    void setBounces(T t3, boolean z10);

    void setCacheEnabled(T t3, boolean z10);

    void setCacheMode(T t3, String str);

    void setContentInset(T t3, ReadableMap readableMap);

    void setContentInsetAdjustmentBehavior(T t3, String str);

    void setContentMode(T t3, String str);

    void setDataDetectorTypes(T t3, ReadableArray readableArray);

    void setDecelerationRate(T t3, double d10);

    void setDirectionalLockEnabled(T t3, boolean z10);

    void setDomStorageEnabled(T t3, boolean z10);

    void setDownloadingMessage(T t3, String str);

    void setEnableApplePay(T t3, boolean z10);

    void setForceDarkOn(T t3, boolean z10);

    void setFraudulentWebsiteWarningEnabled(T t3, boolean z10);

    void setGeolocationEnabled(T t3, boolean z10);

    void setHasOnFileDownload(T t3, boolean z10);

    void setHasOnOpenWindowEvent(T t3, boolean z10);

    void setHasOnScroll(T t3, boolean z10);

    void setHideKeyboardAccessoryView(T t3, boolean z10);

    void setIncognito(T t3, boolean z10);

    void setIndicatorStyle(T t3, String str);

    void setInjectedJavaScript(T t3, String str);

    void setInjectedJavaScriptBeforeContentLoaded(T t3, String str);

    void setInjectedJavaScriptBeforeContentLoadedForMainFrameOnly(T t3, boolean z10);

    void setInjectedJavaScriptForMainFrameOnly(T t3, boolean z10);

    void setInjectedJavaScriptObject(T t3, String str);

    void setJavaScriptCanOpenWindowsAutomatically(T t3, boolean z10);

    void setJavaScriptEnabled(T t3, boolean z10);

    void setKeyboardDisplayRequiresUserAction(T t3, boolean z10);

    void setLackPermissionToDownloadMessage(T t3, String str);

    void setLimitsNavigationsToAppBoundDomains(T t3, boolean z10);

    void setMediaCapturePermissionGrantType(T t3, String str);

    void setMediaPlaybackRequiresUserAction(T t3, boolean z10);

    void setMenuItems(T t3, ReadableArray readableArray);

    void setMessagingEnabled(T t3, boolean z10);

    void setMessagingModuleName(T t3, String str);

    void setMinimumFontSize(T t3, int i3);

    void setMixedContentMode(T t3, String str);

    void setNestedScrollEnabled(T t3, boolean z10);

    void setNewSource(T t3, ReadableMap readableMap);

    void setOverScrollMode(T t3, String str);

    void setPagingEnabled(T t3, boolean z10);

    void setPaymentRequestEnabled(T t3, boolean z10);

    void setPullToRefreshEnabled(T t3, boolean z10);

    void setRefreshControlLightMode(T t3, boolean z10);

    void setSaveFormDataDisabled(T t3, boolean z10);

    void setScalesPageToFit(T t3, boolean z10);

    void setScrollEnabled(T t3, boolean z10);

    void setSetBuiltInZoomControls(T t3, boolean z10);

    void setSetDisplayZoomControls(T t3, boolean z10);

    void setSetSupportMultipleWindows(T t3, boolean z10);

    void setSharedCookiesEnabled(T t3, boolean z10);

    void setShowsHorizontalScrollIndicator(T t3, boolean z10);

    void setShowsVerticalScrollIndicator(T t3, boolean z10);

    void setSuppressMenuItems(T t3, ReadableArray readableArray);

    void setTextInteractionEnabled(T t3, boolean z10);

    void setTextZoom(T t3, int i3);

    void setThirdPartyCookiesEnabled(T t3, boolean z10);

    void setUseSharedProcessPool(T t3, boolean z10);

    void setUserAgent(T t3, String str);

    void setWebviewDebuggingEnabled(T t3, boolean z10);

    void stopLoading(T t3);
}

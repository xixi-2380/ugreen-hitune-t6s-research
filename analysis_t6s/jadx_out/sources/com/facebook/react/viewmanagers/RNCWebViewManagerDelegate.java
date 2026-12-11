package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNCWebViewManagerInterface;
import com.realsil.sdk.bbpro.params.Mmi;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import okio.Utf8;
import org.apache.commons.codec.binary.BaseNCodec;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class RNCWebViewManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNCWebViewManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNCWebViewManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: receiveCommand */
    public void kotlinCompat$receiveCommand(T t3, String str, ReadableArray readableArray) {
        str.getClass();
        switch (str) {
            case "goBack":
                ((RNCWebViewManagerInterface) this.mViewManager).goBack(t3);
                break;
            case "stopLoading":
                ((RNCWebViewManagerInterface) this.mViewManager).stopLoading(t3);
                break;
            case "reload":
                ((RNCWebViewManagerInterface) this.mViewManager).reload(t3);
                break;
            case "clearCache":
                ((RNCWebViewManagerInterface) this.mViewManager).clearCache(t3, readableArray.getBoolean(0));
                break;
            case "goForward":
                ((RNCWebViewManagerInterface) this.mViewManager).goForward(t3);
                break;
            case "clearFormData":
                ((RNCWebViewManagerInterface) this.mViewManager).clearFormData(t3);
                break;
            case "loadUrl":
                ((RNCWebViewManagerInterface) this.mViewManager).loadUrl(t3, readableArray.getString(0));
                break;
            case "clearHistory":
                ((RNCWebViewManagerInterface) this.mViewManager).clearHistory(t3);
                break;
            case "requestFocus":
                ((RNCWebViewManagerInterface) this.mViewManager).requestFocus(t3);
                break;
            case "postMessage":
                ((RNCWebViewManagerInterface) this.mViewManager).postMessage(t3, readableArray.getString(0));
                break;
            case "injectJavaScript":
                ((RNCWebViewManagerInterface) this.mViewManager).injectJavaScript(t3, readableArray.getString(0));
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: setProperty */
    public void kotlinCompat$setProperty(T t3, String str, Object obj) {
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -2014672109:
                if (str.equals("allowFileAccessFromFileURLs")) {
                    b10 = 0;
                }
                break;
            case -1843391113:
                if (str.equals("sharedCookiesEnabled")) {
                    b10 = 1;
                }
                break;
            case -1821622534:
                if (str.equals("allowsPictureInPictureMediaPlayback")) {
                    b10 = 2;
                }
                break;
            case -1737229888:
                if (str.equals("allowsProtectedMedia")) {
                    b10 = 3;
                }
                break;
            case -1725560121:
                if (str.equals("saveFormDataDisabled")) {
                    b10 = 4;
                }
                break;
            case -1714115364:
                if (str.equals("textInteractionEnabled")) {
                    b10 = 5;
                }
                break;
            case -1682637480:
                if (str.equals("paymentRequestEnabled")) {
                    b10 = 6;
                }
                break;
            case -1646494270:
                if (str.equals("injectedJavaScriptBeforeContentLoaded")) {
                    b10 = 7;
                }
                break;
            case -1642362548:
                if (str.equals("directionalLockEnabled")) {
                    b10 = 8;
                }
                break;
            case -1607633676:
                if (str.equals("javaScriptEnabled")) {
                    b10 = 9;
                }
                break;
            case -1562001507:
                if (str.equals("messagingEnabled")) {
                    b10 = 10;
                }
                break;
            case -1560813342:
                if (str.equals("indicatorStyle")) {
                    b10 = 11;
                }
                break;
            case -1555578679:
                if (str.equals("dataDetectorTypes")) {
                    b10 = 12;
                }
                break;
            case -1547082335:
                if (str.equals("menuItems")) {
                    b10 = 13;
                }
                break;
            case -1423657812:
                if (str.equals("incognito")) {
                    b10 = 14;
                }
                break;
            case -1397361343:
                if (str.equals("allowingReadAccessToURL")) {
                    b10 = 15;
                }
                break;
            case -1321236988:
                if (str.equals("overScrollMode")) {
                    b10 = 16;
                }
                break;
            case -1151046732:
                if (str.equals("scrollEnabled")) {
                    b10 = 17;
                }
                break;
            case -1150480790:
                if (str.equals("keyboardDisplayRequiresUserAction")) {
                    b10 = 18;
                }
                break;
            case -1146673624:
                if (str.equals("domStorageEnabled")) {
                    b10 = 19;
                }
                break;
            case -1138577980:
                if (str.equals("allowsLinkPreview")) {
                    b10 = 20;
                }
                break;
            case -1009029441:
                if (str.equals("useSharedProcessPool")) {
                    b10 = 21;
                }
                break;
            case -1003454816:
                if (str.equals("textZoom")) {
                    b10 = 22;
                }
                break;
            case -922092170:
                if (str.equals("showsVerticalScrollIndicator")) {
                    b10 = BinaryMemcacheOpcodes.QUITQ;
                }
                break;
            case -906998080:
                if (str.equals("forceDarkOn")) {
                    b10 = BinaryMemcacheOpcodes.FLUSHQ;
                }
                break;
            case -800676066:
                if (str.equals("minimumFontSize")) {
                    b10 = BinaryMemcacheOpcodes.APPENDQ;
                }
                break;
            case -735485938:
                if (str.equals("hideKeyboardAccessoryView")) {
                    b10 = BinaryMemcacheOpcodes.PREPENDQ;
                }
                break;
            case -728016272:
                if (str.equals("allowUniversalAccessFromFileURLs")) {
                    b10 = 27;
                }
                break;
            case -726941883:
                if (str.equals("mediaCapturePermissionGrantType")) {
                    b10 = BinaryMemcacheOpcodes.TOUCH;
                }
                break;
            case -600226341:
                if (str.equals("newSource")) {
                    b10 = BinaryMemcacheOpcodes.GAT;
                }
                break;
            case -572048675:
                if (str.equals("hasOnFileDownload")) {
                    b10 = BinaryMemcacheOpcodes.GATQ;
                }
                break;
            case -553792443:
                if (str.equals("cacheMode")) {
                    b10 = 31;
                }
                break;
            case -502352363:
                if (str.equals("pagingEnabled")) {
                    b10 = 32;
                }
                break;
            case -389349956:
                if (str.equals("contentMode")) {
                    b10 = 33;
                }
                break;
            case -380199621:
                if (str.equals("messagingModuleName")) {
                    b10 = 34;
                }
                break;
            case -305041273:
                if (str.equals("hasOnOpenWindowEvent")) {
                    b10 = BinaryMemcacheOpcodes.GATK;
                }
                break;
            case -227577491:
                if (str.equals("javaScriptCanOpenWindowsAutomatically")) {
                    b10 = BinaryMemcacheOpcodes.GATKQ;
                }
                break;
            case -181845559:
                if (str.equals("setDisplayZoomControls")) {
                    b10 = 37;
                }
                break;
            case -128312874:
                if (str.equals("allowsFullscreenVideo")) {
                    b10 = 38;
                }
                break;
            case -127745027:
                if (str.equals("nestedScrollEnabled")) {
                    b10 = 39;
                }
                break;
            case -104290151:
                if (str.equals("injectedJavaScriptBeforeContentLoadedForMainFrameOnly")) {
                    b10 = 40;
                }
                break;
            case 70220358:
                if (str.equals("hasOnScroll")) {
                    b10 = 41;
                }
                break;
            case 70310635:
                if (str.equals("bounces")) {
                    b10 = 42;
                }
                break;
            case 97678726:
                if (str.equals("setSupportMultipleWindows")) {
                    b10 = 43;
                }
                break;
            case 138148216:
                if (str.equals("lackPermissionToDownloadMessage")) {
                    b10 = HttpConstants.COMMA;
                }
                break;
            case 215255965:
                if (str.equals("injectedJavaScript")) {
                    b10 = 45;
                }
                break;
            case 226157789:
                if (str.equals("automaticallyAdjustContentInsets")) {
                    b10 = 46;
                }
                break;
            case 311430650:
                if (str.equals("userAgent")) {
                    b10 = 47;
                }
                break;
            case 368381276:
                if (str.equals("allowsInlineMediaPlayback")) {
                    b10 = 48;
                }
                break;
            case 397237599:
                if (str.equals("cacheEnabled")) {
                    b10 = 49;
                }
                break;
            case 441950324:
                if (str.equals("injectedJavaScriptForMainFrameOnly")) {
                    b10 = Mmi.AU_MMI_AV_PLAY_PAUSE;
                }
                break;
            case 475851404:
                if (str.equals("webviewDebuggingEnabled")) {
                    b10 = Mmi.AU_MMI_AV_STOP;
                }
                break;
            case 496513340:
                if (str.equals("injectedJavaScriptObject")) {
                    b10 = Mmi.AU_MMAU_MMI_AV_FWD;
                }
                break;
            case 590869196:
                if (str.equals("applicationNameForUserAgent")) {
                    b10 = Mmi.AU_MMI_AV_BWD;
                }
                break;
            case 760962753:
                if (str.equals("mixedContentMode")) {
                    b10 = Mmi.AU_MMI_AV_FASTFORWARD;
                }
                break;
            case 811343908:
                if (str.equals("contentInset")) {
                    b10 = Mmi.AU_MMI_AV_REWIND;
                }
                break;
            case 830951634:
                if (str.equals("allowsBackForwardNavigationGestures")) {
                    b10 = Mmi.AU_MMI_AV_EQ_MODE_UP;
                }
                break;
            case 1076208106:
                if (str.equals("allowsAirPlayForMediaPlayback")) {
                    b10 = Mmi.AU_MMI_AV_EQ_MODE_DOWN;
                }
                break;
            case 1138246185:
                if (str.equals("allowFileAccess")) {
                    b10 = 58;
                }
                break;
            case 1170796208:
                if (str.equals("limitsNavigationsToAppBoundDomains")) {
                    b10 = 59;
                }
                break;
            case 1177556938:
                if (str.equals("setBuiltInZoomControls")) {
                    b10 = Mmi.AU_MMI_AV_REWIND_RELEASE;
                }
                break;
            case 1219945382:
                if (str.equals("pullToRefreshEnabled")) {
                    b10 = 61;
                }
                break;
            case 1244240887:
                if (str.equals("refreshControlLightMode")) {
                    b10 = Mmi.AU_MMI_DEV_SPK_UNMUTE;
                }
                break;
            case 1309684816:
                if (str.equals("fraudulentWebsiteWarningEnabled")) {
                    b10 = Utf8.REPLACEMENT_BYTE;
                }
                break;
            case 1344414299:
                if (str.equals("geolocationEnabled")) {
                    b10 = 64;
                }
                break;
            case 1359182925:
                if (str.equals("downloadingMessage")) {
                    b10 = 65;
                }
                break;
            case 1512859629:
                if (str.equals("basicAuthCredential")) {
                    b10 = 66;
                }
                break;
            case 1523258769:
                if (str.equals("enableApplePay")) {
                    b10 = 67;
                }
                break;
            case 1774874798:
                if (str.equals("mediaPlaybackRequiresUserAction")) {
                    b10 = 68;
                }
                break;
            case 1812525393:
                if (str.equals("thirdPartyCookiesEnabled")) {
                    b10 = 69;
                }
                break;
            case 1813472596:
                if (str.equals("autoManageStatusBarEnabled")) {
                    b10 = 70;
                }
                break;
            case 1850310268:
                if (str.equals("androidLayerType")) {
                    b10 = 71;
                }
                break;
            case 1868864108:
                if (str.equals("suppressMenuItems")) {
                    b10 = 72;
                }
                break;
            case 1915931784:
                if (str.equals("showsHorizontalScrollIndicator")) {
                    b10 = 73;
                }
                break;
            case 2074641374:
                if (str.equals("scalesPageToFit")) {
                    b10 = 74;
                }
                break;
            case 2129019807:
                if (str.equals("decelerationRate")) {
                    b10 = 75;
                }
                break;
            case 2146755107:
                if (str.equals("contentInsetAdjustmentBehavior")) {
                    b10 = 76;
                }
                break;
        }
        switch (b10) {
            case 0:
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowFileAccessFromFileURLs(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 1:
                ((RNCWebViewManagerInterface) this.mViewManager).setSharedCookiesEnabled(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 2:
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowsPictureInPictureMediaPlayback(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 3:
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowsProtectedMedia(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 4:
                ((RNCWebViewManagerInterface) this.mViewManager).setSaveFormDataDisabled(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 5:
                ((RNCWebViewManagerInterface) this.mViewManager).setTextInteractionEnabled(t3, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 6:
                ((RNCWebViewManagerInterface) this.mViewManager).setPaymentRequestEnabled(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 7:
                ((RNCWebViewManagerInterface) this.mViewManager).setInjectedJavaScriptBeforeContentLoaded(t3, obj != null ? (String) obj : null);
                break;
            case 8:
                ((RNCWebViewManagerInterface) this.mViewManager).setDirectionalLockEnabled(t3, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 9:
                ((RNCWebViewManagerInterface) this.mViewManager).setJavaScriptEnabled(t3, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 10:
                ((RNCWebViewManagerInterface) this.mViewManager).setMessagingEnabled(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 11:
                ((RNCWebViewManagerInterface) this.mViewManager).setIndicatorStyle(t3, (String) obj);
                break;
            case 12:
                ((RNCWebViewManagerInterface) this.mViewManager).setDataDetectorTypes(t3, (ReadableArray) obj);
                break;
            case 13:
                ((RNCWebViewManagerInterface) this.mViewManager).setMenuItems(t3, (ReadableArray) obj);
                break;
            case 14:
                ((RNCWebViewManagerInterface) this.mViewManager).setIncognito(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 15:
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowingReadAccessToURL(t3, obj != null ? (String) obj : null);
                break;
            case 16:
                ((RNCWebViewManagerInterface) this.mViewManager).setOverScrollMode(t3, obj != null ? (String) obj : null);
                break;
            case 17:
                ((RNCWebViewManagerInterface) this.mViewManager).setScrollEnabled(t3, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 18:
                ((RNCWebViewManagerInterface) this.mViewManager).setKeyboardDisplayRequiresUserAction(t3, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 19:
                ((RNCWebViewManagerInterface) this.mViewManager).setDomStorageEnabled(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 20:
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowsLinkPreview(t3, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 21:
                ((RNCWebViewManagerInterface) this.mViewManager).setUseSharedProcessPool(t3, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 22:
                ((RNCWebViewManagerInterface) this.mViewManager).setTextZoom(t3, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 23:
                ((RNCWebViewManagerInterface) this.mViewManager).setShowsVerticalScrollIndicator(t3, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 24:
                ((RNCWebViewManagerInterface) this.mViewManager).setForceDarkOn(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 25:
                ((RNCWebViewManagerInterface) this.mViewManager).setMinimumFontSize(t3, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 26:
                ((RNCWebViewManagerInterface) this.mViewManager).setHideKeyboardAccessoryView(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 27:
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowUniversalAccessFromFileURLs(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 28:
                ((RNCWebViewManagerInterface) this.mViewManager).setMediaCapturePermissionGrantType(t3, (String) obj);
                break;
            case 29:
                ((RNCWebViewManagerInterface) this.mViewManager).setNewSource(t3, (ReadableMap) obj);
                break;
            case 30:
                ((RNCWebViewManagerInterface) this.mViewManager).setHasOnFileDownload(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 31:
                ((RNCWebViewManagerInterface) this.mViewManager).setCacheMode(t3, (String) obj);
                break;
            case 32:
                ((RNCWebViewManagerInterface) this.mViewManager).setPagingEnabled(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 33:
                ((RNCWebViewManagerInterface) this.mViewManager).setContentMode(t3, (String) obj);
                break;
            case 34:
                ((RNCWebViewManagerInterface) this.mViewManager).setMessagingModuleName(t3, obj != null ? (String) obj : null);
                break;
            case 35:
                ((RNCWebViewManagerInterface) this.mViewManager).setHasOnOpenWindowEvent(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 36:
                ((RNCWebViewManagerInterface) this.mViewManager).setJavaScriptCanOpenWindowsAutomatically(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 37:
                ((RNCWebViewManagerInterface) this.mViewManager).setSetDisplayZoomControls(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 38:
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowsFullscreenVideo(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 39:
                ((RNCWebViewManagerInterface) this.mViewManager).setNestedScrollEnabled(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 40:
                ((RNCWebViewManagerInterface) this.mViewManager).setInjectedJavaScriptBeforeContentLoadedForMainFrameOnly(t3, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 41:
                ((RNCWebViewManagerInterface) this.mViewManager).setHasOnScroll(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 42:
                ((RNCWebViewManagerInterface) this.mViewManager).setBounces(t3, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 43:
                ((RNCWebViewManagerInterface) this.mViewManager).setSetSupportMultipleWindows(t3, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 44:
                ((RNCWebViewManagerInterface) this.mViewManager).setLackPermissionToDownloadMessage(t3, obj != null ? (String) obj : null);
                break;
            case 45:
                ((RNCWebViewManagerInterface) this.mViewManager).setInjectedJavaScript(t3, obj != null ? (String) obj : null);
                break;
            case 46:
                ((RNCWebViewManagerInterface) this.mViewManager).setAutomaticallyAdjustContentInsets(t3, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 47:
                ((RNCWebViewManagerInterface) this.mViewManager).setUserAgent(t3, obj != null ? (String) obj : null);
                break;
            case 48:
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowsInlineMediaPlayback(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 49:
                ((RNCWebViewManagerInterface) this.mViewManager).setCacheEnabled(t3, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 50:
                ((RNCWebViewManagerInterface) this.mViewManager).setInjectedJavaScriptForMainFrameOnly(t3, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 51:
                ((RNCWebViewManagerInterface) this.mViewManager).setWebviewDebuggingEnabled(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 52:
                ((RNCWebViewManagerInterface) this.mViewManager).setInjectedJavaScriptObject(t3, obj != null ? (String) obj : null);
                break;
            case 53:
                ((RNCWebViewManagerInterface) this.mViewManager).setApplicationNameForUserAgent(t3, obj != null ? (String) obj : null);
                break;
            case 54:
                ((RNCWebViewManagerInterface) this.mViewManager).setMixedContentMode(t3, (String) obj);
                break;
            case 55:
                ((RNCWebViewManagerInterface) this.mViewManager).setContentInset(t3, (ReadableMap) obj);
                break;
            case 56:
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowsBackForwardNavigationGestures(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 57:
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowsAirPlayForMediaPlayback(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 58:
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowFileAccess(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 59:
                ((RNCWebViewManagerInterface) this.mViewManager).setLimitsNavigationsToAppBoundDomains(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 60:
                ((RNCWebViewManagerInterface) this.mViewManager).setSetBuiltInZoomControls(t3, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 61:
                ((RNCWebViewManagerInterface) this.mViewManager).setPullToRefreshEnabled(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 62:
                ((RNCWebViewManagerInterface) this.mViewManager).setRefreshControlLightMode(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 63:
                ((RNCWebViewManagerInterface) this.mViewManager).setFraudulentWebsiteWarningEnabled(t3, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 64:
                ((RNCWebViewManagerInterface) this.mViewManager).setGeolocationEnabled(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 65:
                ((RNCWebViewManagerInterface) this.mViewManager).setDownloadingMessage(t3, obj != null ? (String) obj : null);
                break;
            case 66:
                ((RNCWebViewManagerInterface) this.mViewManager).setBasicAuthCredential(t3, (ReadableMap) obj);
                break;
            case 67:
                ((RNCWebViewManagerInterface) this.mViewManager).setEnableApplePay(t3, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 68:
                ((RNCWebViewManagerInterface) this.mViewManager).setMediaPlaybackRequiresUserAction(t3, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 69:
                ((RNCWebViewManagerInterface) this.mViewManager).setThirdPartyCookiesEnabled(t3, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 70:
                ((RNCWebViewManagerInterface) this.mViewManager).setAutoManageStatusBarEnabled(t3, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 71:
                ((RNCWebViewManagerInterface) this.mViewManager).setAndroidLayerType(t3, (String) obj);
                break;
            case 72:
                ((RNCWebViewManagerInterface) this.mViewManager).setSuppressMenuItems(t3, (ReadableArray) obj);
                break;
            case 73:
                ((RNCWebViewManagerInterface) this.mViewManager).setShowsHorizontalScrollIndicator(t3, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 74:
                ((RNCWebViewManagerInterface) this.mViewManager).setScalesPageToFit(t3, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 75:
                ((RNCWebViewManagerInterface) this.mViewManager).setDecelerationRate(t3, obj == null ? 0.0d : ((Double) obj).doubleValue());
                break;
            case BaseNCodec.MIME_CHUNK_SIZE /* 76 */:
                ((RNCWebViewManagerInterface) this.mViewManager).setContentInsetAdjustmentBehavior(t3, (String) obj);
                break;
            default:
                super.kotlinCompat$setProperty(t3, str, obj);
                break;
        }
    }
}

package com.reactnativecommunity.webview;

import C4.C0168c;
import android.app.DownloadManager;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.util.Log;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.MimeTypeMap;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.common.MapBuilder;
import com.facebook.react.common.build.ReactBuildConfig;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.ViewManagerDelegate;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.viewmanagers.RNCWebViewManagerDelegate;
import com.facebook.react.viewmanagers.RNCWebViewManagerInterface;
import com.facebook.react.views.scroll.ReactScrollViewHelper;
import com.facebook.react.views.scroll.ScrollEventType;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.text.x;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@ReactModule(name = "RNCWebView")
public class RNCWebViewManager extends ViewGroupManager<r> implements RNCWebViewManagerInterface<r> {
    private final ViewManagerDelegate<r> mDelegate = new RNCWebViewManagerDelegate(this);
    private final m mRNCWebViewManagerImpl = new m();

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Integer> getCommandsMap() {
        this.mRNCWebViewManagerImpl.getClass();
        return MapBuilder.builder().put("goBack", 1).put("goForward", 2).put("reload", 3).put("stopLoading", 4).put("postMessage", 5).put("injectJavaScript", 6).put("loadUrl", 7).put("requestFocus", 8).put("clearFormData", 1000).put("clearCache", 1001).put("clearHistory", 1002).build();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public ViewManagerDelegate<r> getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = MapBuilder.newHashMap();
        }
        exportedCustomDirectEventTypeConstants.put("topLoadingStart", MapBuilder.of("registrationName", "onLoadingStart"));
        exportedCustomDirectEventTypeConstants.put("topLoadingFinish", MapBuilder.of("registrationName", "onLoadingFinish"));
        exportedCustomDirectEventTypeConstants.put("topLoadingError", MapBuilder.of("registrationName", "onLoadingError"));
        exportedCustomDirectEventTypeConstants.put("topLoadingSubResourceError", MapBuilder.of("registrationName", "onLoadingSubResourceError"));
        exportedCustomDirectEventTypeConstants.put("topMessage", MapBuilder.of("registrationName", "onMessage"));
        exportedCustomDirectEventTypeConstants.put("topLoadingProgress", MapBuilder.of("registrationName", "onLoadingProgress"));
        exportedCustomDirectEventTypeConstants.put("topShouldStartLoadWithRequest", MapBuilder.of("registrationName", "onShouldStartLoadWithRequest"));
        exportedCustomDirectEventTypeConstants.put(ScrollEventType.getJSEventName(ScrollEventType.SCROLL), MapBuilder.of("registrationName", "onScroll"));
        exportedCustomDirectEventTypeConstants.put("topHttpError", MapBuilder.of("registrationName", "onHttpError"));
        exportedCustomDirectEventTypeConstants.put("topRenderProcessGone", MapBuilder.of("registrationName", "onRenderProcessGone"));
        exportedCustomDirectEventTypeConstants.put("topCustomMenuSelection", MapBuilder.of("registrationName", "onCustomMenuSelection"));
        exportedCustomDirectEventTypeConstants.put("topOpenWindow", MapBuilder.of("registrationName", "onOpenWindow"));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNCWebView";
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void setAllowingReadAccessToURL(r rVar, String str) {
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void setAllowsAirPlayForMediaPlayback(r rVar, boolean z10) {
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void setAllowsBackForwardNavigationGestures(r rVar, boolean z10) {
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void setAllowsInlineMediaPlayback(r rVar, boolean z10) {
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void setAllowsLinkPreview(r rVar, boolean z10) {
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void setAllowsPictureInPictureMediaPlayback(r rVar, boolean z10) {
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void setAutoManageStatusBarEnabled(r rVar, boolean z10) {
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void setAutomaticallyAdjustContentInsets(r rVar, boolean z10) {
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void setBounces(r rVar, boolean z10) {
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void setContentInset(r rVar, ReadableMap readableMap) {
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void setContentInsetAdjustmentBehavior(r rVar, String str) {
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void setContentMode(r rVar, String str) {
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void setDataDetectorTypes(r rVar, ReadableArray readableArray) {
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void setDecelerationRate(r rVar, double d10) {
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void setDirectionalLockEnabled(r rVar, boolean z10) {
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void setEnableApplePay(r rVar, boolean z10) {
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void setFraudulentWebsiteWarningEnabled(r rVar, boolean z10) {
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void setHasOnFileDownload(r rVar, boolean z10) {
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void setHideKeyboardAccessoryView(r rVar, boolean z10) {
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void setIndicatorStyle(r rVar, String str) {
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void setKeyboardDisplayRequiresUserAction(r rVar, boolean z10) {
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void setLimitsNavigationsToAppBoundDomains(r rVar, boolean z10) {
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void setMediaCapturePermissionGrantType(r rVar, String str) {
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void setPagingEnabled(r rVar, boolean z10) {
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void setPullToRefreshEnabled(r rVar, boolean z10) {
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void setRefreshControlLightMode(r rVar, boolean z10) {
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void setScrollEnabled(r rVar, boolean z10) {
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void setSharedCookiesEnabled(r rVar, boolean z10) {
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "suppressMenuItems")
    public void setSuppressMenuItems(r rVar, ReadableArray readableArray) {
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void setTextInteractionEnabled(r rVar, boolean z10) {
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void setUseSharedProcessPool(r rVar, boolean z10) {
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(ThemedReactContext themedReactContext, r rVar) {
        g webView = rVar.getWebView();
        h hVar = new h();
        hVar.f25180a = false;
        hVar.f25181b = null;
        hVar.c = null;
        webView.setWebViewClient(hVar);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void clearCache(r rVar, boolean z10) {
        rVar.getWebView().clearCache(z10);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void clearFormData(r rVar) {
        rVar.getWebView().clearFormData();
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void clearHistory(r rVar) {
        rVar.getWebView().clearHistory();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public r createViewInstance(ThemedReactContext context) {
        final m mVar = this.mRNCWebViewManagerImpl;
        mVar.getClass();
        kotlin.jvm.internal.h.g(context, "context");
        final g gVar = new g(context);
        gVar.f25169d = null;
        gVar.f25170e = false;
        gVar.f25174i = false;
        gVar.k = false;
        gVar.f25175l = false;
        gVar.f25179p = null;
        gVar.f25172g = (RNCWebViewMessagingModule) ((ThemedReactContext) gVar.getContext()).getReactApplicationContext().getJSModule(RNCWebViewMessagingModule.class);
        C0168c c0168c = new C0168c();
        c0168c.f591a = false;
        gVar.f25176m = c0168c;
        mVar.b(gVar);
        context.addLifecycleEventListener(gVar);
        WebSettings settings = gVar.getSettings();
        kotlin.jvm.internal.h.f(settings, "getSettings(...)");
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setDomStorageEnabled(true);
        settings.setSupportMultipleWindows(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setMixedContentMode(1);
        gVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        if (ReactBuildConfig.DEBUG) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
        gVar.setDownloadListener(new DownloadListener() { // from class: com.reactnativecommunity.webview.j
            @Override // android.webkit.DownloadListener
            public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                String strSubstring;
                int iLastIndexOf;
                String strDecode;
                int iLastIndexOf2;
                m mVar2 = mVar;
                RNCWebViewModule rNCWebViewModule = (RNCWebViewModule) gVar.getReactApplicationContext().getNativeModule(RNCWebViewModule.class);
                if (rNCWebViewModule == null) {
                    return;
                }
                try {
                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
                    Pattern pattern = s.f25205a;
                    String strSubstring2 = null;
                    if (str3 != null) {
                        try {
                            Matcher matcher = s.f25205a.matcher(str3);
                            if (!matcher.find()) {
                                strSubstring = null;
                            } else if (matcher.group(3) == null || matcher.group(4) == null) {
                                strSubstring = matcher.group(2);
                            } else {
                                try {
                                    strSubstring = URLDecoder.decode(matcher.group(4), matcher.group(3).isEmpty() ? "UTF-8" : matcher.group(3));
                                } catch (UnsupportedEncodingException unused) {
                                    strSubstring = matcher.group(2);
                                }
                            }
                        } catch (IllegalStateException unused2) {
                        }
                        if (strSubstring != null && (iLastIndexOf = strSubstring.lastIndexOf(47) + 1) > 0) {
                            strSubstring = strSubstring.substring(iLastIndexOf);
                        }
                    } else {
                        strSubstring = null;
                    }
                    if (strSubstring == null && (strDecode = Uri.decode(str)) != null) {
                        int iIndexOf = strDecode.indexOf(63);
                        if (iIndexOf > 0) {
                            strDecode = strDecode.substring(0, iIndexOf);
                        }
                        if (!strDecode.endsWith("/") && (iLastIndexOf2 = strDecode.lastIndexOf(47) + 1) > 0) {
                            strSubstring = strDecode.substring(iLastIndexOf2);
                        }
                    }
                    if (strSubstring == null) {
                        strSubstring = "downloadfile";
                    }
                    int iIndexOf2 = strSubstring.indexOf(46);
                    if (iIndexOf2 < 0) {
                        if (str4 != null && (strSubstring2 = MimeTypeMap.getSingleton().getExtensionFromMimeType(str4)) != null) {
                            strSubstring2 = ".".concat(strSubstring2);
                        }
                        if (strSubstring2 == null) {
                            if (str4 == null || !str4.toLowerCase(Locale.ROOT).startsWith("text/")) {
                                strSubstring2 = ".bin";
                            } else {
                                strSubstring2 = str4.equalsIgnoreCase("text/html") ? ".html" : ".txt";
                            }
                        }
                    } else {
                        if (str4 != null) {
                            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(strSubstring.substring(strSubstring.lastIndexOf(46) + 1));
                            if (mimeTypeFromExtension != null && !mimeTypeFromExtension.equalsIgnoreCase(str4) && (strSubstring2 = MimeTypeMap.getSingleton().getExtensionFromMimeType(str4)) != null) {
                                strSubstring2 = ".".concat(strSubstring2);
                            }
                        }
                        if (strSubstring2 == null) {
                            strSubstring2 = strSubstring.substring(iIndexOf2);
                        }
                        strSubstring = strSubstring.substring(0, iIndexOf2);
                    }
                    String str5 = strSubstring + strSubstring2;
                    kotlin.jvm.internal.h.d(str5);
                    String strReplace = n.f25194a.replace(str5, "_");
                    String strK = D0.c.k("Downloading ", strReplace);
                    try {
                        URL url = new URL(str);
                        request.addRequestHeader(HttpHeaders.Names.COOKIE, CookieManager.getInstance().getCookie(url.getProtocol() + "://" + url.getHost()));
                    } catch (MalformedURLException e10) {
                        mVar2.getClass();
                        Log.w("RNCWebViewManagerImpl", "Error getting cookie for DownloadManager", e10);
                    }
                    request.addRequestHeader("User-Agent", str2);
                    request.setTitle(strReplace);
                    request.setDescription(strK);
                    request.allowScanningByMediaScanner();
                    request.setNotificationVisibility(1);
                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, strReplace);
                    rNCWebViewModule.setDownloadRequest(request);
                    String str6 = mVar2.c;
                    if (str6 == null) {
                        str6 = "Downloading";
                    }
                    String str7 = mVar2.f25189d;
                    if (str7 == null) {
                        str7 = "Cannot download files as permission was denied. Please provide permission to write to storage, in order to download files.";
                    }
                    if (rNCWebViewModule.grantFileDownloaderPermissions(str6, str7)) {
                        String str8 = mVar2.c;
                        rNCWebViewModule.downloadFile(str8 != null ? str8 : "Downloading");
                    }
                } catch (IllegalArgumentException e11) {
                    mVar2.getClass();
                    Log.w("RNCWebViewManagerImpl", "Unsupported URI, aborting download", e11);
                }
            }
        });
        return new r(context, gVar);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void goBack(r rVar) {
        rVar.getWebView().goBack();
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void goForward(r rVar) {
        rVar.getWebView().goForward();
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void injectJavaScript(r rVar, String str) {
        rVar.getWebView().evaluateJavascript(str, null);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void loadUrl(r rVar, String str) {
        rVar.getWebView().loadUrl(str);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(r viewWrapper) {
        byte[] bytes;
        super.onAfterUpdateTransaction(viewWrapper);
        m mVar = this.mRNCWebViewManagerImpl;
        mVar.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        ReadableMap readableMap = mVar.f25191f;
        if (readableMap != null) {
            g webView = viewWrapper.getWebView();
            if (readableMap.hasKey("html")) {
                String string = readableMap.getString("html");
                String string2 = readableMap.hasKey("baseUrl") ? readableMap.getString("baseUrl") : "";
                kotlin.jvm.internal.h.d(string);
                webView.loadDataWithBaseURL(string2, string, "text/html", "UTF-8", null);
            } else if (readableMap.hasKey("uri")) {
                String string3 = readableMap.getString("uri");
                String url = webView.getUrl();
                if (url == null || !url.equals(string3)) {
                    if (readableMap.hasKey("method") && x.n0(readableMap.getString("method"), "POST", true)) {
                        if (readableMap.hasKey("body")) {
                            String string4 = readableMap.getString("body");
                            try {
                                kotlin.jvm.internal.h.d(string4);
                                Charset charsetForName = Charset.forName("UTF-8");
                                kotlin.jvm.internal.h.f(charsetForName, "forName(...)");
                                bytes = string4.getBytes(charsetForName);
                                kotlin.jvm.internal.h.f(bytes, "getBytes(...)");
                            } catch (UnsupportedEncodingException unused) {
                                kotlin.jvm.internal.h.d(string4);
                                bytes = string4.getBytes(kotlin.text.c.f35000a);
                                kotlin.jvm.internal.h.f(bytes, "getBytes(...)");
                            }
                        } else {
                            bytes = null;
                        }
                        if (bytes == null) {
                            bytes = new byte[0];
                        }
                        kotlin.jvm.internal.h.d(string3);
                        webView.postUrl(string3, bytes);
                    } else {
                        HashMap map = new HashMap();
                        if (readableMap.hasKey("headers")) {
                            ReadableArray array = readableMap.getArray("headers");
                            kotlin.jvm.internal.h.d(array);
                            Iterator<Object> it = array.toArrayList().iterator();
                            kotlin.jvm.internal.h.f(it, "iterator(...)");
                            while (it.hasNext()) {
                                Object next = it.next();
                                kotlin.jvm.internal.h.e(next, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
                                HashMap map2 = (HashMap) next;
                                String str = (String) map2.get("name");
                                if (str == null) {
                                    str = "";
                                }
                                String str2 = (String) map2.get(TmpConstant.PROPERTY_VALUE);
                                if (str2 == null) {
                                    str2 = "";
                                }
                                Locale ENGLISH = Locale.ENGLISH;
                                kotlin.jvm.internal.h.f(ENGLISH, "ENGLISH");
                                String lowerCase = str.toLowerCase(ENGLISH);
                                kotlin.jvm.internal.h.f(lowerCase, "toLowerCase(...)");
                                if ("user-agent".equals(lowerCase)) {
                                    webView.getSettings().setUserAgentString(str2);
                                } else {
                                    map.put(str, str2);
                                }
                            }
                        }
                        kotlin.jvm.internal.h.d(string3);
                        webView.loadUrl(string3, map);
                    }
                }
            } else {
                webView.loadUrl("about:blank");
            }
        }
        mVar.f25191f = null;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(r viewWrapper) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        g webView = viewWrapper.getWebView();
        webView.getThemedReactContext().removeLifecycleEventListener(webView);
        webView.setWebViewClient(null);
        webView.destroy();
        webView.f25178o = null;
        super.onDropViewInstance(viewWrapper);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void postMessage(r rVar, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data", str);
            rVar.getWebView().evaluateJavascript("(function () {var event;var data = " + jSONObject.toString() + ";try {event = new MessageEvent('message', data);} catch (e) {event = document.createEvent('MessageEvent');event.initMessageEvent('message', true, true, data.data, data.origin, data.lastEventId, data.source);}document.dispatchEvent(event);})();", null);
        } catch (JSONException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(r rVar, String str, ReadableArray readableArray) {
        super.receiveCommand(rVar, str, readableArray);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void reload(r rVar) {
        rVar.getWebView().reload();
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void requestFocus(r rVar) {
        rVar.requestFocus();
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "allowFileAccess")
    public void setAllowFileAccess(r viewWrapper, boolean z10) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setAllowFileAccess(z10);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "allowFileAccessFromFileURLs")
    public void setAllowFileAccessFromFileURLs(r viewWrapper, boolean z10) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setAllowFileAccessFromFileURLs(z10);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "allowUniversalAccessFromFileURLs")
    public void setAllowUniversalAccessFromFileURLs(r viewWrapper, boolean z10) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setAllowUniversalAccessFromFileURLs(z10);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "allowsFullscreenVideo")
    public void setAllowsFullscreenVideo(r viewWrapper, boolean z10) {
        m mVar = this.mRNCWebViewManagerImpl;
        mVar.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        g webView = viewWrapper.getWebView();
        mVar.f25187a = z10;
        mVar.b(webView);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "allowsProtectedMedia")
    public void setAllowsProtectedMedia(r viewWrapper, boolean z10) {
        WebChromeClient webChromeClient;
        m mVar = this.mRNCWebViewManagerImpl;
        mVar.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        g webView = viewWrapper.getWebView();
        mVar.f25188b = z10;
        if (Build.VERSION.SDK_INT < 26 || (webChromeClient = webView.getWebChromeClient()) == null || !(webChromeClient instanceof c)) {
            return;
        }
        ((c) webChromeClient).k = z10;
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "androidLayerType")
    public void setAndroidLayerType(r viewWrapper, String str) {
        int i3;
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        g webView = viewWrapper.getWebView();
        if (kotlin.jvm.internal.h.b(str, "hardware")) {
            i3 = 2;
        } else {
            i3 = kotlin.jvm.internal.h.b(str, "software") ? 1 : 0;
        }
        webView.setLayerType(i3, null);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "applicationNameForUserAgent")
    public void setApplicationNameForUserAgent(r viewWrapper, String str) {
        m mVar = this.mRNCWebViewManagerImpl;
        mVar.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        if (str != null) {
            mVar.f25193h = androidx.compose.foundation.text.o.o(WebSettings.getDefaultUserAgent(viewWrapper.getWebView().getContext()), " ", str);
        } else {
            mVar.f25193h = null;
        }
        mVar.a(viewWrapper);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "basicAuthCredential")
    public void setBasicAuthCredential(r viewWrapper, ReadableMap readableMap) {
        a aVar;
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        if (readableMap != null && readableMap.hasKey("username") && readableMap.hasKey("password")) {
            String string = readableMap.getString("username");
            String string2 = readableMap.getString("password");
            aVar = new a();
            aVar.f25146a = string;
            aVar.f25147b = string2;
        } else {
            aVar = null;
        }
        viewWrapper.getWebView().setBasicAuthCredential(aVar);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "cacheEnabled")
    public void setCacheEnabled(r viewWrapper, boolean z10) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setCacheMode(z10 ? -1 : 2);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "cacheMode")
    public void setCacheMode(r viewWrapper, String str) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        WebSettings settings = viewWrapper.getWebView().getSettings();
        int i3 = -1;
        if (str != null) {
            switch (str.hashCode()) {
                case -2059164003:
                    if (str.equals("LOAD_NO_CACHE")) {
                        i3 = 2;
                    }
                    break;
                case -1215135800:
                    str.equals("LOAD_DEFAULT");
                    break;
                case -873877826:
                    if (str.equals("LOAD_CACHE_ELSE_NETWORK")) {
                        i3 = 1;
                    }
                    break;
                case 1548620642:
                    if (str.equals("LOAD_CACHE_ONLY")) {
                        i3 = 3;
                    }
                    break;
            }
        }
        settings.setCacheMode(i3);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "domStorageEnabled")
    public void setDomStorageEnabled(r viewWrapper, boolean z10) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setDomStorageEnabled(z10);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "downloadingMessage")
    public void setDownloadingMessage(r rVar, String str) {
        this.mRNCWebViewManagerImpl.c = str;
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "forceDarkOn")
    public void setForceDarkOn(r viewWrapper, boolean z10) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        g webView = viewWrapper.getWebView();
        if (Build.VERSION.SDK_INT > 28) {
            if (com.facebook.imagepipeline.nativecode.b.M("FORCE_DARK")) {
                int i3 = z10 ? 2 : 0;
                WebSettings settings = webView.getSettings();
                p056e1.b bVar = p056e1.l.c;
                if (bVar.a()) {
                    T4.c.l(settings, i3);
                } else {
                    if (!bVar.b()) {
                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                    }
                    p042d1.a.a(settings).g(i3);
                }
            }
            if (z10 && com.facebook.imagepipeline.nativecode.b.M("FORCE_DARK_STRATEGY")) {
                WebSettings settings2 = webView.getSettings();
                if (!p056e1.l.f30189d.b()) {
                    throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                }
                p042d1.a.a(settings2).h();
            }
        }
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "geolocationEnabled")
    public void setGeolocationEnabled(r viewWrapper, boolean z10) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setGeolocationEnabled(z10);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "hasOnOpenWindowEvent")
    public void setHasOnOpenWindowEvent(r viewWrapper, boolean z10) {
        m mVar = this.mRNCWebViewManagerImpl;
        mVar.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        g webView = viewWrapper.getWebView();
        mVar.f25190e = z10;
        mVar.b(webView);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "hasOnScroll")
    public void setHasOnScroll(r viewWrapper, boolean z10) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().setHasScrollEvent(z10);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "incognito")
    public void setIncognito(r viewWrapper, boolean z10) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        g webView = viewWrapper.getWebView();
        if (z10) {
            CookieManager.getInstance().removeAllCookies(null);
            webView.getSettings().setCacheMode(2);
            webView.clearHistory();
            webView.clearCache(true);
            webView.clearFormData();
            webView.getSettings().setSavePassword(false);
            webView.getSettings().setSaveFormData(false);
        }
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "injectedJavaScript")
    public void setInjectedJavaScript(r viewWrapper, String str) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().f25167a = str;
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "injectedJavaScriptBeforeContentLoaded")
    public void setInjectedJavaScriptBeforeContentLoaded(r viewWrapper, String str) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().f25168b = str;
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "injectedJavaScriptBeforeContentLoadedForMainFrameOnly")
    public void setInjectedJavaScriptBeforeContentLoadedForMainFrameOnly(r viewWrapper, boolean z10) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getClass();
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "injectedJavaScriptForMainFrameOnly")
    public void setInjectedJavaScriptForMainFrameOnly(r viewWrapper, boolean z10) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getClass();
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "injectedJavaScriptObject")
    public void setInjectedJavaScriptObject(r viewWrapper, String str) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().setInjectedJavaScriptObject(str);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "javaScriptCanOpenWindowsAutomatically")
    public void setJavaScriptCanOpenWindowsAutomatically(r viewWrapper, boolean z10) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setJavaScriptCanOpenWindowsAutomatically(z10);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "javaScriptEnabled")
    public void setJavaScriptEnabled(r viewWrapper, boolean z10) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setJavaScriptEnabled(z10);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "lackPermissionToDownloadMessage")
    public void setLackPermissionToDownloadMessage(r rVar, String str) {
        this.mRNCWebViewManagerImpl.f25189d = str;
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "mediaPlaybackRequiresUserAction")
    public void setMediaPlaybackRequiresUserAction(r viewWrapper, boolean z10) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setMediaPlaybackRequiresUserGesture(z10);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "menuItems")
    public void setMenuItems(r viewWrapper, ReadableArray readableArray) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        g webView = viewWrapper.getWebView();
        if (readableArray == null) {
            webView.setMenuCustomItems(null);
            return;
        }
        ArrayList<Object> arrayList = readableArray.toArrayList();
        kotlin.jvm.internal.h.e(arrayList, "null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.String>>");
        webView.setMenuCustomItems(arrayList);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "messagingEnabled")
    public void setMessagingEnabled(r viewWrapper, boolean z10) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().setMessagingEnabled(z10);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "messagingModuleName")
    public void setMessagingModuleName(r viewWrapper, String str) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().f25171f = str;
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "minimumFontSize")
    public void setMinimumFontSize(r viewWrapper, int i3) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setMinimumFontSize(i3);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "mixedContentMode")
    public void setMixedContentMode(r viewWrapper, String str) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        g webView = viewWrapper.getWebView();
        if (str == null || ReactScrollViewHelper.OVER_SCROLL_NEVER.equals(str)) {
            webView.getSettings().setMixedContentMode(1);
        } else if (ReactScrollViewHelper.OVER_SCROLL_ALWAYS.equals(str)) {
            webView.getSettings().setMixedContentMode(0);
        } else if ("compatibility".equals(str)) {
            webView.getSettings().setMixedContentMode(2);
        }
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "nestedScrollEnabled")
    public void setNestedScrollEnabled(r viewWrapper, boolean z10) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().f25175l = z10;
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "newSource")
    public void setNewSource(r viewWrapper, ReadableMap readableMap) {
        m mVar = this.mRNCWebViewManagerImpl;
        mVar.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        mVar.f25191f = readableMap;
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "overScrollMode")
    public void setOverScrollMode(r viewWrapper, String str) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        g webView = viewWrapper.getWebView();
        int i3 = 0;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode == -1414557169) {
                str.equals(ReactScrollViewHelper.OVER_SCROLL_ALWAYS);
            } else if (iHashCode != 104712844) {
                if (iHashCode == 951530617 && str.equals("content")) {
                    i3 = 1;
                }
            } else if (str.equals(ReactScrollViewHelper.OVER_SCROLL_NEVER)) {
                i3 = 2;
            }
        }
        webView.setOverScrollMode(i3);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "paymentRequestEnabled")
    public void setPaymentRequestEnabled(r viewWrapper, boolean z10) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        g webView = viewWrapper.getWebView();
        if (com.facebook.imagepipeline.nativecode.b.M("PAYMENT_REQUEST")) {
            WebSettings settings = webView.getSettings();
            if (!p056e1.l.f30192g.b()) {
                throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
            }
            p042d1.a.a(settings).i(z10);
        }
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "saveFormDataDisabled")
    public void setSaveFormDataDisabled(r viewWrapper, boolean z10) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setSaveFormData(!z10);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "scalesPageToFit")
    public void setScalesPageToFit(r viewWrapper, boolean z10) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        g webView = viewWrapper.getWebView();
        webView.getSettings().setLoadWithOverviewMode(z10);
        webView.getSettings().setUseWideViewPort(z10);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "setBuiltInZoomControls")
    public void setSetBuiltInZoomControls(r viewWrapper, boolean z10) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setBuiltInZoomControls(z10);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "setDisplayZoomControls")
    public void setSetDisplayZoomControls(r viewWrapper, boolean z10) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setDisplayZoomControls(z10);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "setSupportMultipleWindows")
    public void setSetSupportMultipleWindows(r viewWrapper, boolean z10) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setSupportMultipleWindows(z10);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "showsHorizontalScrollIndicator")
    public void setShowsHorizontalScrollIndicator(r viewWrapper, boolean z10) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().setHorizontalScrollBarEnabled(z10);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "showsVerticalScrollIndicator")
    public void setShowsVerticalScrollIndicator(r viewWrapper, boolean z10) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().setVerticalScrollBarEnabled(z10);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "textZoom")
    public void setTextZoom(r viewWrapper, int i3) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setTextZoom(i3);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "thirdPartyCookiesEnabled")
    public void setThirdPartyCookiesEnabled(r viewWrapper, boolean z10) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        CookieManager.getInstance().setAcceptThirdPartyCookies(viewWrapper.getWebView(), z10);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "userAgent")
    public void setUserAgent(r viewWrapper, String str) {
        m mVar = this.mRNCWebViewManagerImpl;
        mVar.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        mVar.f25192g = str;
        mVar.a(viewWrapper);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    @ReactProp(name = "webviewDebuggingEnabled")
    public void setWebviewDebuggingEnabled(r viewWrapper, boolean z10) {
        this.mRNCWebViewManagerImpl.getClass();
        kotlin.jvm.internal.h.g(viewWrapper, "viewWrapper");
        WebView.setWebContentsDebuggingEnabled(z10);
    }

    @Override // com.facebook.react.viewmanagers.RNCWebViewManagerInterface
    public void stopLoading(r rVar) {
        rVar.getWebView().stopLoading();
    }
}

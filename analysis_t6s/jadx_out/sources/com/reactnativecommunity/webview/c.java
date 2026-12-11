package com.reactnativecommunity.webview;

import C4.C0168c;
import android.content.ComponentCallbacks2;
import android.os.Message;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.build.ReactBuildConfig;
import com.facebook.react.modules.core.PermissionAwareActivity;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c extends WebChromeClient implements LifecycleEventListener {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final FrameLayout.LayoutParams f25150n = new FrameLayout.LayoutParams(-1, -1, 17);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f25151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f25152b;
    public WebChromeClient.CustomViewCallback c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public PermissionRequest f25153d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f25154e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public GeolocationPermissions.Callback f25155f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f25156g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f25157h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f25158i = new ArrayList();
    public C0168c j = null;
    public boolean k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f25159l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final D4.k f25160m = new D4.k(this, 20);

    public c(g gVar) {
        this.f25151a = gVar;
    }

    public final synchronized void a(List list) {
        if (this.f25157h) {
            this.f25158i.addAll(list);
            return;
        }
        ComponentCallbacks2 currentActivity = this.f25151a.getThemedReactContext().getCurrentActivity();
        if (currentActivity == null) {
            throw new IllegalStateException("Tried to use permissions API while not attached to an Activity.");
        }
        if (!(currentActivity instanceof PermissionAwareActivity)) {
            throw new IllegalStateException("Tried to use permissions API but the host Activity doesn't implement PermissionAwareActivity.");
        }
        this.f25157h = true;
        ((PermissionAwareActivity) currentActivity).requestPermissions((String[]) list.toArray(new String[0]), 3, this.f25160m);
        this.f25158i.clear();
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        if (ReactBuildConfig.DEBUG) {
            return super.onConsoleMessage(consoleMessage);
        }
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z10, boolean z11, Message message) {
        WebView webView2 = new WebView(webView.getContext());
        if (this.f25159l) {
            webView2.setWebViewClient(new b(webView, 0));
        }
        ((WebView.WebViewTransport) message.obj).setWebView(webView2);
        message.sendToTarget();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        if (T4.c.a(this.f25151a.getThemedReactContext(), "android.permission.ACCESS_FINE_LOCATION") == 0) {
            callback.invoke(str, true, false);
            return;
        }
        this.f25155f = callback;
        this.f25156g = str;
        a(Collections.singletonList("android.permission.ACCESS_FINE_LOCATION"));
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostResume() {
        View view = this.f25152b;
        if (view == null || view.getSystemUiVisibility() == 7942) {
            return;
        }
        this.f25152b.setSystemUiVisibility(7942);
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        this.f25154e = new ArrayList();
        ArrayList arrayList = new ArrayList();
        String[] resources = permissionRequest.getResources();
        int length = resources.length;
        int i3 = 0;
        while (true) {
            String str = null;
            if (i3 >= length) {
                break;
            }
            String str2 = resources[i3];
            if (str2.equals("android.webkit.resource.AUDIO_CAPTURE")) {
                str = "android.permission.RECORD_AUDIO";
            } else if (str2.equals("android.webkit.resource.VIDEO_CAPTURE")) {
                str = "android.permission.CAMERA";
            } else if (str2.equals("android.webkit.resource.PROTECTED_MEDIA_ID")) {
                if (this.k) {
                    this.f25154e.add(str2);
                } else {
                    str = "android.webkit.resource.PROTECTED_MEDIA_ID";
                }
            }
            if (str != null) {
                if (T4.c.a(this.f25151a.getThemedReactContext(), str) == 0) {
                    this.f25154e.add(str2);
                } else {
                    arrayList.add(str);
                }
            }
            i3++;
        }
        if (arrayList.isEmpty()) {
            permissionRequest.grant((String[]) this.f25154e.toArray(new String[0]));
            this.f25154e = null;
        } else {
            this.f25153d = permissionRequest;
            a(arrayList);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i3) {
        super.onProgressChanged(webView, i3);
        String url = webView.getUrl();
        if (this.j.f591a) {
            return;
        }
        int iA = r.a(webView);
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("target", iA);
        writableMapCreateMap.putString("title", webView.getTitle());
        writableMapCreateMap.putString("url", url);
        writableMapCreateMap.putBoolean("canGoBack", webView.canGoBack());
        writableMapCreateMap.putBoolean("canGoForward", webView.canGoForward());
        writableMapCreateMap.putDouble(ReactProgressBarViewManager.PROP_PROGRESS, i3 / 100.0f);
        UIManagerHelper.getEventDispatcherForReactTag(this.f25151a.getThemedReactContext(), iA).dispatchEvent(new De.a(iA, writableMapCreateMap, 11, false));
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        return ((RNCWebViewModule) this.f25151a.getThemedReactContext().getNativeModule(RNCWebViewModule.class)).startPhotoPickerIntent(valueCallback, fileChooserParams.getAcceptTypes(), fileChooserParams.getMode() == 1, fileChooserParams.isCaptureEnabled());
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostDestroy() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostPause() {
    }
}

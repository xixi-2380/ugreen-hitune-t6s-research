package com.reactnativecommunity.webview;

import B4.C0165e;
import C4.C0168c;
import android.annotation.SuppressLint;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.widget.d1;
import androidx.core.view.RunnableC0892p0;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.ContentSizeChangeEvent;
import com.facebook.react.uimanager.events.Event;
import com.facebook.react.views.scroll.OnScrollDispatchHelper;
import com.facebook.react.views.scroll.ScrollEvent;
import com.facebook.react.views.scroll.ScrollEventType;
import io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends WebView implements LifecycleEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f25167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f25168b;
    public f c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0165e f25169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f25170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f25171f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RNCWebViewMessagingModule f25172g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public h f25173h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f25174i;
    public OnScrollDispatchHelper j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f25175l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C0168c f25176m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public List f25177n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public WebChromeClient f25178o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f25179p;

    public final void a(WebView webView, Event event) {
        UIManagerHelper.getEventDispatcherForReactTag(getThemedReactContext(), r.a(webView)).dispatchEvent(event);
    }

    public final void b() {
        String strP;
        if (getSettings().getJavaScriptEnabled()) {
            StringBuilder sb2 = new StringBuilder("(function(){\n    window.ReactNativeWebView = window.ReactNativeWebView || {};\n    window.ReactNativeWebView.injectedObjectJson = function () { return ");
            if (this.f25179p == null) {
                strP = null;
            } else {
                strP = d1.p(this.f25179p, "`", new StringBuilder("`"));
            }
            sb2.append(strP);
            sb2.append("; };\n})();");
            evaluateJavascript(sb2.toString(), null);
        }
    }

    public final void c(String str, String str2) {
        RNCWebViewMessagingModule rNCWebViewMessagingModule = this.f25172g;
        getThemedReactContext();
        if (this.f25173h != null) {
            post(new RunnableC0892p0(this, this, str2, str, 2, false));
            return;
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("data", str);
        if (rNCWebViewMessagingModule == null) {
            a(this, new De.a(r.a(this), writableMapCreateMap, 13, false));
            return;
        }
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putMap("nativeEvent", writableMapCreateMap);
        writableNativeMap.putString("messagingModuleName", this.f25171f);
        rNCWebViewMessagingModule.onMessage(writableNativeMap);
    }

    @Override // android.webkit.WebView
    public final void destroy() {
        WebChromeClient webChromeClient = this.f25178o;
        if (webChromeClient != null) {
            webChromeClient.onHideCustomView();
        }
        super.destroy();
    }

    public boolean getMessagingEnabled() {
        return this.f25170e;
    }

    public h getRNCWebViewClient() {
        return this.f25173h;
    }

    public ReactApplicationContext getReactApplicationContext() {
        return getThemedReactContext().getReactApplicationContext();
    }

    public ThemedReactContext getThemedReactContext() {
        return (ThemedReactContext) getContext();
    }

    @Override // android.webkit.WebView
    public WebChromeClient getWebChromeClient() {
        return this.f25178o;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostDestroy() {
        setWebViewClient(null);
        destroy();
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onScrollChanged(int i3, int i10, int i11, int i12) {
        super.onScrollChanged(i3, i10, i11, i12);
        if (this.k) {
            if (this.j == null) {
                this.j = new OnScrollDispatchHelper();
            }
            if (this.j.onScrollChanged(i3, i10)) {
                a(this, ScrollEvent.obtain(r.a(this), ScrollEventType.SCROLL, i3, i10, this.j.getXFlingVelocity(), this.j.getYFlingVelocity(), computeHorizontalScrollRange(), computeVerticalScrollRange(), getWidth(), getHeight()));
            }
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onSizeChanged(int i3, int i10, int i11, int i12) {
        super.onSizeChanged(i3, i10, i11, i12);
        if (this.f25174i) {
            a(this, new ContentSizeChangeEvent(r.a(this), i3, i10));
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f25175l) {
            requestDisallowInterceptTouchEvent(true);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBasicAuthCredential(a aVar) {
        this.f25173h.c = aVar;
    }

    public void setHasScrollEvent(boolean z10) {
        this.k = z10;
    }

    public void setInjectedJavaScriptObject(String str) {
        this.f25179p = str;
        b();
    }

    public void setMenuCustomItems(List<Map<String, String>> list) {
        this.f25177n = list;
    }

    @SuppressLint({"AddJavascriptInterface"})
    public void setMessagingEnabled(boolean z10) {
        p056e1.o oVar;
        if (this.f25170e == z10) {
            return;
        }
        this.f25170e = z10;
        if (z10) {
            if (com.facebook.imagepipeline.nativecode.b.M("WEB_MESSAGE_LISTENER")) {
                if (this.f25169d == null) {
                    this.f25169d = new C0165e(this, 26);
                    Object[] objArr = {WebSocketServerHandshaker.SUB_PROTOCOL_WILDCARD};
                    int i3 = 1;
                    HashSet hashSet = new HashSet(1);
                    int i10 = 0;
                    Object obj = objArr[0];
                    Objects.requireNonNull(obj);
                    if (!hashSet.add(obj)) {
                        throw new IllegalArgumentException(androidx.media3.common.d.f(obj, "duplicate element: "));
                    }
                    Set setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
                    C0165e c0165e = this.f25169d;
                    boolean z11 = p042d1.b.f29996a;
                    if (!p056e1.l.f30190e.b()) {
                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                    }
                    if (p056e1.l.f30191f.b() && p042d1.b.f29996a) {
                        WeakHashMap weakHashMap = p042d1.b.f29997b;
                        oVar = (p056e1.o) weakHashMap.get(this);
                        if (oVar == null) {
                            oVar = new p056e1.o(p056e1.n.f30194a.l(this));
                            weakHashMap.put(this, oVar);
                        }
                    } else {
                        oVar = new p056e1.o(p056e1.n.f30194a.l(this));
                    }
                    oVar.f30195a.addWebMessageListener("ReactNativeWebView", (String[]) setUnmodifiableSet.toArray(new String[0]), new p037cd.a(new p056e1.h(c0165e, i10), i3));
                }
            } else if (this.c == null) {
                f fVar = new f();
                fVar.f25166a = this;
                this.c = fVar;
                addJavascriptInterface(fVar, "ReactNativeWebView");
            }
            b();
        }
    }

    public void setNestedScrollEnabled(boolean z10) {
        this.f25175l = z10;
    }

    public void setSendContentSizeChangeEvents(boolean z10) {
        this.f25174i = z10;
    }

    @Override // android.webkit.WebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        this.f25178o = webChromeClient;
        super.setWebChromeClient(webChromeClient);
        if (webChromeClient instanceof c) {
            ((c) webChromeClient).j = this.f25176m;
        }
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        super.setWebViewClient(webViewClient);
        if (webViewClient instanceof h) {
            h hVar = (h) webViewClient;
            this.f25173h = hVar;
            hVar.f25181b = this.f25176m;
        }
    }

    @Override // android.view.View
    public final ActionMode startActionMode(ActionMode.Callback callback, int i3) {
        return this.f25177n == null ? super.startActionMode(callback, i3) : super.startActionMode(new e(this, callback), i3);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostResume() {
    }
}

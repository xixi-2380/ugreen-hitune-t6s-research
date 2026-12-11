package com.reactnativecommunity.webview;

import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.facebook.react.uimanager.ThemedReactContext;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f25204a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(ThemedReactContext context, g gVar) {
        super(context);
        kotlin.jvm.internal.h.g(context, "context");
        gVar.setBackgroundColor(0);
        addView(gVar);
        View childAt = getChildAt(0);
        kotlin.jvm.internal.h.e(childAt, "null cannot be cast to non-null type com.reactnativecommunity.webview.RNCWebView");
        this.f25204a = (g) childAt;
    }

    public static final int a(WebView webView) {
        kotlin.jvm.internal.h.g(webView, "webView");
        Object parent = webView.getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view != null) {
            return view.getId();
        }
        return -1;
    }

    public final g getWebView() {
        return this.f25204a;
    }
}

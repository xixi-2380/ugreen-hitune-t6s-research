package com.ugreen.webview.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.LinearLayout;
import com.ugreen.webview.R;
import p015b1.a;
import p095h3.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class ActivityWebviewBinding implements a {
    private final LinearLayout rootView;
    public final WebView wv;

    private ActivityWebviewBinding(LinearLayout linearLayout, WebView webView) {
        this.rootView = linearLayout;
        this.wv = webView;
    }

    public static ActivityWebviewBinding bind(View view) {
        int i3 = R.id.wv;
        WebView webView = (WebView) d.t(i3, view);
        if (webView != null) {
            return new ActivityWebviewBinding((LinearLayout) view, webView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public static ActivityWebviewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityWebviewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_webview, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p015b1.a
    public LinearLayout getRoot() {
        return this.rootView;
    }
}

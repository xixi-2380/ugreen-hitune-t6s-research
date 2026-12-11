package com.reactnativecommunity.webview;

import android.R;
import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Activity f25185o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f25186p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(g gVar, Activity activity, int i3) {
        super(gVar);
        this.f25185o = activity;
        this.f25186p = i3;
    }

    @Override // android.webkit.WebChromeClient
    public final Bitmap getDefaultVideoPoster() {
        return Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        if (this.f25152b == null) {
            return;
        }
        g gVar = this.f25151a;
        ViewGroup viewGroup = (ViewGroup) gVar.getThemedReactContext().getCurrentActivity().findViewById(R.id.content);
        if (viewGroup.getRootView() != gVar.getRootView()) {
            gVar.getRootView().setVisibility(0);
        } else {
            gVar.setVisibility(0);
        }
        Activity activity = this.f25185o;
        activity.getWindow().clearFlags(512);
        viewGroup.removeView(this.f25152b);
        this.c.onCustomViewHidden();
        this.f25152b = null;
        this.c = null;
        activity.setRequestedOrientation(this.f25186p);
        gVar.getThemedReactContext().removeLifecycleEventListener(this);
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback callback) {
        kotlin.jvm.internal.h.g(view, "view");
        kotlin.jvm.internal.h.g(callback, "callback");
        if (this.f25152b != null) {
            callback.onCustomViewHidden();
            return;
        }
        this.f25152b = view;
        this.c = callback;
        Activity activity = this.f25185o;
        activity.setRequestedOrientation(-1);
        this.f25152b.setSystemUiVisibility(7942);
        activity.getWindow().setFlags(512, 512);
        this.f25152b.setBackgroundColor(-16777216);
        g gVar = this.f25151a;
        ViewGroup viewGroup = (ViewGroup) gVar.getThemedReactContext().getCurrentActivity().findViewById(R.id.content);
        viewGroup.addView(this.f25152b, c.f25150n);
        if (viewGroup.getRootView() != gVar.getRootView()) {
            gVar.getRootView().setVisibility(8);
        } else {
            gVar.setVisibility(8);
        }
        gVar.getThemedReactContext().addLifecycleEventListener(this);
    }
}

package com.quick.qt.analytics.exposure;

import android.view.View;
import android.view.ViewTreeObserver;
import com.quick.qt.commonsdk.debug.UMRTLog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class a implements ViewTreeObserver.OnGlobalFocusChangeListener, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnWindowFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f23860a = "QTAppPageChange";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g.a f23861b;

    public a(g.a aVar) {
        this.f23861b = aVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public void onGlobalFocusChanged(View view, View view2) {
        UMRTLog.i(f23860a, "onGlobalFocusChanged");
        this.f23861b.a();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        UMRTLog.i(f23860a, "onGlobalLayout");
        this.f23861b.a();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public void onScrollChanged() {
        UMRTLog.i(f23860a, "onScrollChanged");
        this.f23861b.a();
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public void onWindowFocusChanged(boolean z10) {
        UMRTLog.i(f23860a, "onWindowFocusChanged");
        this.f23861b.a();
    }
}

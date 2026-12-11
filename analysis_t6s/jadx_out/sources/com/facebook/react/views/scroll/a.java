package com.facebook.react.views.scroll;

import android.view.ViewTreeObserver;
import com.facebook.react.views.virtual.view.ReactVirtualView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements ViewTreeObserver.OnWindowFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20390b;

    public /* synthetic */ a(Object obj, int i3) {
        this.f20389a = i3;
        this.f20390b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z10) {
        switch (this.f20389a) {
            case 0:
                VirtualViewContainerState.onWindowFocusChangeListener$lambda$0((VirtualViewContainerState) this.f20390b, z10);
                break;
            default:
                ((ReactVirtualView) this.f20390b).dispatchOnModeChangeIfNeeded(false);
                break;
        }
    }
}

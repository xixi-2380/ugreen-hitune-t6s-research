package com.ugreen.common.utils;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class u extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f27707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.ugreen.webview.refactor.l f27708b;

    public u(v vVar, com.ugreen.webview.refactor.l lVar) {
        this.f27707a = vVar;
        this.f27708b = lVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        kotlin.jvm.internal.h.g(network, "network");
        this.f27707a.c = true;
        this.f27708b.invoke(Boolean.TRUE);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities capabilities) {
        kotlin.jvm.internal.h.g(network, "network");
        kotlin.jvm.internal.h.g(capabilities, "capabilities");
        this.f27707a.c = true;
        this.f27708b.invoke(Boolean.TRUE);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        kotlin.jvm.internal.h.g(network, "network");
        this.f27707a.c = false;
        this.f27708b.invoke(Boolean.FALSE);
    }
}

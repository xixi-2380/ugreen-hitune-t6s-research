package com.ugreen.webview.refactor;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import com.ugreen.common.utils.u;
import com.ugreen.common.utils.v;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000eR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/ugreen/webview/refactor/NetworkStateController;", "", "Landroid/content/Context;", com.quick.qt.analytics.pro.j.al, "Lkotlin/Function1;", "", "Lkotlin/m;", "onChange", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "getCurrent", "()Z", "cleanup", "()V", "Lkotlin/jvm/functions/Function1;", "Lcom/ugreen/common/utils/v;", "manager", "Lcom/ugreen/common/utils/v;", "webView_domesticRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkStateController {
    private v manager;
    private final Function1 onChange;

    public NetworkStateController(Context context, Function1 onChange) {
        kotlin.jvm.internal.h.g(context, "context");
        kotlin.jvm.internal.h.g(onChange, "onChange");
        this.onChange = onChange;
        v vVar = new v(context);
        l lVar = new l(this, 1);
        ConnectivityManager connectivityManager = vVar.f27709a;
        if (connectivityManager != null) {
            vVar.f27710b = new u(vVar, lVar);
            try {
                NetworkRequest networkRequestBuild = new NetworkRequest.Builder().build();
                u uVar = vVar.f27710b;
                kotlin.jvm.internal.h.e(uVar, "null cannot be cast to non-null type android.net.ConnectivityManager.NetworkCallback");
                connectivityManager.registerNetworkCallback(networkRequestBuild, uVar);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        this.manager = vVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m manager$lambda$1$lambda$0(NetworkStateController networkStateController, boolean z10) {
        networkStateController.onChange.invoke(Boolean.valueOf(z10));
        return kotlin.m.f33901a;
    }

    public final void cleanup() {
        ConnectivityManager connectivityManager;
        u uVar;
        v vVar = this.manager;
        if (vVar != null && (connectivityManager = vVar.f27709a) != null && (uVar = vVar.f27710b) != null) {
            try {
                connectivityManager.unregisterNetworkCallback(uVar);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        this.manager = null;
    }

    public final boolean getCurrent() {
        v vVar = this.manager;
        return vVar != null && vVar.c;
    }
}

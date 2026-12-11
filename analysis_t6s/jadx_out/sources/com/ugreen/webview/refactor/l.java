package com.ugreen.webview.refactor;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29978b;

    public /* synthetic */ l(Object obj, int i3) {
        this.f29977a = i3;
        this.f29978b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f29977a) {
            case 0:
                return OtaUpdateController.AnonymousClass1.invokeSuspend$lambda$0((String) this.f29978b, ((Integer) obj).intValue());
            case 1:
                return NetworkStateController.manager$lambda$1$lambda$0((NetworkStateController) this.f29978b, ((Boolean) obj).booleanValue());
            default:
                return WebLogService.format$lambda$3((WebLogService) this.f29978b, obj);
        }
    }
}

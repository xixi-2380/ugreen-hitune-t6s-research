package com.ugreen.webview.refactor;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29988a;

    public /* synthetic */ r(int i3) {
        this.f29988a = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f29988a) {
            case 0:
                return WebLogService.AnonymousClass1.invokeSuspend$lambda$1(((Integer) obj).intValue());
            case 1:
                return BluetoothController.gotoClassBand$lambda$4(((Integer) obj).intValue());
            case 2:
                return MagicBoxController.dispatch$lambda$18(((Integer) obj).intValue());
            case 3:
                return MagicBoxController.dispatch$lambda$19(((Integer) obj).intValue());
            case 4:
                return MagicBoxController.dispatch$lambda$25((String) obj);
            default:
                return MagicBoxController.connectBox$lambda$7$lambda$6((String) obj);
        }
    }
}

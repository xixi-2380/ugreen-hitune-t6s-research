package com.ugreen.webview.refactor;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MagicBoxController f29976b;

    public /* synthetic */ k(MagicBoxController magicBoxController, int i3) {
        this.f29975a = i3;
        this.f29976b = magicBoxController;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f29975a) {
            case 0:
                return MagicBoxController.AnonymousClass1.invokeSuspend$lambda$3$lambda$0(this.f29976b, ((Integer) obj).intValue());
            case 1:
                return MagicBoxController.connectBox$lambda$12$lambda$8(this.f29976b, ((Integer) obj).intValue());
            case 2:
                return MagicBoxController.connectBox$lambda$12$lambda$9(this.f29976b, (String) obj);
            case 3:
                return MagicBoxController.connectBox$lambda$12$lambda$10(this.f29976b, (String) obj);
            case 4:
                return MagicBoxController.dispatch$lambda$15(this.f29976b, ((Integer) obj).intValue());
            case 5:
                return MagicBoxController.dispatch$lambda$27(this.f29976b, ((Integer) obj).intValue());
            case 6:
                return MagicBoxController.dispatch$lambda$28(this.f29976b, (String) obj);
            case 7:
                return MagicBoxController.onStartMagicFirmwareUpdate$lambda$31(this.f29976b, ((Integer) obj).intValue());
            case 8:
                return MagicBoxController.dispatch$lambda$17(this.f29976b, (String) obj);
            case 9:
                return MagicBoxController.dispatch$lambda$20(this.f29976b, ((Integer) obj).intValue());
            case 10:
                return MagicBoxController.dispatch$lambda$22(this.f29976b, ((Integer) obj).intValue());
            case 11:
                return MagicBoxController.connectBox$lambda$7(this.f29976b, ((Integer) obj).intValue());
            case 12:
                return MagicBoxController.connectBox$lambda$12(this.f29976b, ((Integer) obj).intValue());
            case 13:
                return MagicBoxController.onStartMagicFirmwareUpdate$lambda$33(this.f29976b, ((Integer) obj).intValue());
            case 14:
                return MagicBoxController.connectBox$lambda$7$lambda$1(this.f29976b, ((Integer) obj).intValue());
            case 15:
                return MagicBoxController.connectBox$lambda$7$lambda$2(this.f29976b, (String) obj);
            default:
                return MagicBoxController.connectBox$lambda$7$lambda$5(this.f29976b, ((Integer) obj).intValue());
        }
    }
}

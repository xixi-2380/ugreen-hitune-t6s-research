package com.ugreen.webview.refactor;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29966b;

    public /* synthetic */ f(Object obj, int i3) {
        this.f29965a = i3;
        this.f29966b = obj;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f29965a) {
            case 0:
                return MagicBoxController.downloader_delegate$lambda$0((MagicBoxController) this.f29966b);
            case 1:
                return OtaUpdateController.downloader_delegate$lambda$0((OtaUpdateController) this.f29966b);
            case 2:
                return OtaUpdateController.startCaseDownloadAndOta$lambda$7((File) this.f29966b);
            default:
                return RefactoredWebViewActivity.initData$lambda$14((String) this.f29966b);
        }
    }
}

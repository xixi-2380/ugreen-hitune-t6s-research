package com.ugreen.webview.refactor;

import com.ugreen.webview.ArgBean;
import java.io.File;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29987b;
    public final /* synthetic */ Object c;

    public /* synthetic */ q(int i3, Object obj, Object obj2) {
        this.f29986a = i3;
        this.f29987b = obj;
        this.c = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f29986a) {
            case 0:
                return WebLogService.AnonymousClass1.invokeSuspend$lambda$0((WebLogService) this.f29987b, (ArrayList) this.c, (File) obj);
            default:
                return OtaUpdateController.startCaseDownloadAndOta$lambda$6((OtaUpdateController) this.f29987b, (ArgBean) this.c, (File) obj);
        }
    }
}

package com.ugreen.webview.refactor;

import java.io.File;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MagicBoxController f29974b;
    public final /* synthetic */ File c;

    public /* synthetic */ j(MagicBoxController magicBoxController, File file, int i3) {
        this.f29973a = i3;
        this.f29974b = magicBoxController;
        this.c = file;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i3 = this.f29973a;
        int iIntValue = ((Integer) obj).intValue();
        switch (i3) {
            case 0:
                return MagicBoxController.onStartMagicFirmwareUpdate$lambda$32(this.f29974b, this.c, iIntValue);
            default:
                return MagicBoxController.onStartMagicFirmwareUpdate$lambda$34(this.f29974b, this.c, iIntValue);
        }
    }
}

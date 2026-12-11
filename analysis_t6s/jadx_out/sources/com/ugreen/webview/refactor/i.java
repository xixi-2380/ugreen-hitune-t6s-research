package com.ugreen.webview.refactor;

import com.ugreen.webview.ArgBean;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MagicBoxController f29972b;
    public final /* synthetic */ ArgBean c;

    public /* synthetic */ i(MagicBoxController magicBoxController, ArgBean argBean, int i3) {
        this.f29971a = i3;
        this.f29972b = magicBoxController;
        this.c = argBean;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i3 = this.f29971a;
        int iIntValue = ((Integer) obj).intValue();
        switch (i3) {
            case 0:
                return MagicBoxController.dispatch$lambda$21(this.f29972b, this.c, iIntValue);
            default:
                return MagicBoxController.dispatch$lambda$23(this.f29972b, this.c, iIntValue);
        }
    }
}

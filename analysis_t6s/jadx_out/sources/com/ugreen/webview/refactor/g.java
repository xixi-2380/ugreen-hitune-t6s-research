package com.ugreen.webview.refactor;

import android.os.Message;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29968b;

    public /* synthetic */ g(Object obj, int i3) {
        this.f29967a = i3;
        this.f29968b = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f29967a) {
            case 0:
                return MagicBoxController.connectBox$lambda$12$lambda$11((MagicBoxController) this.f29968b, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            case 1:
                return MagicBoxController.dispatch$lambda$26((MagicBoxController) this.f29968b, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            case 2:
                return MagicBoxController.dispatch$lambda$29((MagicBoxController) this.f29968b, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            case 3:
                return MagicBoxController.dispatch$lambda$24((MagicBoxController) this.f29968b, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            default:
                return BluetoothController.handlerInit$lambda$13((BluetoothController) this.f29968b, (RefactoredWebViewActivity) obj, (Message) obj2);
        }
    }
}

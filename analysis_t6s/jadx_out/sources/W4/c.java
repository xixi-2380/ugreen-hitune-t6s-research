package W4;

import android.window.OnBackInvokedCallback;
import p107i.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements OnBackInvokedCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5558b;

    public /* synthetic */ c(Object obj, int i3) {
        this.f5557a = i3;
        this.f5558b = obj;
    }

    public final void onBackInvoked() {
        switch (this.f5557a) {
            case 0:
                ((b) this.f5558b).d();
                break;
            case 1:
                ((Runnable) this.f5558b).run();
                break;
            default:
                ((y) this.f5558b).K();
                break;
        }
    }
}

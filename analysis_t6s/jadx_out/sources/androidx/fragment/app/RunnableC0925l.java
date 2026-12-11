package androidx.fragment.app;

import android.util.Log;

/* JADX INFO: renamed from: androidx.fragment.app.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0925l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ J0 f13041b;
    public final /* synthetic */ C0931o c;

    public /* synthetic */ RunnableC0925l(J0 j2, C0931o c0931o, int i3) {
        this.f13040a = i3;
        this.f13041b = j2;
        this.c = c0931o;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13040a) {
            case 0:
                J0 operation = this.f13041b;
                kotlin.jvm.internal.h.g(operation, "$operation");
                C0931o this$0 = this.c;
                kotlin.jvm.internal.h.g(this$0, "this$0");
                if (AbstractC0924k0.N(2)) {
                    Log.v("FragmentManager", "Transition for operation " + operation + " has completed");
                }
                operation.c(this$0);
                break;
            default:
                J0 operation2 = this.f13041b;
                kotlin.jvm.internal.h.g(operation2, "$operation");
                C0931o this$1 = this.c;
                kotlin.jvm.internal.h.g(this$1, "this$0");
                if (AbstractC0924k0.N(2)) {
                    Log.v("FragmentManager", "Transition for operation " + operation2 + " has completed");
                }
                operation2.c(this$1);
                break;
        }
    }
}

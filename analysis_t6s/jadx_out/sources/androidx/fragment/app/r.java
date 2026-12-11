package androidx.fragment.app;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13092b;

    public /* synthetic */ r(Object obj, int i3) {
        this.f13091a = i3;
        this.f13092b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13091a) {
            case 0:
                DialogInterfaceOnCancelListenerC0938w dialogInterfaceOnCancelListenerC0938w = (DialogInterfaceOnCancelListenerC0938w) this.f13092b;
                dialogInterfaceOnCancelListenerC0938w.mOnDismissListener.onDismiss(dialogInterfaceOnCancelListenerC0938w.mDialog);
                break;
            case 1:
                C0933q c0933q = (C0933q) this.f13092b;
                if (!c0933q.f13075b.isEmpty()) {
                    c0933q.e();
                }
                break;
            default:
                ((AbstractC0924k0) this.f13092b).z(true);
                break;
        }
    }
}
